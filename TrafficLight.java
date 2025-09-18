public class TrafficLight {
    private String color;
    private int duration;
    
    public TrafficLight(String initialColor, int duration) {
        this.color = initialColor;
        this.duration = duration;
    }
    
    public void changeColor() {
        if (color.equals("RED")) {
            color = "GREEN";
        } else if (color.equals("GREEN")) {
            color = "YELLOW";
        } else {
            color = "RED";
        }
        System.out.println("Traffic light changed to: " + color);
    }
    public boolean isRed() {
        return color.equals("RED");
    }
    public boolean isGreen() {
        return color.equals("GREEN");
    }
    public void setDuration(int duration) {
        this.duration = duration;
    }
    public void displayStatus() {
        System.out.println("Current light: " + color + ", Duration: " + duration + " seconds");
    }
    public static void main(String[] args) {
        TrafficLight light = new TrafficLight("RED", 30);
        
        light.displayStatus();
        System.out.println("Is red? " + light.isRed());
        System.out.println("Is green? " + light.isGreen());
        
        light.changeColor();
        light.changeColor();
        light.changeColor(); 
        light.setDuration(45);
        light.displayStatus();
    }
}