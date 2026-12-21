package ec.edu.espe.tiendaapipedidos.service;
import ec.edu.espe.tiendaapipedidos.model.Pedido;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import reactor.test.StepVerifier;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
class PedidoServiceTest {


    private PedidoService pedidoService;

    @BeforeEach
    void setUp() {
        pedidoService = new PedidoService();
    }

    // Prueba 1: verificar que se obtengan los pedidos aprobados
// con un total mayor o igual a 100.
    @Test
    void ObtenerPedidosAprobadosConTotalMayorOIgualA100() {

        StepVerifier.create(pedidoService.obtenerAprobados())
                .expectNextMatches(p ->
                        p.getId().equals(1L)
                                && p.getEstado().equals("APROBADO")
                                && p.getTotal() >= 100)
                .expectNextMatches(p ->
                        p.getId().equals(3L)
                                && p.getEstado().equals("APROBADO")
                                && p.getTotal() >= 100)
                .expectNextMatches(p ->
                        p.getId().equals(4L)
                                && p.getEstado().equals("APROBADO")
                                && p.getTotal() >= 100)
                .expectNextMatches(p ->
                        p.getId().equals(6L)
                                && p.getEstado().equals("APROBADO")
                                && p.getTotal() >= 100)
                .verifyComplete();
    }

    // Prueba 2: comprobar que no se incluyan pedidos pendientes.
    @Test
    void noDebeIncluirPedidosPendientes() {

        StepVerifier.create(pedidoService.obtenerAprobados())
                .expectNextMatches(p -> !p.getEstado().equals("PENDIENTE"))
                .expectNextMatches(p -> !p.getEstado().equals("PENDIENTE"))
                .expectNextMatches(p -> !p.getEstado().equals("PENDIENTE"))
                .expectNextMatches(p -> !p.getEstado().equals("PENDIENTE"))
                .verifyComplete();
    }

    // Prueba 3: verificar que los nombres sean únicos y estén ordenados.
    @Test
    void ObtenerNombresUnicosYOrdenados() {

        List<String> nombres = pedidoService.obtenerNombresOrdenados();

        assertEquals(3, nombres.size());
        assertEquals(nombres.stream().sorted().toList(), nombres);

    }

    // Prueba 4: verificar que un ID inexistente no devuelva un pedido.
    @Test
    void RetornarVacioCuandoElPedidoNoExiste() {

        StepVerifier.create(pedidoService.obtenerPorId(99L))
                .verifyComplete();
    }
}
