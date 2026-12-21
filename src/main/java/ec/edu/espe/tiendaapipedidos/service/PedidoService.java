package ec.edu.espe.tiendaapipedidos.service;

import ec.edu.espe.tiendaapipedidos.model.Pedido;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;

@Service
public class PedidoService {
    private final List<Pedido> pedidos = new ArrayList<>();

    public PedidoService () {
        pedidos.add(new Pedido(1L, "Ana", 150.00, "APROBADO"));
        pedidos.add(new Pedido(2L, "Marco", 85.00, "PENDIENTE"));
        pedidos.add(new Pedido(3L, "Antonio", 100.00, "APROBADO"));
        pedidos.add(new Pedido(4L, "Ana", 150.00, "APROBADO"));
        pedidos.add(new Pedido(5L, "Axel", 50.00, "PENDIENTE"));
        pedidos.add(new Pedido(6L, "Layla", 300.00, "APROBADO"));

    }

    //Aprobados//

    private final Predicate<Pedido> pedidoAprobado=
            p -> p.getEstado().equalsIgnoreCase("APROBADO")
            && p.getTotal() >= 100;


    private final Function<Pedido, String> nombreMayusculas =
            p -> p.getCliente().toUpperCase();

    //consumer:Muestra el resumen de pedido

    private final Consumer<Pedido> mostrarResumen =p ->
    System.out.println("Pedido:" + p);


    //Supllier muetra el estado//
    private final Supplier<String> mensajeEstado =
            () -> "Consulta de pedidos";

    //Obtener todos los pedidos
    public Flux<Pedido> obtenerTodos () {
        return Flux.fromIterable(pedidos);
    }


    //obtener >=100

    public Flux<Pedido> obtenerAprobados() {
        return Flux.fromIterable(pedidos)
                .filter(pedidoAprobado);
    }
    //Mono buscar por id

    public Mono<Pedido> obtenerPorId (Long id){
        return Mono.justOrEmpty(
                pedidos.stream()
                        .filter(p -> p.getId().equals(id))
                        .findFirst()
        );

    }
//obtener por nombres
           public List<String> obtenerNombresOrdenados () {
              return pedidos.stream()
                      .filter(pedidoAprobado)
                      .map(nombreMayusculas)
                      .distinct()
                      .sorted()
                      .toList();

           }

           //Mostrar resumen de los pedidos
    public void imprimirResumen() {
        pedidos.forEach(mostrarResumen);
    }

    //obtener mensaje de estado

    public String obtenerMensajeEstado() {
        return mensajeEstado.get();
    }






}