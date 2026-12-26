package utez.edu.mx.API_AnimalesBD.utils.security.implement;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import utez.edu.mx.API_AnimalesBD.modules.usuario.UsuarioEntity;
import utez.edu.mx.API_AnimalesBD.modules.usuario.UsuarioRepository;

import java.util.ArrayList;

@Service
public class UserDetailsServiceImpl implements UserDetailsService {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        UsuarioEntity userEntity = this.usuarioRepository.findByCorreo(username)
                .orElseThrow(
                        () -> new UsernameNotFoundException("Usuario no encontrado")
                );
        return new User(userEntity.getCorreo(), userEntity.getContrasena(), new ArrayList<>());
    }
}
