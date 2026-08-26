package com.example.opensky_test.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

public class OpenSkyResponse {
    @JsonProperty("time")
    private Long time;

    @JsonProperty("states")
    private List<List<Object>> states;

    public Long getTime() { return time; }
    public void setTime(Long time) { this.time = time; }

    public List<List<Object>> getStates() { return states; }
    public void setStates(List<List<Object>> states) { this.states = states; }
}