package com.epn.Blog.service;

import com.epn.Blog.model.Posteo;
import com.epn.Blog.repository.IPosteoRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class PosteoService implements IPosteoService{

    //Principio de inyeccion de dependencias por constructor
    private final IPosteoRepository repository;
    public PosteoService(IPosteoRepository repository) {
        this.repository = repository;
    }

    @Override
    public List<Posteo> obtenerTodosLosPosteos() {
        //Agregamos la logica del negocio, validaciones, transformaciones, cosas que necesita el negocio que forma parte de sus reglas, requerimientos y son independientes de la tecnologia
        List<Posteo> posteos =  repository.traerTodos();
        return posteos;
    }

    @Override
    public List<Posteo> obtenerPosteosPorAutor(String autor) {
        //Logica del negocio: el cliente necesita filtrar los posteos por autor
        List<Posteo> postAutor =  repository.traerTodos();
        //Filtramos los posteos por autor, programacion reactiva, crear un stream (tuberia de datos que permite procesar una coleccion de datos, sin bucles sino de forma declarativa) a partir de la lista postAutor
        //filter: conservar solo los posteos cuyo autor coincida con el parametro autor (ignorando mayusculas y minusculas)
        return postAutor.stream()
                .filter(posAutor -> posAutor.getAutor().equalsIgnoreCase(autor))
                .collect(Collectors.toList());
    }
}
