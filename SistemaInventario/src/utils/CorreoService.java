/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package utils;
//import com.sendgrid.*;
import java.io.IOException;


public class CorreoService {
    private static final String API_KEY = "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";
    private static final String REMITENTE = "tu_correo@tudominio.com";

    public static void enviar(String destinatario, String asunto, String mensaje) throws IOException {
 /*       Email from = new Email(REMITENTE);
        Email to = new Email(destinatario);
        Content content = new Content("text/plain", mensaje);
        Mail mail = new Mail(from, asunto, to, content);

        SendGrid sg = new SendGrid(API_KEY);
        Request request = new Request();

        request.setMethod(Method.POST);
        request.setEndpoint("mail/send");
        request.setBody(mail.build());

        Response response = sg.api(request);
        System.out.println("Código: " + response.getStatusCode());
    */
    }
}
