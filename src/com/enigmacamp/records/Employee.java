package com.enigmacamp.records;

import java.time.LocalDate;

public record Employee() implements Absent {

    @Override
    public String name() {
        return "";
    }

    @Override
    public LocalDate date() {
        return null;
    }

}
