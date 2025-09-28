package com.devsenior.HiguitaR.Service;

import com.devsenior.HiguitaR.Exceptions.SatelliteNoExist;
import com.devsenior.HiguitaR.Model.Satellite;
import com.devsenior.HiguitaR.Model.Status;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public class SatelliteService {
    Map<String, Satellite> satellites;

    public SatelliteService(){
        satellites = new HashMap<>();
    }

    public Boolean addSatellite(String id, Status status) {
        if (id == null) return false;
        if (isSatellite(id).isPresent()) return false;
        satellites.put(id, new Satellite(id, status));
        return true;
    }

    public Optional<Satellite> isSatellite(String id){
        Satellite satellite = satellites.get(id);
        return Optional.ofNullable(satellite);
    }

    public Status satelliteStatus(String id) throws SatelliteNoExist{
        try {
            return isSatellite(id).get().getStatus();
        }catch (java.util.NoSuchElementException e){
            throw new SatelliteNoExist("The satellite with ID " + id + "Could not be found!");
        }
    }

    public List<Double> satelliteHistory(String id) throws SatelliteNoExist{
        try {
            return isSatellite(id).get().getMeasures();
        }catch (java.util.NoSuchElementException e){
            throw new SatelliteNoExist("The satellite with ID " + id +
                    "Could not be found!");
        }
    }

    public Boolean addMeasure(String id, Double newMeasure) throws SatelliteNoExist{
        try {
            Optional<Satellite> satelliteOptional = isSatellite(id);
            if (satelliteOptional.isPresent()) {
                Satellite satellite = satelliteOptional.get();
                satellite.setMeasures(newMeasure);
                return true;
            }
            return false;
        }catch (java.util.NoSuchElementException e){
            throw new SatelliteNoExist("The satellite with ID " + id +
                    "Could not be found!");
        }
    }

    public Boolean statusChange(String id, Status status) throws SatelliteNoExist{
        try {
            Optional<Satellite> satelliteOptional = isSatellite(id);
            if (satelliteOptional.isPresent()) {
                Satellite satellite = satelliteOptional.get();
                if (!satellite.getStatus().equals(status)) {
                    satellite.setStatus(status);
                    return true;
                }
            }
            return false;
        }catch (java.util.NoSuchElementException e){
            throw new SatelliteNoExist("The satellite with ID " + id +
                    "Could not be found!");
        }
    }
}
