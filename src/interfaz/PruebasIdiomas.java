package interfaz;

import internacionalizacion.GestorIdiomas;

import javax.swing.ImageIcon;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

public class PruebasIdiomas {

    public static void main(String[] args) {

        try {

            // Cargar el fichero de idiomas
            GestorIdiomas gestor =
                    new GestorIdiomas("idiomas.txt");

            System.out.println("===== PRUEBAS DE INTERNACIONALIZACION =====\n");

            // Comprobar el número de idiomas
            System.out.println(
                    "Idiomas encontrados: "
                            + gestor.getNumeroIdiomas()
            );

            for (int i = 0; i < gestor.getNumeroIdiomas(); i++) {

                System.out.println(
                        "\nIdioma: " + gestor.getCodigoIdioma(i)
                );

                System.out.println(
                        "Cadenas: " + gestor.getNumeroCadenas(i)
                );

                System.out.println(
                        "Imágenes: " + gestor.getNumeroImagenes(i)
                );
            }

            // Comprobar el primer idioma
            System.out.println("\n1. PRUEBA DE ESPAÑOL");

            comprobar(
                    "Español seleccionado inicialmente",
                    gestor.getCodigoIdiomaActivo().equals("es")
            );

            comprobar(
                    "Título en español",
                    gestor.getTexto(1).equals(
                            "Gestión de cuentas bancarias"
                    )
            );

            // Comprobar el cambio a inglés
            System.out.println("\n2. PRUEBA DE CAMBIO A INGLÉS");

            comprobar(
                    "Seleccionar inglés",
                    gestor.seleccionarIdioma("en")
            );

            comprobar(
                    "Idioma activo inglés",
                    gestor.getCodigoIdiomaActivo().equals("en")
            );

            comprobar(
                    "Título en inglés",
                    gestor.getTexto(1).equals(
                            "Bank Account Management"
                    )
            );

            // Comprobar las imágenes del inglés
            System.out.println("\n3. PRUEBA DE IMÁGENES");

            for (int i = 0; i < gestor.getNumeroImagenes(1); i++) {

                String ruta = gestor.getRutaImagen(i);

                comprobar(
                        "Existe " + ruta,
                        Files.isRegularFile(Paths.get(ruta))
                );

                ImageIcon imagen = gestor.getImagen(i);

                comprobar(
                        "Imagen cargada correctamente: " + ruta,
                        imagen.getIconWidth() > 0
                );
            }

            // Volver a español
            System.out.println("\n4. VOLVER A ESPAÑOL");

            comprobar(
                    "Seleccionar español",
                    gestor.seleccionarIdioma("es")
            );

            comprobar(
                    "Idioma activo español",
                    gestor.getCodigoIdiomaActivo().equals("es")
            );

            System.out.println(
                    "\nTodas las pruebas han finalizado correctamente."
            );

        } catch (IOException e) {

            System.err.println(
                    "Error al cargar los idiomas: " + e.getMessage()
            );

            e.printStackTrace();
        }
    }


    private static void comprobar(
            String descripcion,
            boolean resultado) {

        if (resultado) {

            System.out.println("[OK] " + descripcion);

        } else {

            System.out.println("[ERROR] " + descripcion);

            throw new AssertionError(descripcion);
        }
    }
}
