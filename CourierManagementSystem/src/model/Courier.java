package model;

import java.io.Serializable;

public class Courier implements Serializable {

    private int courierId;
    private String senderName;
    private String receiverName;
    private String source;
    private String destination;
    private double weight;
    private double charges;
    private String status;

    public Courier() {
    }

    public Courier(int courierId, String senderName, String receiverName,
                   String source, String destination,
                   double weight, double charges, String status) {

        this.courierId = courierId;
        this.senderName = senderName;
        this.receiverName = receiverName;
        this.source = source;
        this.destination = destination;
        this.weight = weight;
        this.charges = charges;
        this.status = status;
    }

    public int getCourierId() {
        return courierId;
    }

    public void setCourierId(int courierId) {
        this.courierId = courierId;
    }

    public String getSenderName() {
        return senderName;
    }

    public void setSenderName(String senderName) {
        this.senderName = senderName;
    }

    public String getReceiverName() {
        return receiverName;
    }

    public void setReceiverName(String receiverName) {
        this.receiverName = receiverName;
    }

    public String getSource() {
        return source;
    }

    public void setSource(String source) {
        this.source = source;
    }

    public String getDestination() {
        return destination;
    }

    public void setDestination(String destination) {
        this.destination = destination;
    }

    public double getWeight() {
        return weight;
    }

    public void setWeight(double weight) {
        this.weight = weight;
    }

    public double getCharges() {
        return charges;
    }

    public void setCharges(double charges) {
        this.charges = charges;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    @Override
    public String toString() {

        return "\nCourier ID : " + courierId +
                "\nSender : " + senderName +
                "\nReceiver : " + receiverName +
                "\nSource : " + source +
                "\nDestination : " + destination +
                "\nWeight : " + weight +
                "\nCharges : " + charges +
                "\nStatus : " + status +
                "\n---------------------------";
    }
}