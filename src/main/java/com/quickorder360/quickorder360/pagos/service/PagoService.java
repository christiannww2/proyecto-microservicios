package com.quickorder360.quickorder360.pagos.service;

// Importamos modelo y repositorio
import com.quickorder360.quickorder360.pagos.model.Pago;
import com.quickorder360.quickorder360.pagos.repository.PagoRepository;

// Importamos logs y servicio
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

// Importamos listas y Optional
import java.util.List;
import java.util.Optional;

@Service
public class PagoService {

    // Logger para ver acciones en consola
    private static final Logger logger = LoggerFactory.getLogger(PagoService.class);

    private final PagoRepository pagoRepository;

    public PagoService(PagoRepository pagoRepository) {
        this.pagoRepository = pagoRepository;
    }

    // Lista todos los pagos
    public List<Pago> listarPagos() {
        logger.info("Listando pagos");
        return pagoRepository.findAll();
    }

    // Busca pago por id
    public Optional<Pago> buscarPagoPorId(Long id) {
        logger.info("Buscando pago con id: {}", id);
        return pagoRepository.findById(id);
    }

    // Guarda un pago nuevo
    public Pago guardarPago(Pago pago) {

        // Regla: no repetir código de transacción
        if (pagoRepository.existsByCodigoTransaccion(pago.getCodigoTransaccion())) {
            logger.warn("Código de transacción repetido");
            return null;
        }

        logger.info("Guardando pago del pedido: {}", pago.getPedidoId());
        return pagoRepository.save(pago);
    }

    // Actualiza un pago existente
    public Optional<Pago> actualizarPago(Long id, Pago datos) {
        Optional<Pago> buscado = pagoRepository.findById(id);

        if (buscado.isEmpty()) {
            logger.warn("No existe pago con id: {}", id);
            return Optional.empty();
        }

        Pago pago = buscado.get();

        pago.setPedidoId(datos.getPedidoId());
        pago.setMontoTotal(datos.getMontoTotal());
        pago.setMetodoPago(datos.getMetodoPago());
        pago.setEstado(datos.getEstado());
        pago.setCodigoTransaccion(datos.getCodigoTransaccion());
        pago.setFechaPago(datos.getFechaPago());

        logger.info("Actualizando pago con id: {}", id);
        return Optional.of(pagoRepository.save(pago));
    }

    // Elimina un pago
    public boolean eliminarPago(Long id) {
        if (!pagoRepository.existsById(id)) {
            logger.warn("No existe pago para eliminar con id: {}", id);
            return false;
        }

        logger.info("Eliminando pago con id: {}", id);
        pagoRepository.deleteById(id);
        return true;
    }
}