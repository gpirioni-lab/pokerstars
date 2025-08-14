package com.urbanairship.job;

public class SchedulerException extends Exception {
    SchedulerException(String str, Exception exc) {
        super(str, exc);
    }
}
