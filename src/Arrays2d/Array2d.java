package Arrays2d;

import java.util.Arrays;
import java.util.Scanner;


public class Array2d {

	public static void main(String[] args) {
		int[]a=new int[] {1,2};
		Arrays.sort(a);
		for(int i:a) 
			System.out.print(i+" ");			
				System.out.println();
        int[]b=new int[] {1,2};
        System.out.println(Arrays.equals(a,b));
        Arrays.fill(a, 2);
        for(int i:a)
        	System.out.print(i+" ");
            System.out.println();
            int cpy[]=Arrays.copyOf(a, 4);
            for(int i:cpy)
            System.out.print(i+" ");
            System.out.println();
            System.out.println(Arrays.toString(b));
            

           
            }

}
