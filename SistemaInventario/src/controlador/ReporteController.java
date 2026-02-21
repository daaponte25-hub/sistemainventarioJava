/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;

import utils.CorreoService;

/**
 *
 * @author 58414
 */
public class ReporteController {
    public void enviarReporte(String texto) throws Exception {
        String destinatario = "cws2097@gmail.com";
        CorreoService.enviar(destinatario, "Reporte", texto);
    }
}
