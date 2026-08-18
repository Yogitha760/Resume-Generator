package com.internship.resumegenerator.service;

import com.internship.resumegenerator.model.*;
import com.itextpdf.kernel.colors.ColorConstants;
import com.itextpdf.kernel.geom.PageSize;
import com.itextpdf.kernel.pdf.PdfDocument;
import com.itextpdf.kernel.pdf.PdfWriter;
import com.itextpdf.layout.Document;
import com.itextpdf.layout.element.Paragraph;
import com.itextpdf.layout.element.LineSeparator;
import com.itextpdf.kernel.pdf.canvas.draw.SolidLine;
import com.itextpdf.layout.properties.TextAlignment;
import org.springframework.stereotype.Service;
import java.io.ByteArrayOutputStream;

@Service
public class PdfService {

    public byte[] generateResumePdf(Resume resume, User user) {
        try {
            ByteArrayOutputStream baos = new ByteArrayOutputStream();
            PdfWriter writer = new PdfWriter(baos);
            PdfDocument pdfDoc = new PdfDocument(writer);
            Document document = new Document(pdfDoc, PageSize.A4);
            document.setMargins(36, 36, 36, 36);

            // Header - Name
            String fullName = user.getFirstName() + " " + user.getLastName();
            Paragraph namePara = new Paragraph(fullName)
                .setFontSize(22)
                .setBold()
                .setTextAlignment(TextAlignment.CENTER)
                .setFontColor(ColorConstants.DARK_GRAY);
            document.add(namePara);

            // Contact Info
            StringBuilder contact = new StringBuilder();
            if (resume.getPhone() != null) contact.append(resume.getPhone()).append(" | ");
            if (user.getEmail() != null) contact.append(user.getEmail()).append(" | ");
            if (resume.getLinkedIn() != null) contact.append(resume.getLinkedIn());

            if (contact.length() > 0) {
                document.add(new Paragraph(contact.toString())
                    .setFontSize(10)
                    .setTextAlignment(TextAlignment.CENTER));
            }

            // Separator
            document.add(new LineSeparator(new SolidLine()));

            // Summary
            if (resume.getSummary() != null && !resume.getSummary().isEmpty()) {
                document.add(sectionHeader("PROFESSIONAL SUMMARY"));
                document.add(new Paragraph(resume.getSummary()).setFontSize(10));
            }

            // Work Experience
            if (resume.getWorkExperiences() != null
                    && !resume.getWorkExperiences().isEmpty()) {
                document.add(sectionHeader("WORK EXPERIENCE"));
                for (WorkExperience exp : resume.getWorkExperiences()) {
                    document.add(new Paragraph(exp.getPosition() + " — " + exp.getCompany())
                        .setBold().setFontSize(11));
                    String dateRange = exp.getStartDate() + " - "
                        + (Boolean.TRUE.equals(exp.getIsCurrent())
                            ? "Present" : exp.getEndDate());
                    document.add(new Paragraph(dateRange)
                        .setFontSize(9).setItalic()
                        .setFontColor(ColorConstants.GRAY));
                    if (exp.getDescription() != null) {
                        document.add(new Paragraph(exp.getDescription()).setFontSize(10));
                    }
                }
            }

            // Education
            if (resume.getEducations() != null && !resume.getEducations().isEmpty()) {
                document.add(sectionHeader("EDUCATION"));
                for (Education edu : resume.getEducations()) {
                    document.add(new Paragraph(
                        edu.getDegree() + " in " + edu.getFieldOfStudy())
                        .setBold().setFontSize(11));
                    document.add(new Paragraph(edu.getInstitution()
                        + " (" + edu.getStartYear() + " - " + edu.getEndYear() + ")")
                        .setFontSize(10));
                    if (edu.getGpa() != null) {
                        document.add(new Paragraph("GPA: " + edu.getGpa())
                            .setFontSize(9).setItalic());
                    }
                }
            }

            // Skills
            if (resume.getSkills() != null && !resume.getSkills().isEmpty()) {
                document.add(sectionHeader("SKILLS"));
                StringBuilder skillsText = new StringBuilder();
                for (Skill skill : resume.getSkills()) {
                    skillsText.append(skill.getName()).append("  ");
                }
                document.add(new Paragraph(skillsText.toString()).setFontSize(10));
            }

            document.close();
            return baos.toByteArray();

        } catch (Exception e) {
            throw new RuntimeException("Error generating PDF: " + e.getMessage(), e);
        }
    }

    private Paragraph sectionHeader(String title) {
        return new Paragraph(title)
            .setBold()
            .setFontSize(12)
            .setFontColor(ColorConstants.DARK_GRAY)
            .setMarginTop(10)
            .setMarginBottom(4);
    }
}