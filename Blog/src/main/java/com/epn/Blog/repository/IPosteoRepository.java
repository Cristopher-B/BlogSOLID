package com.epn.Blog.repository;

import com.epn.Blog.model.Posteo;

import java.util.List;

public interface IPosteoRepository {
    //Simulamos el metodo para traer todos los posteos de la BD
    public List<Posteo> traerTodos();
}
