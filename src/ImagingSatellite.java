package src;

public class ImagingSatellite extends Satellite{
    private double resolution;
    private int photosTaken;

    public ImagingSatellite(String name, double batteryLevel, double resolution) {
        super(name, batteryLevel);
        this.resolution = resolution;
        this.photosTaken = 0;
    }

    public double getResolution() {
        return resolution;
    }

    public int getPhotosTaken() {
        return photosTaken;
    }
    
    @Override
    public void performMission() {
        if (isActive && batteryLevel > 5.0) {
            takePhoto();
        } else {
            System.out.println("Не могу выполнить миссию: спутник не активен или низкий заряд батареи");
        }
    }

    private void takePhoto() {
        if (batteryLevel >= 3.0) {
            System.out.println(name + ": Съемка территории с разрешением " + resolution + " м/пиксель");
            consumeBattery(3.0);
            photosTaken += 1;
            System.out.println(name + ": Снимок #" + photosTaken + " сделан!");
        } else {
            System.out.println(name + ": Недостаточно энергии для съемки. Требуется 3.0, доступно " + batteryLevel);
        }
    }
    
}
