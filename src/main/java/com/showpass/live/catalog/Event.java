package com.showpass.live.catalog;

import com.showpass.live.utils.IDGenerator;
import lombok.ToString;

import java.time.Duration;
import java.util.*;

@ToString
public final class Event {
    private final String id;
    private final String title;
    private final EventType eventType;
    private final String language;
    private final AgeRating ageRating;
    private final Duration duration;
    private final Set<String> tags;
    private static final IDGenerator ID_GENERATOR = new IDGenerator();

    private Event(Builder b){
        this.id = b.id;
        this.title = b.title;
        this.eventType = b.eventType;
        this.language = b.language;
        this.duration = b.duration;
        this.ageRating = b.ageRating;
        this.tags = Set.copyOf(b.tags);
    }

    public static Builder builder(String title, EventType eventType) {
        return new Builder(title, eventType);
    }

    public AgeRating getAgeRating() {
        return ageRating;
    }

    public Duration getDuration() {
        return duration;
    }

    public EventType getEventType() {
        return eventType;
    }

    public String getLanguage() {
        return language;
    }

    public Set<String> getTags() {
        return tags;
    }

    public String getTitle() {
        return title;
    }

    public String getId() {
        return id;
    }

    public static final class Builder {
        private final String id = "EV-" + ID_GENERATOR.getNextId();
        private final String title;
        private final EventType eventType;
        private String language = "English";
        private AgeRating ageRating = AgeRating.UA;
        private Duration duration = Duration.ofMinutes(120);
        private Set<String> tags = new HashSet<>();

        private Builder(String title, EventType eventType) {
            this.title = title;
            this.eventType = eventType;
        }

        public Builder language(String value) {
            this.language = value;
            return this;
        }

        public Builder duration(Duration value) {
            this.duration = value;
            return this;
        }

        public Builder ageRating(AgeRating value){
            this.ageRating = value;
            return this;
        }

        public Builder tags(Set<String> value) {
            this.tags = value;
            return this;
        }


        public Event build() {
            if (this.title == null || this.title.isBlank()) {
                throw new IllegalArgumentException("title can't be null or empty");
            }

            if (this.eventType == null ) {
                throw new IllegalArgumentException("event type can't be null");
            }

            if(this.language == null || this.language.isBlank()) {
                throw new IllegalArgumentException("language can't be null or empty");
            }

            if(this.duration == null || this.duration.isZero() || this.duration.isNegative()) {
                throw new IllegalArgumentException("duration can't be null, zero or negative");
            }

            if(this.ageRating == null) {
                throw new IllegalArgumentException("age rating can't be null");
            }


            return new Event(this);
        }
    }

}
