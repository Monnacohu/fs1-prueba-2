package tickets.src.main.java.controller;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PathVariable;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/tickets")
public class TicketController {

    // Simulación de base de datos temporal
    private Map<Integer, String> listaTickets = new HashMap<>();
    private int idContador = 1;

    // 1. Obtener todos los tickets (GET)
    @GetMapping
    public Map<Integer, String> listarTickets() {
        return listaTickets;
    }

    // 2. Crear un nuevo ticket (POST)
    @PostMapping
    public String crearTicket(@RequestBody String descripcion) {
        listaTickets.put(idContador, descripcion);
        String mensaje = "Ticket N°" + idContador + " creado con éxito.";
        idContador++;
        return mensaje;
    }

    // 3. Eliminar un ticket por ID (DELETE)
    @DeleteMapping("/{id}")
    public String eliminarTicket(@PathVariable int id) {
        if (listaTickets.containsKey(id)) {
            listaTickets.remove(id);
            return "Ticket N°" + id + " eliminado correctamente.";
        }
        return "El ticket N°" + id + " no existe.";
    }
}