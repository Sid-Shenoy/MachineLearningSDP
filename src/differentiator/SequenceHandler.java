//
// Author: Sid Shenoy
// Title: Sequence handler class
// Description: Used to store a sequence of ordered values
//

package differentiator;

// Import classes
import java.util.ArrayList;

// SequenceHandler class
public class SequenceHandler {

	// Fields
	public ArrayList<Double> orderedValues = new ArrayList<Double>();

	// Constructor
	public SequenceHandler(ArrayList<Double> orderedValues) {
		super();
		this.orderedValues = orderedValues;
	}

	// Check whether all values in an ArrayList equal zero
	public boolean allValuesEqualZero(ArrayList<Double> values) {

		for (double value : values) {
			if (value != 0) {
				return false;
			}
		}
		;

		return true;
	}

	// Getters and setters
	public ArrayList<Double> getTerms() {

		ArrayList<Double> terms = new ArrayList<Double>();
		ArrayList<Double> values = new ArrayList<Double>(orderedValues);
		int differenceCount = 0;
		while (true) {
			if (allValuesEqualZero(values)) {
				break;
			}
			differenceCount++;
		}

		if (differenceCount != 0) {
			// Recursive call
			terms.addAll(getTerms());
		} else {
			// Base case
			return terms;
		}
		return new ArrayList<Double>();
	}

	public ArrayList<Double> getOrderedValues() {
		return orderedValues;
	}

	public void setOrderedValues(ArrayList<Double> orderedValues) {
		this.orderedValues = orderedValues;
	}

	// toString method
	@Override
	public String toString() {
		return "SequenceHandler [orderedValues=" + orderedValues + "]";
	}

}