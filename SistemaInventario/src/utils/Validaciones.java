package utils;

import java.time.LocalDateTime;

public class Validaciones {

    // Validar fecha en formato YYYY-MM-DD
    public static LocalDateTime validarFecha(String fechaStr) throws IllegalArgumentException {
        try {
            return LocalDateTime.parse(fechaStr.trim() + "T00:00:00");
        } catch (Exception e) {
            throw new IllegalArgumentException("Formato de fecha incorrecto. Use YYYY-MM-DD");
        }
    }

    // Validar rango entre fechas
    public static void validarRangoFechas(LocalDateTime inicio, LocalDateTime entrega) throws IllegalArgumentException {
        if (entrega.isBefore(inicio)) {
            throw new IllegalArgumentException("La fecha de entrega no puede ser anterior a la fecha de pedido");
        }
    }

    // Validar números 
    public static float validarTotal(String totalStr) throws IllegalArgumentException {
        try {
            float total = Float.parseFloat(totalStr.trim());
            if (total <= 0) {
                throw new IllegalArgumentException("El total debe ser mayor a 0");
            }
            return total;
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("El total debe ser un número válido");
        }
    }

    // Validar texto genérico (ejemplo: proveedor, estado, usuario)
    public static String validarTexto(String texto, String campo) throws IllegalArgumentException {
        if (texto == null || texto.trim().isEmpty()) {
            throw new IllegalArgumentException("El campo " + campo + " es obligatorio");
        }
        return texto.trim();
       
    }
    
    
    
}
