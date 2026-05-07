package ni.edu.uam.ejemplo_api.controllers;

import ni.edu.uam.ejemplo_api.models.Estudiante;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;
import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/estudiante")
public class EstudianteController {

    @PostMapping()
    public ResponseEntity<Map<String, String>> EvaluaNota(@RequestBody Estudiante est) {
        // Validación: ninguna nota puede ser mayor a 100 ni menor a 0
        List<String> mayores = new ArrayList<>();
        List<String> menores = new ArrayList<>();

        if (est.getCorte1() > 100) {
            mayores.add("corte1");
        }
        if (est.getCorte2() > 100) {
            mayores.add("corte2");
        }
        if (est.getCorte3() > 100) {
            mayores.add("corte3");
        }

        if (est.getCorte1() < 0) {
            menores.add("corte1");
        }
        if (est.getCorte2() < 0) {
            menores.add("corte2");
        }
        if (est.getCorte3() < 0) {
            menores.add("corte3");
        }

        if (!mayores.isEmpty() || !menores.isEmpty()) {
            StringBuilder msg = new StringBuilder();
            if (!mayores.isEmpty()) {
                msg.append("La(s) siguiente(s) nota(s) son mayores a 100: ").append(String.join(", ", mayores));
            }
            if (!menores.isEmpty()) {
                if (!msg.isEmpty()) msg.append(". ");
                msg.append("La(s) siguiente(s) nota(s) son menores a 0: ").append(String.join(", ", menores));
            }
            Map<String, String> error = new HashMap<>();
            error.put("error", msg.toString());
            return ResponseEntity.badRequest().body(error);
        }

        Map<String, String> respuesta = new HashMap<>();
        respuesta.put("Estudiante", est.getNombre());
        respuesta.put("Asignatura", est.getAsignatura());
        int notaFinal = getNotaFinal(est.getCorte1(), est.getCorte2(), est.getCorte3());
        respuesta.put("Cualitativo", getCualitativo(notaFinal));
        respuesta.put("Nota Final", String.valueOf(notaFinal));
        return ResponseEntity.ok(respuesta);
    }

    private int getNotaFinal(int nota1, int nota2, int nota3) {
        return (nota1 + nota2 + nota3) / 3;
    }

    // Cualitativo
    // 0-69 Aorendizaje inicial
    // 70-79 Aprendizaje fundamental
    // 80-89 Aprendizaje satisfactorio
    // 90-100 Aprendizaje avanzado

    private String getCualitativo(int notaFinal) {
        if (notaFinal >= 90) {
            return "Aprendizaje avanzado";
        } else if (notaFinal >= 80) {
            return "Aprendizaje satisfactorio";
        } else if (notaFinal >= 70) {
            return "Aprendizaje fundamental";
        } else {
            return "Aprendizaje inicial";
        }
    }
}
