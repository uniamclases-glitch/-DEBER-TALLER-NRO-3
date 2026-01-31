import java.util.*;

enum Genero {
    ACCION, DRAMA, COMEDIA, TERROR, CIENCIA_FICCION, OTRO
}

class Pelicula {
    private String titulo;
    private int anio;
    private Genero genero;

    public Pelicula(String titulo, int anio, Genero genero) {
        this.titulo = titulo;
        this.anio = anio;
        this.genero = genero;
    }

    public String getTitulo() { return titulo; }
    public int getAnio() { return anio; }
    public Genero getGenero() { return genero; }

    @Override
    public String toString() {
        return String.format("[%d] - %s", anio, titulo);
    }
}

public class GestionPeliculas {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Map<Genero, List<Pelicula>> catalogoPorGenero = new HashMap<>();

        boolean continuar = true;

        while (continuar) {
            System.out.println("\n--- REGISTRO DE PELÍCULAS ---");
            System.out.print("Título de la película: ");
            String titulo = scanner.nextLine();

            int anio = 0;
            boolean anioValido = false;
            while (!anioValido) {
                System.out.print("Año de lanzamiento: ");
                try {
                    anio = Integer.parseInt(scanner.nextLine());
                    anioValido = true;
                } catch (NumberFormatException e) {
                    System.out.println("Error: Ingrese un año válido (un número entero).");
                }
            }

            Genero genero = null;
            boolean generoValido = false;
            while (!generoValido) {
                System.out.print("Género (ACCION, DRAMA, COMEDIA, TERROR, CIENCIA_FICCION, OTRO): ");
                try {
                    genero = Genero.valueOf(scanner.nextLine().toUpperCase());
                    generoValido = true;
                } catch (IllegalArgumentException e) {
                    System.out.println("Error: Ingrese un género válido de la lista.");
                }
            }

            Pelicula nuevaPelicula = new Pelicula(titulo, anio, genero);
            catalogoPorGenero.computeIfAbsent(genero, k -> new ArrayList<>()).add(nuevaPelicula);

            System.out.print("¿Desea agregar otra película? (si/no): ");
            if (!scanner.nextLine().equalsIgnoreCase("si")) {
                continuar = false;
            }
        }

        mostrarCatalogoOrdenado(catalogoPorGenero);
        scanner.close();
    }

    private static void mostrarCatalogoOrdenado(Map<Genero, List<Pelicula>> catalogo) {
        System.out.println("\n========== CATÁLOGO ORGANIZADO ==========");

        for (Map.Entry<Genero, List<Pelicula>> entrada : catalogo.entrySet()) {
            Genero genero = entrada.getKey();
            List<Pelicula> peliculas = entrada.getValue();

            peliculas.sort(Comparator.comparingInt(Pelicula::getAnio));

            System.out.println("\nGÉNERO: " + genero);
            System.out.println("-----------------------");
            for (Pelicula p : peliculas) {
                System.out.println("  " + p.toString());
            }
        }
        System.out.println("\n=========================================");
    }
}