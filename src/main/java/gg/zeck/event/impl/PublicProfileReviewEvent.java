package gg.zeck.event.impl;

import gg.zeck.config.PublicProfileReview;
import gg.zeck.event.Event;
import gg.zeck.event.EventListeners;

public class PublicProfileReviewEvent
extends Event {
    private static final EventListeners EVENT_LISTENERS = new EventListeners();
    private final PublicProfileReview review;

    public static EventListeners getEventListeners() {
        return EVENT_LISTENERS;
    }

    @Override
    public EventListeners getListeners() {
        return EVENT_LISTENERS;
    }

    public PublicProfileReviewEvent(PublicProfileReview publicProfileReview) {
        this.review = publicProfileReview;
    }

    public PublicProfileReview getReview() {
        return this.review;
    }
}
