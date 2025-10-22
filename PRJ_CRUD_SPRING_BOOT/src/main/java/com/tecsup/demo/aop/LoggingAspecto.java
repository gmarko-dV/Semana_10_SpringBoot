package com.tecsup.demo.aop;

import com.tecsup.demo.domain.entities.Auditoria;
import com.tecsup.demo.domain.entities.Curso;
import com.tecsup.demo.domain.persistence.AuditoriaDao;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Date; // Necesario para la auditoría (aunque no visible en el import de la imagen)

@Component
@Aspect
public class LoggingAspecto {

    private long tx; // Se mantiene en el ámbito de la instancia del aspecto

    @Autowired
    private AuditoriaDao auditoriaDao;

    // AROUND: Mide el tiempo de ejecución y loguea la entrada/salida de métodos de servicio
    @Around("execution(* com.tecsup.demo.services.*ServiceImpl.*(..))")
    public Object logAround(ProceedingJoinPoint joinPoint) throws Throwable {
        Object result = null;
        long currTime = System.currentTimeMillis();
        tx = System.currentTimeMillis();
        Logger logger = LoggerFactory.getLogger(joinPoint.getTarget().getClass());
        String metodo = "tx[" + tx + "] - " + joinPoint.getSignature().getName();

        // Logging del método
        logger.info(metodo + "()");
        if (joinPoint.getArgs().length > 0) {
            logger.info(metodo + "(*) INPUT: " + Arrays.toString(joinPoint.getArgs()));
        }

        try {
            result = joinPoint.proceed();
        } catch (Throwable e) {
            logger.error(e.getMessage());
            throw e; // Re-lanzar la excepción
        }

        logger.info(metodo + "() Tiempo transcurrido " + (System.currentTimeMillis() - currTime) + " ms.");
        return result;
    }

    // AFTER: Se ejecuta después de la ejecución de métodos del controlador para registrar la auditoría
    @After("execution(* com.tecsup.demo.controllers.*Controller.grabar(..)) || " +
            "execution(* com.tecsup.demo.controllers.*Controller.eliminar(..)) || " +
            "execution(* com.tecsup.demo.controllers.*Controller.editar(..))") // Se incluye editar como en la imagen
    public void registrarAuditoria(JoinPoint joinPoint) {

        Logger logger = LoggerFactory.getLogger(joinPoint.getTarget().getClass());
        String metodo = joinPoint.getSignature().getName();
        String tipo = "";
        Integer id = null;
        Object[] parametros = joinPoint.getArgs();

        if (metodo.startsWith("grabar")) {
            // Caso: Guardar (Nuevo)
            if (parametros.length > 0 && parametros[0] instanceof Curso) {
                Curso curso = (Curso) parametros[0];
                id = curso.getId();
                tipo = "GUARDAR";
            }
        } else if (metodo.startsWith("editar")) {
            // Caso: Editar
            if (parametros.length > 0 && parametros[0] instanceof Curso) {
                Curso curso = (Curso) parametros[0];
                id = curso.getId();
                tipo = "EDITAR";
            }
        } else if (metodo.startsWith("eliminar")) {
            // Caso: Eliminar
            if (parametros.length > 0 && parametros[0] instanceof Integer) {
                id = (Integer) parametros[0];
                tipo = "ELIMINAR";
            }
        } else {
            logger.warn("Método de controlador no reconocido para auditoría: " + metodo);
            return;
        }

        // Si se pudo determinar la operación, se registra la auditoría
        if (id != null) {
            String traza = "tx[" + tx + "] - " + metodo;
            logger.info(traza + " Registrando auditoria...");

            Auditoria auditoria = new Auditoria();
            auditoria.setTabla("Curso");
            auditoria.setIdRegistro(id);
            auditoria.setFecha(new Date());
            auditoria.setUsuario("usuario"); // Asumido
            auditoria.setTipo(tipo);

            auditoriaDao.save(auditoria);
        }
    }
}