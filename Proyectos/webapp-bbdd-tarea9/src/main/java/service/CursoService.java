package service;

import model.Curso;

import java.util.List;

public interface CursoService {
    List<Curso> listar();

    List<Curso> porNombre(String nombre);
}
