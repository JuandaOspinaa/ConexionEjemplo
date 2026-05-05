package saludo_springboot.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import saludo_springboot.model.Saludo;
import saludo_springboot.repository.SaludoRepository;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/saludo")
public class SaludoController {

    @Autowired
    private SaludoRepository repo;

    @GetMapping
    public List<Saludo> listar() {
        return repo.findAll();
    }

    @PostMapping
    public Saludo guardar(@RequestBody Saludo saludo) {
        return repo.save(saludo);
    }

    @PutMapping("/{id}")
    public Saludo actualizar(@PathVariable Long id, @RequestBody Saludo nuevoSaludo) {
        Optional<Saludo> existente = repo.findById(id);

        if (existente.isPresent()) {
            Saludo saludo = existente.get();

            saludo.setNombre(nuevoSaludo.getNombre());
            saludo.setMensaje(nuevoSaludo.getMensaje());
            return repo.save(saludo);
        }

        return null;
    }

    @DeleteMapping("/{id}")
    public String eliminar(@PathVariable Long id) {
        repo.deleteById(id);
        return "Registro eliminado";
    }
}