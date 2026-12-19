package NetworkingAssigment;

public class Packet {

    private static int nextID = 101;

    private String packetID;
    private String sourceIP;
    private String destinationIP;
    private String protocol;

    public Packet(String sourceIP, String destinationIP,
                  String protocol) {

        if (!isValidIP(sourceIP) ||
                !isValidIP(destinationIP)) {
            throw new IllegalArgumentException("Invalid IPv4 address");
        }

        protocol = protocol.toUpperCase();

        if (!protocol.equals("TCP") &&
                !protocol.equals("UDP") &&
                !protocol.equals("ICMP")) {
            throw new IllegalArgumentException("Invalid protocol");
        }

        this.packetID = "P" + nextID++;
        this.sourceIP = sourceIP;
        this.destinationIP = destinationIP;
        this.protocol = protocol;
    }

    private boolean isValidIP(String ip) {

        String[] parts = ip.split("\\.");

        if (parts.length != 4) {
            return false;
        }

        for (String part : parts) {

            try {
                int number = Integer.parseInt(part);

                if (number < 0 || number > 255) {
                    return false;
                }

            } catch (NumberFormatException e) {
                return false;
            }
        }

        return true;
    }

    public String getPacketID() {
        return packetID;
    }

    public String getSourceIP() {
        return sourceIP;
    }

    public String getDestinationIP() {
        return destinationIP;
    }

    public String getProtocol() {
        return protocol;
    }

    @Override
    public String toString() {
        return "Packet ID: " + packetID +
                ", Source IP: " + sourceIP +
                ", Destination IP: " + destinationIP +
                ", Protocol: " + protocol;
    }
}








