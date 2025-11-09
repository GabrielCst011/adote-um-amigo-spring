package br.com.fecaf.controller;

import br.com.fecaf.model.Animal;
import org.springframework.web.bind.annotation.*;
import jakarta.annotation.PostConstruct;
import tools.jackson.core.type.TypeReference;
import tools.jackson.databind.ObjectMapper;

import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/v1/animals")
@CrossOrigin(origins = "*", allowedHeaders = "*")
public class AnimalController {

    //Armazena temporariamente os animais carregados pelo json (enquanto a aplicacao esta rodando)
    private List<Animal> animals = new ArrayList<>();

    //Carrega o json de animais
    @PostConstruct
    public void LoadJson() {
        try {
            ObjectMapper objectMapper = new ObjectMapper();
            InputStream inputStream = getClass()
                    .getResourceAsStream("/data/animals.json");

            animals = objectMapper.readValue(inputStream, new TypeReference<List<Animal>>() {});
            System.out.println("✅ JSON de animais carregado com sucesso: " + animals.size() + " animais.");
        } catch (Exception e) {
            System.err.println("❌ Erro ao carregar o JSON de animais: " + e.getMessage());
        }
    }

    //Lista todos animais
    @GetMapping
    public List<Animal> listAllAnimals() {
        return animals;
    }

    //Busca de animal pelo id
    @GetMapping("/{id}")
    public Animal GetAnimalByID(@PathVariable long id) {

        for (Animal animal : animals) {
            if (animal.getId() == id) {
                return animal;
            }
        }
        return null;
    }

}