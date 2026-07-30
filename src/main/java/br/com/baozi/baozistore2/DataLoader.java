package br.com.baozi.baozistore2;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.time.LocalDate;

@Component
public class DataLoader implements CommandLineRunner {

    @Autowired
    private ClienteRepository clienteRepository;

    @Autowired
    private ProdutoRepository produtoRepository;

    @Autowired
    private PedidoRepository pedidoRepository;

    @Override
    public void run(String... args) throws Exception {
        // É esta linha que salva o seu nome no banco quando o projeto inicia:
        Cliente cliente = clienteRepository.save(
            new Cliente("Ana Lúcia Donizeti de Paula - RU: 3368824", LocalDate.now())
        );

        Produto produto = produtoRepository.save(
            new Produto("Baozi Tradicional de Carne", new BigDecimal("12.50"), true)
        );

        pedidoRepository.save(
            new Pedido(cliente.getId(), produto.getId(), 5)
        );
    }
}