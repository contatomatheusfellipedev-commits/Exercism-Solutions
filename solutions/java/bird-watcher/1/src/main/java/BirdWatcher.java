
class BirdWatcher {
    private final int[] birdsPerDay;

    public BirdWatcher(int[] birdsPerDay) {
        this.birdsPerDay = birdsPerDay.clone();
    }

    public int[] getLastWeek() {
        int[] lastWeek = {0,2,5,3,7,8,4};
        int length = lastWeek.length;
        for(int i = 0; i < length; i++){
            System.out.println(lastWeek[i]);
        }
        return lastWeek;
    }

    public int getToday() {
        return this.birdsPerDay[this.birdsPerDay.length - 1];
        }

    public void incrementTodaysCount() {
        this.birdsPerDay[this.birdsPerDay.length - 1]++;
    }

    public boolean hasDayWithoutBirds() {
        for(int i = 0;i<this.birdsPerDay.length;i++){
        if(this.birdsPerDay[i] == 0){
            return true;}
        }
        return false;
    }

    public int getCountForFirstDays(int numberOfDays) {

        if (numberOfDays > this.birdsPerDay.length) {
            numberOfDays = this.birdsPerDay.length;
        }
        int total = 0;
        for (int i = 0; i < numberOfDays; i++){
             total += this.birdsPerDay[i];
        }
        System.out.println(total);
        return total;
    }

    public int getBusyDays() {
        int busy = 0;
        for(int i = 0; i < this.birdsPerDay.length; i++){
            if (this.birdsPerDay[i] >= 5){
                busy++;
            }
        }
        System.out.println(busy);
        return busy;
    }
}
