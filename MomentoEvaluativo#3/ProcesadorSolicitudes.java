
import java.io.BufferedReader;
import java.io.FileReader;
import java.util.Queue;
import java.util.ArrayDeque;

public class ProcesadorSolicitudes {

    private Queue<SolicitudInscripcion> colaSolicitudes;

    public ProcesadorSolicitudes() {
        colaSolicitudes = new ArrayDeque<>();
    }

    public void cargarSolicitudesDesdeCSV(
            Universidad uni,
            String rutaArchivo) {

        try (BufferedReader br = new BufferedReader(new FileReader(rutaArchivo))) {

            String linea;

            while ((linea = br.readLine()) != null) {

                String[] datos = linea.split(",");

                String idEst = datos[0];
                String codMat = datos[1];

                Estudiante est = uni.buscarEstudiantePorId(idEst);
                Materia mat = uni.buscarMateriaPorCodigo(codMat);

                if (est != null && mat != null) {

                    SolicitudInscripcion sol =
                        new SolicitudInscripcion(
                            "SOL-" + System.currentTimeMillis(),
                            est,
                            mat
                        );

                    colaSolicitudes.offer(sol);
                }
            }

            System.out.println("📥 Solicitudes cargadas a la cola.");

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public void procesarSolicitudes(Universidad uni) {

        while (!colaSolicitudes.isEmpty()) {

            SolicitudInscripcion sol = colaSolicitudes.poll();

            uni.inscribirEstudiante(
                sol.getEstudiante().getId(),
                sol.getMateria().getCodigo()
            );
        }

        System.out.println("✅ Procesamiento batch finalizado.");
    }
}