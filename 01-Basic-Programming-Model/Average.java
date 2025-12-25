


import edu.princeton.cs.algs4.StdDraw;
import edu.princeton.cs.algs4.StdIn;
import edu.princeton.cs.algs4.StdOut;

public class  Average{
  public static void main(String[] args) {
        int N=100;
        StdDraw.setXscale(0, N);
        StdDraw.setYscale(0, N*N);
        StdDraw.setPenRadius(.01);
        for (int i =1; i<N;i++){
          StdDraw.point(i, i);
          StdDraw.point(i, i*i);
          StdDraw.point(i, i*Math.log(i));

        }

        double sum = 0;
        int cnt = 0;

        while(!StdIn.isEmpty()){
          sum += StdIn.readDouble();
          cnt++;
        }
        double avg = sum / cnt;
        StdOut.printf("Average is %.2f \n", avg);
        
    
  }    
      
} 
