// WordBMJ.java				Author: Brandon Johnson
// This class will be used to keep track of the information about a single
// word within the model. This includes the text of the word as a String, an 
// array of the Transitions coming out of that word, and the (x,y) position
// this word has been assigned within the visualization.

import java.util.Random;

public class WordBMJ
{
	private String text; // the text that this object represents as a String
	
	private Transition[] transitionArray; // an array of the potential 
	// next words that could occur after this word. The array is an array of
	// Transition objects.
	
	private double x; // x location of the WordBMJ object as a double
	
	private double y; // y location of the WordBMJ object as a double
	
	
	// constructor, returns nothing. sets up the text of the object. Uses the 
	// amount of next words to decide the length of the transitions array. 
	// a for loop then goes through the two other arrays and sets each 
	// transition word and probability to an index of the transition array.
	// The x and y positions are set to random numbers as they are changed 
	// in LanguageModelBMJ file
	public WordBMJ(String textWord, int nextText, String[] trArray, 
	double[] pArray)
	{
		text = textWord;
		
		transitionArray = new Transition[nextText];
		
		for(int i=0; i<nextText; i++)
		{
			transitionArray[i] = new Transition(trArray[i], pArray[i]);
		}
		
		
		x = 220; // set to "random" value
		y = 220; // set to "random" value
	}
	
	
	// get and return the text/word the object represents as a string
	public String getText()
	{
		return text;
	}
	
	
	// get and return the x location as a double 
	public double getX()
	{
		return x;
	}
	
	
	// get and return the y location as a double 
	public double getY()
	{
		return y;
	}
	
	
	// set the position for x and y of the WordBMJ object. return nothing
	public void setPosition(double xPos, double yPos)
	{
		x = xPos;
		y = yPos;
	}
	
	
	// returns a string. generates a random number from 0.0 to 1.0 and loops
	// through the next words in this object until either the loop has gone 
	// through all of the next words or the chosen word is found. this is 
	// done when the random probability is in between the probabilities 
	// given for p1 and p2. p1 starts at 0 and is then set to p2.
	// p2 starts at the first probability in the array. It is then updated to 
	// be its current value plus the next probability in the transition array
	// with a max of 1.0. 
	//
	// For example, say we are in the hubTransitions file. p1 will be set to 0
	// and p2 will be set to 0.2. The next time through the while loop, p1 will 
	// be set to p2's current value of 0.2, and p2 will be set to itself plus 
	// the next probability, or 0.2+0.2=0.4. This will allow every word to have 
	// a chance of being selected that is equal to the number next to it in 
	// the file.
	public String chooseNext()
	{
		Random gen = new Random();
		double ranProb = gen.nextDouble();
		String chosenWord = "";
		
		double p1 = 0;
		double p2 = transitionArray[0].getProbability();
		
		int count = 0;
		
		int lenT = transitionArray.length;
		
		while(count != lenT && chosenWord.equalsIgnoreCase(""))
		{
			
			if(ranProb >= p1 && ranProb <= p2)
			{
				chosenWord = transitionArray[count].getTo();
				count += 1;
				
			} else {
				count += 1;
				double probOther = transitionArray[count].getProbability();
				
				p1 = p2;
				p2 = Math.min(1.0, probOther + p2);
				
			}
		}
		
		
		return chosenWord; //some string
	}
	
	
	// returns a boolean, takes a string as an argument. has a boolean that is 
	// initially set to false, but will be set to true if the string argument 
	// is found in this word object's transition array.
	public boolean hasTransitionTo(String argumentT)
	{
		boolean tOrF = false;
		
		for(int i=0; i<transitionArray.length; i++)
		{
			String tString = transitionArray[i].getTo();
			if(tString.equalsIgnoreCase(argumentT))
			{
				tOrF = true;
			}
		}
		
		return tOrF;
	}
	
	
	// takes in an integer index and checks that index of the probabilities
	// array. returns that index as a double
	public double getProb(int indexP)
	{
		double probTemp = transitionArray[indexP].getProbability();
		return probTemp;
	}
	
	
	// get and return the length of the transition array, or the amount of 
	// possible next words after this word, as an int.
	public int getNext()
	{
		int lenT = transitionArray.length;
		return lenT;
	}
	
	
	// takes a string and sets up some basic text before looping through the 
	// transition array and adding all of the words and probabilities to the 
	// initial string. return that string after removing the last two 
	// characters for formatting.
	public String describe()
	{
		int len = transitionArray.length;
		
		String desc = "Selected word: " + text + " \n" + len 
			+ " possible next words: ";
		
		for(int i=0; i<len; i++)
		{
			desc = desc.concat(transitionArray[i].getTo());
			desc = desc.concat(" (" + transitionArray[i].getProbability() 
				+ "), ");
		}
		
		desc = desc.substring(0, desc.length() - 2);
		
		return desc;
	}
	
	
	// tostring, returns a string. prints the word and count of possible next 
	// words
	public String toString()
	{
		int lenT = transitionArray.length;
		
		return("The word is " + text + " and there are " + lenT 
			+ " possible next words.");
	}



}