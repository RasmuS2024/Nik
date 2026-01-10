package src;

public class CommunicationSatellite extends Satellite {
    private double bandwidth;

    public CommunicationSatellite(String name, double batteryLevel, double bandwidth) {
        super(name, batteryLevel);
        this.bandwidth = bandwidth;
    }

    public double getBandwidth() {
        return bandwidth;
    }

    @Override
    public void performMission() {
        if (isActive && batteryLevel > 7.0) {
            sendData();
        } else {
            System.out.println("Не могу выполнить миссию: спутник не активен или низкий заряд батареи");
        }
    }

    private void sendData() {
        if (batteryLevel >= 5.0) {
            System.out.println(name + ": Передача данных со скоростью " + bandwidth + " Мбит/с");
            consumeBattery(5.0);
            System.out.println(name + ": Отправил " + bandwidth + " Мбит данных!");
        } else {
            System.out.println(name + ": Недостаточно энергии для передачи данных. Требуется 5.0, доступно " + batteryLevel);
        }
    }

}
