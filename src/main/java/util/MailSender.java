package util;

import java.util.Properties;

import javax.mail.Authenticator;
import javax.mail.Message;
import javax.mail.PasswordAuthentication;
import javax.mail.Session;
import javax.mail.Transport;
import javax.mail.internet.InternetAddress;
import javax.mail.internet.MimeMessage;

public class MailSender {

	private static final String CORREO_REMITENTE = "homebanking9@gmail.com";
	private static final String CONTRASENIA_APLICACION = "vcri pxgi bziy vurz";

	public static boolean enviarContrasenia(String destinatario, String usuario, String contrasenia) {

		Properties props = new Properties();
		props.put("mail.smtp.auth", "true");
		props.put("mail.smtp.starttls.enable", "true");
		props.put("mail.smtp.host", "smtp.gmail.com");
		props.put("mail.smtp.port", "587");
		props.put("mail.smtp.ssl.trust", "smtp.gmail.com");

		Session session = Session.getInstance(props, new Authenticator() {
			@Override
			protected PasswordAuthentication getPasswordAuthentication() {
				return new PasswordAuthentication(CORREO_REMITENTE, CONTRASENIA_APLICACION);
			}
		});

		try {
			Message message = new MimeMessage(session);
			message.setFrom(new InternetAddress(CORREO_REMITENTE));
			message.setRecipients(Message.RecipientType.TO, InternetAddress.parse(destinatario));
			message.setSubject("Recuperación de Contraseña - Home Banking");

			String contenidoHtml = "<h1>Recuperación de Contraseña</h1>" + "<p>Hola,</p>"
					+ "<p>Has solicitado recuperar tus credenciales de acceso. Aquí están tus datos:</p>" + "<ul>"
					+ "<li><b>Usuario:</b> " + usuario + "</li>" + "<li><b>Contraseña:</b> " + contrasenia + "</li>"
					+ "<p><i>Este es un correo generado automáticamente, por favor no respondas.</i></p>";

			message.setContent(contenidoHtml, "text/html; charset=utf-8");

			Transport.send(message);

			System.out.println("Correo enviado exitosamente a " + destinatario);
			return true;

		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
	}
}
