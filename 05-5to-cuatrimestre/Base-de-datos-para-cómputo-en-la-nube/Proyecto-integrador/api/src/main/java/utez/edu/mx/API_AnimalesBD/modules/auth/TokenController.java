package utez.edu.mx.API_AnimalesBD.modules.auth;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import utez.edu.mx.API_AnimalesBD.modules.auth.DTO.AuthLoginDTO;

@RestController
@RequestMapping("/auth")
@CrossOrigin(origins = {"*"})
public class TokenController {

    @Autowired
    private TokenService tokenService;

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody AuthLoginDTO loginDTO) {
        return tokenService.login(loginDTO);
    }

}
