package com._dt2.mine.controllers;

import com._dt2.mine.entities.Game;
import com._dt2.mine.repositories.GameRepository;
import org.springframework.web.bind.annotation.*;


import java.util.List;

@RestController
@RequestMapping("api/jogos")
public class GameController {

    private final GameRepository repository;

    public GameController(GameRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<Game> mostrar(){
        return repository.findAll();
    }

    @PostMapping
    public String criar(@RequestBody Game g){
        try{
            repository.save(g);
            return "Jogo Calvo com sucesso!" + g;
        }
        catch(Exception e){
            return "Deu ruim!";
        }
    }

    @DeleteMapping("/{id}")
    public String deletar(@PathVariable int id){
        repository.deleteById(id);
        return "Excluído com sucesso!";
    }















}