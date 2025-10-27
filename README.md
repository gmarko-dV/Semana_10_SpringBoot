# Semana 10 - Spring Boot CRUD con Reportes PDF y Excel

Proyecto Spring Boot que implementa operaciones CRUD (Create, Read, Update, Delete) para cursos con funcionalidad de exportación a PDF y Excel.

## 📋 Características

- ✅ Operaciones CRUD completas para la gestión de cursos
- 📄 Generación de reportes en formato PDF
- 📊 Generación de reportes en formato Excel (XLSX)
- 🎨 Interfaz web con Thymeleaf y Bootstrap
- 💾 Base de datos H2 (memoria)
- 📝 AOP para logging de operaciones

## 🛠️ Tecnologías Utilizadas

- **Spring Boot 3.5.6**
- **Java 17**
- **Thymeleaf** - Motor de plantillas
- **Bootstrap 5.3.3** - Framework CSS
- **H2 Database** - Base de datos en memoria
- **OpenPDF 1.3.22** - Generación de PDF
- **Apache POI 5.2.5** - Generación de Excel

## 🚀 Instalación y Ejecución

### Requisitos Previos
- Java 17 o superior
- Maven 3.x

### Pasos para ejecutar

1. Clonar el repositorio:
```bash
git clone https://github.com/gmarko-dV/Semana_10_SpringBoot.git
cd Semana_10_SpringBoot/PRJ_CRUD_SPRING_BOOT
```

2. Compilar el proyecto:
```bash
mvn clean package
```

3. Ejecutar la aplicación:
```bash
mvn spring-boot:run
```

4. Acceder a la aplicación:
- URL: http://localhost:8086
- Listado de cursos: http://localhost:8086/listar
- Consola H2: http://localhost:8086/h2-console

## 📝 Uso de Reportes

### Exportar a PDF
Para exportar la lista de cursos en formato PDF, accede a:
```
http://localhost:8086/ver?format=pdf
```

### Exportar a Excel
Para exportar la lista de cursos en formato Excel, accede a:
```
http://localhost:8086/ver?format=xlsx
```

También puedes usar los botones **PDF** y **XLS** en la página de listado de cursos.

## 📂 Estructura del Proyecto

```
PRJ_CRUD_SPRING_BOOT/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/tecsup/demo/
│   │   │       ├── controllers/    # Controladores REST
│   │   │       ├── domain/         # Entidades y repositorios
│   │   │       ├── services/       # Lógica de negocio
│   │   │       ├── views/         # Vistas para PDF y Excel
│   │   │       └── aop/           # Aspectos (AOP)
│   │   └── resources/
│   │       ├── templates/        # Plantillas HTML
│   │       ├── application.properties
│   │       └── import.sql        # Datos iniciales
│   └── test/
└── pom.xml
```

## 🎯 Funcionalidades Principales

### Gestión de Cursos
- **Crear**: Agregar nuevos cursos con nombre y créditos
- **Listar**: Ver todos los cursos registrados
- **Editar**: Modificar información de cursos existentes
- **Eliminar**: Eliminar cursos del sistema

### Exportación de Reportes
- **PDF**: Genera un documento PDF con tabla de cursos
- **Excel**: Genera un archivo .xlsx con estilos y formato

## 👤 Autor

**Gustavo Marko**

## 📄 Licencia

Este proyecto es de uso educativo.

