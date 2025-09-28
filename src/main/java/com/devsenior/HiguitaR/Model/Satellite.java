package com.devsenior.HiguitaR.Model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;


public class Satellite {
    private String id;
    private Status status;
    private final List<Double> measures;

    public Satellite(String id, Status status) {
        this.id = id;
        this.status = status;
        this.measures = new ArrayList<>();
    }

    public Status getStatus() {
        return status;
    }

    public void setStatus(Status status) {
        this.status = status;
    }

    public List<Double> getMeasures(){
        return Collections.unmodifiableList(measures);
    }

    public void setMeasures(Double newMeasures){
        this.measures.add(newMeasures);
    }
}
