/*
Copyright [2023] The Apache Software Foundation

This product includes software developed at
The Apache Software Foundation (http://www.apache.org/).
*/

package Modelo;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.Scanner;
import javafx.scene.control.Alert;
import org.apache.pdfbox.io.IOUtils;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import org.apache.pdfbox.pdmodel.common.PDRectangle;
import org.apache.pdfbox.pdmodel.font.PDType1Font;
import org.apache.pdfbox.pdmodel.graphics.image.PDImageXObject;



public class Factura {

    // Información del proveedor
    private static final String nombreEmpresa = "Optiver Medellin";
    private static final String nitEmpresa = "1047463478-5";
    private static final String direccionEmpresa = "Cra 46 # 47-66 local 1018 centro comercial punto de la oriental";
    private static final String telefonoEmpresa = "3218575557";
    private static final String correoEmpresa = "Optivermedellin@gmail.com";
    private String nombreVendedor;

    // Información del Cliente
    private String barrioCliente;
    private String correoCliente;
    private String ciudadCliente;
    private String nombreCliente;
    private String dniCliente;
    private String telefonoCliente;
    
    private String fecha;
    private String fechaVencimiento;

    // Secuencia de numeración de la factura
    private int numeroFactura;
    private List<Producto> productosFactura;
    
    private float totalPagar;
    private float iva;
    private float total;

    public Factura() {
    }

    public Factura(Cliente cliente,String nombreVendedor, String fecha, String fechaVencimiento, 
            int numeroFactura, List<Producto> productosFactura, float iva, float total) {
        this.nombreVendedor = nombreVendedor;
        this.barrioCliente = cliente.getBarrio()!= null ? cliente.getBarrio(): "";
        this.correoCliente = cliente.getCorreo()!= null ? cliente.getCorreo(): "";
        this.ciudadCliente = cliente.getCiudad() != null ? cliente.getCiudad(): "";
        this.nombreCliente = cliente.getNombre() != null ? cliente.getNombre(): "";
        this.dniCliente = cliente.getCedula() != null ? cliente.getCedula(): "";
        this.telefonoCliente = cliente.getTelefono() != null ? cliente.getTelefono(): "";
        this.fecha = fecha;
        this.fechaVencimiento = fechaVencimiento;
        this.numeroFactura = numeroFactura;
        this.productosFactura = productosFactura;
        this.iva = iva;
        this.total = total;
    }
    
    // Metodos
    public String getnombreVendedor() {
        return nombreVendedor;
    }

    public void setnombreVendedor(String nombreVendedor) {
        this.nombreVendedor = nombreVendedor;
    }

    public String getBarrioCliente() {
        return barrioCliente;
    }

    public void setBarrioCliente(String barrioCliente) {
        this.barrioCliente = barrioCliente;
    }

    public String getCiudadCliente() {
        return ciudadCliente;
    }

    public void setCiudadCliente(String ciudadCliente) {
        this.ciudadCliente = ciudadCliente;
    }

    public String getNombreCliente() {
        return nombreCliente;
    }

    public void setNombreCliente(String nombreCliente) {
        this.nombreCliente = nombreCliente;
    }

    public String getDniCliente() {
        return dniCliente;
    }

    public void setDniCliente(String dniCliente) {
        this.dniCliente = dniCliente;
    }

    public String getTelefonoCliente() {
        return telefonoCliente;
    }

    public void setTelefonoCliente(String telefonoCliente) {
        this.telefonoCliente = telefonoCliente;
    }

    public String getFecha() {
        return fecha;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

    public String getFechaVencimiento() {
        return fechaVencimiento;
    }

    public void setFechaVencimiento(String fechaVencimiento) {
        this.fechaVencimiento = fechaVencimiento;
    }

    public int getNumeroFactura() {
        return numeroFactura;
    }

    public void setNumeroFactura(int numeroFactura) {
        this.numeroFactura = numeroFactura;
    }

    public List<Producto> getProductosFactura() {
        return productosFactura;
    }

    public void setProductosFactura(List<Producto> productosFactura) {
        this.productosFactura = productosFactura;
    }

    public float getIva() {
        return iva;
    }

    public void setIva(float iva) {
        this.iva = iva;
    }

    public float getTotal() {
        return total;
    }

    public void setTotal(float total) {
        this.total = total;
    }
    
    
    // Metodos Adicionales
    
    public void crearFactura() {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
            
        this.totalPagar = total + iva;
        try {
            
            // Crear documento PDF
            PDDocument document = new PDDocument();
            PDPage page = new PDPage(PDRectangle.A4);
            document.addPage(page);
            
            // Definir el tamaño de la página
            float anchoPagina = page.getMediaBox().getWidth();
            float altoPagina = page.getMediaBox().getHeight();
           
            //PDImageXObject firma = PDImageXObject.createFromFile("firma.jpg", document);
 
            // Definir fuente
            PDType1Font font = PDType1Font.HELVETICA;
            PDType1Font fontBold = PDType1Font.HELVETICA_BOLD;

            // Crear objeto de contentStream
            
            PDPageContentStream contentStream = new PDPageContentStream(document, page);
            
            // Añadir columnas para figuras
            float margenDerecho = anchoPagina - 65;
            float margenIzquierdo = margenDerecho - 100;
            float margenSuperior = altoPagina - 30;
            float margenInferior = margenSuperior - 50;
            
            // Añadir lineas 
            contentStream.setLineWidth(0.5f);
            contentStream.moveTo(margenIzquierdo, margenSuperior);
            contentStream.lineTo(margenDerecho, margenSuperior);
            
            contentStream.moveTo(margenIzquierdo, margenInferior);
            contentStream.lineTo(margenDerecho, margenInferior);
            
            contentStream.moveTo(margenIzquierdo, margenSuperior);
            contentStream.lineTo(margenIzquierdo, margenInferior);
            
            contentStream.moveTo(margenDerecho, margenSuperior);
            contentStream.lineTo(margenDerecho, margenInferior);
            contentStream.stroke();
            
            // Escribir encabezado
             try {
                // Cargar imágenes
                //PDImageXObject logo = PDImageXObject.createFromFile("/resources/logo.png", document);
                InputStream inputStream = getClass().getResourceAsStream("/imagenes/logo.png");
                PDImageXObject logo = PDImageXObject.createFromByteArray(document, IOUtils.toByteArray(inputStream), "logo");

                contentStream.drawImage(logo, 30, altoPagina-80, 120, 60);
            } catch (IOException e) {
                alert.setTitle("Información");
                alert.setHeaderText(null);
                alert.setContentText("No encuentra el logo...");
                alert.showAndWait();
                e.printStackTrace();
            }
             
            contentStream.beginText();
            contentStream.setFont(fontBold, 12);
            contentStream.moveTextPositionByAmount(450, 790);
            contentStream.showText("FACTURA");
            contentStream.setFont(font, 10);
            contentStream.moveTextPositionByAmount(15, -15);
            contentStream.showText("No. " + numeroFactura);
            contentStream.endText();

            // Escribir datos del proveedor
            contentStream.beginText();
            contentStream.setFont(fontBold,10);
            contentStream.moveTextPositionByAmount(200, altoPagina - 40);
            contentStream.showText(nombreEmpresa);
            contentStream.setFont(font, 8);
            contentStream.moveTextPositionByAmount(0, -10);
            contentStream.showText("NIT "+nitEmpresa);
            contentStream.moveTextPositionByAmount(0, -10);
            contentStream.showText(direccionEmpresa);
            contentStream.moveTextPositionByAmount(0, -10);
            contentStream.showText("Teléfono " + telefonoEmpresa);
            contentStream.moveTextPositionByAmount(0, -10);
            contentStream.showText("Correo " + correoEmpresa);
            contentStream.moveTextPositionByAmount(0, -10);
            contentStream.showText("Vendedor " + nombreVendedor);
            contentStream.endText();
            
            
            // Comprador
            margenIzquierdo = 30;
            margenDerecho = (anchoPagina / 2) + 30;
            margenSuperior = altoPagina - 113;
            margenInferior = margenSuperior - 65;
            
            // Añadir lineas
            contentStream.moveTo(margenIzquierdo, margenSuperior);
            contentStream.lineTo(margenDerecho, margenSuperior);
            
            contentStream.moveTo(margenIzquierdo, margenInferior);
            contentStream.lineTo(margenDerecho, margenInferior);
            
            contentStream.moveTo(margenIzquierdo, margenSuperior);
            contentStream.lineTo(margenIzquierdo, margenInferior);
            
            contentStream.moveTo(margenDerecho, margenSuperior);
            contentStream.lineTo(margenDerecho, margenInferior);
            
            contentStream.moveTo(margenIzquierdo, (float) ((margenSuperior-margenInferior) * 0.25) + margenInferior);
            contentStream.lineTo(margenDerecho, (float) ((margenSuperior-margenInferior) * 0.25) + margenInferior);
            
            contentStream.moveTo(margenIzquierdo, (float) ((margenSuperior-margenInferior) * 0.5) + margenInferior);
            contentStream.lineTo(margenDerecho, (float) ((margenSuperior-margenInferior) * 0.5) + margenInferior);
            
            contentStream.moveTo(margenIzquierdo, (float) ((margenSuperior-margenInferior) * 0.75) + margenInferior);
            contentStream.lineTo(margenDerecho, (float) ((margenSuperior-margenInferior) * 0.75) + margenInferior);
            
            contentStream.stroke();
            
            // Definir el color de fondo las figuras
            contentStream.setNonStrokingColor(210, 210, 210);

            // Dibujar la tabla
            contentStream.addRect(margenIzquierdo, margenInferior, 58, margenSuperior - margenInferior);
            contentStream.fill();
            
            contentStream.addRect(margenIzquierdo + 158, margenInferior, 55, (float) ((margenSuperior - margenInferior) * 0.5));
            contentStream.fill();

            // Definir el color de las líneas de la tabla
            contentStream.setNonStrokingColor(0, 0, 0);

            // Escribir datos del comprador
            contentStream.beginText();
            contentStream.setFont(fontBold, 9);
            contentStream.moveTextPositionByAmount(35, altoPagina - 125);
            contentStream.showText("Cliente");
            contentStream.moveTextPositionByAmount(0, -15);
            contentStream.showText("Correo");
            contentStream.moveTextPositionByAmount(0, -15);
            contentStream.showText("DNI");
            contentStream.moveTextPositionByAmount(158, 0);
            contentStream.showText("Teléfono");
            contentStream.moveTextPositionByAmount(-158, -15);
            contentStream.showText("Ciudad");
            contentStream.moveTextPositionByAmount(158, -0);
            contentStream.showText("Barrio");
            contentStream.endText();
            
            contentStream.beginText();
            contentStream.setFont(font, 8);
            contentStream.moveTextPositionByAmount(92,  altoPagina - 125);
            contentStream.showText(nombreCliente);
            contentStream.moveTextPositionByAmount(0, -15);
            contentStream.showText(correoCliente);
            contentStream.moveTextPositionByAmount(0, -17);
            contentStream.showText(dniCliente);
            contentStream.moveTextPositionByAmount(155, 0);
            contentStream.showText(telefonoCliente);
            contentStream.moveTextPositionByAmount(-155, -15);
            contentStream.showText(ciudadCliente);
            contentStream.moveTextPositionByAmount(155, 0);
            contentStream.showText(barrioCliente);
            contentStream.endText();
            
            //fecha de factura
            margenDerecho = anchoPagina - 30;
            margenIzquierdo = margenDerecho - 210;
            margenSuperior = altoPagina - 125;
            margenInferior = margenSuperior - 20;
            
            // Definir el color de fondo las figuras
            contentStream.setNonStrokingColor(210, 210, 210);

            // Dibujar la tabla
            contentStream.addRect(margenIzquierdo, margenInferior, margenDerecho - margenIzquierdo, margenSuperior - margenInferior);
            contentStream.fill();

            // Definir el color de las líneas de la tabla
            contentStream.setNonStrokingColor(0, 0, 0);
            
            // Añadir Datos de Fecha
            contentStream.beginText();
            contentStream.setFont(fontBold, 9);
            contentStream.moveTextPositionByAmount(margenIzquierdo + 10, margenSuperior - 12);
            contentStream.showText("Fecha de Factura");
            contentStream.moveTextPositionByAmount(100, 0);
            contentStream.showText("Fecha de Vencimiento");
            
            contentStream.setFont(font, 8);
            contentStream.moveTextPositionByAmount(-80, -25);
            //contentStream.showText("" + new SimpleDateFormat("dd/MM/yyyy", Locale.getDefault()).format(new Date()));
            contentStream.showText(fecha);
            contentStream.moveTextPositionByAmount(105, 0);
            contentStream.showText(fechaVencimiento);
            contentStream.endText();

            // Añadir lineas horizontales
            contentStream.moveTo(margenIzquierdo, margenSuperior);
            contentStream.lineTo(margenDerecho, margenSuperior);
            
            contentStream.moveTo(margenIzquierdo, margenInferior);
            contentStream.lineTo(margenDerecho, margenInferior);
            
            margenInferior -= 30;
            contentStream.moveTo(margenIzquierdo, margenInferior);
            contentStream.lineTo(margenDerecho, margenInferior);
            
            // Añadir lineas verticales
            contentStream.moveTo(margenIzquierdo, margenSuperior);
            contentStream.lineTo(margenIzquierdo, margenInferior);
            
            contentStream.moveTo(margenIzquierdo + ((margenDerecho - margenIzquierdo) / 2), margenSuperior);
            contentStream.lineTo(margenIzquierdo + ((margenDerecho - margenIzquierdo) / 2), margenInferior);
            
            contentStream.moveTo(margenDerecho, margenSuperior);
            contentStream.lineTo(margenDerecho, margenInferior);
            
            contentStream.stroke();
            
            
            // Crear tabla productos

            // Ancho de la tabla = 535.27563
            // System.out.println("acho: "+ (margenDerecho-margenIzquierdo));

            // Definir las posiciones de las columnas
            
            margenIzquierdo = 30;
            margenDerecho = anchoPagina - 30;
            margenSuperior = altoPagina - 200;
            margenInferior = margenSuperior - 20;
            float anchoDescripcion = 230;
            float anchoCantidad = 80;
            float anchoPrecio = 100;
            //float anchoPrecioTotal = 100;
            
            // Altura tabla
            float alturaTabla = (margenInferior - 2 ) - (20 * productosFactura.size ());
            
            // Definir el color de fondo las figuras
            contentStream.setNonStrokingColor(210, 210, 210);

            // Dibujar la tabla
            contentStream.addRect(margenIzquierdo, margenInferior, margenDerecho - margenIzquierdo, margenSuperior - margenInferior);
            contentStream.fill();

            // Definir el color de las líneas de la tabla
            contentStream.setNonStrokingColor(0, 0, 0);

            // Dibujar las líneas verticales
            contentStream.moveTo(margenIzquierdo, margenSuperior);
            contentStream.lineTo(margenIzquierdo, alturaTabla);
            contentStream.moveTo(margenIzquierdo + anchoDescripcion, margenSuperior);
            contentStream.lineTo(margenIzquierdo + anchoDescripcion, alturaTabla);
            contentStream.moveTo(margenIzquierdo + anchoDescripcion + anchoCantidad, margenSuperior);
            contentStream.lineTo(margenIzquierdo + anchoDescripcion + anchoCantidad, alturaTabla);
            contentStream.moveTo(margenIzquierdo + anchoDescripcion + anchoCantidad + anchoPrecio, margenSuperior);
            contentStream.lineTo(margenIzquierdo + anchoDescripcion + anchoCantidad + anchoPrecio, alturaTabla);
            contentStream.moveTo(margenDerecho, margenSuperior);
            contentStream.lineTo(margenDerecho, alturaTabla);
            contentStream.stroke();

            // Dibujar las líneas horizontales
            contentStream.moveTo(margenIzquierdo, margenInferior);
            contentStream.lineTo(margenDerecho, margenInferior);
            contentStream.moveTo(margenIzquierdo, margenSuperior);
            contentStream.lineTo(margenDerecho, margenSuperior);
            contentStream.moveTo(margenIzquierdo, alturaTabla);
            contentStream.lineTo(margenDerecho, alturaTabla);
            contentStream.stroke();

            // Escribir la fila de encabezado de la tabla
            contentStream.beginText();

            // Definir la posición de la fila de encabezado
            float y = margenSuperior - 10;

            // Escribir la descripción
            contentStream.setFont(fontBold, 12);
            contentStream.newLineAtOffset(margenIzquierdo + 5, y - 5);
            contentStream.showText("Descripción");

            // Escribir la cantidad
            contentStream.setFont(fontBold, 12);
            contentStream.newLineAtOffset(anchoDescripcion + 5, 0);
            contentStream.showText("Cantidad");

            // Escribir el precio
            contentStream.setFont(fontBold, 12);
            contentStream.newLineAtOffset(anchoCantidad + 5, 0);
            contentStream.showText("Precio");

            // Escribir el precio total
            contentStream.setFont(fontBold, 12);
            contentStream.newLineAtOffset(anchoPrecio + 5, 0);
            contentStream.showText("Precio Total");

            // Terminar el bloque de texto
            contentStream.endText();

            // Escribir los productos
            y -= 20; // Mover hacia abajo para la primera fila de producto
            
            for(Producto p: productosFactura){
                // Escribir la descripción
                contentStream.beginText();
                contentStream.setFont(font, 11);
                contentStream.newLineAtOffset(margenIzquierdo + 5, y - 5);
                contentStream.showText(p.getNombre());

                // Escribir la cantidad
                contentStream.newLineAtOffset(anchoDescripcion + 5, 0);
                contentStream.showText(p.getCantidad()+"");

                // Escribir el precio
                contentStream.newLineAtOffset(anchoCantidad + 5, 0);
                contentStream.showText(String.format("%,.2f", p.getPrecio()));

                // Escribir el precio total
                contentStream.newLineAtOffset(anchoPrecio + 5, 0);
                contentStream.showText(String.format("%,.2f", p.getPrecioTotal()));

                contentStream.endText();

                y -= 20; // Mover hacia abajo para la siguiente fila
            }
            
            // Total y subtotal
            margenDerecho = anchoPagina - 30;
            margenIzquierdo = margenDerecho - 210;
            margenSuperior = alturaTabla - 10;
            margenInferior = margenSuperior - 60;
            
            // Definir el color de fondo las figuras
            contentStream.setNonStrokingColor(210, 210, 210);

            // Dibujar la tabla
            contentStream.addRect(margenIzquierdo, margenInferior, margenDerecho - margenIzquierdo, 20);
            contentStream.fill();
            
            // Definir el color de las líneas de la tabla
            contentStream.setNonStrokingColor(0, 0, 0);
            
            // Añadir lineas Total y subtotal
            contentStream.moveTo(margenIzquierdo, margenSuperior);
            contentStream.lineTo(margenDerecho, margenSuperior);
            
            contentStream.moveTo(margenIzquierdo, margenInferior);
            contentStream.lineTo(margenDerecho, margenInferior);
            
            contentStream.moveTo(margenIzquierdo, margenSuperior);
            contentStream.lineTo(margenIzquierdo, margenInferior);
            
            contentStream.moveTo(margenDerecho, margenSuperior);
            contentStream.lineTo(margenDerecho, margenInferior);
            
            contentStream.moveTo(margenIzquierdo + ((margenDerecho - margenIzquierdo ) / 2), margenSuperior);
            contentStream.lineTo(margenIzquierdo + ((margenDerecho - margenIzquierdo ) / 2), margenInferior);
            
            contentStream.moveTo(margenIzquierdo, margenInferior + 20);
            contentStream.lineTo(margenDerecho, margenInferior + 20);
            
            contentStream.moveTo(margenIzquierdo, margenInferior + 40);
            contentStream.lineTo(margenDerecho, margenInferior + 40);
            
            contentStream.stroke();
            
            // Escribir dtotal y subtotal
            contentStream.beginText();
            contentStream.setFont(fontBold, 12);
            contentStream.moveTextPositionByAmount(margenIzquierdo + 10, margenSuperior - 15);
            contentStream.showText("SubTotal");
            contentStream.moveTextPositionByAmount(0, -20);
            contentStream.showText("Iva");
            contentStream.moveTextPositionByAmount(0, -20);
            contentStream.showText("Total");
            contentStream.endText();
            
            contentStream.beginText();
            contentStream.setFont(font,11);
            contentStream.moveTextPositionByAmount(margenIzquierdo + 115, margenSuperior - 15);
            contentStream.showText(String.format("%,.2f",total));
            contentStream.moveTextPositionByAmount(0, -20);
            contentStream.showText(String.format("%,.2f",iva));
            contentStream.moveTextPositionByAmount(0, -20);
            contentStream.showText(String.format("%,.2f",totalPagar));
            contentStream.endText();
            
            // Valor en letras
            contentStream.beginText();
            contentStream.setFont(fontBold, 9);
            contentStream.moveTextPositionByAmount(30, margenInferior + 60);
            contentStream.showText("Total en Letras:");
            contentStream.setFont(font, 8);
            contentStream.moveTextPositionByAmount(0, -10);
            contentStream.showText(convertirCop((int) totalPagar));
            contentStream.endText();
            
            // Escribir pie de página
            /*contentStream.beginText();
            contentStream.setFont(fontBold, 12);
            contentStream.moveTextPositionByAmount(30, 100);
            contentStream.showText("Firma electrónica:");
            contentStream.endText();
            contentStream.drawImage(firma, 30, 30, 120, 60);
            */

            // Firmar documento
            //FirmadorPDF firmador = new FirmadorPDF();
            //firmador.firmarPDF(document);
            
            /*// Crear el JFileChooser para que el usuario decida la ubicación del archivo pdf
            JFileChooser fileChooser = new JFileChooser();
            fileChooser.setDialogTitle("Guardar Factura PDF");
            File defaultFile = new File("factura.pdf");
            fileChooser.setSelectedFile(defaultFile);
            
            // Mostrar el diálogo para seleccionar la ruta
            int userSelection = fileChooser.showSaveDialog(null);

            if (userSelection == JFileChooser.APPROVE_OPTION) {
                // Obtener la ruta seleccionada
                File fileToSave = fileChooser.getSelectedFile();
                String fileName = fileToSave.getName();
                
                // Si el nombre de archivo no termina en .pdf, añadir manualmente la extensión
                if (!fileName.endsWith(".pdf")) {
                    fileToSave = new File(fileToSave.getParentFile(), fileName + ".pdf");
                }
                
                // Guardar el archivo PDF en la ruta seleccionada
                contentStream.close();
                document.save(fileToSave);
                document.close();
                System.out.println("PDF guardado en: " + fileToSave.getAbsolutePath());
            }
            */

            // Guardar documento
            contentStream.close();
            
            try {
                // Cargar el archivo de texto
                File ruta = new File("resources/ruta.txt");                
                Scanner scanner = new Scanner(ruta);

                // Leer la primera línea (que contiene la ruta del archivo)
                String rutaArchivo = scanner.nextLine();
                rutaArchivo += "factura #"+numeroFactura+".pdf";
                
                // Si el archivo no existe se crea para que de error de ruta no especifica
                File archivoPdf = new File(rutaArchivo);
                if (!archivoPdf.exists()) {
                    archivoPdf.createNewFile();
                }

                // Verificar si la ruta es válida
                Path path = Paths.get(rutaArchivo);
                if (!Files.exists(path)) {
                    alert.setTitle("Información");
                    alert.setHeaderText(null);
                    alert.setContentText("La ruta especificada en el archivo no existe.");
                    alert.showAndWait();
                    return;
                }

                // Guardar documento

                try (FileOutputStream archivoPDF = new FileOutputStream(rutaArchivo)) {
                    document.save(archivoPDF);
                } catch (IOException e) {
                    e.printStackTrace();
                }

                document.close();
                scanner.close();
            } catch (FileNotFoundException e) {
                alert.setTitle("Información");
                alert.setHeaderText(null);
                alert.setContentText("Ruta no econtrada");
                alert.showAndWait();
                e.printStackTrace();
            }
                    
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    
    //String numFormatted = String.format("%,d", num); // 123,456,789
    private static String convertirCop(int numero){
        return (convertir(numero) + " pesos").replace("  ", " ");
    }
    private static String convertir(int numero) {
        final String[] UNIDADES = { "", "un", "dos", "tres", "cuatro",
                "cinco", "seis", "siete", "ocho", "nueve", "diez", "once", "doce",
                "trece", "catorce", "quince", "dieciséis", "diecisiete", "dieciocho",
                "diecinueve" };
        final String[] DECENAS = { "", "diez", "veinte", "treinta", "cuarenta",
                "cincuenta", "sesenta", "setenta", "ochenta", "noventa" };
        final String[] CENTENAS = { "", "cien", "doscientos", "trescientos",
                "cuatrocientos", "quinientos", "seiscientos", "setecientos", "ochocientos",
                "novecientos" };

        if (numero < 0 || numero > 999999999) {
            throw new IllegalArgumentException("El número debe estar entre 0 y 999,999,999");
        }

        if (numero < 20) {//9
            return UNIDADES[numero];
        }

        if (numero < 100) {//99
            int decena = numero / 10;//9
            int unidad = numero % 10;//9
            return (DECENAS[decena] + ((unidad != 0) ? (" y " + convertir(unidad)) : ""));
        }

        if (numero < 1000) {//999
            int centena = numero / 100;//9
            int resto = numero % 100;//99
            return (CENTENAS[centena] + ((resto != 0) ? 
                    (((centena == 1)? "to " : " ") + //Si el numero es 190, la centena es 1 y tiene reciduo, entonces agregamos el to, para el cien"to" noventa si no tuviera reciduo seria cien
                    convertir(resto)) : ""));
        }
        
        
        if (numero < 1000000) { //999.999
            int miles = numero / 1000; // 999
            int resto = numero % 1000;// 999
            return (convertir(miles) + " mil " + ((resto != 0) ? (" " + convertir(resto)) : ""));
        }
        
        //9.999.999
        int millones = numero / 1000000;//9
        int resto = numero % 1000000;//999.999
        return (convertir(millones) + 
                ((millones == 1)? " millon " : " millones ") + 
                ((resto != 0) ? (" " + convertir(resto)) : " de"));
    }


}
