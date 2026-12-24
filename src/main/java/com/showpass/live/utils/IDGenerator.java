package com.showpass.live.utils;

import java.util.concurrent.atomic.AtomicLong;


public class IDGenerator {

    private final AtomicLong id;

    public IDGenerator() {
        id = new AtomicLong(0);
    }

    public long getNextId() {
        return id.incrementAndGet();
    }
}
