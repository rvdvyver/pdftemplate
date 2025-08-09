# PDF Template

A Java-based PDF viewer and editor application that allows users to view PDF documents and add text interactively at specific positions.

## Features

- **PDF Viewer**: Load and view PDF documents with page navigation
- **Interactive Text Addition**: Click on any position in the PDF to add text
- **Two Viewer Modes**:
  - **PDFViewer**: Simple dialog-based text input
  - **InteractivePDFViewer**: In-place text field input for better user experience
- **Save Functionality**: Save modified PDFs with added text
- **Page Navigation**: Navigate through multi-page PDF documents

## Requirements

- Java 17 or higher
- Maven 3.6 or higher
- Apache PDFBox library (automatically managed by Maven)

## Installation

1. Clone the repository:
   ```bash
   git clone https://github.com/yourusername/pdftemplate.git
   cd pdftemplate
   ```

2. Build the project:
   ```bash
   mvn clean compile
   ```

## Running the Application

### Using Maven (Recommended)

Run the default PDF viewer:
```bash
mvn exec:java
```

Run the interactive PDF viewer:
```bash
mvn exec:java -Dexec.mainClass="com.rvd5.InteractivePDFViewer"
```

### Using Java directly

After compiling, you can also run directly:
```bash
java -cp target/classes:~/.m2/repository/org/apache/pdfbox/pdfbox/2.0.24/pdfbox-2.0.24.jar com.rvd5.PDFViewer
```

## Usage

1. **Open PDF**: Click the "Open PDF" button to select and load a PDF file
2. **Navigate**: Use "Previous" and "Next" buttons to navigate between pages
3. **Add Text**: 
   - **PDFViewer**: Click anywhere on the PDF page and enter text in the dialog
   - **InteractivePDFViewer**: Click anywhere on the PDF page and type directly in the text field that appears
4. **Save Changes**: Click "Save Changes" to save the modified PDF

## Project Structure

```
pdftemplate/
├── src/
│   └── main/
│       └── java/
│           └── com/
│               └── rvd5/
│                   ├── PDFViewer.java          # Basic PDF viewer with dialog input
│                   └── InteractivePDFViewer.java  # Enhanced viewer with inline input
├── pom.xml                                     # Maven configuration
└── README.md                                   # This file
```

## Classes

### PDFViewer
The basic PDF viewer that uses dialog boxes for text input. Features:
- Simple and straightforward interface
- Modal dialog for text input
- Basic PDF viewing and navigation

### InteractivePDFViewer
An enhanced version with improved user experience:
- In-place text input field
- More intuitive interaction
- Better visual feedback

## Dependencies

- **Apache PDFBox 2.0.24**: For PDF rendering and manipulation
- **Java Swing**: For the GUI interface
- **Java AWT**: For graphics and event handling

## Configuration

The application is configured to:
- Use Helvetica font with 12pt size for added text
- Render PDFs at 100 DPI for optimal viewing
- Save modified PDFs to a default location (configurable in code)

## Contributing

1. Fork the repository
2. Create a feature branch (`git checkout -b feature/new-feature`)
3. Commit your changes (`git commit -am 'Add new feature'`)
4. Push to the branch (`git push origin feature/new-feature`)
5. Create a Pull Request

## License

This project is licensed under the MIT License - see the LICENSE file for details.

## Known Issues

- Save functionality currently uses a hardcoded path (`path/to/save/updatedPDF.pdf`)
- Text positioning might need refinement for different PDF page sizes
- No undo functionality for added text

## Future Enhancements

- [ ] Configurable save location with file dialog
- [ ] Support for different fonts and text sizes
- [ ] Text editing and deletion capabilities
- [ ] Undo/redo functionality
- [ ] Zoom in/out functionality
- [ ] Support for text formatting (bold, italic, color)
