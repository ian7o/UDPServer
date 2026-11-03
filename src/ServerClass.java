import java.io.IOException;
import java.net.*;

public class ServerClass {
    public void receivAndSentMensageServerSide() throws IOException {
        try {
            // opened a socket
            DatagramSocket serverSocket = new DatagramSocket(9987);

            System.out.println("server ligado");
            // buffer to receive into
            byte[] receivedBuffer = new byte[1024];
            // built the packet
            DatagramPacket receivePacket = new DatagramPacket(receivedBuffer, receivedBuffer.length);
            // receive the packet

            while (true) {
                serverSocket.receive(receivePacket);
                // converted the received packet into a string to read it
                String messageReceived = new String(receivePacket.getData(), 0, receivePacket.getLength());
                System.out.println(messageReceived);
                break;
            }
            // now send a reply to the client
            String sendSessage = "Mensagem recebida, tenha um otimo dia";
            // converted from string to bytes
            byte[] sendbuffer = sendSessage.getBytes();
            // got the sender's info
            InetAddress clientAddress = receivePacket.getAddress();
            int getPort = receivePacket.getPort();
            System.out.println("mensagem recebida de " + clientAddress.getHostAddress() + ":" + getPort);
            // built the packet
            DatagramPacket sendPacket = new DatagramPacket(
                    sendbuffer,
                    sendbuffer.length,
                    clientAddress,getPort);
            // send the packet
            serverSocket.send(sendPacket);
            serverSocket.close();

        } catch (SocketException e) {
            throw new RuntimeException(e);
        }
    }
}