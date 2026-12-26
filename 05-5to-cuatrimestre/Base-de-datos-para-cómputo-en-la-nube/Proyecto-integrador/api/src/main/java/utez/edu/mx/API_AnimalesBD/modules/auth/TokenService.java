package utez.edu.mx.API_AnimalesBD.modules.auth;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import utez.edu.mx.API_AnimalesBD.modules.auth.DTO.AuthLoginDTO;
import utez.edu.mx.API_AnimalesBD.modules.usuario.UsuarioRepository;
import utez.edu.mx.API_AnimalesBD.modules.usuario.UsuarioService;
import utez.edu.mx.API_AnimalesBD.utils.security.JwtTokenProvider;

import java.util.HashMap;
import java.util.Map;

@Service
public class TokenService {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private UsuarioService usuarioService;

    @Autowired
    AuthenticationManager authenticationManager;

    @Autowired
    JwtTokenProvider jwtTokenProvider;


    @Transactional(readOnly = true)
    public ResponseEntity<?> login(AuthLoginDTO loginDTO) {
        // Se autentica al usuario, si no se reconoce da un error
        authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(loginDTO.getUsername(), loginDTO.getPassword()));

        // Se genera el token del usuario
        String token = jwtTokenProvider.generateToken(loginDTO.getUsername());

        // Se construye la respuesta al usuario
        Map<String, Object> body = new HashMap<>();

        body.put("usuario", usuarioService.transformUsuarioToDTO(usuarioRepository.findByCorreo(loginDTO.getUsername()).get()));
        body.put("token", token);

        return new ResponseEntity<>(body, HttpStatus.OK);
    }
}
