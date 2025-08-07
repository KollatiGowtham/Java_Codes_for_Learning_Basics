class Car{
    private String car_model;
    private int car_year;
    public String getModel(){
        return car_model;
    }
    public void setModel(String model){
        car_model=model;
    }
    public int getYear(){
        return car_year;
    }
    public void setYear(int year){
        car_year=year;
    }
}
public class Main123{
    public static void main(String[] args){
        Car c=new Car();
        c.setModel("Range Rover");
        c.setYear(2031);
        System.out.println(c.getModel() + "is manfactured in the year of "+c.getYear());
    }
}