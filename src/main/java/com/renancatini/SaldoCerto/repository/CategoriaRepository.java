package com.renancatini.SaldoCerto.repository;

import com.renancatini.SaldoCerto.model.Categoria;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface CategoriaRepository extends JpaRepository<Categoria, Long> {

    @Query("select c from Categoria c where c.nome =:nome")
    Categoria EncontraCategoria(String nome);

}
