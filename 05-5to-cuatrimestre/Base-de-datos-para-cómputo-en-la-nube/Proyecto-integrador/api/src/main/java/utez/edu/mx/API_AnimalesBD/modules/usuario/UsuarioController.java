package utez.edu.mx.API_AnimalesBD.modules.usuario;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import utez.edu.mx.API_AnimalesBD.modules.usuario.DTO.UsuarioSinContraseñaDTO;

import java.util.List;

@RestController
@RequestMapping(value = "/api/usuario")
@CrossOrigin(origins = "*")
public class UsuarioController {

    @Autowired
    private UsuarioService usuarioService;

    @GetMapping("/all")
    public List<UsuarioSinContraseñaDTO> getAllUsuarios() {
        return usuarioService.getAllUsuarios();
    }

    @GetMapping("/{id}")
    public UsuarioSinContraseñaDTO findUsuarioById(@PathVariable("id") String id) {
        return usuarioService.findUsuarioById(id);
    }

    @PostMapping("/save")
    public UsuarioSinContraseñaDTO saveUsuario(@Valid @RequestBody UsuarioEntity usuario) {
        return usuarioService.saveUsuario(usuario);
    }

    @PutMapping("/update")
    public UsuarioSinContraseñaDTO updateUsuario(@Valid @RequestBody UsuarioEntity usuario) {
        return usuarioService.updateUsuario(usuario);
    }

    @DeleteMapping("/delete/{id}")
    public String deleteUsuario(@PathVariable("id") String id){
        return usuarioService.deleteUsuario(id);
    }
}
