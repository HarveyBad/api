package com.trabalho.tarefas_api.repository;

import com.trabalho.tarefas_api.model.Tarefa;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TarefaRepository extends JpaRepository<Tarefa, Long> {
    // PONTO DE ATENÇÃO: Verifique se aqui está escrito "public interface" e não "public class".
    // O corpo da interface fica vazio, o Spring cuida do resto.
}