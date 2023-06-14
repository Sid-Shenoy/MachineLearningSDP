//
// Project Header
//
// Author:					Sid Shenoy
// Date of Submission:		Wednesday, June 14, 2023
// Course Code:				ICS4U1 (Grade 12 Computer Science)
// Course Instructor:		Mr. Fernandes
//
// Title:					Machine Learning in Finance
// Version:			1.8.12 (FINAL VERSION)
// Last Modified:	June 14, 2023
//
// Description:
// This application illustrates the growing link between finance and machine learning.
// There are 4 interactive frames that display organized information, a trivia quiz, a machine learning demo, and a guessing game.
// The information in this program will provide an improved understanding of machine learning actually works when dealing with finances.
// More details on each section can be found in the program's information panel
//
// Major Skills:			GUI programming, Object oriented programming (OOP), User input, Machine learning
// Areas of Concern:		The recursive differentiation algorithm does not validate inputs.
//

package application;

import frame.WindowFrame;

// Main class
// This class initializes the Machine Learning application
public class MachineLearningApplication {

	// Field
	private static WindowFrame mainFrame;

	// Main method
	public static void main(String[] args) {

		// Create the main window frame
		System.out.println("Initializing...");
		mainFrame = new WindowFrame();

	}

	// Getters and setters
	public static WindowFrame getMainFrame() {
		return mainFrame;
	}

	public static void setMainFrame(WindowFrame mainFrame) {
		MachineLearningApplication.mainFrame = mainFrame;
	}

	// toString method
	@Override
	public String toString() {
		return "MachineLearningApplication [getClass()=" + getClass() + ", hashCode()=" + hashCode() + ", toString()="
				+ super.toString() + "]";
	}

}
