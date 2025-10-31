package h3;

public class H3_main {

	public static void main(String[] args) {

		int max = 100;
		int fix = 90;
		int wartend = 40;

		boolean istVoll = false;

		while (fix < max && wartend > 0) {

			fix = fix + 1;
			
			wartend = wartend - 1;

		}
		
		if (fix==max) {
			
			istVoll=true;
			
		}
		else {
			
			istVoll=false;
			
		}

		//System.out.println("Maximale Teilnehmerzahl: " + max);
		//System.out.println("Fixplätze: " + fix);
		//System.out.println("Warteliste: " + wartend);
		//System.out.println("Die Gruppe ist voll. " + istVoll);
		
	}

}
