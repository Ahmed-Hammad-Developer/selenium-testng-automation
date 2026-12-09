package CoreJava;

import java.text.SimpleDateFormat;
import java.util.Date;

public class dataDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		// current date..current time
		Date d = new Date();
		System.out.println(d.toString());
		SimpleDateFormat sdf = new SimpleDateFormat("M/dd/yyyy");
		System.out.println(sdf.format(d));
		SimpleDateFormat sd = new SimpleDateFormat("M/dd/yyyy hh:mm:ss");
		System.out.println(sd.format(d));

	}

}
