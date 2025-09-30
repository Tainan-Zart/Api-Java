package com.api.loja.api.produto.controllers;

import com.api.loja.api.loja.models.LojaModel;
import com.api.loja.api.loja.services.LojaService;
import com.api.loja.api.produto.dtos.ProdutoDto;
import com.api.loja.api.produto.models.ProdutoModel;
import com.api.loja.api.produto.repository.ProdutoRepository;
import com.api.loja.api.produto.services.ProdutoService;
import jakarta.validation.Valid;
import org.springframework.beans.BeanUtils;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/produtos")
public class ProdutoController {
    private final ProdutoService produtoService;
    private final LojaService lojaService;

    public ProdutoController(ProdutoService produtoService, ProdutoRepository produtoRepository, LojaService lojaService)  {
        this.produtoService = produtoService;
        this.lojaService = lojaService;
    }

    @PostMapping("/salvar")
    public ResponseEntity<?> salvar(@RequestBody @Valid ProdutoDto dto) {

        Optional<LojaModel> loja = lojaService.FindById(dto.getLojaId());

        if(!loja.isPresent()) {
            return ResponseEntity.badRequest().body("Loja não existe: " + dto.getLojaId());
        }

        ProdutoModel produtoModel = new ProdutoModel();
        BeanUtils.copyProperties(dto, produtoModel, "id", "lojaModel");
        produtoModel.setLojaModel(loja.get());

        return ResponseEntity.status(HttpStatus.CREATED).body(produtoService.create(produtoModel));
    }

    @GetMapping("/listar")
    public List<ProdutoModel> listar() {
        return produtoService.listar();
    }

    @PostMapping("/editar/{id}")
    public ResponseEntity<?> editar(@RequestBody @Valid ProdutoDto dto, @PathVariable(value = "id") UUID id) {
        try {

            Optional<LojaModel> loja = lojaService.FindById(dto.getLojaId());

            if(!loja.isPresent()) {
                return ResponseEntity.badRequest().body("Loja não existe: " + dto.getLojaId());
            }

            Optional<ProdutoModel> produto = produtoService.FindById(id);

            if(!produto.isPresent()) {
                return ResponseEntity.badRequest().body("Produto não existe: " + dto.getLojaId());
            }

            ProdutoModel produtoModel = new ProdutoModel();
            BeanUtils.copyProperties(dto, produtoModel, "lojaModel");
            produtoModel.setId(id);
            produtoModel.setLojaModel(loja.get());

          return ResponseEntity.status(HttpStatus.CREATED).body(produtoService.atualizar(produtoModel));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Erro");
        }
    }

    @PostMapping("/deletar/{id}")
    public ResponseEntity<String> deletar(@PathVariable UUID id) {
        try {
            produtoService.deletar(id);
            return ResponseEntity.ok("Produto foi deletado com sucesso");
        }catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Erro:" + e.getMessage());
        }
    }

    @GetMapping("/buscar")
    public List<ProdutoModel> buscar(@RequestParam String nome) {
        return produtoService.buscarPorNome(nome);
    }
}
