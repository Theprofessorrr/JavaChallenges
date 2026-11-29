public class Lasagna {
    // TODO: define the 'expectedMinutesInOven()' method
    public int expectedMinutesInOven(){
        int numMin=40;
        return numMin;
    }

    // TODO: define the 'remainingMinutesInOven()' method
    public int remainingMinutesInOven(int a){
        int remainMin= 40-a;
        return remainMin;
        
        
    }

    // TODO: define the 'preparationTimeInMinutes()' method
    public int preparationTimeInMinutes(int b){
        int prepMin=b*2;
        return prepMin;
        
    }

    // TODO: define the 'totalTimeInMinutes()' method

    
    public int totalTimeInMinutes(int numLayersAdded, int numMinInOven){
        int totalMinWorked= (numLayersAdded*2)+numMinInOven;
        return totalMinWorked;
        
    }
}
