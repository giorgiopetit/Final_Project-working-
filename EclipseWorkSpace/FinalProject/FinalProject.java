/**
 * 
 */
public class FinalProject {

	/**
	 * Runs the program.
	 *
	 * @param args command-line arguments (unused in the starter)
	 */
	public static void main(String[] args) {
		

	
	
	class Animal
		{
		
		private static final int DAYS_PER_WEEK = 7;
		private static final double MEDIUM_MIN = 20.0;
		private static final double LARGE_MIN = 50.0;
		private static final double EXTRA_LARGE_MIN = 100.0;
		
		
		private String name;
		private String species;
		private double weightPounds;
		private double dailyFoodCups;
		
		// Stores the data for one animal
		public Animal(String name, String species, double weightPounds, double dailyFoodCups)
		{
			this.name = name;
			this.species = species;
			this.weightPounds = weightPounds;
			this.dailyFoodCups = dailyFoodCups;
		}
		public String getName()
		{
			return name;
		}

		public String getSpecies()
		{
			return species;
		}
		public double getWeightPounds()
		{
			return weightPounds;
		}

		public double getDailyFoodCups()
		{
			return dailyFoodCups;
		}
		
		}//end of animal class
	}
}