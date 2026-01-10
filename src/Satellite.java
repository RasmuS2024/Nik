package src;

public abstract class Satellite {
    protected String name;
    protected boolean isActive;
    protected double batteryLevel;

    public Satellite(String name, double batteryLevel) {
        this.name = name;
        this.batteryLevel = batteryLevel;
        this.isActive = false;
    }

    public boolean activate() {
        if (batteryLevel > 10.0 && !isActive) {
            isActive = true;
            System.out.println("Спутник " + name + " активирован");
            return true;
        }
        System.out.println("Не удалось активировать спутник " + name + 
                         ". Уровень батареи: " + batteryLevel + 
                         ", активен: " + isActive);
        return false;
    }

    public void deActivate() {
        if (isActive) {
            isActive = false;
            System.out.println("Спутник " + name + " деактивирован");
        }
    }

    protected abstract void performMission();

    public String getName() {
        return name;
    }

    public double getBatteryLevel() {
        return batteryLevel;
    }

    public boolean isActive() {
        return isActive;
    }

    public void consumeBattery(double amount) {
        if (amount < 0) {
            System.out.println("Ошибка: количество энергии не может быть отрицательным");
            return;
        }
        
        batteryLevel -= amount;
        if (batteryLevel < 0) {
            batteryLevel = 0;
            System.out.println("Батарея полностью разряжена");
        }
        
        System.out.println(name + ": потреблено " + amount + 
                         " единиц энергии. Остаток: " + batteryLevel);
    }

}
