package br.com.fecaf.controller;

import br.com.fecaf.model.Anime;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.annotation.PostConstruct;
import org.springframework.web.bind.annotation.*;

import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/v1/animes")
@CrossOrigin(origins = "*", allowedHeaders = "*")
public class AnimeController {

    private List<Anime> animes = new ArrayList<>();

    // Método que será chamado quando iniciar a aplicação
    @PostConstruct
    public void carregarJson() {
        try {
            ObjectMapper objectMapper = new ObjectMapper();
            InputStream inputStream = getClass().getResourceAsStream("/data/animes.json");
            animes = objectMapper.readValue(inputStream, new TypeReference<List<Anime>>() {});

            System.out.println("JSON de animes carregado com sucesso! " + animes.size() + " animes.");
        } catch (Exception e) {
            System.err.println("Erro ao carregar o JSON de animes: " + e.getMessage());
        }
    }

    // GET - Lista todos os animes
    @GetMapping
    public List<Anime> getAnimes() {
        return animes;
    }
    // GET - busca anime por ID
    @GetMapping("/{id}")
    public Anime getAnimeById(@PathVariable Long id) {
        return animes.stream()
                .filter(a -> a.getId().equals(id))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Anime com ID " + id + " não encontrado"));
    }

}
