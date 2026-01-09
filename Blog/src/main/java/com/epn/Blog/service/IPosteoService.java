package com.epn.Blog.service;

import com.epn.Blog.model.Posteo;

import java.util.List;

public interface IPosteoService {
    public List<Posteo> obtenerTodosLosPosteos();
    public List<Posteo> obtenerPosteosPorAutor(String autor);
}
