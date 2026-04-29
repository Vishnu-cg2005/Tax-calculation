package project2.java;


import java.io.BufferedWriter;
import java.io.FileWriter;
import java.util.*;
import org.json.JSONArray;
import org.json.JSONObject;

class TaxData{
	Scanner scan = new Scanner(System.in);
	protected NewTax newtax = new NewTax();
	int[] salarylim = {5000, 10000, 50000, 100000, 500000};
	double[] slab = {0.0, 0.1, 0.2, 0.3, 0.4, 0.5};
	double HRApercentage = 50;
	double TApercentage = 10;
	double LIC = 15000;
	double NPS = 5000;
	
	public void setAdminHRA(double hrapercentage) {
		this.HRApercentage= hrapercentage;
	}
	public void setAdminTA(double tapercentage) { 
		this.TApercentage= tapercentage;
	}
	public void setAdminLIC(double LIC) {
		this.LIC = LIC;
	}
	public void setAdminNPS(double NPS) {
		this.NPS = NPS;
	}
	
}
class Taxcalculator extends TaxData{
	double rentpercent;
	double travelpercent;
	double netincome;
	double netexpense;
	double netinvestment;
	double taxableincome;
	double totaltax;
	double taxable;
	String opt;
	
	public void calculation(String name, double income, double actualrent, double actualtravel, double insurance, double pension ) {
		double basic = income;
		System.out.println("Do you want the new tax or old tax --->Enter[NEW or OLD]");
		opt = scan.nextLine();
		if(opt.equals("NEW")) {
			taxable = newtax.newtaxable(income);
			System.out.println("This is the new tax :" +taxable);
			return;
		}
		rentpercent= (HRApercentage/100)*basic;
		travelpercent= (TApercentage/100)*basic;
        double netHRA= Math.min(rentpercent, actualrent);
        double netTA = Math.min(travelpercent, actualtravel);
		netincome = basic + netHRA + netTA;
		netexpense = actualrent + actualtravel;
		System.out.println(".......Salary Breakdowm......");
		System.out.println("__INCOME__");
		System.out.printf("Basic Salary   :%.2f \n" ,basic);
		System.out.printf("House Rent Allowance(HRA)  :%.2f \n" ,rentpercent);
		System.out.printf("Travel Allowance(TA)  :%.2f \n" ,travelpercent);
		System.out.printf("Net Income  :%.2f \n",netincome);
		System.out.println("__EXPENSES__");
		System.out.printf("Actual Rent  :%.2f \n" ,actualrent);
		System.out.printf("Actual travel  :%.2f \n" ,actualtravel);
		System.out.printf("Net Expense  :%.2f \n" ,netexpense);
		netinvestment = 0;
		if(insurance<=LIC && pension<=NPS) {
			netinvestment = insurance + pension;
			System.out.println("__Investment__");
			System.out.printf("Life Insurance(LIC)  :%.2f \n" ,insurance);
			System.out.printf("Pension Scheme(NPS)  :%.2f \n" ,pension);
			System.out.printf("Net Investment  :%.2f \n" ,netinvestment);
		}
		else {
			System.out.println("your limit was reached in [LIC and NPS] sorry");
		}
		taxableincome = netincome - netexpense - netinvestment;
		System.out.println("_______________________ ");
		System.out.printf("Final Taxable Income  :%.2f \n" ,taxableincome);
		System.out.println("________________________");
		totaltax = totaltaxable(taxableincome);
		System.out.println("________________________");
		System.out.println("Final--> Total Tax is  :" +totaltax);
	}
	public double totaltaxable(double taxincome) {
		double tax= 0;
		int lower= 0;
		for (int i = 0; i < salarylim.length; i++) {
			int upper = salarylim[i];
			if(taxincome>upper) {
				double slabamount = upper-lower;
				double slabtax = slabamount * slab[i];
				tax+=slabtax;
				System.out.printf("slab %d : ₹%d - ₹%d @ %.0f%% --> %.2f \n " , i+1 , lower+1 , upper , slab[i]*100 , slabtax  );
				lower= upper;  
			}
			else { 
				double slabamount = taxincome-lower;
				double slabtax = slabamount * slab[i];
				tax+=slabtax;
				System.out.printf("slab %d : ₹%d - ₹%d @ %.0f%% --> %.2f \n " , i+1 , lower+1 , upper , slab[i]*100 , slabtax  );
				break;
			}
			
		}
		if(taxincome>salarylim[salarylim.length-1]) {
			double slabamount = taxincome-lower;
			double slabtax = slabamount * slab[slab.length-1];
			tax+=slabtax;
			System.out.printf("slab 5 : ₹%d - ₹%.0f @ %.0f%% --> %.2f\n  " , salarylim[salarylim.length-1]+1, taxincome, slab[slab.length-1]*100, slabtax );
		}
		
		return tax;
	}
	
}
class TaxAdmin extends TaxData{
	String Admin_pass = "ADMIN123";
	public void adminsetup(){
		System.out.println("Enter your ADMIN password");
		String pass = scan.nextLine();
		if(pass.equals(Admin_pass)) {
			System.out.println("NEW TAX or OLD TAX-->Enter [NEW OR OLD]");
			String op= scan.nextLine();
			if(op.equals("NEW")) {
				newSlarySlab();	
				return;
			}
			while(true) {
				System.out.println("ADMIN MENU → 1) Edit Salary Lim and Slabs   2) Edit Expenses  3) Edit Investment  4)Back :");
				String opt = scan.nextLine();
	            switch (opt) {
	                case "1": {
	                	SalarySlab();
	                	break;
	                }
	                case "2": {
	                	Expenses();
	                	break;
	                }
	                case "3": {
	                	Investment();
	                	 break;
	                }
	                case "4":{
	                	return;
	                }
	                default : {
	                	System.out.println("Invalid option. Try again.");
	                }
	            }
			}
		}
	}
	public void newSlarySlab() {
        int start= 0;
        int end = 0;
        int change = 0;
        int after = 0;
        System.out.println("This is your old updated new Salary lim");
        for(int i = 0; i<newtax.newlim.length; i++){
            end = newtax.newlim[i];
            System.out.printf("%d --> %d from %.0f%% \n", start, end, newtax.slab2[i]*100);
            start = end + 1;
        }
        for(int i =0; i<newtax.newlim.length; i++){
            after = newtax.newlim[i];
            System.out.printf("change the Salary limit [%d-->%d] ---(YES or NO)" ,change, after);
            String option4 = scan.nextLine();
            if(option4.equals("YES")){
                System.out.printf("change limit [limit-->%d] is", after);
                int newlimit1 = scan.nextInt();
                scan.nextLine();
                newtax.newlim[i] = newlimit1;
            }
            else{
                System.out.println("Thank you for your conformation");
            }
        }
        System.out.println("updated salary limit is :");
        for(int i = 0; i<salarylim.length; i++){
            System.out.printf("%d --> %d from %.0f%% \n", i+1, newtax.newlim[i], newtax.slab2[i]*100);
        }
		System.out.println("This is your old update NEW SLAB value");
		for (int i = 0; i <newtax.slab2.length; i++) {
			System.out.printf("slab %d --> %.0f%% \n" ,i+1,newtax.slab2[i]*100);
		}
		for (int i = 0; i <newtax.slab2.length; i++) {
			System.out.printf("\n change the [SLAB->%d] (YES OR NO)" , i+1);
			String a = scan.nextLine();
			if(a.equals("YES")) {
				System.out.printf("Enter the rate of [SLAB->%d]" ,i+1);
				int slabrate = scan.nextInt();
				scan.nextLine();
				newtax.slab2[i]= slabrate/100.0;
			}
			else {
				System.out.println("Thank you for your conformation");

			}
		}
		System.out.println("SLAB rate was updated successfully...");
		System.out.println("This is your Updated NEW SLAB value");
		for (int i = 0; i <newtax.slab2.length; i++) {
			System.out.printf("slab %d --> %.0f%% \n" ,i+1, newtax.slab2[i]*100);
		}
	}
	public void SalarySlab() {
        int start= 0;
        int end = 0;
        int change = 0;
        int after = 0;
        System.out.println("This is your old Salary lim");
        for(int i = 0; i<salarylim.length; i++){
            end= salarylim[i];
            System.out.printf("%d --> %d from %.0f%% \n", start, end, slab[i]*100);
            start = end + 1;
        }
        
        for(int i =0; i<salarylim.length; i++){
            after= salarylim[i];
            System.out.printf("change the Salary limit [%d-->%d] ---(YES or NO)", change ,after);
            String option4 = scan.nextLine();
            if(option4.equals("YES")){
                System.out.printf("change limit [limit-->%d] is", after);
                int newlimit = scan.nextInt();
                scan.nextLine();
                salarylim[i] = newlimit;
            }
            else{
                System.out.println("Thank you for your conformation");
            }
        }
        System.out.println("updated salary limit is :");
        for(int i = 0; i<salarylim.length; i++){
            System.out.printf("%d --> %d from %.0f%% \n", i+1, salarylim[i], slab[i]*100);
        }

		System.out.println("This is your old SLAB value");
		for (int i = 0; i <slab.length; i++) {
			System.out.printf("slab %d --> %.0f%% \n" ,i+1, slab[i]*100);
		}
		for (int i = 0; i <slab.length; i++) {
			System.out.printf("\n change the [SLAB->%d] (YES OR NO)" , i+1);
			String a = scan.nextLine();
			if(a.equals("YES")) {
				System.out.printf("Enter the rate of [SLAB->%d]" ,i+1);
				int slabrate = scan.nextInt();
				scan.nextLine();
				slab[i]= slabrate/100.0;
			}
			else {
				System.out.println("Thank you for your conformation");

			}
		}
		System.out.println("Salary and SLAB rate was updated successfully...");
	}
	public void Expenses() {
		System.out.println("Default Old Alloeance  :");
		System.out.printf("House Rent Allowance[HRA]  : %.0f%% \n" ,HRApercentage);
		System.out.printf("Travel Allowance[TA]  :%.0f%% \n" ,TApercentage);
		while(true) {
			System.out.println("Change the [HRA] YRS or NO  :");
			String option = scan.nextLine();
			if(option.equals("YES")) {
				System.out.println("new % of HRA is :");
				double new1 = scan.nextDouble();
				scan.nextLine();
				setAdminHRA(new1);
				
			}
			System.out.println("Change the [TA] YRS or NO  :");
			String option1 = scan.nextLine();
			if(option1.equals("YES")) {
				System.out.println("new % of TA is :");
				double new2 = scan.nextDouble();
				scan.nextLine();
				setAdminTA(new2);
			}
			return;
		}
	}
	public void Investment() {
		System.out.println("Default Old Investment Limit :");
		System.out.println("Limit Of Life Insurance :" +LIC);
		System.out.println("Limi Of Pension Schemes :" +NPS);
		while(true) {
			System.out.println("change Limit of LIC : YES or NO :");
			String option2 = scan.nextLine();
			if(option2.equals("YES")) {
				System.out.println("New Limit Of LIC :");
				double new3 = scan.nextDouble();
				scan.nextLine();
				setAdminLIC(new3);
			}
			System.out.println("change Limit of NPS : YES or NO :");
			String option3 = scan.nextLine();
			if(option3.equals("YES")) {
				System.out.println("New Limit Of NPS :");
				double new4 = scan.nextDouble();
				scan.nextLine();
				setAdminNPS(new4);
				
			}
			return;
		}
	}
}
class TaxUser extends Taxcalculator{
	String User_pass = "USER123";
	String name;
	double income;
	double actualrent;
	double actualtravel;
	double insurance;
	double pension;
	public void usersetup() {
		while(true) {
			System.out.println("Enter your USER password");
			String pass1 = scan.nextLine();
			if(pass1.equals(User_pass)) {
				System.out.println("Enter the User Name  :");
				name = scan.nextLine();
				System.out.println("Enter your Basic Income  :");
				income = scan.nextDouble();
				System.out.println("Enter the Actual Rent  :");
				actualrent = scan.nextDouble();
				System.out.println("Enter the Actual Travel  :");
				actualtravel = scan.nextDouble();
				System.out.println("Enter the life insurance");
				insurance = scan.nextDouble();
				System.out.println("Enter the pension schemes");
				pension = scan.nextDouble();
				scan.nextLine();
				calculation(name, income, actualrent, actualtravel, insurance, pension);
			}
			return;
		}
	}
}

class json extends TaxUser{
	
	JSONArray jsonarray = new JSONArray();
	JSONObject jsonobject = new JSONObject();
	public void transform() {
		if(opt.equals("OLD")) {
			jsonobject.put("NAME", name);
			jsonobject.put("BASIC INCOME", income);
			jsonobject.put("ACTUAL RENT", actualrent);
			jsonobject.put("ACTUAL TRAVEL", actualtravel );
			jsonobject.put("LIFE INSURANCE [LIC]", insurance );
			jsonobject.put("PENSION SCHEME [NPS]", pension );
			jsonobject.put("HRA", rentpercent);
			jsonobject.put("TA", travelpercent);
			jsonobject.put("NET INCOME", netincome);
			jsonobject.put("NET EXPENSE", netexpense);
			jsonobject.put("NET INVERSTMENT", netinvestment);
			jsonobject.put("TAXABLE INCOME", taxableincome);
			jsonobject.put("TOTAL TAX", totaltax);
			jsonarray.put(jsonobject);
			System.out.println(jsonarray);
			try {
				FileWriter fw = new FileWriter("taxcalculationold.txt");
				BufferedWriter bw = new BufferedWriter(fw);
				bw.write(jsonarray.toString(4));
				bw.close();
			}
			catch (Exception e) {
				e.printStackTrace();
			}
		}
		else if(opt.equals("NEW")) {
			jsonobject.put("NAME", name);
			jsonobject.put("BASIC INCOME", income);
			jsonobject.put("TAX", taxable);
			jsonarray.put(jsonobject);
			System.out.println(jsonarray);
			try {
				FileWriter fw = new FileWriter("taxcalculationnew.txt");
				BufferedWriter bw = new BufferedWriter(fw);
				bw.write(jsonarray.toString(4));
				bw.close();
			}
			catch (Exception e) {
				e.printStackTrace();
			}
		}
		else {
			System.out.println("ok done");
		}
	}
}
public class TAXCalculationApp {
	public static void main(String[] args) {
		Scanner scan1 = new Scanner(System.in);
		json json = new json();
		TaxAdmin obj2 = new TaxAdmin();
		System.out.println("_____TAX CALCULATION APP_____");
		while(true) {
			System.out.println("Login as [ADMIN or USER or EXIT]  :");
			String login = scan1.nextLine();
			switch(login)
			{
				case "ADMIN":{
					obj2.adminsetup();
					continue;
				}
				case "USER":{
					json.usersetup();
					continue;
				}
				case "EXIT":{
					System.out.println("process exit");
					System.out.println("transformation of [JSON] -->YES or NO ");
					String option= scan1.nextLine();
					if(option.equals("YES")) {
						json.transform();
					}
					return;
				}
				default :{
					System.out.println("Invalid Choice");
				}
			}
		}
	}
}
