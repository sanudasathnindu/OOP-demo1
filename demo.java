import java.time.*;
class Date{
	public final static int YEAR=0;
	public final static int MONTH=1;
	public final static int DAY=2;
	
	private int year;
	private int month;
	private int day; //day of month

    public Date(){
		this(1970,1,1);
	}
	public Date(int year, int month, int day){
		setDate(year,month,day);
	}
	public Date(Date date){
		this(date.year, date.month, date.day);		
	}
	public void setYear(int year){
		this.year=year;
	}
	public void setMonth(int month){
		this.month=month;
	}
	public void setDay(int day){
		this.day=day;
	}
	public int getYear(){
		return year;
	}
	public int getMonth(){
		return month;
	}
	public int getDay(){
		return day;
	}
	public void setDate(int year, int month, int day){
		setYear(year);//this.year=year;	
		setMonth(month);
		setDay(day);
	}
	public void printDate(){
		System.out.println(year+"-"+month+"-"+day);	
	}
	public void set(Date date){
		//setDate(date.year, date.month, date.day);
		set(YEAR,date.year);
		set(MONTH,date.month);
		set(DAY,date.day);
	}
	public void set(int field, int value){
		switch(field){
			case YEAR	:year=value;break;
			case MONTH	:month=value;break;
			case DAY	:day=value;break;
			default	://Error Handling
		}
	}
	public static Date getDateInstance(){
		LocalDate dNow=LocalDate.now();
		Date date=new Date(dNow.getYear(),dNow.getMonth().getValue(),dNow.getDayOfMonth());
		return date;
	}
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
