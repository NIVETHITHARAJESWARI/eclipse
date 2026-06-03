package demo1;

public class problems {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		/*
		//perfect number 
		int n=6;
		int sum=0;
		for(int i=1;i<n;i++) {
			if( n%i==0) {
				 sum+=i;
				}
		}
if(sum==n) {
		System.out.println("It is a perfect number");	}
else {
	System.out.println("it is not ");}


//buzz number
int num=27;
if(num%7==0||num%10==7) {
	System.out.println("It is a buzz number");}
else {
	System.out.println("It is not a buzz number");
}
//for loop
for(int i=1;i<=50;i++) {
	if(i%7==0||i%10==7) {
		System.out.println(i);
	}
	
	}*/ 
//Armstrong number 
int value=153;
int temp=value;
int add=0;
int count=0;
int rev=0;
while(temp!=0) {
	int dig=temp%10;
	count++;
	System.out.println(count);
	temp/=10;
}
temp=value;
while(temp>0) {
	int dig=temp%10;
	rev=rev*10+dig;
	add+=Math.pow(dig,count); 
	temp/=10;
}
System.out.println(add);
if(value==add) {
	System.out.println("It is a armstrong number");}

	
else {
		System.out.println("it is not");
	/*	}

//prime number check
int pn=23;
boolean bool=true;
for(int i=2;i<pn;i++) {
	if(pn%i==0) {
		bool=false;
		break;
	}}
if(bool) {
	System.out.println("it is  aprime number");
}
else {
	System.out.println("it is not");
}

//prime number check best solution
int pvn=23;
boolean boolea=true;
for(int i=2;i<=Math.sqrt(pvn);i++) {
	if(pn%i==0) {
		bool=false;
		break;
	}}
if(boolea) {
	System.out.println("it is  aprime number");
}
else {
	System.out.println("it is not");
}

	*/

	}
	}}


