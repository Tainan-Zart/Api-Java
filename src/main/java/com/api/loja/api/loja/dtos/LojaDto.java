package com.api.loja.api.loja.dtos;

import com.api.loja.api.produto.models.ProdutoModel;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import org.hibernate.validator.constraints.br.CNPJ;

import java.util.ArrayList;
import java.util.List;

@Data
public class LojaDto {
    @NotBlank(message = "Nome é obrigatório")
    private String nome;
    @NotBlank(message = "Cnpj é obrigatório")
    @CNPJ
    private String cnpj;

    private List<ProdutoModel> produtos = new ArrayList<>();
}
