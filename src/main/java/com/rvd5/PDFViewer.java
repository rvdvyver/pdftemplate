package com.rvd5;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import org.apache.pdfbox.pdmodel.*;
import org.apache.pdfbox.pdmodel.common.PDRectangle;
import org.apache.pdfbox.pdmodel.font.PDType1Font;
import org.apache.pdfbox.rendering.PDFRenderer;

public class PDFViewer extends JFrame {
    private JLabel pdfLabel;
    private JButton openButton, prevButton, nextButton, saveButton;
    private JFileChooser fileChooser;
    private PDDocument document;
    private int currentPage = 0;

    public PDFViewer() {
        createUI();
    }

    private void createUI() {
        setTitle("PDF Viewer with Text Addition");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        pdfLabel = new JLabel();
        pdfLabel.setHorizontalAlignment(JLabel.CENTER);
        pdfLabel.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                super.mouseClicked(e);
                addTextAtPosition(e.getX(), e.getY());
            }
        });

        openButton = new JButton("Open PDF");
        openButton.addActionListener(e -> openPDF());

        prevButton = new JButton("Previous");
        prevButton.addActionListener(e -> showPage(currentPage - 1));

        nextButton = new JButton("Next");
        nextButton.addActionListener(e -> showPage(currentPage + 1));

        saveButton = new JButton("Save Changes");
        saveButton.addActionListener(e -> saveDocument());

        JPanel controlPanel = new JPanel();
        controlPanel.add(openButton);
        controlPanel.add(prevButton);
        controlPanel.add(nextButton);
        controlPanel.add(saveButton);

        fileChooser = new JFileChooser();

        add(controlPanel, BorderLayout.NORTH);
        add(new JScrollPane(pdfLabel), BorderLayout.CENTER);
    }

    private void openPDF() {
        int returnValue = fileChooser.showOpenDialog(this);
        if (returnValue == JFileChooser.APPROVE_OPTION) {
            File selectedFile = fileChooser.getSelectedFile();
            loadDocument(selectedFile);
            showPage(0); // Show the first page
        }
    }

    private void loadDocument(File file) {
        if (document != null) {
            try {
                document.close(); // Close the previous document if one is open
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
        try {
            document = PDDocument.load(file);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void showPage(int pageNumber) {
        if (document != null) {
            int numberOfPages = document.getNumberOfPages();
            if (pageNumber >= 0 && pageNumber < numberOfPages) {
                currentPage = pageNumber;
                try {
                    PDFRenderer renderer = new PDFRenderer(document);
                    BufferedImage image = renderer.renderImageWithDPI(currentPage, 100); // Render the specified page
                    ImageIcon icon = new ImageIcon(image);
                    pdfLabel.setIcon(icon);
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        }
    }

    private void addTextAtPosition(int x, int y) {
        String text = JOptionPane.showInputDialog(this, "Enter text to add:");
        if (text != null && !text.isEmpty()) {
            try {
                PDPage page = document.getPage(currentPage);
                PDPageContentStream contentStream = new PDPageContentStream(document, page, PDPageContentStream.AppendMode.APPEND, true, true);
                contentStream.beginText();
                contentStream.setFont(PDType1Font.HELVETICA, 12);
                // Convert the mouse click position to PDF coordinates
                PDRectangle pageSize = page.getMediaBox();
                float pdfX = (x * pageSize.getWidth()) / pdfLabel.getWidth();
                float pdfY = pageSize.getHeight() - (y * pageSize.getHeight()) / pdfLabel.getHeight();
                contentStream.newLineAtOffset(pdfX, pdfY);
                contentStream.showText(text);
                contentStream.endText();
                contentStream.close();
                showPage(currentPage); // Refresh the current page view
            } catch (IOException ex) {
                ex.printStackTrace();
            }
        }
    }

    private void saveDocument() {
        if (document != null) {
            try {
                document.save(new File("path/to/save/updatedPDF.pdf")); // Choose where to save the updated PDF
                JOptionPane.showMessageDialog(this, "PDF saved successfully!");
            } catch (IOException e) {
                JOptionPane.showMessageDialog(this, "Error saving PDF: " + e.getMessage());
                e.printStackTrace();
            }
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            PDFViewer viewer = new PDFViewer();
            viewer.setVisible(true);
        });
    }
}
