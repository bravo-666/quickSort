import java.io.*;
import java.util.*;

public class QuickSortArchivos {
    
    public static void main(String[] args) {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        
        try {
            // Directorio donde buscar archivos
            File directorio = new File("C:/Archivos/");
            
            if (!directorio.exists() || !directorio.isDirectory()) {
                System.out.println("El directorio C:/Archivos/ no existe.");
                return;
            }
            
            // Listar archivos disponibles
            File[] archivos = directorio.listFiles();
            if (archivos == null || archivos.length == 0) {
                System.out.println("No hay archivos");
                return;
            }
            
            System.out.println("ARCHIVOS DISPONIBLES:");
            for (int i = 0; i < archivos.length; i++) {
                if (archivos[i].isFile()) {
                    System.out.println((i + 1) + ". " + archivos[i].getName());
                }
            }
            
            // Seleccionar archivo
            System.out.print("\nSelecciona el número del archivo a ordenar: ");
            String inputSeleccion = reader.readLine();
            int seleccion = Integer.parseInt(inputSeleccion);
            
            if (seleccion < 1 || seleccion > archivos.length) {
                System.out.println("Selección inválida.");
                return;
            }
            
            File archivoEntrada = archivos[seleccion - 1];
            System.out.println("Archivo seleccionado: " + archivoEntrada.getName());
            
            // Nombre del archivo de salida
            System.out.print("Ingresa el nombre para el archivo ordenado (sin extensión): ");
            String nombreSalida = reader.readLine().trim();
            
            if (nombreSalida.isEmpty()) {
                nombreSalida = "ordenado_" + archivoEntrada.getName();
            } else {
                nombreSalida += ".txt";
            }
            
            File archivoSalida = new File(directorio, nombreSalida);
            
            // Procesar y ordenar
            System.out.println("Ordenando archivo...");
            ordenarArchivo(archivoEntrada.getAbsolutePath(), archivoSalida.getAbsolutePath());
            
            System.out.println("¡Proceso completado!");
            System.out.println("rchivo ordenado guardado como: " + archivoSalida.getAbsolutePath());
            
        } catch (NumberFormatException e) {
            System.err.println("rror: Debes ingresar un número válido.");
        } catch (IOException e) {
            System.err.println("Error de entrada/salida: " + e.getMessage());
        } catch (Exception e) {
            System.err.println("Error inesperado: " + e.getMessage());
        } finally {
            try {
                if (reader != null) {
                    reader.close();
                }
            } catch (IOException e) {
                System.err.println("Error al cerrar BufferedReader: " + e.getMessage());
            }
        }
    }
    
    // Método principal que ordena un archivo de números
    public static void ordenarArchivo(String rutaArchivoEntrada, String rutaArchivoSalida) {
        try {
            // Leer números del archivo
            List<Integer> numeros = leerArchivo(rutaArchivoEntrada);
            
            if (numeros.isEmpty()) {
                System.out.println("El archivo está vacío o no contiene números válidos.");
                return;
            }
            
            System.out.println("Números leídos: " + numeros.size());
            
            // Convertir a array para ordenar
            int[] array = numeros.stream().mapToInt(Integer::intValue).toArray();
            
            // Mostrar array original
            System.out.println("Array original (primeros 10 elementos):");
            for (int i = 0; i < Math.min(10, array.length); i++) {
                System.out.print(array[i] + " ");
            }
            System.out.println();
            
            // Aplicar Quick Sort
            quickSort(array, 0, array.length - 1);
            
            // Guardar resultado ordenado
            guardarArchivo(array, rutaArchivoSalida);
            
            // Mostrar array ordenado
            System.out.println("Array ordenado (primeros 10 elementos):");
            for (int i = 0; i < Math.min(10, array.length); i++) {
                System.out.print(array[i] + " ");
            }
            System.out.println();
            
        } catch (IOException e) {
            System.err.println("Error al procesar archivos: " + e.getMessage());
        }
    }
    
    // Método Quick Sort recursivo
    private static void quickSort(int[] array, int inicio, int fin) {
        if (inicio < fin) {
            // Particionar el array y obtener el índice del pivote
            int indicePivote = particionar(array, inicio, fin);
            
            // Ordenar recursivamente las dos mitades
            quickSort(array, inicio, indicePivote - 1);
            quickSort(array, indicePivote + 1, fin);
        }
    }
    
    // Método de partición
    private static int particionar(int[] array, int inicio, int fin) {
        int pivote = array[fin]; // Elegir el último elemento como pivote
        int i = inicio - 1; // Índice del elemento más pequeño
        
        for (int j = inicio; j < fin; j++) {
            // Si el elemento actual es menor o igual al pivote
            if (array[j] <= pivote) {
                i++;
                // Intercambiar elementos
                intercambiar(array, i, j);
            }
        }
        
        // Colocar el pivote en su posición correcta
        intercambiar(array, i + 1, fin);
        return i + 1;
    }
    
    // Método para intercambiar elementos
    private static void intercambiar(int[] array, int i, int j) {
        int temp = array[i];
        array[i] = array[j];
        array[j] = temp;
    }
    
    // Leer números desde archivo
    private static List<Integer> leerArchivo(String rutaArchivo) throws IOException {
        List<Integer> numeros = new ArrayList<>();
        BufferedReader fileReader = new BufferedReader(new FileReader(rutaArchivo));
        String linea;
        int lineasLeidas = 0;
        int numerosInvalidos = 0;
        
        while ((linea = fileReader.readLine()) != null) {
            lineasLeidas++;
            linea = linea.trim();
            
            if (!linea.isEmpty()) {
                try {
                    numeros.add(Integer.parseInt(linea));
                } catch (NumberFormatException e) {
                    numerosInvalidos++;
                    System.err.println("Número inválido en línea " + lineasLeidas + ": '" + linea + "'");
                }
            }
        }
        fileReader.close();
        
        if (numerosInvalidos > 0) {
            System.out.println("Se ignoraron " + numerosInvalidos + " números inválidos.");
        }
        
        return numeros;
    }
    
    // Guardar números ordenados en archivo
    private static void guardarArchivo(int[] array, String rutaArchivo) throws IOException {
        BufferedWriter writer = new BufferedWriter(new FileWriter(rutaArchivo));
        for (int numero : array) {
            writer.write(String.valueOf(numero));
            writer.newLine();
        }
        writer.close();
    }
}