package main.java.br.ebac.Hygor.ComunidadeMeme.Controladores;

import br.ebac.Hygor.ComunidadeMeme.services.ComunidadeService;
import com.google.gson.JsonElement;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/memelandia")
public class ComunidadeController {

    @Autowired
    private ComunidadeService comunidadeService;


    @GetMapping("/memeDoDia")
    public Object MemeDoDia(){
        return comunidadeService.MemeDoDia();
    }
}