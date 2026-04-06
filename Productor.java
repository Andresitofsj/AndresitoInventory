package com.andresito.inventory;

import javax.jms.*; 
import org.apache.activemq.ActiveMQConnectionFactory;

public class Productor {
    private static String url = "tcp://localhost:61616";

    public void enviarMensaje(String datosVenta) {
        try {
            ActiveMQConnectionFactory factory = new ActiveMQConnectionFactory(url);
            Connection connection = factory.createConnection();
            connection.start();

            Session session = connection.createSession(false, Session.AUTO_ACKNOWLEDGE);
            Destination destination = session.createQueue("Transacciones");

            MessageProducer producer = session.createProducer(destination);
            TextMessage message = session.createTextMessage(datosVenta);
            
            producer.send(message);
            System.out.println("🚀 [Productor] Enviado a ActiveMQ: " + datosVenta);

            producer.close();
            session.close();
            connection.close();
        } catch (JMSException e) {
            System.out.println("❌ Error: ¿Olvidaste abrir el activemq.bat?");
        }
    }

    public static void main(String[] args) {
        new Productor().enviarMensaje("1, 1, 5, 275000.0");
    }
}