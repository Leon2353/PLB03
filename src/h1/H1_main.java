package h1;

public class H1_main {

	public static void main(String[] args) {

		double guthaben = -1000;
		double monEingang = 1000;
		double betragGuthaben = 0;

		int rating = 1;

		boolean warnhinweis = false;
		boolean negativ = false;

		if (guthaben < 0) {

			negativ = true;
			betragGuthaben = guthaben * (-1);

			if (monEingang >= betragGuthaben) {

				rating = rating + 1;

			} 
			else {

				rating = rating - 1;

			}

		} else if (guthaben > 0) {

			rating = rating + 3;

		} else {

			rating = rating + 2;

		}
		
		if (rating<0) {
			
			warnhinweis=true;
			
		}
		
		//System.out.println("Rating: " + rating);
		//System.out.println("Warnhinweis: " + warnhinweis);
		//System.out.println("Negatives Guthaben: " + negativ);

	}

}
