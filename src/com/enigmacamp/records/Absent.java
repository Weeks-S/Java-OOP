package com.enigmacamp.records;

import java.time.LocalDate;

sealed public interface Absent permits Employee,ID{
    public String name();
    public LocalDate date();
}
