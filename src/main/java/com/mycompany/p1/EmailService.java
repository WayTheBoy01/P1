/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.p1;
import java.util.Properties;
import jakarta.mail.*;
import jakarta.mail.internet.*;

/**
 *
 * @author hellena
 */
public class EmailService {
    public void enviarRecibo(String destinatario, String nomeMorador, String mes, double valor) {
        // Configurações do servidor (Exemplo: Gmail)
        Properties props = new Properties();
        props.put("mail.smtp.host", "smtp.gmail.com");
        props.put("mail.smtp.port", "587");
        props.put("mail.smtp.auth", "true");
        props.put("mail.smtp.starttls.enable", "true");

        // Suas credenciais (Recomendado usar "Senhas de App" do Google)
        final String usuario = "seu-email@gmail.com";
        final String senha = "sua-senha-de-app"; 

        Session session = Session.getInstance(props, new Authenticator() {
            @Override
            protected PasswordAuthentication getPasswordAuthentication() {
                return new PasswordAuthentication(usuario, senha);
            }
        });

        try {
            Message message = new MimeMessage(session);
            message.setFrom(new InternetAddress(usuario));
            message.setRecipients(Message.RecipientType.TO, InternetAddress.parse(destinatario));
            message.setSubject("CondoSys - Recibo de Pagamento: " + mes);
            
            String corpo = "Olá, " + nomeMorador + "!\n\n"
                         + "Confirmamos o pagamento da mensalidade de " + mes + ".\n"
                         + "Valor: Kz " + valor + "\n\n"
                         + "Obrigado, Administração do Condomínio.";
            
            message.setText(corpo);
            Transport.send(message);

            System.out.println("E-mail enviado com sucesso!");
        } catch (MessagingException e) {
            System.err.println("Erro ao enviar e-mail: " + e.getMessage());
        }
    }
}
