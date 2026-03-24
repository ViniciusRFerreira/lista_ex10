package com.example.exercicio10tarefa.service;

import com.example.exercicio10tarefa.model.TarefaModel;
import com.example.exercicio10tarefa.repository.TarefaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class TarefaService {

    @Autowired
    private TarefaRepository tarefaRepository;

    public TarefaModel criarTarefa(TarefaModel tarefaModel) {
        return tarefaRepository.save(tarefaModel);
    }

    public List<TarefaModel> findAll() {
        return tarefaRepository.findAll();
    }

    public Optional<TarefaModel> findById(Long id) {
        return tarefaRepository.findById(id);
    }

    public boolean deletarTarefa(Long id) {
        if (tarefaRepository.existsById(id)) {
            tarefaRepository.deleteById(id);
            return true;
        }
        return false;
    }
}


