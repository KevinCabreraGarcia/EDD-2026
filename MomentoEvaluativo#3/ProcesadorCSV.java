import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.io.IOException;

public class ProcesadorCSV {

    /**
     Guarda el índice de estudiantes de la universidad en un archivo CSV.
     Instancia de la universidad con los datos.
     Nombre o ruta del archivo (ej. "estudiantes.csv").
     */
    public static void guardarEstudiantes(Universidad uni, String rutaArchivo) {
        // Uso de try-with-resources para garantizar el cierre del archivo pase lo que pase
        try (PrintWriter pw = new PrintWriter(new FileWriter(rutaArchivo))) {
            
            // Escribir la cabecera del CSV
            pw.println("id,nombre,email,semestreActual");

            // Recorrer el HashMap de estudiantes de la universidad
            for (Estudiante est : uni.getIndiceEstudiantes().values()) {
                pw.println(est.getId() + "," +
                           est.getNombre() + "," +
                           est.getEmail() + "," +
                           est.getSemestreActual());
            }
            
            System.out.println("💾 Datos de estudiantes guardados exitosamente en: " + rutaArchivo);
            
        } catch (IOException e) {
            System.out.println("Error al guardar el archivo CSV: " + e.getMessage());
        }
    }

    /**
     * Carga los estudiantes desde un archivo CSV y los registra en la universidad.
     *Instancia de la universidad donde se cargarán los datos.
      Nombre o ruta del archivo CSV.
     */
    public static void cargarEstudiantes(Universidad uni, String rutaArchivo) {
        String linea;
        
        try (BufferedReader br = new BufferedReader(new FileReader(rutaArchivo))) {
            
            // Leer la primera línea  para descartarla
            String cabecera = br.readLine();
            if (cabecera == null) {
                System.out.println("El archivo CSV está vacío.");
                return;
            }

            int contador = 0;
            // Leer el archivo línea por línea hasta llegar al final
            while ((linea = br.readLine()) != null) {
                // Separar los campos usando la coma como delimitador
                String[] datos = linea.split(",");
                
                // Validar que la línea contenga los 4 campos obligatorios
                if (datos.length == 4) {
                    String id = datos[0].trim();
                    String nombre = datos[1].trim();
                    String email = datos[2].trim();
                    int semestre = Integer.parseInt(datos[3].trim());

                    // Registrar de inmediato al estudiante en el HashMap de la universidad
                    Estudiante est = new Estudiante(id, nombre, email, semestre);
                    uni.registrarEstudiante(est);
                    contador++;
                }
            }
            
            System.out.println("📂 Carga finalizada: " + contador + " estudiantes importados desde " + rutaArchivo);
            
        } catch (IOException e) {
            System.out.println("Aviso: No se pudo cargar el archivo CSV (puede que aún no exista). " + e.getMessage());
        } catch (NumberFormatException e) {
            System.out.println("Error de formato numérico al procesar el CSV: " + e.getMessage());
        }
    }
}
