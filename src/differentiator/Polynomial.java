//
// Author: Sid Shenoy
// Title: Sequence handler class
// Description: Used to store a function in ax^n + bx^(n-1)... + k form
//

package differentiator;

// Import classes
import java.util.Arrays;

// Polynomial class
public class Polynomial {

	// Fields
	private int[] coefficients;
	private int degree;

	// Constructor
	public Polynomial(int[] coefficients) {
		coefficients = this.coefficients = coefficients;
		degree = coefficients.length;
	}

	// Getters and setters
	public int[] getCoefficients() {
		return coefficients;
	}

	public void setCoefficients(int[] coefficients) {
		this.coefficients = coefficients;
	}

	public int getDegree() {
		return degree;
	}

	public void setDegree(int degree) {
		this.degree = degree;
		coefficients = new int[degree];
		Arrays.fill(coefficients, 0);
	}

	// Differentiate the polynomial
	public void differentiate() {
		// New degree and terms
		int newDegree = coefficients.length - 1;
		int[] newCoefficients = new int[degree];
		// Use power rule on all terms (If f(x)=ax^n, f'(x)=nax^(n-1))
		for (int i = 0; i < degree; i++) {
			int origExponent = degree - i;
			int origCoefficient = coefficients[i];
			int newCoefficient = origCoefficient * origExponent;
			newCoefficients[i] = newCoefficient; // Add term to derivative
		}
		// Update polynomial
		setDegree(newDegree);
		coefficients = newCoefficients;
	}

	public Polynomial getDifferentiated() {

		// Create, differentiate, and return a new polynomial
		Polynomial differentiated = new Polynomial(coefficients);
		differentiated.differentiate();
		return differentiated;

	}

	// Output method
	public String toStringFormat() {

		// Convert polynomial to string
		String form = "";
		int degree = coefficients.length - 1;
		boolean nonzero = false;

		// Construct equation of function
		for (int count = 0; count < degree + 1; count++) {
			int curexp = degree - count;
			String expstr = (curexp == 0) ? "" : (curexp == 1) ? "x" : ("x^" + curexp);
			if (coefficients[count] != 0) {
				form += (coefficients[count] + expstr + ((count == degree) ? "" : " + "));
				if (coefficients[count] != 0) {
					nonzero = true;
				}
			}
		}

		return nonzero ? form : "0";

	}

	// toString method
	@Override
	public String toString() {
		return "Polynomial [coefficients=" + Arrays.toString(coefficients) + ", degree=" + degree + "]";
	}

}
