package ec.edu.espe.tiendaapipedidos.controller;
import java.time.Duration;

import ec.edu.espe.tiendaapipedidos.model.Pedido;
import ec.edu.espe.tiendaapipedidos.service.PedidoService;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import org.springframework.http.ResponseEntity;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api/pedidos")
public class PedidoController {

    private final PedidoService pedidoService;

    //dependencias por constructor
    public PedidoController(PedidoService pedidoService) {
        this.pedidoService = pedidoService;
    }

    @GetMapping
    public Flux<Pedido> obtenerTodos() {

        return pedidoService.obtenerTodos();
    }

    @GetMapping("/aprobados")
    public Flux<Pedido> obtenerAprobados() {
        return pedidoService.obtenerAprobados();
    }

    @GetMapping("/{id}")
    public Mono<ResponseEntity<Pedido>> obtenerPorId(@PathVariable Long id) {
        return pedidoService.obtenerPorId(id)
                .map(ResponseEntity::ok)
                .defaultIfEmpty(ResponseEntity.notFound().build());

    }

    // GET: transmitir eventos mediante Server-Sent Events
    @GetMapping(value = "/eventos", produces = MediaType.TEXT_EVENT_STREAM_VALUE)
    public Flux<String> obtenerEventos() {
        return Flux.just(
                        "Evento 1: Iniciando consulta de pedidos",
                        "Evento 2: Consultando información",
                        "Evento 3: Procesando pedidos",
                        "Evento 4: Verificando estados",
                        "Evento 5: Consulta finalizada"
                )
                .delayElements(Duration.ofSeconds(1));
    }

}

