package com.andresito.inventory;

import javax.jms.*;
import org.apache.activemq.ActiveMQConnectionFactory;

public class Consumidor implements MessageListener {

    public void iniciarEscucha() {
        try {
            // Conexión mas simple
            ActiveMQConnectionFactory factory = new ActiveMQConnectionFactory("tcp://localhost:61616");
            
            factory.setTrustAllPackages(true); 

            Connection connection = factory.createConnection();
            connection.start();

            Session session = connection.createSession(false, Session.AUTO_ACKNOWLEDGE);
            Destination destination = session.createQueue("Transacciones");
            MessageConsumer consumer = session.createConsumer(destination);

            consumer.setMessageListener(this);
            System.out.println("📥 [Consumidor] ESPERANDO VENTAS... (No cierres esta ventana)");

        } catch (Exception e) {
            System.out.println("❌ Error: " + e.getMessage());
        }
    }

    @Override
    public void onMessage(Message message) {
        try {
            if (message instanceof TextMessage) {
                String texto = ((TextMessage) message).getText();
                System.out.println("📩 MENSAJE RECIBIDO: " + texto);

                String[] d = texto.split(",");
                // Enviamos a tu ConexionBD
                ConexionBD.registrarVenta(
                    Integer.parseInt(d[0].trim()), 
                    Integer.parseInt(d[1].trim()), 
                    Integer.parseInt(d[2].trim()), 
                    Double.parseDouble(d[3].trim())
                );
            }
        } catch (Exception e) {
            System.out.println("❌ Error procesando: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        new Consumidor().iniciarEscucha();
    }
}