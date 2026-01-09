package com.epn.Blog.controller;

import com.epn.Blog.model.Posteo;
import com.epn.Blog.service.IPosteoService;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class aplicacionController {
    //Inyeccion de dependensias del servicio Controller-Service-Repository
    private final IPosteoService service;

    //Inyeccion por constructor
    public aplicacionController(IPosteoService service) {
        this.service = service;
    }

    @GetMapping("/posteos")
    public List<Posteo> traerTodosLosPost(){
        return service.obtenerTodosLosPosteos();
    }
    @GetMapping ("/posteos/autor")
    public List<Posteo> traerPostPorAutor(@RequestParam String autor) {
        return service.obtenerPosteosPorAutor(autor);
    }

}
