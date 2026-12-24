package com.showpass.live.catalog;

import com.showpass.live.utils.IDGenerator;

import java.time.LocalDateTime;
import java.util.Objects;


public class Show {

    private final String id;
    private final String eventId;
    private final String venueId;
    private final LocalDateTime startTime;
    private final LocalDateTime endTime;
    private ShowStatus status;
    private PricingRule pricingRule;

    private static final IDGenerator ID_GENERATOR = new IDGenerator();


    public Show(String eventId, String venueId, LocalDateTime startTime,
                LocalDateTime endTime, PricingRule pricingRule) {
        this.id = "SH-" + ID_GENERATOR.getNextId();
        this.eventId = eventId;
        this.venueId = venueId;
        this.startTime = startTime;
        this.endTime = endTime;
        this.status = ShowStatus.SCHEDULED;
        this.pricingRule = pricingRule;
    }

    @Override
    public String toString() {
        return "Show{" +
                "id=" + id +
                ", eventId=" + eventId +
                ", venueId=" + venueId +
                ", startTime=" + startTime +
                ", endTime=" + endTime +
                ", status=" + status +
                ", pricingRule=" + pricingRule +
                '}';
    }

    public PricingRule getPricingRule() {
        return pricingRule;
    }

    public ShowStatus getStatus() {
        return status;
    }

    public LocalDateTime getEndTime() {
        return endTime;
    }

    public LocalDateTime getStartTime() {
        return startTime;
    }

    public String getVenueId() {
        return venueId;
    }

    public String getEventId() {
        return eventId;
    }

    public String getId() {
        return id;
    }

    public ShowStatus cancel() {
        this.status = ShowStatus.CANCELLED;
        return this.status;
    }

    public ShowStatus changeStatus(ShowStatus newStatus) {
        this.status = newStatus;
        return this.status;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Show show = (Show) o;
        return Objects.equals(id, show.id) && Objects.equals(eventId, show.eventId) && Objects.equals(venueId, show.venueId) && Objects.equals(startTime, show.startTime) && Objects.equals(endTime, show.endTime) && status == show.status && pricingRule == show.pricingRule;
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, eventId, venueId, startTime, endTime, status, pricingRule);
    }
}
