package com.epn.Blog.repository;

import com.epn.Blog.model.Posteo;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class PosteoRepository implements IPosteoRepository{
    //Simulamos la logica para la interaccion con la BD
    @Override
    public List<Posteo> traerTodos() {
        List<Posteo> listaPosteos= new ArrayList<>();
        //Solo para simular que traemos datos de una BD, mismos que se va a devolver
        listaPosteos.add(new Posteo(1L,"Como formatear una PC","Cristopher Balseca"));
        listaPosteos.add(new Posteo(2L,"Como crear un circuito","Ivonne Maldonado"));
        return listaPosteos;
    }
}
