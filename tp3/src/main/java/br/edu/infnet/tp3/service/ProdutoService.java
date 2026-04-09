package br.edu.infnet.tp3.service;

import br.edu.infnet.tp3.model.Produto;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;

@Service
public class ProdutoService {

    public List<Produto> buscarPorNome(String termo) { return new ArrayList<>(); }

    public List<Produto> buscarFuzzy(String termo) { return new ArrayList<>(); }

    public List<Produto> buscarComFiltro(String termo, String categoria) { return new ArrayList<>(); }

    public Object buscarAgregadoPorCategoria() { return null; }

    public Object calcularPrecoMedio() { return null; }

    public Object buscarFaixasPreco() { return null; }
}