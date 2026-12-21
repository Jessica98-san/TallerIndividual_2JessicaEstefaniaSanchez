package ec.edu.espe.tiendaapipedidos.controller;
import ec.edu.espe.tiendaapipedidos.model.Pedido;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.reactive.AutoConfigureWebTestClient;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.reactive.server.WebTestClient;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@AutoConfigureWebTestClient
class PedidoControllerTest {

    @Autowired
    private WebTestClient webTestClient;

    @Test
    void RetornarEstado200ConsultarPedidosAprobados() {
        webTestClient.get()
                .uri("/api/pedidos/aprobados")
                .exchange()
                .expectStatus().isOk()
                .expectBodyList(Pedido.class)
                .hasSize(4);
    }

    @Test
    void RetornarEstado400ConsultarPedidosInexistentes() {

        webTestClient.get()
                .uri("/api/pedidos/99")
                .exchange()
                .expectStatus().isNotFound();
    }
}
