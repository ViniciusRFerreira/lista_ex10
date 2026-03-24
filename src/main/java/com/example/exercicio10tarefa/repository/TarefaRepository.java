package com.example.exercicio10tarefa.repository;

import com.example.exercicio10tarefa.model.TarefaModel;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TarefaRepository extends JpaRepository<TarefaModel, Long> {
}


