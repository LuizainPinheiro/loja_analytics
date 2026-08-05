package com.lojaAnalytics.repository;

import com.lojaAnalytics.dto.PedidoCidadeDTO;
import com.lojaAnalytics.model.Pedido;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface PedidoRepository extends JpaRepository<Pedido, Integer> {

@Query("SELECT COUNT(p) FROM Pedido p WHERE p.status = 'CONCLUIDO'")
    long contarPedidosConcluidos();

    @Query(value = """
            SELECT c.cidade, COUNT(p.id) AS total_pedido
            FROM cliente c
            INNER JOIN pedido p ON p.cliente_id = c.id
            WHERE p.status = 'CONCLUIDO'
            GROUP BY c.cidade
            ORDER BY total_pedido DESC;
            """, nativeQuery = true)
    List<PedidoCidadeDTO> contarPedidosPorCidade();
}

