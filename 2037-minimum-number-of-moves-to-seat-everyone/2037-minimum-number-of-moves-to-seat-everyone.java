class Solution {
    public int minMovesToSeat(int[] seats, int[] students) {
        
        
  
        for(int i=0;i<seats.length-1;i++){
            for(int j=0;j<seats.length-1-i;j++){
                if(seats[j]>seats[j+1]){
                    int temp=seats[j];
                    seats[j]=seats[j+1];
                    seats[j+1]=temp;
                }
            }
        }
        for(int i=0;i<students.length-1;i++){
            for(int j=0;j<students.length-1-i;j++){
                if(students[j]>students[j+1]){
                    int temp=students[j];
                    students[j]=students[j+1];
                    students[j+1]=temp;

                }
            }
        }
        int sum=0;
 for(int k=0;k<seats.length;k++){
        
            sum+=Math.abs(seats[k]-students[k]);
    }
    return sum;
    }
}