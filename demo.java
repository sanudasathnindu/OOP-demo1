import java.time.*;
class Date{
	public final static int YEAR=0;
	public final static int MONTH=1;
	public final static int DAY=2;
	
	private int year;
	private int month;
	private int day; //day of month
}	

class Demo{
	public static void main(String args[]){
		Date d1=new Date();
		d1.printDate(); //0-0-0
		
		d1.set(Date.YEAR,2016); //set(int field, int value)
		d1.set(Date.MONTH,05);
		d1.set(Date.DAY,30);
		d1.printDate(); //2016-5-30
		
		Date d2=new Date(2016,1,31);
		d2.printDate(); //2016-1-31
		
		Date d3=new Date(d2);
		d3.printDate(); //2016-1-31
		
		Date d4=new Date();
		d4.set(d1);
		d4.printDate();
		
		Date d5=Date.getDateInstance();
		d5.printDate(); //2026-6-14
	}
}
