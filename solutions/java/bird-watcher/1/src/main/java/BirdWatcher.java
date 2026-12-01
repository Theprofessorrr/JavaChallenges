
class BirdWatcher {
    private final int[] birdsPerDay;

    public BirdWatcher(int[] birdsPerDay) {
        this.birdsPerDay = birdsPerDay.clone();
    }

    public static int[] getLastWeek() {
        
        int[] lastWeek = {0,2,5,3,7,8,4};
        return lastWeek;
        
    }

    public int getToday() {
        return birdsPerDay[6];
    }

    public void incrementTodaysCount() {
        birdsPerDay[6]=birdsPerDay[6]+1;
        
    }

    public boolean hasDayWithoutBirds() {
        for (int d:birdsPerDay)
        {
            if(d==0)
            {
                return true;
            }
            
        }
        return false;
    }

    public int getCountForFirstDays(int numberOfDays) {
        int count = 0;
        for (int i = 0;i < 7;i++)
        {
            if (i!=numberOfDays)
            {
                count=count+birdsPerDay[i];
            }
            else
            {
                break;
            }
        }
        return count;
    }

    public int getBusyDays() {
        int counts= 0; 
        for (int i = 0; i<7; i++)
        {
            if (birdsPerDay[i]>=5)
            {
                counts=counts+1;
            }
        }
        return counts;
        
    }
}
