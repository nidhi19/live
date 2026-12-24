package com.showpass.live.catalog;

import com.showpass.live.utils.IDGenerator;

import java.time.LocalDateTime;
import java.util.Objects;


public class Show {

    private final Long id;
    private final Long eventId;
    private final Long venueId;
    private final LocalDateTime startTime;
    private final LocalDateTime endTime;
    private final ShowStatus status;
    private final PricingRule pricingRule;

    private static final IDGenerator ID_GENERATOR = new IDGenerator();


    public Show(Long eventId, Long venueId, LocalDateTime startTime,
                LocalDateTime endTime, ShowStatus status, PricingRule pricingRule) {
        this.id = ID_GENERATOR.getNextId();
        this.eventId = eventId;
        this.venueId = venueId;
        this.startTime = startTime;
        this.endTime = endTime;
        this.status = status;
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

    public Long getVenueId() {
        return venueId;
    }

    public Long getEventId() {
        return eventId;
    }

    public Long getId() {
        return id;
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
