package org.yrs;

public class Car {
   private Engine engine;

    public Engine getEngine() {
        return engine;
    }

    public void setEngine(Engine engine) {
        this.engine = engine;
    }

    public void drive()
    {
        int en = engine.start();
        if(en>=1)
        {
            System.out.println("Driving with petrol "+en);
        }
        else
        {
            System.out.println("Driving without petrol "+en);
        }
    }
}
