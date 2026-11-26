package org.example.machineCoding.RateLimiter;

public class User {
    int reqCount;
    long startTime;
    String name;

    public User(long startTime){
        this.startTime = startTime;
        this.reqCount = 1;
    }

    public void setReqCount(int reqCount) {
        this.reqCount = reqCount;
    }

    public long getStartTime(){
        return this.startTime;
    }

    public int getReqCount(){
        return this.reqCount;
    }

    public void setStartTime(long startTime) {
        this.startTime = startTime;
    }

    public void resetWindow(long startTime){
        this.startTime = startTime;
        this.reqCount = 1;
    }

    public void incrementRequestCount(){
        this.reqCount = this.reqCount + 1;
    }
}
