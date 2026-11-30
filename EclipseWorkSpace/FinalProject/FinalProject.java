/**
 * 
 */
import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.Scanner;
public class FinalProject {

	/**
	 * Runs the program.
	 *
	 * @param args command-line arguments (unused in the starter)
	 */
	public static void main(String[] args) {
		
		displayProgramSummary();
	
		// TEST 1 
				String fileName = "rescue1.txt";
				try
				{
					RescueCenter rescue = new RescueCenter("Happy Tails Rescue", 5);
					System.out.println("\nReading file: " + fileName);
					rescueSetUp(fileName, rescue);
					runAnalysis(rescue);
					System.out.println("\nEnding Analysis for: " + rescue.getRescueName());
					System.out.println("\n");
				} catch (FileNotFoundException exception)
				{
					System.out.println("Error: Unable to find file " + fileName);
				}
				

	}// end of main 
//end of final class
public static void rescueSetUp(String fileName, RescueCenter rescue) throws FileNotFoundException
{
	File inputFile = new File(fileName);
	Scanner fileScanner = new Scanner(inputFile);

	while (fileScanner.hasNext())
	{
		// Add code to read the values from the file
		// Implement using lecture and Dealership Example
		String name = fileScanner.next();
		String species = fileScanner.next();
		double weight = fileScanner.nextDouble();
		double dailyFoodAmount = fileScanner.nextDouble();

		Animal animal = new Animal(name, species, weight, dailyFoodAmount);
		rescue.addAnimal(animal);
	}

	fileScanner.close();
} // end of rescueSetUp
//================= ANALYSIS =================
	public static void runAnalysis(RescueCenter rescue) throws FileNotFoundException
	{
		rescue.displayAnimalResults();

		System.out.println("\n========== " + rescue.getRescueName() + " Food Analysis ==========");
		System.out.println("Total number of animals: " + rescue.getAnimalCount());
		System.out.printf("Total weekly food required: %.2f cups%n", rescue.calculateTotalWeeklyFood());

		double average = rescue.calculateAverageDailyFood();
		System.out.printf("Average daily food amount: %.2f cups%n", average);
		rescue.displayAnimalsAtOrAboveAverageDailyFood(average);
		System.out.println("========================================");

		String outputFileName = rescue.getRescueName().replace(" ", "") + ".txt";
		rescue.writeAnimalsToFile(outputFileName);
	} // end of runAnalysis

	// ================= DISPLAY =================
	public static void displayProgramSummary()
	{
		System.out.println("**************************************");
		System.out.println("Animal Rescue Center Analysis");
		System.out.println("**************************************");
		System.out.println("Reads animal information from a text file");
		System.out.println("Displays each animal's weight category and weekly food");
		System.out.println("Calculates average daily and total weekly food");
		System.out.println("Writes rescue information and analysis to a file");
	} // end of displayProgramSummary
}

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
public String getWeightCategory()
{
	String category;

	if (weightPounds < MEDIUM_MIN)
	{
		category = "Small";
	}
	else if (weightPounds < LARGE_MIN)
	{
		category = "Medium";
	}
	else if (weightPounds < EXTRA_LARGE_MIN)
	{
		category = "Large";
	}
	else
	{
		category = "Extra Large";
	}
	return category;
}
// Weekly food = daily food * 7 days
public double getWeeklyFoodAmount()
{
	return dailyFoodCups * DAYS_PER_WEEK;
}
}//end of animal class


class RescueCenter
{
	// Small allowance so decimal rounding never hides an animal equal to the average
		private static final double TOLERANCE = 0.000001;

		private String rescueName;
		private int maxAnimals;
		private Animal[] animals;
		private int animalCount;
		
		// Sets the rescue name and capacity, and starts with no animals
		public RescueCenter(String rescueName, int maxAnimals)
		{
			this.rescueName = rescueName;
			this.maxAnimals = maxAnimals;
			animals = new Animal[maxAnimals];
			animalCount = 0;
		}
		public String getRescueName()
		{
			return rescueName;
		}

		public int getMaxAnimals()
		{
			return maxAnimals;
		}

		public int getAnimalCount()
		{
			return animalCount;
		}
		// Adds an animal if there is room; prints a message and returns false if full
		public boolean addAnimal(Animal animal)
		{
			boolean added = false;

			if (animalCount < maxAnimals)
			{
				animals[animalCount] = animal;
				animalCount++;
				added = true;
			}
			else
			{
				System.out.println(rescueName + " is full. Can't add " + animal.getName());
			}
			return added;
		}

		// Returns the animal at the index, or null if the index is not valid
		public Animal getAnimalAt(int index)
		{
			Animal found = null;

			if (index >= 0 && index < animalCount)
			{
				found = animals[index];
			}
			return found;
		}

		// Adds up the weekly food of every animal in the rescue
		public double calculateTotalWeeklyFood()
		{
			double total = 0;

			for (int index = 0; index < animalCount; index++)
			{
				total += animals[index].getWeeklyFoodAmount();
			}
			return total;
		}
		// Average daily food = total daily food / number of animals (0 if empty)
		public double calculateAverageDailyFood()
		{
			double total = 0;
			double average = 0;

			if (animalCount > 0)
			{
				for (int index = 0; index < animalCount; index++)
				{
					total += animals[index].getDailyFoodCups();
				}
				average = total / animalCount;
			}
			return average;
		}
		
		// Shows the rescue info and every animal on the console
		public void displayAnimalResults()
		{
			PrintWriter console = new PrintWriter(System.out, true);

			System.out.println();
			writeAnimalResults(console);
		}
		// Shows the animals that eat at or above the average on the console
		public void displayAnimalsAtOrAboveAverageDailyFood(double average)
		{
			PrintWriter console = new PrintWriter(System.out, true);

			writeAnimalsAtOrAbove(console, average);
		}
		// Writes the animal details and food analysis to a text file
		public void writeAnimalsToFile(String outputFileName) throws FileNotFoundException
		{
			PrintWriter fileOutput = new PrintWriter(outputFileName);
			double average = calculateAverageDailyFood();

			writeAnimalResults(fileOutput);

			fileOutput.println("========== " + rescueName + " Food Analysis ==========");
			fileOutput.println("Total number of animals: " + animalCount);
			fileOutput.printf("Total weekly food required: %.2f cups%n", calculateTotalWeeklyFood());
			fileOutput.printf("Average daily food amount: %.2f cups%n", average);
			writeAnimalsAtOrAbove(fileOutput, average);
			fileOutput.println("========================================");
			fileOutput.close();

			System.out.println("Results written to file: " + new File(outputFileName).getAbsolutePath());
		}
		// One copy of the animal report layout, used for the console AND the file (DRY)
		private void writeAnimalResults(PrintWriter output)
		{
			output.println("========== Animal " + rescueName + " Summary ==========");
			output.println("Rescue Name: " + rescueName);
			output.println("Maximum number of animals: " + maxAnimals);
			output.println("Current number of animals: " + animalCount);
			output.println();

			for (int index = 0; index < animalCount; index++)
			{
				Animal animal = animals[index];

				output.println("Name: " + animal.getName());
				output.println("Species: " + animal.getSpecies());
				output.printf("Weight: %.1f lbs%n", animal.getWeightPounds());
				output.println("Weight Category: " + animal.getWeightCategory());
				output.printf("Daily food amount: %.2f cups%n", animal.getDailyFoodCups());
				output.printf("Weekly food amount: %.2f cups%n", animal.getWeeklyFoodAmount());
				output.println("----------------------------------------");
			}
		}
		// One copy of the above-average list, used for the console AND the file (DRY)
		private void writeAnimalsAtOrAbove(PrintWriter output, double average)
		{
			output.println("Animals at or above the average daily food amount:");

			for (int index = 0; index < animalCount; index++)
			{
				if (animals[index].getDailyFoodCups() >= average - TOLERANCE)
				{
					output.printf("%s: %.2f cups%n", animals[index].getName(),
							animals[index].getDailyFoodCups());
				}
			}
		
	}
}//end of rescue center
