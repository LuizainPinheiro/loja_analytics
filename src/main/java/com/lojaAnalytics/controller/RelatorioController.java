package com.lojaAnalytics.controller;


import com.lojaAnalytics.dto.ClienteResumoDTO;
import com.lojaAnalytics.dto.FaturamentoCategoriaDTO;
import com.lojaAnalytics.dto.PedidoCidadeDTO;
import com.lojaAnalytics.dto.ProdutoRankingDTO;
import com.lojaAnalytics.model.Cliente;
import com.lojaAnalytics.repository.ClienteRepository;
import com.lojaAnalytics.repository.ItemPedidoRepository;
import com.lojaAnalytics.repository.PedidoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/relatorios")

public class RelatorioController {

    @Autowired
    private PedidoRepository pedidoRepository;

    @Autowired
    private ItemPedidoRepository itemPedidoRepository;

    @Autowired
    private ClienteRepository clienteRepository;

    @GetMapping("/total-pedidos")
    public long totalPedidos(){
        return pedidoRepository.contarPedidosConcluidos();
    }

    @GetMapping("/faturamento-total")
    public BigDecimal faturamento(){
        return itemPedidoRepository.calcularFaturamento();
    }

    @GetMapping("/pedidos-por-cliente")
    public List<ClienteResumoDTO> pedidosPorCliente(){
        return clienteRepository.contarPedidosPorCliente();
    }

    @GetMapping("/pedidos-por-cidade")
    public List<PedidoCidadeDTO> pedidosPorCidade(){
        return pedidoRepository.contarPedidosPorCidade();
    }

    @GetMapping("/maior-pedido")
    public BigDecimal maiorPedido() {
        return itemPedidoRepository.calcularMaiorPedido();
    }
    @GetMapping("/menor-pedido")
    public BigDecimal menorPedido() {
        return itemPedidoRepository.calcularMenorPedido();
    }

    @GetMapping("/top-produtos")
    public List<ProdutoRankingDTO> topProdutos(){
        return itemPedidoRepository.listarRankingProdutos();
    }

    @GetMapping("/faturamento-por-categoria")
    public List<FaturamentoCategoriaDTO> faturamentoPorCategoria(){
        return itemPedidoRepository.listarFaturamentoPorCategoria();
    }

}
