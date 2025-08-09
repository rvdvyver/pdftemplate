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

public class InteractivePDFViewer extends JFrame {
    private JLabel pdfLabel;
    private JButton openButton, prevButton, nextButton, saveButton;
    private JFileChooser fileChooser;
    private JTextField inputField;
    private PDDocument document;
    private int currentPage = 0;
    private int clickX, clickY;

    public InteractivePDFViewer() {
        createUI();
    }

    private void createUI() {
        setTitle("Interactive PDF Viewer");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        pdfLabel = new JLabel();
        pdfLabel.setHorizontalAlignment(JLabel.CENTER);
        pdfLabel.setLayout(null); // Allows positioning of components
        pdfLabel.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                super.mouseClicked(e);
                positionInputField(e.getX(), e.getY());
            }
        });

        inputField = new JTextField();
        inputField.setBorder(BorderFactory.createEmptyBorder());
        inputField.setOpaque(false);
        inputField.addActionListener(e -> addTextToPDF());
        inputField.setVisible(false); // Initially hidden

        pdfLabel.add(inputField);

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

    private void positionInputField(int x, int y) {
        clickX = x;
        clickY = y;
        inputField.setBounds(x, y, 200, 20); // Position and size the input field
        inputField.setVisible(true);
        inputField.requestFocusInWindow();
    }

    private void addTextToPDF() {
        String text = inputField.getText();
        if (!text.isEmpty()) {
            try {
                PDPage page = document.getPage(currentPage);
                PDPageContentStream contentStream = new PDPageContentStream(document, page, PDPageContentStream.AppendMode.APPEND, true, true);
                contentStream.beginText();
                contentStream.setFont(PDType1Font.HELVETICA, 12);
                PDRectangle pageSize = page.getMediaBox();
                float pdfX = (clickX * pageSize.getWidth()) / pdfLabel.getWidth();
                float pdfY = pageSize.getHeight() - (clickY * pageSize.getHeight()) / pdfLabel.getHeight();
                contentStream.newLineAtOffset(pdfX, pdfY);
                contentStream.showText(text);
                contentStream.endText();
                contentStream.close();
                showPage(currentPage); // Refresh the current page view
            } catch (IOException ex) {
                ex.printStackTrace();
            }
        }
        inputField.setText("");
        inputField.setVisible(false);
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

    private void openPDF() {
        int returnValue = fileChooser.showOpenDialog(this);
        if (returnValue == JFileChooser.APPROVE_OPTION) {
            File selectedFile = fileChooser.getSelectedFile();
            loadDocument(selectedFile);
            showPage(0); // Show the first page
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



    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            InteractivePDFViewer viewer = new InteractivePDFViewer();
            viewer.setVisible(true);
        });
    }
}
