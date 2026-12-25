package utez.edu.mx.paqueteria.modules.article;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.annotation.Secured;
import org.springframework.web.bind.annotation.*;
import utez.edu.mx.paqueteria.modules.article.DTO.ArticleQuantityDTO;

@RestController
@RequestMapping("/api/article")
public class ArticleController {
    // ------------------ INYECCIÓN DE SERVICIOS ------------------
    @Autowired
    private ArticleService articleService;

    // ------------------ ENDPOINTS/RUTAS DE ACCESO ------------------
    // Traer todos los artículos
    @GetMapping("")
    @Secured({"ROLE_ADMIN", "ROLE_EMPLOYEE", "ROLE_CUSTOMER"})
    public ResponseEntity<?> findAll() {
        return articleService.findAll();
    }

    // Traer artículo por id
    @GetMapping("/{idArticle}")
    @Secured({"ROLE_ADMIN", "ROLE_EMPLOYEE", "ROLE_CUSTOMER"})
    public ResponseEntity<?> findById(@PathVariable("idArticle") long idArticle) {
        return articleService.findById(idArticle);
    }

    // Guardar artículo
    @PostMapping("")
    @Secured({"ROLE_ADMIN", "ROLE_EMPLOYEE"})
    public ResponseEntity<?> save(@RequestBody Article article) {
        return articleService.save(article);
    }

    // Actualizar artículo
    @PutMapping("")
    @Secured({"ROLE_ADMIN", "ROLE_EMPLOYEE"})
    public ResponseEntity<?> update(@RequestBody Article article) {
        return articleService.update(article);
    }

    @PutMapping("/quantity")
    @Secured({"ROLE_ADMIN", "ROLE_EMPLOYEE"})
    public ResponseEntity<?> incrementStockByQuantity(@RequestBody ArticleQuantityDTO articleQuantityDTO) {
        return articleService.incrementStockByQuantity(articleQuantityDTO);
    }
}
