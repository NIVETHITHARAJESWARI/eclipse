package demo1;

public class loop {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//factorial
		long fact=1;
		for(int i=1;i<=10;++i) {
			fact=fact*i;
			
		}
		System.out.println(fact);
		//for loop
		for(int i=0;i<=10;i++) {
			System.out.println("Hi");
		}
		//decrement
		int n=5;
		while(n>0) {
			System.out.println(n);
			n--;
		}
		//printeven
		int m=10;
		while(m>0) {
			if (m%2==0) {
				System.out.println(m);
			
			}
		 -- m;
		}
		//print yes for do while
		int l=4;
		do {
			System.out.println("yes");
			}
		while(l>=5);
		//even for do while
		int g=11;
		do {
			if(g%2==0) {
			System.out.println(g);}
			g--;}
		while(g>1);
		
		
		int s=9474;
		int c=0;
		while(s!=0) {
			s/=10;
			c++;
			
		}
		System.out.println("the count is:"+c);
		//homework
		for(int i=10;i>=1;--i) {
		   int y=i*2;
			System.out.println(i+"*2="+y);
			}
		int num = 121;
		int rev = 0;
		int temp = num;

		// Reverse the number
		while (temp != 0) {
		    int digit = temp % 10;
		    rev = rev * 10 + digit;
		    temp = temp / 10;
		}

		// Check palindrome
		if (num == rev) {
		    System.out.println("it is a palindrome");
		} else {
		    System.out.println("it is not");
		}

		
		//do while 
		int j=0;
		do {
			if(j%2!=0) {
				System.out.println("0dd value is"+j);
				}
			
			j++;
			}
	
			while(j<=10);
		
		}

	
	}
	
	
	



