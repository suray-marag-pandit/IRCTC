package org.example.entities;

import java.util.Date;

public class Ticket {

    private String ticketId;
    private String userId;
    private String source;
    private String destination;
    private String dateOfTravel;
    private Train train;

    public String getTicketId() {
        return ticketId;
    }

    public void setTicketId(String ticketId) {
        this.ticketId = ticketId;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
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

    public String getDateOfTravel() {
        return dateOfTravel;
    }

    public void setDateOfTravel(String dateOfTravel) {
        this.dateOfTravel = dateOfTravel;
    }

    public Train getTrain() {
        return train;
    }

    public void setTrain(Train train) {
        this.train = train;
    }

    /**
     * Returns a formatted string with key ticket information.
     * @return A string containing the ticket ID, user ID, source, destination, and date of travel.
     */
    public String getTicketInfo() {
        return "Ticket Info: [ID: " + ticketId + ", User: " + userId + ", Source: " + source +
                ", Destination: " + destination + ", Date: " + dateOfTravel + "]";
    }
}
