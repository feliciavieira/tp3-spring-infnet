package br.edu.infnet.tp3.controller;

import br.edu.infnet.tp3.service.ProdutoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/produtos")
public class ProdutoController {

    @Autowired
    private ProdutoService produtoService;

    @GetMapping("/busca/nome")
    public Object buscaPorNome(@RequestParam String termo) {
        return produtoService.buscarPorNome(termo);
    }

    @GetMapping("/busca/fuzzy")
    public Object buscaFuzzy(@RequestParam String termo) {
        return produtoService.buscarFuzzy(termo);
    }

    @GetMapping("/busca/com-filtro")
    public Object buscaComFiltro(@RequestParam String termo, @RequestParam String categoria) {
        return produtoService.buscarComFiltro(termo, categoria);
    }

    @GetMapping("/agregacoes/por-categoria")
    public Object getPorCategoria() {
        return produtoService.buscarAgregadoPorCategoria();
    }

    @GetMapping("/agregacoes/preco-medio")
    public Object getPrecoMedio() {
        return produtoService.calcularPrecoMedio();
    }

    @GetMapping("/agregacoes/faixas-preco")
    public Object getFaixasPreco() {
        return produtoService.buscarFaixasPreco();
    }
}