package utez.edu.mx.API_AnimalesBD.modules.usuario;

import com.mongodb.MongoException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import utez.edu.mx.API_AnimalesBD.modules.usuario.DTO.UsuarioSinContraseñaDTO;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class UsuarioService {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    // Retorna un objeto de usuario pero sin su contraseña
    public UsuarioSinContraseñaDTO transformUsuarioToDTO(UsuarioEntity usuario){
        return new UsuarioSinContraseñaDTO(
                usuario.getId(),
                usuario.getNombre(),
                usuario.getCorreo()
        );
    }

    private List<UsuarioSinContraseñaDTO> transformUsuarioListToDTO(List<UsuarioEntity> usuarios){
        List<UsuarioSinContraseñaDTO> usuariosDTO = new ArrayList<>();

        // Se transforma cada usuario a uno sin contraseña incluida
        for(UsuarioEntity usuario : usuarios){
            usuariosDTO.add(transformUsuarioToDTO(usuario));
        }

        return usuariosDTO;
    }


    @Transactional(readOnly = true)
    public List<UsuarioSinContraseñaDTO> getAllUsuarios() {
        return transformUsuarioListToDTO(usuarioRepository.findAll());
    }

    @Transactional(readOnly = true)
    public UsuarioSinContraseñaDTO findUsuarioById(String id){
        Optional<UsuarioEntity> usuario = usuarioRepository.findById(id);

        // Si no se encontro el usuario, se retorna un NOT_FOUND
        if(usuario.isEmpty()){
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Usuario no encontrado");
        }
        else{
            return transformUsuarioToDTO(usuario.get());
        }
    }

    @Transactional(rollbackFor = {Exception.class, MongoException.class})
    public UsuarioSinContraseñaDTO saveUsuario(UsuarioEntity usuario) {
        List<UsuarioEntity> usuarioCorreo = usuarioRepository.findPorCorreoList(usuario.getCorreo());

        // Se verifica que el correo no exista previamente, para que sea unico
        if(!usuarioCorreo.isEmpty()){
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Error, el correo ya existe");
        }

        // Se encripta la contraseña
        usuario.setContrasena(passwordEncoder.encode(usuario.getContrasena()));

        try {
            return transformUsuarioToDTO(usuarioRepository.save(usuario));
        } catch (Exception e){
            e.printStackTrace();
            throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR, "Error al guardar el usuario");
        }
    }

    @Transactional(rollbackFor = {Exception.class, MongoException.class})
    public UsuarioSinContraseñaDTO updateUsuario(UsuarioEntity usuario) {
        // Se verifica que el id no sea nulo
        if(usuario.getId() == null){
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "El id del usuario no debe ser nulo");
        }

        // Se busca al usuario
        Optional<UsuarioEntity> usuarioActual = usuarioRepository.findById(usuario.getId());
        List<UsuarioEntity> usuariosCorreo = usuarioRepository.findPorCorreoList(usuario.getCorreo()); // Se busca otro con el mismo correo

        // Se verifica que el id exista
        if(usuarioActual.isEmpty()){
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "El usuario a actualizar no existe");
        }

        // Se verifica que el correo no exista previamente, para que sea unico
        if(!usuarioActual.get().getCorreo().equals(usuario.getCorreo())){

            // Se recorre la lista para verificar que la lista de usuarios buscados por el correo
            // no contenga otro usuario, solo uno
            for (UsuarioEntity usuarioCorreo : usuariosCorreo) {
                if(usuario.getId() != usuarioCorreo.getId()){
                    throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Error, el correo ya existe");
                }

            }
        }

        // Se encripta la nueva contraseña
        usuario.setContrasena(passwordEncoder.encode(usuario.getContrasena()));

        // Se actualiza al usuario
        try {
            return transformUsuarioToDTO(usuarioRepository.save(usuario));
        } catch (Exception e){
            e.printStackTrace();
            throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR, "Error al actualizar al usuario");
        }
    }

    @Transactional(rollbackFor = {Exception.class, MongoException.class})
    public String deleteUsuario(String id) {
        Optional<UsuarioEntity> usuarioFound = usuarioRepository.findById(id);

        // Se verifica que el id exista
        if(usuarioFound.isEmpty()){
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Usuario no encontrado");
        }

        // Se elimina al usuario
        try {
            usuarioRepository.deleteById(id);
            return "Se ha eliminado correctamente al usuario " + usuarioFound.get().getNombre();

        } catch (Exception e){
            e.printStackTrace();
            throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR, "Error al eliminar el usuario");
        }
    }

}
