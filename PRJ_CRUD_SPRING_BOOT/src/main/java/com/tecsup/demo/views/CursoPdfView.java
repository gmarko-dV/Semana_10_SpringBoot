package com.tecsup.demo.views;

import com.lowagie.text.*;
import com.lowagie.text.pdf.PdfPCell;
import com.lowagie.text.pdf.PdfPTable;
import com.lowagie.text.pdf.PdfWriter;
import com.tecsup.demo.domain.entities.Curso;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.view.document.AbstractPdfView;

import java.awt.Color;
import java.util.List;
import java.util.Map;

@Component("curso/ver")
public class CursoPdfView extends AbstractPdfView {

    @Override
    @SuppressWarnings("unchecked")
    protected void buildPdfDocument(Map<String, Object> model, Document document,
                                     PdfWriter writer, HttpServletRequest request,
                                     HttpServletResponse response) throws Exception {

        List<Curso> cursos = (List<Curso>) model.get("cursos");

        PdfPTable tabla = new PdfPTable(1);
        tabla.setSpacingAfter(20);

        PdfPCell cell = null;

        cell = new PdfPCell(new Phrase("Lista de Cursos"));
        cell.setBackgroundColor(new Color(184, 218, 255));
        cell.setPadding(8f);

        tabla.addCell(cell);

        PdfPTable tabla2 = new PdfPTable(3);
        tabla2.setWidths(new float[]{2f, 4f, 2f});

        tabla2.addCell("ID");
        tabla2.addCell("NOMBRE");
        tabla2.addCell("CREDITOS");

        for (Curso curso : cursos) {
            tabla2.addCell("" + curso.getId());
            tabla2.addCell(curso.getNombre());
            tabla2.addCell("" + curso.getCreditos());
        }

        document.add(tabla);
        document.add(tabla2);
    }
}

