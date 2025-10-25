package com.enigmacamp.records;

import java.time.LocalDate;

public final class ID implements  Absent{


    public ID() {
    }


    public static class PhoneNumber{
        public PhoneNumber() {

        }
        public PhoneNumber(int number) {

        }
    }

    @Override
    public String name() {
        return "";
    }

    @Override
    public LocalDate date() {
        return null;
    }
}
