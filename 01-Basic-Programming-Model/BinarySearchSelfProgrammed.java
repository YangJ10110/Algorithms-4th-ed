
import java.util.Arrays;
import edu.princeton.cs.algs4.StdIn;
import edu.princeton.cs.algs4.StdOut;
import edu.princeton.cs.algs4.In;

public class BinarySearchSelfProgrammed{
  public static void main(String[] args){
        int[] whitelist = In.readInts(args[0]);

        Arrays.sort(whitelist);

        // read key; print if not in whitelist
        while (!StdIn.isEmpty()) {
            int key = StdIn.readInt();
            if (rank(key, whitelist) == -1)
                StdOut.println(key);
        }

    }
    
  static int rank(int key, int[] array){
      int lo = 0;
      int hi = array.length -1;

      while(lo <= hi){
       int mid = lo + (hi - lo)/2;
       System.out.println("Lo:" + lo);
       System.out.println("Hi:" + hi);
       System.out.println("Mid:" + mid);


       if (array[mid]>key){
          hi = mid-1;
        }else if(array[mid]<key){
            lo = mid+1;
          } else return mid;


        }
        
        return -1;

    }


  }
