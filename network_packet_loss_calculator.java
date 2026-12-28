public class PacketLoss {
    public static void main(String[] args) {
        int sentPackets = 1000;
        int receivedPackets = 950;

        int lostPackets = sentPackets - receivedPackets;

        double lossPercentage =
                (lostPackets * 100.0) / sentPackets;

        System.out.println("Packets Sent: " + sentPackets);
        System.out.println("Packets Received: " + receivedPackets);
        System.out.println("Packets Lost: " + lostPackets);
        System.out.println("Packet Loss: " + lossPercentage + "%");
    }
}
