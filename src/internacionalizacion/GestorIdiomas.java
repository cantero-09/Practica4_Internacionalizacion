package internacionalizacion;

import javax.swing.ImageIcon;
import java.io.BufferedReader;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;

public class GestorIdiomas {

    // Idiomas cargados desde el fichero
    private final ArrayList<Idioma> idiomas = new ArrayList<>();

    // Posición del idioma actualmente seleccionado
    private int idiomaActivo = 0;


    // Constructor: carga los idiomas del fichero
    public GestorIdiomas(String rutaArchivo) throws IOException {

        cargarIdiomas(rutaArchivo);

        if (idiomas.isEmpty()) {
            throw new IOException(
                    "El fichero no contiene idiomas."
            );
        }
    }


    // Leer el fichero de idiomas
    private void cargarIdiomas(String rutaArchivo) throws IOException {

        Path archivo = Paths.get(rutaArchivo);

        if (!Files.exists(archivo)) {
            throw new IOException(
                    "No se encuentra el fichero: " + rutaArchivo
            );
        }

        try (BufferedReader lector = Files.newBufferedReader(
                archivo, StandardCharsets.UTF_8)) {

            // Leer el número total de idiomas
            int numeroIdiomas = leerNumero(lector, "número de idiomas");

            if (numeroIdiomas <= 0) {
                throw new IOException(
                        "El número de idiomas debe ser positivo."
                );
            }

            // Leer cada bloque de idioma
            for (int i = 0; i < numeroIdiomas; i++) {

                // Código de dos letras
                String codigo = leerLinea(lector, "código de idioma").trim();

                if (codigo.length() != 2) {
                    throw new IOException(
                            "Código de idioma incorrecto: " + codigo
                    );
                }

                // Número de cadenas de texto
                int numeroCadenas =
                        leerNumero(lector, "número de cadenas");

                if (numeroCadenas < 0) {
                    throw new IOException(
                            "Número de cadenas incorrecto."
                    );
                }

                ArrayList<String> cadenas = new ArrayList<>();

                for (int j = 0; j < numeroCadenas; j++) {

                    String cadena = leerLinea(
                            lector,
                            "cadena de texto " + (j + 1)
                    );

                    cadenas.add(cadena);
                }

                // Número de imágenes
                int numeroImagenes =
                        leerNumero(lector, "número de imágenes");

                if (numeroImagenes < 0) {
                    throw new IOException(
                            "Número de imágenes incorrecto."
                    );
                }

                ArrayList<String> imagenes = new ArrayList<>();

                for (int j = 0; j < numeroImagenes; j++) {

                    String rutaImagen = leerLinea(
                            lector,
                            "ruta de imagen " + (j + 1)
                    ).trim();

                    imagenes.add(rutaImagen);
                }

                // Almacenar el idioma leído
                idiomas.add(
                        new Idioma(codigo, cadenas, imagenes)
                );
            }

            // Comprobar que no existan datos adicionales
            String linea;

            while ((linea = lector.readLine()) != null) {

                if (!linea.isBlank()) {
                    throw new IOException(
                            "Existen datos adicionales al final del fichero."
                    );
                }
            }
        }

        // Al cargar el fichero, se selecciona el primer idioma
        idiomaActivo = 0;
    }


    // Leer una línea obligatoria
    private String leerLinea(
            BufferedReader lector,
            String descripcion) throws IOException {

        String linea = lector.readLine();

        if (linea == null) {
            throw new IOException(
                    "Falta información: " + descripcion
            );
        }

        return linea;
    }


    // Leer un número entero del fichero
    private int leerNumero(
            BufferedReader lector,
            String descripcion) throws IOException {

        String linea = leerLinea(lector, descripcion).trim();

        // Eliminar posible marca BOM del principio del fichero
        linea = linea.replace("\uFEFF", "");

        try {

            return Integer.parseInt(linea);

        } catch (NumberFormatException e) {

            throw new IOException(
                    "Valor numérico incorrecto: " + descripcion,
                    e
            );
        }
    }


    // Obtener el número de idiomas disponibles
    public int getNumeroIdiomas() {
        return idiomas.size();
    }


    // Obtener el código de un idioma según su posición
    public String getCodigoIdioma(int posicion) {
        return idiomas.get(posicion).codigo;
    }


    // Obtener el código del idioma activo
    public String getCodigoIdiomaActivo() {
        return idiomas.get(idiomaActivo).codigo;
    }


    // Seleccionar un idioma mediante su código
    public boolean seleccionarIdioma(String codigo) {

        for (int i = 0; i < idiomas.size(); i++) {

            if (idiomas.get(i).codigo.equalsIgnoreCase(codigo)) {

                idiomaActivo = i;
                return true;
            }
        }

        return false;
    }


    // Obtener una cadena del idioma activo
    public String getTexto(int posicion) {

        return idiomas.get(idiomaActivo).cadenas.get(posicion);
    }


    // Obtener una cadena de cualquier idioma
    public String getTexto(int posicionIdioma, int posicionCadena) {

        return idiomas.get(posicionIdioma).cadenas.get(posicionCadena);
    }


    // Obtener el número de cadenas de un idioma
    public int getNumeroCadenas(int posicionIdioma) {

        return idiomas.get(posicionIdioma).cadenas.size();
    }


    // Obtener el número de imágenes de un idioma
    public int getNumeroImagenes(int posicionIdioma) {

        return idiomas.get(posicionIdioma).imagenes.size();
    }


    // Obtener la ruta de una imagen del idioma activo
    public String getRutaImagen(int posicionImagen) {

        return idiomas.get(idiomaActivo).imagenes.get(posicionImagen);
    }


    // Cargar una imagen del idioma activo
    public ImageIcon getImagen(int posicionImagen) throws IOException {

        String ruta = getRutaImagen(posicionImagen);

        Path archivoImagen = Paths.get(ruta);

        if (!Files.isRegularFile(archivoImagen)) {

            throw new IOException(
                    "No se encuentra la imagen: " + ruta
            );
        }

        ImageIcon imagen = new ImageIcon(
                archivoImagen.toAbsolutePath().toString()
        );

        if (imagen.getIconWidth() <= 0) {

            throw new IOException(
                    "No se ha podido cargar la imagen: " + ruta
            );
        }

        return imagen;
    }


    // Clase interna para almacenar los datos de cada idioma
    private static class Idioma {

        private final String codigo;
        private final ArrayList<String> cadenas;
        private final ArrayList<String> imagenes;

        public Idioma(
                String codigo,
                ArrayList<String> cadenas,
                ArrayList<String> imagenes) {

            this.codigo = codigo;
            this.cadenas = cadenas;
            this.imagenes = imagenes;
        }
    }
}
