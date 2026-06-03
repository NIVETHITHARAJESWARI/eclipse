package demo.inheritance;

public class Train extends Transport{
	void trainType() {
		System.out.println("Train type:Express Train.");
		super.startJourney();}}