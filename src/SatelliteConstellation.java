package src;

import java.util.ArrayList;
import java.util.List;

public class SatelliteConstellation {
    private String constellationName;
    private List <Satellite> satellites;

    public SatelliteConstellation(String constellationName) {
        this.constellationName = constellationName;
        satellites = new ArrayList<>();
    }
   
    public void addSatellite(Satellite satellite) {
        satellites.add(satellite);
        System.out.println(satellite.getName() + " добавлен в группировку '" + constellationName + "'");
    }

    public void executeAllMissions() {
        
    }

    public List <Satellite> getSatellites() {
        return satellites;
    }

    public String getconstellationName() {
        return constellationName;
    }


}
