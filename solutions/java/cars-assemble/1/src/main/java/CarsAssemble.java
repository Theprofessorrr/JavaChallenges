public class CarsAssemble {

    public double productionRatePerHour(int speed) {
        double productionRatePerHour=0.0;
        if (speed<=4 && speed>=1){
             productionRatePerHour= speed * 221;
            return productionRatePerHour;
        }
        else if (speed<=8 && speed>=5){
             productionRatePerHour= speed * 221 * 0.9;
            return productionRatePerHour;
            
        }
        else if(speed==9){
             productionRatePerHour= speed * 221 *0.8;
            return productionRatePerHour;
        }
        else if (speed==10){
             productionRatePerHour= speed * 221 * 0.77;
            return productionRatePerHour;
        }
        else{
            return productionRatePerHour;
            
        }
    }

    public int workingItemsPerMinute(int speed) {
        double workingCarsPerMin=0.0;
        if(speed<=4 && speed>=1){
            workingCarsPerMin= (speed * 221)/60;
            int value = (int)workingCarsPerMin;
            return value;
        }
        else if (speed<=8 && speed>=5){
            workingCarsPerMin=(speed * 221*0.9)/60;
            int value = (int)workingCarsPerMin;
            return value;
            
        }
        else if (speed==9){
            workingCarsPerMin=(speed*221*0.8)/60;
            int value = (int)workingCarsPerMin;
            return value;
            
        }
        else if (speed==10){
            workingCarsPerMin=(speed*221*0.77)/60;
            int value = (int)workingCarsPerMin;
            return value;
        }
        else {
            int value = (int)workingCarsPerMin;
            return value;
        } 
    }
}
