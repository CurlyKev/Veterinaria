import java.util.*;
import java.time.Month;

public class Reporte {
    public String especieMasAtendida(List<Mascota> mascotas) {
        Map<String, Integer> conteo = new HashMap<>();
        for (Mascota m : mascotas) {
            conteo.put(m.getEspecie(), conteo.getOrDefault(m.getEspecie(), 0) + m.getConsultas().size());
        }
        return conteo.isEmpty() ? "Ninguna" : Collections.max(conteo.entrySet(), Map.Entry.comparingByValue()).getKey();
    }

    public Mascota mascotaMasConsultada(List<Mascota> mascotas) {
        return mascotas.stream()
                .max(Comparator.comparingInt(m -> m.getConsultas().size()))
                .orElse(null);
    }

    public double promedioConsultasMensuales(List<Consulta> consultas) {
        Map<Month, Integer> conteo = new HashMap<>();
        for (Consulta c : consultas) {
            Month mes = c.getFecha().getMonth();
            conteo.put(mes, conteo.getOrDefault(mes, 0) + 1);
        }
        return conteo.values().stream().mapToInt(Integer::intValue).average().orElse(0.0);
    }
}

