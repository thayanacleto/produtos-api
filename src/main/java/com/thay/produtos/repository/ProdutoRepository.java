package com.thay.produtos.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.thay.produtos.models.Produto;

public interface  ProdutoRepository extends  JpaRepository<Produto, Long>{
    
}
