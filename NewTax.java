package project2.java;

public class NewTax {
	 public	int newlim[] = {300000, 700000, 1000000, 1200000, 1500000};
	 public double slab2[ ] = {0.0, 0.05, 0.1, 0.15, 0.2, 0.3};
	 
		
	
	public double newtaxable(double taxincome) {
		double tax= 0;
		int lower= 0;
		for (int i = 0; i < newlim.length; i++) {
			int upper = newlim[i];
			if(taxincome>upper) {
				double slabamount = upper-lower;
				double slabtax = slabamount * slab2[i];
				tax+=slabtax;
				System.out.printf("slab %d : ₹%d - ₹%d @ %.0f%% --> %.2f \n " , i+1 , lower+1 , upper , slab2[i]*100 , slabtax  );
				lower= upper;  
			}
			else { 
				double slabamount = taxincome-lower;
				double slabtax = slabamount * slab2[i];
				tax+=slabtax;
				System.out.printf("slab %d : ₹%d - ₹%d @ %.0f%% --> %.2f \n " , i+1 , lower+1 , upper , slab2[i]*100 , slabtax  );
				break;
			}
			
		}
		if(taxincome>newlim[newlim.length-1]) {
			double slabamount = taxincome-lower;
			double slabtax = slabamount * slab2[slab2.length-1];
			tax+=slabtax;
			System.out.printf("slab 5 : ₹%d - ₹%.0f @ %.0f%% --> %.2f\n  " , newlim[newlim.length-1]+1, taxincome, slab2[slab2.length-1]*100, slabtax );
		}
		
		return tax;
	}
	public static void main(String[] args) {
		
	}
}
