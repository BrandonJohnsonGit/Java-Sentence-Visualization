// LanguageModelBMJ				Authors: AMH + Brandon Johnson
// Implements a graphics application that processes a text file representing
// a Markov language model, displays the possible transitions between words,
// and simulates the generation of sentences following the model.

import javafx.application.Application;
import javafx.event.ActionEvent;
import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TextArea;
import javafx.scene.input.MouseEvent;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Line;
import javafx.scene.shape.Polygon;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.stage.Stage;
import java.io.File;
import java.io.IOException;
import java.util.Scanner;

public class LanguageModelBMJ extends Application {

    private WordBMJ[] words;		// collection of WordBMJ objects, one for each unique
									// word in the language model
    private WordBMJ currentWord;	// the current word is the most recent one added to a sentence
    private WordBMJ previousWord;	// word added to the sentence previous to the current one
    private EdgeBMJ[] edges;		// collection of EdgeBMJ objects for visually representing
									// all transitions in the model
	private Circle spotlight;		// circle to highlight the current word
    private Text sentence;			// Text object for displaying the sentence being generated
    private TextArea history;		// text box for displaying all generated sentences
    private Text selection;			// Text object for displaying the transitions associated
									// with a clicked word
	private final int WINDOW_WIDTH = 800;		// window width in pixels
	private final int WINDOW_HEIGHT = 600;	// window height in pixels

    public void start(Stage stage) throws IOException {

        // Choose which test file to use by leaving exactly one of these lines uncommented
        String filename = "smallTransitions.txt";
        // String filename = "loopTransitions.txt";
        // String filename = "skewedTransitions.txt";
        // String filename = "hubTransitions.txt";
        // String filename = "transitions.txt";
        // String filename = "scrambledTransitions.txt";

		
		// TODO: process the file to count the lines, get a dictionary of unique
		// words, and then instantiate and initialize the WordBMJ array
		
		int lineCount = 0; 
		
		Scanner fileScan = new Scanner(new File(filename));

		while(fileScan.hasNext())
		{
			fileScan.nextLine();
			lineCount += 1;
			System.out.println("The line count is " + lineCount);
		}
		
		int upperBound = lineCount * 2; // max amount of words that can exist.
		// needs to be * 2 as there are 2 columns of words
		
		// array of words, upper bound of max words
		String[] wordArray = new String[upperBound];
		
		for(int j=0; j<upperBound; j++)
		{
			wordArray[j] = "";
		}
		// i got an error when using equals ignorecase if wordArray started null
		
		int countU = 0; // unique count
		
		Scanner fileScan2 = new Scanner(new File(filename));
		
		while(fileScan2.hasNext())
		{	
			String wordOne = fileScan2.next();
			String wordTwo = fileScan2.next();
			String prob = fileScan2.next(); 
			
			boolean checkOne = false; // checks to see if words 1/2 in array
			boolean checkTwo = false;
			
			for(int i=0; i<upperBound; i++)
			{
				if(wordArray[i].equalsIgnoreCase(wordOne))
				{
					checkOne = true; // updates boolean
				}
				
				if(wordArray[i].equalsIgnoreCase(wordTwo))
				{
					checkTwo = true;
				}
			}
			
			if(!checkOne)
			{
				wordArray[countU] = wordOne;
				countU += 1; // if words are new unique count goes up
			}
			
			if(!checkTwo)
			{
				wordArray[countU] = wordTwo;
				countU += 1;
			}
			
		}
		
		System.out.println("Unique words: " + countU);
		
		for(int k=0; k<wordArray.length; k++)
		{
			System.out.println(wordArray[k]);
		}
		// print words just to check
		
		
		
		
		
		
		
		words = new WordBMJ[countU]; // use count of unique words in array
		
		for(int i=0; i<countU; i++)
		{
			
			// using the upper bound as the size
			String[] ar1 = new String[upperBound];
			double[] ar2 = new double[upperBound];
			
			int spotInArr = 0;
			
			Scanner fileScan3 = new Scanner(new File(filename));
			
			int transitionCount = 0;
			
			// looping through again but adding values to arrays
			while(fileScan3.hasNext())
			{
				String wordOne = fileScan3.next();
				String wordTwo = fileScan3.next();
				String prob = fileScan3.next(); 
				if(wordOne.equalsIgnoreCase(wordArray[i]))
				{
					ar1[spotInArr] = wordTwo;
					double probParse = Double.parseDouble(prob);
					ar2[spotInArr] = probParse;
					
					System.out.println(ar1[spotInArr] + "-" + ar2[spotInArr]);
					
					spotInArr += 1;
					
					transitionCount += 1;
					
				}

			}
			
			words[i] = new WordBMJ(wordArray[i], transitionCount, ar1, ar2);
			System.out.println(words[i]);
			
		}


		// Create root Group for collecting graphical objects
        Group root = new Group();

		// Uncomment the following code once your WordBMJ array is complete to compute
		// and set the position of each WordBMJ object within the visualization,
		// create the associated Text objects, and add them to the Group
		// It also sets an initial value for currentWord and initializes the
		// highlight circle to the location of that word
		// For this code to work, it must include the methods called on a WordBMJ object
		// as shown in this code. 
		
        double centerX = WINDOW_WIDTH / 2.0;
        double centerY = WINDOW_HEIGHT / 2.0;
        double radius = Math.min(WINDOW_WIDTH, WINDOW_HEIGHT) / 2.0 - 80;
        for (int i = 0; i < words.length; i++) {
            double angle = 2 * Math.PI * i / words.length - Math.PI / 2;
            words[i].setPosition(centerX + radius * Math.cos(angle),
									centerY + radius * Math.sin(angle));
        }

		for (int i = 0; i < words.length; i++) {
            Text label = new Text(words[i].getX(), words[i].getY(), words[i].getText());
            label.setFont(Font.font("System", FontWeight.BOLD, 16));
            root.getChildren().add(label);
        }

		currentWord = words[0];
        spotlight = new Circle(words[0].getX(), words[0].getY(), 30);
        spotlight.setFill(null);
        spotlight.setStroke(Color.YELLOW);
        spotlight.setStrokeWidth(4);
        root.getChildren().add(spotlight);


		// TODO: add code to draw the lines between WordBMJ objects connected by
		// transitions and include them in the root Group
		// NOTE: given a Line object, the toBack() method can be called on it to
		// have it fall behind other objects in the visualization
		
		int totalEdge = 0;
		
		for(int i=0; i<words.length; i++)
		{
			totalEdge += words[i].getNext();
			System.out.println(totalEdge);
		}
		
		edges = new EdgeBMJ[totalEdge];
		
		int edgeInd = 0;
		// way to know what index we are at when adding info to edges array 
		
	
		// first loop goes through each word, second goes through the 
		// count of transitions per word.
		for(int i=0; i<words.length; i++)
		{
			previousWord = words[i];
			
			int nextAmount = previousWord.getNext(); 
			// the amount of transition words that previousWord has
			
			int countWhile = 0;
			// this is a count that will be used to see where we are at 
			// in the word array. It is set to 0 out of the 2nd for loop as 
			// we have not checked for any transitions yet, so we still 
			// have to check all of the words in the array
			
			// it makes sure that we do not 
			// iterate over the same words multiple times. for example, if we 
			// find that the 3rd word in words[] is a transition, that is where 
			// the loop will start and it will not go over that word or the 
			// words before it again, as we know they have been checked
			
			
			// this for loop will run as many times as there are 
			// transition words in the previous word that we are currently on. 
			for(int transitionCount=0; transitionCount<nextAmount; transitionCount++)
			{
				
				int indexTemp = 0;
				// variable we use to save the count when we find a transition
				
				boolean ifIn = false;
				
				// loops through the words and checks to see if a 
				// string is equal to the potential transitions in the 
				// previous word. when it is, the index for current word 
				// is set equal to the count and the boolean is set to 
				// true to end the loop. the countWhile variable is not 
				// reset to 0 in this for loop so that the lines do not 
				// all go to the same word.
				while(!ifIn)
				{
					String forString = words[countWhile].getText();
					if(previousWord.hasTransitionTo(forString))
					{
						indexTemp = countWhile;
						ifIn = true;
					}
					countWhile += 1;
				}
				
				currentWord = words[indexTemp];
				
				// set up x and y for the words
				double gotXP = previousWord.getX();
				double gotYP = previousWord.getY();
				double gotXC = currentWord.getX();
				double gotYC = currentWord.getY();
				
				// make new line
				Line lineE = new Line();
				
				lineE.setStartX(gotXP);
				lineE.setStartY(gotYP);
				lineE.setEndX(gotXC);
				lineE.setEndY(gotYC);
				
				// add arrows
				Polygon head = arrowhead(lineE);
				
				root.getChildren().add(lineE);
				root.getChildren().add(head);
				
				edges[edgeInd] = new EdgeBMJ(previousWord, currentWord, lineE);
				edgeInd += 1;
				
			}
			
		}
	

        // Add the "Next word" button in the bottom-left corner
        Button nextButton = new Button("Next word");
        nextButton.setTranslateX(20);
        nextButton.setTranslateY(WINDOW_HEIGHT - 50);
        nextButton.setOnAction(this::nextAction);
        root.getChildren().add(nextButton);

        // Add the "Reset" button next to the "Next word" button
        Button resetButton = new Button("Reset");
        resetButton.setTranslateX(110);
        resetButton.setTranslateY(WINDOW_HEIGHT - 50);
        resetButton.setOnAction(this::resetAction);
        root.getChildren().add(resetButton);

        // Add the Text object for generated sentences
        sentence = new Text(20, 30, "");
        sentence.setFont(Font.font("System", FontWeight.BOLD, 16));
        sentence.setWrappingWidth(WINDOW_WIDTH - 40);
        root.getChildren().add(sentence);

		// Add the TextArea object for the sentence history
        history = new TextArea();
        history.setEditable(false);
        history.setWrapText(true);
        history.setPrefSize(150, 440);
        history.setTranslateX(20);
        history.setTranslateY(70);
        root.getChildren().add(history);

        // Add the Text object for descriptions of clicked words
		selection = new Text(210, WINDOW_HEIGHT - 50, "");
        selection.setFont(Font.font("System", FontWeight.BOLD, 16));
        selection.setWrappingWidth(WINDOW_WIDTH - 230);
        root.getChildren().add(selection);
		
		currentWord = words[0]; // set current word
		
		colorEdges(); // set initial color for edges 

        Scene scene = new Scene(root, WINDOW_WIDTH, WINDOW_HEIGHT);
        scene.setOnMouseClicked(this::windowClicked);

        stage.setTitle("Language Model Explorer");
        stage.setScene(scene);
        stage.show();
    }
	
	
	
	
	
	// The method that occurs after the "Next" button is pressed. The if 
	// statement checks to see if there are any words after this word. If there 
	// are, then a next word is chosen using the chooseNext method and that 
	// word, along with a space, are added to sentence's text. A for loop 
	// then goes through the word array to find that word's x and y to set the 
	// spotlight's center there. the previous word, current word, and colors 
	// are updated accordingly.
	//
	// if there are no words after this one, another if statement checks to 
	// see if a "STOP" has been added to the end of the sentence yet. if 
	// it has not, one is added. The sentence is then added to the history,
	// without the "STOP".

    private void nextAction(ActionEvent event) {
		// checks to see if the index in words has any transitions/next words
		String tempS = sentence.getText();
		
		if(currentWord.getNext() > 0)
		{
			String wordTemp = currentWord.chooseNext();
			tempS = tempS.concat(wordTemp);
			String space = " "; // space between each word
			tempS = tempS.concat(space);
			System.out.println(wordTemp);
			sentence.setText(tempS);
			
			// loop through words array to get the x and y of that word
			for(int i=0; i<words.length; i++)
			{
				String stringLoop = words[i].getText();
				// find where in the words array is the index of the word 
				// that we just randomly chose
				if(stringLoop.equalsIgnoreCase(wordTemp))
				{
					previousWord = currentWord;
					currentWord = words[i];
					spotlight.setCenterX(currentWord.getX());
					spotlight.setCenterY(currentWord.getY());
					// moves the spotlight/circle to the chosen word
					
					colorEdges();
				}
			}
			
		} else {
			
			String stopS = "STOP";
			String subStop = tempS.substring(tempS.length()-4, tempS.length());
			
			if(!subStop.equalsIgnoreCase(stopS))
			{
				String newLine = "\n"; // newline after each sentence
				String fullString = history.getText();
				fullString = fullString.concat(tempS);
				fullString = fullString.concat(newLine);
				history.setText(fullString);
				
				System.out.println(stopS);
				System.out.println(tempS);
				System.out.println();
				
				tempS = tempS.concat(stopS);
				sentence.setText(tempS);
				
			}
			
		}
		
		
		
		
    }
	
	
	
	
	
	// When the "Reset" button is clicked, the current word is set to the 
	// first word in the "words" array. the sentence's text is set to ""
	// and the spotlight is set back to the start. the colors are then 
	// updated accordingly

    private void resetAction(ActionEvent event) {
		currentWord = words[0];
		sentence.setText("");
		
		spotlight.setCenterX(words[0].getX());
		spotlight.setCenterY(words[0].getY());
		
		colorEdges();
    }
	
	
	
	
	
	
	// The radius is found using a getter method and a boolean is set. a for 
	// loop then loops through the "words" array. The distance is then checked 
	// between the click and the position of every "words" index. if the 
	// distance is less than the radius, it is then checked to see if this word 
	// has any transitions, or potential words after it. 
	//
	// If it does not, selection is set to "Terminal, no outgoing transitions.".
	// If it does, then selection is set to the String provided by the 
	// describe method. If the click is not close enough to any word, then 
	// selection is set to "".

    private void windowClicked(MouseEvent event) {
		System.out.println(event.getX() + " " + event.getY());
		
		final double RADIUS_C = spotlight.getRadius();
		// final as circle never grows/shrinks
		
		boolean wasClick = false;
		// boolean to check to see if the click is within a circle for 
		// the word
		
		for(int i=0; i<words.length; i++)
		{
			
			double x1 = words[i].getX();
			double y1 = words[i].getY();
			
			double x2 = event.getX();
			double y2 = event.getY();
			
			double xAbs = Math.abs(x1-x2);
			double yAbs = Math.abs(y1-y2);
			
			double squaredXY = Math.pow(xAbs, 2) + Math.pow(yAbs, 2);
			
			double distance = Math.sqrt(squaredXY);
			
			// check to see if the distance is less than the radius
			if(distance < RADIUS_C)
			{
				wasClick = true;
				
				String describeString = "";
				
				if(words[i].getNext() == 0)
				{
					describeString = "Terminal, no outgoing transitions.";
				} else {
					
					// the for loop goes through the words array
					for(int j=0; j<words.length; j++)
					{
						// this for loop goes through all of the words. because 
						// it is nested in the other for loop with i 
						// and in an if statement, it occurs when the index i 
						// is on a word where distance < radius. for the 
						// word where distance < radius, if any, we get 
						// all of its transitions and their positions and 
						// add them to selection with setText.
						
						if(words[i].hasTransitionTo(words[j].getText()))
						{
							describeString = words[i].describe();
						}
					}
					
				}
				
				selection.setText(describeString);
			}
		
		}
		
		if(!wasClick)
		{
			selection.setText("");
		}
		
    }
	
	
	
	
	// A for loop goes through the edges array. If the edge comes from the 
	// current word, it is set to red. if an edge comes from the previous 
	// word and goes to the current word, it is set to cyan. if neither 
	// of those descriptions match the edge, it is set to grey.
	
    private void colorEdges() {
		
		for(int i=0; i<edges.length; i++)
		{
			if(edges[i].getFrom() == currentWord)
			{
				edges[i].setColor(Color.RED);
			} else {

				if(edges[i].getTo() == currentWord && edges[i].getFrom() == previousWord)
				{
					edges[i].setColor(Color.CYAN);
				} else {
					edges[i].setColor(Color.GREY);
				}
			}
			
		}
    }

	// A local method to this class that can be called as follows and returns a
	// Polygon object shaped as a small triangle whose tip is at the end of the line
	// provided as an argument
	// Example method call: Polygon head = arrowhead(line);
    private static Polygon arrowhead(Line line) {
        double length = 12;
        double spread = 0.45;
        double tipX = line.getEndX();
        double tipY = line.getEndY();
        double angle = Math.atan2(tipY - line.getStartY(), tipX - line.getStartX());
        return new Polygon(tipX, tipY,
                tipX - length * Math.cos(angle - spread), tipY - length * Math.sin(angle - spread),
                tipX - length * Math.cos(angle + spread), tipY - length * Math.sin(angle + spread));
    }

    public static void main(String[] args) {
        launch(args);
    }
}
