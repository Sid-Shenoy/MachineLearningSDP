//
// Author: Sid Shenoy
// Title: Demo panel
// Description: Used to render a live demo for the recursive differentiation algorithm
// Note: As the number of values to process has been hard-coded to 4, the recursive differentiation algorithm does not use recursion in this example.
//

package demopanel;

// Import classes
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.util.Arrays;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JPanel;
import javax.swing.JProgressBar;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.border.Border;

// DemoPanel class
public class DemoPanel extends JPanel implements ActionListener {

	// Constants
	private final Color CIRCUIT_COLOR = new Color(20, 100, 50);
	private final Cursor HAND_CURSOR = new Cursor(Cursor.HAND_CURSOR);
	private final Cursor TEXT_CURSOR = new Cursor(Cursor.TEXT_CURSOR);
	private final String SECTION_BREAK = "\n                                    ***\n";
	private final String[] SCENARIOS = {
			" 1) Bakery Management - Recipe Optimization",
			" 2) Advertising Campaign - Marketing Optimization",
			" 3) Theme Park Tickets - Sales Optimization"
	};
	private final String[][] SCENARIO_LABELS = {
			{
					"Baking Time",
					"15 minutes",
					"30 minutes",
					"45 minutes",
					"60 minutes"
			},
			{
					"Advertisement Visibility",
					"1 billboard/building",
					"2 billboards/building",
					"3 billboards/building",
					"4 billboards/building"
			},
			{
					"Cost of Fast Pass",
					"$25",
					"$50",
					"$75",
					"$100"
			}
	};
	private final int[][] DEFAULT_VALUES = {
			{
					435,
					572,
					686,
					321
			},
			{
					2479,
					3518,
					5389,
					4614
			},
			{
					6593,
					9726,
					10830,
					10478
			}
	};
	// Templates for beginning of recursive differentiation calculations
	private final String[][] RESULT_STRINGS = {
			{
					"Johnny's bakery made 4 different types of cookies on 4 different days.\n",
					"On the first day, the cookies were baked in rounds of 15 minutes.",
					"The profit that day was $%1%0.",
					"On the second day, the cookies were baked in rounds of 30 minutes.",
					"The profit that day was $%2%0.",
					"On the third day, the cookies were baked in rounds of 45 minutes.",
					"The profit that day was $%3%0.",
					"On the fourth day, the cookies were baked in rounds of 60 minutes.",
					"The profit that day was $%4%0.\n",
					SECTION_BREAK,
					"In this case, the independent variable is the baking time as it was varied.",
					"This was the only changed variable each day.",
					"The dependent variable is the daily profit in dollars.\n",
					"A lot of factors determine the relationship between the two variables.",
					"Some include:",
					"- The cost of electricity and supplies",
					"- The rate of cookie production",
					"- The overall quality of cookies\n",
					"Our objective is to find the optimal baking time.",
					"This value will maximize the profit.\n",
					SECTION_BREAK,
					"We must first ensure that all input values are evenly distributed by 1 unit.\n",
					"To do so, let x represent a period of 15 minutes."
			},
			{
					"Bob's business attempted to advertise their cleaning services.\n",
					"On the first day, they placed 1 billboard on each building.",
					"The profit that day was $%1%0.",
					"On the second day, they placed 2 billboards on each building.",
					"The profit that day was $%2%0.",
					"On the third day, they placed 3 billboards on each building.",
					"The profit that day was $%3%0.",
					"On the fourth day, they placed 4 billboards on each building.",
					"The profit that day was $%4%0.\n",
					SECTION_BREAK,
					"In this case, the independent variable is the billboard count as it was varied.",
					"This was the only changed variable each day.",
					"The dependent variable is the daily profit in dollars.\n",
					"A lot of factors determine the relationship between the two variables.",
					"Some include:",
					"- The cost of printing and advertising",
					"- The overall visibility of billboards",
					"- The effectiveness based on the number of boards\n",
					"Our objective is to find the optimal average billboard count.",
					"This value will maximize the profit.\n",
					SECTION_BREAK,
					"All input values are already evenly distributed by 1 unit.\n",
					"Let x represent 1 billboard."
			},
			{
					"Greg's amusement park set 4 different Fast Pass prices on 4 different days.\n",
					"On the first day, passes were sold at $25/person.",
					"The profit that day was $%1%0.",
					"On the second day, passes were sold at $50/person.",
					"The profit that day was $%2%0.",
					"On the third day, passes were sold at $75/person.",
					"The profit that day was $%3%0.",
					"On the fourth day, passes were sold at $100/person.",
					"The profit that day was $%4%0.\n",
					SECTION_BREAK,
					"In this case, the independent variable is the pass price as it was varied.",
					"This was the only changed variable each day.",
					"The dependent variable is the daily profit in dollars.\n",
					"A lot of factors determine the relationship between the two variables.",
					"Some include:",
					"- The experience of other guests who must wait longer",
					"- The cost of buying the passes",
					"- The number of guests who come based on wait times\n",
					"Our objective is to find the optimal ticket cost.",
					"This value will maximize the profit.\n",
					SECTION_BREAK,
					"We must first ensure that all input values are evenly distributed by 1 unit.\n",
					"To do so, let x represent $25."
			},
	};
	// Template for majority of recursive differentiation calculations
	private final String[] DEFAULT_RESULT_STRINGS = {
			"Let p represent the daily profit.",
			"When x = 1, p = %1%.",
			"When x = 2, p = %2%.",
			"When x = 3, p = %3%.",
			"When x = 4, p = %4%.\n",
			"This relationship can be represented by a function called P(x).",
			"P(1) = %1%",
			"P(2) = %2%",
			"P(3) = %3%",
			"P(4) = %4%",
			SECTION_BREAK,
			"We can now create a polynomial function for P(x).",
			"This can be done by individually calculating terms.\n",
			"Table of finite differences:",
			"Values:\t\t%1%\t\t%2%\t\t%3%\t\t%4%",
			"First differences:\t%5%\t\t%6%\t\t%7%",
			"Second differences:\t\t%8%\t\t%9%",
			"Third difference:\t\t\t%10%\n",
			"Let n represent the degree (highest term exponent) of P(x).",
			"The cfd (constant finite difference) is %10%.",
			"As this value is the third difference, n = 3.\n",
			"Let a represent the leading coefficient of P(x).",
			"a = cfd/n!",
			"a = %10%/3!",
			"a = %10%/6",
			"a = %11%\n",
			"Therefore, the first term of P(x) is equal to %11%x^3.",
			"We can state that P(x) = %11%x^3 + Q(x).",
			SECTION_BREAK,
			"The next step is finding the values of Q(x).\n",
			"Q(1) = P(1)-(%11%(1)^3)",
			"     = %1%-%11%(1)",
			"     = %12%",
			"Q(2) = P(2)-(%11%(2)^3)",
			"     = %2%-%11%(8)",
			"     = %13%",
			"Q(3) = P(3)-(%11%(3)^3)",
			"     = %3%-%11%(27)",
			"     = %14%",
			"Q(4) = P(4)-(%11%(4)^3)",
			"     = %4%-%11%(64)",
			"     = %15%\n",
			"We can once again create a polynomial function for Q(x).\n",
			"Table of finite differences:",
			"Values:\t\t%12%\t\t%13%\t\t%14%\t\t%15%",
			"First differences:\t%16%\t\t%17%\t\t%18%",
			"Second differences:\t\t%19%\t\t%19%",
			"Third difference:\t\t\t0\n",
			"Let n represent the degree (highest term exponent) of Q(x).",
			"The cfd (constant finite difference) is %19%.",
			"As this value is the second difference, n = 2.\n",
			"Let b represent the leading coefficient of Q(x).",
			"b = cfd/n!",
			"b = %19%/2!",
			"b = %19%/2",
			"b = %20%\n",
			"Therefore, the first term of Q(x) is equal to %20%x^2.",
			"This is also the second term of P(x).",
			"We can state that P(x) = %11%x^3 + %20%x^2 + R(x).",
			SECTION_BREAK,
			"The next step is finding the values of R(x).\n",
			"R(1) = Q(1)-(%20%(1)^2)",
			"     = %12%-%20%(1)",
			"     = %21%",
			"R(2) = Q(2)-(%20%(2)^2)",
			"     = %13%-%20%(4)",
			"     = %22%",
			"R(3) = Q(3)-(%20%(3)^2)",
			"     = %14%-%20%(9)",
			"     = %23%",
			"R(4) = Q(4)-(%20%(4)^2)",
			"     = %15%-%20%(16)",
			"     = %24%\n",
			"We can once again create a polynomial function for R(x).\n",
			"Table of finite differences:",
			"Values:\t\t%21%\t\t%22%\t\t%23%\t\t%24%",
			"First differences:\t%25%\t\t%25%\t\t%25%",
			"Second differences:\t\t0\t\t0",
			"Third difference:\t\t\t0\n",
			"Let n represent the degree (highest term exponent) of R(x).",
			"The cfd (constant finite difference) is %25%.",
			"As this value is the first difference, n = 1.\n",
			"Let c represent the leading coefficient of R(x).",
			"c = cfd/n!",
			"c = %25%/1!",
			"c = %25%/1",
			"c = %25%\n",
			"Therefore, the first term of R(x) is equal to %25%x.",
			"This is also the second term of Q(x), or the third term of P(x).",
			"We can state that P(x) = %11%x^3 + %20%x^2 + %25%x + s.",
			SECTION_BREAK,
			"The variable s represents a constant.",
			"The final step of stating an equation for P(x) is solving for s.",
			"To do so, we can substitute values.\n",
			"We know that P(1) = %1%.",
			"So %1% = %11%(1)^3 + %20%(1)^2 + %25%(1) + s",
			"   %1% = %11%(1) + %20%(1) + %25%(1) + s",
			"   %1% = %11% + %20% + %25% + s",
			"   %1% = %26% + s",
			"   s = %27%\n",
			"Therefore, P(x) = %11%x^3 + %20%x^2 + %25%x + %27%\n",
			"Check:",
			"P(1) = %1%",
			"P(2) = %2%",
			"P(3) = %3%",
			"P(4) = %4%\n",
			"If in doubt, you can verify this using the following Desmos calculator:",
			"https://www.desmos.com/calculator/bnqvbqf0in",
			"You will have to manually input values for a, b, c, and d.",
			SECTION_BREAK,
			"We must now find all points on P(x) with an exact slope of 0.",
			"When the exact slope equals 0 at any value of x, there are 4 possibilities:\n",
			"1) Local minimum value:",
			"*     *",
			"*     *",
			"*     *",
			" *   *",
			" *   *",
			"  *#*\n",
			"2) Local maximum value:",
			"  *#*",
			" *   *",
			" *   *",
			"*     *",
			"*     *",
			"*     *\n",
			"3) Flattening point (decreasing):",
			"*",
			"*",
			" *",
			"  *#*",
			"     *",
			"      *",
			"      *\n",
			"4) Flattening point (increasing):",
			"      *",
			"      *",
			"     *",
			"  *#*",
			" *",
			"*\n",
			"5) Constant interval:",
			"***#***\n",
			"We are only interested in local maximum values (highest profit).",
			SECTION_BREAK,
			"To find values where the exact slope of P(x) = 0, we can declare P'(x).",
			"P'(x) is a special function.",
			"It represents the exact slope of P(x) at any value of x.\n",
			"P'(x) = (P(x+h) - P(x)) / h as h approaches 0 (exact rate of change).\n",
			"To find the value of P'(x), we can use the power rule.",
			"Each term of P(x) in ax^n form becomes nax^(n-1) to form a new polynomial.",
			"Only the constant is eliminated (multiplied by 0).\n",
			"Again, P(x) = %11%x^3 + %20%x^2 + %25%x + %27%",
			"P'(x) = 3(%11%x^(3-1)) + 2(%20%x^(2-1)) + 1(%25%x^(1-1)) + 0(%27%))",
			"      = 3(%11%x^2) + 2(%20%x^1) + 1(%25%x^0)",
			"      = %28%x^2 + %29%x + %25%\n",
			"We must now solve for P'(x) = 0.",
			"As P'(x) is a quadratic, we can use the quadratic formula to find its roots:",
			"x = (-(%29%) (+ or -) sqrt((%29%)^2-4(%28%)(%25%))) / 2(%28%)",
			"x = (-%29% (+ or -) sqrt(%30%)) / %31%",
			"x = (-%29% (+ or -) %32%) / %31%\n",
			"The number of solutions depends on the sign of the value to be square rooted:",
			"- If this value is positive, there are 2 solutions.",
			"- If this value equals 0, there is 1 solution.",
			"- If this value is less than 0, there are no solutions.\n",
			"In our case, with the value being %32%, the number of solutions is %33%.\n",
			"List of solutions for P'(x) = 0:",
			"%34%",
			SECTION_BREAK,
			"The next step is testing all values with P(x) to verify local maximums.\n",
			"%35%",
			SECTION_BREAK
	};

	// Fields
	private static String calculationText = "";
	private static int[] values = new int[4];
	private static int scrollPos = 0; // Scroll position
	private static int scenario = 0; // Index of selected scenario
	private JLabel title1 = new JLabel("~ Setup ~");
	private JLabel title2 = new JLabel("~ AI Calculations ~");
	private JLabel subtitle1a = new JLabel("Select scenario:");
	private JLabel subtitle1b = new JLabel("Enter values:");
	@SuppressWarnings({ "unchecked", "rawtypes" })
	private JList<String> selectionList = new JList(SCENARIOS);
	private JLabel[] functionLabels = new JLabel[5];
	private JLabel outputHeadLabel = new JLabel("Total Daily Profit ($)");
	private JTextField[] functionTextFields = new JTextField[4];
	private static JButton scrollUpButton = new JButton("^");
	private static JButton scrollDownButton = new JButton("v");
	private static JButton calculateButton = new JButton("CALCULATE MAXIMUM VALUE!");
	private static JPanel contentTextAreaCont = new JPanel();
	private static JTextArea contentTextArea = new JTextArea();
	private static JProgressBar contentScroll = new JProgressBar();

	// Constructor
	public DemoPanel() {

		// Instantiate window
		super();
		this.setBounds(20, 80, 1360, 640);
		this.setVisible(true);
		this.setBackground(new Color(220, 220, 220));
		this.setLayout(null);
		Font bigFont = new Font("Arial", Font.BOLD, 24);
		Font mediumFont = new Font("Arial", Font.PLAIN, 20);
		Font mediumSmallFont = new Font("Arial", Font.PLAIN, 18);
		Font smallFont = new Font("Arial", Font.PLAIN, 16);
		Font tinyFont = new Font("Arial", Font.PLAIN, 12);
		Font monospaceFont = new Font("Consolas", Font.PLAIN, 16);
		Border blackline = BorderFactory.createLineBorder(Color.BLACK, 1);
		this.setBorder(blackline);

		// Add first title and subtitles to top
		title1.setBounds(20, 20, 520, 50);
		title1.setVisible(true);
		title1.setFont(bigFont);
		add(title1);

		subtitle1a.setBounds(20, 100, 520, 50);
		subtitle1a.setVisible(true);
		subtitle1a.setFont(mediumFont);
		add(subtitle1a);

		subtitle1b.setBounds(20, 240, 520, 50);
		subtitle1b.setVisible(true);
		subtitle1b.setFont(mediumFont);
		add(subtitle1b);

		// Configure and add list of options
		selectionList.setBounds(20, 150, 400, 64);
		selectionList.setBorder(blackline);
		selectionList.setFont(smallFont);
		selectionList.setVisible(true);
		selectionList.setSelectedIndex(0);
		selectionList.addMouseListener(new MouseListener() {

			@Override
			public void mousePressed(MouseEvent e) {
			}

			@Override
			public void mouseReleased(MouseEvent e) {
			}

			@Override
			public void mouseEntered(MouseEvent e) {
			}

			@Override
			public void mouseExited(MouseEvent e) {
			}

			@Override
			public void mouseClicked(MouseEvent e) {
				String arrString = selectionList.getSelectedValue();
				for (int count = 0; count < 3; count++) {
					if (arrString.equals(SCENARIOS[count])) {
						scenario = count;
						break;
					}
				}
				updateScenario();
			}

		});

		add(selectionList);

		// Add a list of function value labels and inputs
		for (int count = 0; count < 5; count++) {

			functionLabels[count] = new JLabel();
			functionLabels[count].setBounds(20, 300 + (count * 50), 200, 50);
			functionLabels[count].setFont((count == 0) ? mediumSmallFont : smallFont);
			add(functionLabels[count]);

			if (count != 0) {
				functionTextFields[count - 1] = new JTextField();
				functionTextFields[count - 1].setBounds(220, 305 + (count * 50), 200, 40);
				functionTextFields[count - 1].setFont(smallFont);
				add(functionTextFields[count - 1]);
			}

		}

		// Add table head label for output values
		outputHeadLabel.setBounds(220, 300, 200, 50);
		outputHeadLabel.setFont(mediumSmallFont);
		add(outputHeadLabel);

		// Add calculation button
		calculateButton.setBounds(20, 580, 400, 50);
		calculateButton.setFont(mediumFont);
		calculateButton.setCursor(HAND_CURSOR);
		calculateButton.addActionListener(this);
		add(calculateButton);

		// Add second title to top
		title2.setBounds(500, 20, 500, 50);
		title2.setVisible(true);
		title2.setFont(bigFont);
		add(title2);

		// Add textarea container, scroll display, and textarea
		contentTextAreaCont.setBounds(500, 100, 800, 500);
		contentTextAreaCont.setBorder(blackline);
		contentTextAreaCont.setBackground(CIRCUIT_COLOR);
		contentTextAreaCont.setLayout(null);
		add(contentTextAreaCont);

		contentScroll.setBounds(500, 599, 850, 20);
		contentScroll.setBorder(blackline);
		add(contentScroll);

		contentTextArea.setBounds(10, 10, 780, 480);
		contentTextArea.setBackground(CIRCUIT_COLOR);
		contentTextArea.setForeground(Color.WHITE);
		contentTextArea.setFont(monospaceFont);
		contentTextArea.setEditable(false);
		contentTextArea.setCursor(TEXT_CURSOR);
		contentTextArea.setText(
				"Click the Calculate button to solve...\n\nThe algorithm will attempt to find the maximum value from the given range.");
		contentTextAreaCont.add(contentTextArea);

		// Add and initially disable scroll buttons
		scrollUpButton = new JButton("^");
		scrollUpButton.setBounds(1300, 100, 50, 250);
		scrollUpButton.setVisible(true);
		scrollUpButton.setCursor(HAND_CURSOR);
		scrollUpButton.setEnabled(false);
		scrollUpButton.setFont(bigFont);
		scrollDownButton.setToolTipText("Scroll up");
		scrollUpButton.addActionListener(this);
		add(scrollUpButton);
		scrollDownButton = new JButton("v");
		scrollDownButton.setBounds(1300, 350, 50, 250);
		scrollDownButton.setVisible(true);
		scrollDownButton.setCursor(HAND_CURSOR);
		scrollDownButton.setEnabled(false);
		scrollDownButton.setFont(mediumFont);
		scrollDownButton.setToolTipText("Scroll down");
		scrollDownButton.addActionListener(this);
		add(scrollDownButton);

		// Update from default scenario
		updateScenario();

	}

	// Utility methods
	public void updateScenario() {

		// Set label values
		for (int count = 0; count < 5; count++) {
			functionLabels[count].setText(SCENARIO_LABELS[scenario][count]);
		}

		// Set default input field values
		for (int count2 = 0; count2 < 4; count2++) {
			functionTextFields[count2].setText(Integer.toString(DEFAULT_VALUES[scenario][count2]));
		}

	}

	// Get the nth line of a string, or an empty value if out of range
	public static String getStringLine(String str, int line) {

		int maxValue = str.split("\n").length - 1;
		if (line < 0 || line > maxValue) {
			return "";
		}
		return str.split("\n")[line];

	}

	// Update the calculation textarea based on the scroll position
	public static void updateCalculationTextArea() {

		String newString = "";
		int lineCount = calculationText.split("\n").length;

		if (lineCount > 10) {

			for (int count = scrollPos; count < scrollPos + lineCount; count++) {
				newString += getStringLine(calculationText, count) + "\n";
			}

			contentTextArea.setText(newString);
			scrollUpButton.setEnabled(true);
			scrollDownButton.setEnabled(true);

		} else {

			// Cannot scroll if no tickets are displayed
			contentTextArea.setText(calculationText);
			scrollUpButton.setEnabled(false);
			scrollDownButton.setEnabled(false);

		}

		// Set scroll meter
		contentScroll.setMinimum(0);
		contentScroll.setMaximum(calculationText.split("\n").length - 21);
		contentScroll.setForeground(Color.GREEN);
		contentScroll.setValue(scrollPos);

		// Avoid scrolling too high/low
		if (scrollPos == 0) {
			scrollUpButton.setEnabled(false);
		} else if (scrollPos == calculationText.split("\n").length - 21) {
			scrollDownButton.setEnabled(false);
		}
		;

	}

	// Round a decimal to 2 places
	public double roundToTwoPlaces(double input) {

		return (double) Math.round(input * 100) / 100;

	}

	// Recalculate highest value from values
	public void showCalculations(int v1, int v2, int v3, int v4) {

		// Set all values
		values[0] = v1;
		values[1] = v2;
		values[2] = v3;
		values[3] = v4;

		// Get new values involved in process of differentiation
		double i1 = (double) v1;
		double i2 = (double) v2;
		double i3 = (double) v3;
		double i4 = (double) v4;
		double i5 = roundToTwoPlaces(i2 - i1);
		double i6 = roundToTwoPlaces(i3 - i2);
		double i7 = roundToTwoPlaces(i4 - i3);
		double i8 = roundToTwoPlaces(i6 - i5);
		double i9 = roundToTwoPlaces(i7 - i6);
		double i10 = roundToTwoPlaces(i9 - i8);
		double i11 = roundToTwoPlaces(i10 / (double) 6);
		double i12 = roundToTwoPlaces(i1 - i11);
		double i13 = roundToTwoPlaces(i2 - i11 * (double) 8);
		double i14 = roundToTwoPlaces(i3 - i11 * (double) 27);
		double i15 = roundToTwoPlaces(i4 - i11 * (double) 64);
		double i16 = roundToTwoPlaces(i13 - i12);
		double i17 = roundToTwoPlaces(i14 - i13);
		double i18 = roundToTwoPlaces(i15 - i14);
		double i19 = roundToTwoPlaces(i17 - i16);
		double i20 = roundToTwoPlaces(i19 / (double) 2);
		double i21 = roundToTwoPlaces(i12 - i20);
		double i22 = roundToTwoPlaces(i13 - i20 * (double) 4);
		double i23 = roundToTwoPlaces(i14 - i20 * (double) 9);
		double i24 = roundToTwoPlaces(i15 - i20 * (double) 16);
		double i25 = roundToTwoPlaces(i22 - i21);
		double i26 = roundToTwoPlaces(i11 + i20 + i25);
		double i27 = roundToTwoPlaces(i1 - i26);
		double i28 = roundToTwoPlaces(i11 * (double) 3);
		double i29 = roundToTwoPlaces(i20 * (double) 2);

		// For final few values, use quadratic formula to search for a final solution if
		// possible
		double i30 = roundToTwoPlaces(Math.pow(i29, 2) - (double) 4 * i28 * i25);
		double i31 = roundToTwoPlaces(i28 * (double) 2);
		double i32 = roundToTwoPlaces(Math.sqrt(i30));
		int i33 = (i32 > 0) ? 2 : ((i32 == 0) ? 1 : 0);
		String i34 = "";
		String i35 = "";
		String i36 = "NO SOLUTION WITHIN DOMAIN";

		if (i33 == 0) {
			i34 = "(none)";
			i35 = "P(x) has no maximum values within the domain {1 <= x <= 4}.\nThe maximum must be located somewhere else...";
		}
		;

		if (i33 >= 1) {

			// Values for potential first solution
			double ans1 = roundToTwoPlaces((-i29 - i32) / i31);
			double lowerEnd1 = ans1 - 0.1;
			double higherEnd1 = ans1 + 0.1;
			double output1 = i11 * Math.pow(ans1, 3) + i20 * Math.pow(ans1, 2) + i25 * ans1 + i27;
			double outputLow1 = i11 * Math.pow(lowerEnd1, 3) + i20 * Math.pow(lowerEnd1, 2) + i25 * lowerEnd1 + i27;
			double outputHigh1 = i11 * Math.pow(higherEnd1, 3) + i20 * Math.pow(higherEnd1, 2) + i25 * higherEnd1 + i27;
			i34 += "x = " + ans1;
			i35 += "Testing x = " + ans1 + ":";
			i35 += "\nP(" + ans1 + ") = " + roundToTwoPlaces(output1);
			i35 += "\nValue just behind x = " + ans1 + ": " + roundToTwoPlaces(lowerEnd1);
			i35 += "\nP(" + roundToTwoPlaces(lowerEnd1) + ") = " + roundToTwoPlaces(outputLow1);
			i35 += "\nValue just in front of x = " + ans1 + ") x = " + roundToTwoPlaces(higherEnd1);
			i35 += "\nP(" + roundToTwoPlaces(higherEnd1) + ") = " + roundToTwoPlaces(outputHigh1);
			boolean localMax1 = (outputLow1 < output1) && (outputHigh1 < output1);
			i35 += "\n(" + ans1 + ", " + roundToTwoPlaces(outputHigh1) + ") " + (localMax1 ? "is" : "is not")
					+ " a local maximum!";

			// Values for potential second solution
			double ans2 = 0;
			double lowerEnd2;
			double higherEnd2;
			double output2 = 0;
			double outputLow2 = 0;
			double outputHigh2 = 0;
			boolean localMax2 = false;

			// Run tests
			if (i33 == 2) {
				ans2 = roundToTwoPlaces((-i29 + i32) / i31);
				lowerEnd2 = ans2 - 0.1;
				higherEnd2 = ans2 + 0.1;
				output2 = i12 * Math.pow(ans2, 3) + i20 * Math.pow(ans2, 2) + i25 * ans2 + i27;
				outputLow2 = i12 * Math.pow(lowerEnd2, 3) + i20 * Math.pow(lowerEnd2, 2) + i25 * lowerEnd2 + i27;
				outputHigh2 = i12 * Math.pow(higherEnd2, 3) + i20 * Math.pow(higherEnd2, 2) + i25 * higherEnd2 + i27;
				i34 += ", x = " + ans2;
				i35 += "\n\nTesting x = " + ans2 + ":";
				i35 += "\nP(" + ans2 + ") = " + roundToTwoPlaces(output2);
				i35 += "\nValue just behind x = " + ans2 + ": " + roundToTwoPlaces(lowerEnd2);
				i35 += "\nP(" + roundToTwoPlaces(lowerEnd2) + ") = " + roundToTwoPlaces(outputLow2);
				i35 += "\nValue just in front of x = " + ans2 + ") x = " + roundToTwoPlaces(higherEnd2);
				i35 += "\nP(" + roundToTwoPlaces(higherEnd2) + ") = " + roundToTwoPlaces(outputHigh2);
				localMax2 = (outputLow2 < output2) && (outputHigh2 < output2);
				i35 += "\n(" + ans2 + ", " + roundToTwoPlaces(outputHigh2) + ") " + (localMax2 ? "is" : "is not")
						+ " a local maximum!\n\n";
			}
			;

			// Finalize results
			double maxInputValue = 0;
			double maxWithinDomain = 0;
			boolean maxValueFound = false;
			if (localMax1 && !localMax2) {
				maxInputValue = roundToTwoPlaces(ans1);
				maxWithinDomain = roundToTwoPlaces(outputHigh1);
				i35 += "The highest local maximum of P(x) within {1 <= x <= 4} is (" + maxInputValue + ", "
						+ maxWithinDomain + ").";
				maxValueFound = true;
			} else if (localMax2 && !localMax1) {
				maxInputValue = roundToTwoPlaces(ans2);
				maxWithinDomain = roundToTwoPlaces(outputHigh2);
				i35 += "The highest local maximum of P(x) within {1 <= x <= 4} is (" + maxInputValue + ", "
						+ maxWithinDomain + ").";
				maxValueFound = true;
			} else if (localMax1 && localMax2) {
				if (outputHigh1 > outputHigh2) {
					maxInputValue = roundToTwoPlaces(ans1);
					maxWithinDomain = roundToTwoPlaces(outputHigh1);
					i35 += "The highest local maximum of P(x) within {1 <= x <= 4} is (" + maxInputValue + ", "
							+ maxWithinDomain + ").";
				} else {
					maxInputValue = roundToTwoPlaces(ans2);
					maxWithinDomain = roundToTwoPlaces(outputHigh2);
					i35 += "The highest local maximum of P(x) within {1 <= x <= 4} is (" + maxInputValue + ", "
							+ maxWithinDomain + ").";
				}
				maxValueFound = true;
			}
			if (maxValueFound) {
				i36 = "The maximum profit is $" + maxWithinDomain + ".\n";
				String contextPhrase;
				if (scenario == 0) {
					contextPhrase = "the cookies are baked for " + roundToTwoPlaces(15 * maxInputValue) + " minutes";
				} else if (scenario == 1) {
					contextPhrase = "an average of " + maxInputValue + " billboards are placed";
				} else {
					contextPhrase = "passes are sold for $" + roundToTwoPlaces(25 * maxInputValue) + "";
				}
				i36 += "This can be achieved if " + contextPhrase + ".";
			}
		}
		;

		// Set calculation text from templates
		calculationText = "";
		for (String currentLine : RESULT_STRINGS[scenario]) {
			calculationText += (currentLine + "\n");
		}
		calculationText += "\n";
		for (String currentLine : DEFAULT_RESULT_STRINGS) {
			calculationText += (currentLine + "\n");
		}

		// Insert proper values into calculation text
		calculationText = calculationText.replaceAll("%1%", Double.toString(i1));
		calculationText = calculationText.replaceAll("%2%", Double.toString(i2));
		calculationText = calculationText.replaceAll("%3%", Double.toString(i3));
		calculationText = calculationText.replaceAll("%4%", Double.toString(i4));
		calculationText = calculationText.replaceAll("%5%", Double.toString(i5));
		calculationText = calculationText.replaceAll("%6%", Double.toString(i6));
		calculationText = calculationText.replaceAll("%7%", Double.toString(i7));
		calculationText = calculationText.replaceAll("%8%", Double.toString(i8));
		calculationText = calculationText.replaceAll("%9%", Double.toString(i9));
		calculationText = calculationText.replaceAll("%10%", Double.toString(i10));
		calculationText = calculationText.replaceAll("%11%", Double.toString(i11));
		calculationText = calculationText.replaceAll("%12%", Double.toString(i12));
		calculationText = calculationText.replaceAll("%13%", Double.toString(i13));
		calculationText = calculationText.replaceAll("%14%", Double.toString(i14));
		calculationText = calculationText.replaceAll("%15%", Double.toString(i15));
		calculationText = calculationText.replaceAll("%16%", Double.toString(i16));
		calculationText = calculationText.replaceAll("%17%", Double.toString(i17));
		calculationText = calculationText.replaceAll("%18%", Double.toString(i18));
		calculationText = calculationText.replaceAll("%19%", Double.toString(i19));
		calculationText = calculationText.replaceAll("%20%", Double.toString(i20));
		calculationText = calculationText.replaceAll("%21%", Double.toString(i21));
		calculationText = calculationText.replaceAll("%22%", Double.toString(i22));
		calculationText = calculationText.replaceAll("%23%", Double.toString(i23));
		calculationText = calculationText.replaceAll("%24%", Double.toString(i24));
		calculationText = calculationText.replaceAll("%25%", Double.toString(i25));
		calculationText = calculationText.replaceAll("%26%", Double.toString(i26));
		calculationText = calculationText.replaceAll("%27%", Double.toString(i27));
		calculationText = calculationText.replaceAll("%28%", Double.toString(i28));
		calculationText = calculationText.replaceAll("%29%", Double.toString(i29));
		calculationText = calculationText.replaceAll("%30%", Double.toString(i30));
		calculationText = calculationText.replaceAll("%31%", Double.toString(i31));
		calculationText = calculationText.replaceAll("%32%", Double.toString(i32));
		calculationText = calculationText.replaceAll("%33%", Integer.toString(i33));
		calculationText = calculationText.replaceAll("%34%", i34);
		calculationText = calculationText.replaceAll("%35%", i35);
		calculationText += i36 + "\n" + SECTION_BREAK;

		// Fix sign combinations occuring from negatives
		calculationText = calculationText.replaceAll("--", "+");

		// Display calculation text from beginning
		scrollPos = 0;
		updateCalculationTextArea();

	}

	// Action handler
	@Override
	public void actionPerformed(ActionEvent e) {

		// Handle calculation button click
		if (e.getSource().equals(calculateButton)) {
			showCalculations(
					Integer.parseInt(functionTextFields[0].getText()),
					Integer.parseInt(functionTextFields[1].getText()),
					Integer.parseInt(functionTextFields[2].getText()),
					Integer.parseInt(functionTextFields[3].getText()));
		}

		// Scroll up
		if (e.getSource().equals(scrollUpButton)) {

			// Prevent scrolling too far up
			scrollPos = Math.max(scrollPos - 1, 0);
			updateCalculationTextArea();

		}

		// Scroll down
		if (e.getSource().equals(scrollDownButton)) {

			// Prevent scrolling too far down
			scrollPos = Math.min(scrollPos + 1, calculationText.split("\n").length - 1);
			updateCalculationTextArea();

		}

	}

	// Getters and setters
	public static String getCalculationText() {
		return calculationText;
	}

	public static void setCalculationText(String calculationText) {
		DemoPanel.calculationText = calculationText;
	}

	public static int[] getValues() {
		return values;
	}

	public static void setValues(int[] values) {
		DemoPanel.values = values;
	}

	public static int getScrollPos() {
		return scrollPos;
	}

	public static void setScrollPos(int scrollPos) {
		DemoPanel.scrollPos = scrollPos;
	}

	public static int getScenario() {
		return scenario;
	}

	public static void setScenario(int scenario) {
		DemoPanel.scenario = scenario;
	}

	public JLabel getTitle1() {
		return title1;
	}

	public void setTitle1(JLabel title1) {
		this.title1 = title1;
	}

	public JLabel getTitle2() {
		return title2;
	}

	public void setTitle2(JLabel title2) {
		this.title2 = title2;
	}

	public JLabel getSubtitle1a() {
		return subtitle1a;
	}

	public void setSubtitle1a(JLabel subtitle1a) {
		this.subtitle1a = subtitle1a;
	}

	public JLabel getSubtitle1b() {
		return subtitle1b;
	}

	public void setSubtitle1b(JLabel subtitle1b) {
		this.subtitle1b = subtitle1b;
	}

	public JList<String> getSelectionList() {
		return selectionList;
	}

	public void setSelectionList(JList<String> selectionList) {
		this.selectionList = selectionList;
	}

	public JLabel[] getFunctionLabels() {
		return functionLabels;
	}

	public void setFunctionLabels(JLabel[] functionLabels) {
		this.functionLabels = functionLabels;
	}

	public JLabel getOutputHeadLabel() {
		return outputHeadLabel;
	}

	public void setOutputHeadLabel(JLabel outputHeadLabel) {
		this.outputHeadLabel = outputHeadLabel;
	}

	public JTextField[] getFunctionTextFields() {
		return functionTextFields;
	}

	public void setFunctionTextFields(JTextField[] functionTextFields) {
		this.functionTextFields = functionTextFields;
	}

	public static JButton getScrollUpButton() {
		return scrollUpButton;
	}

	public static void setScrollUpButton(JButton scrollUpButton) {
		DemoPanel.scrollUpButton = scrollUpButton;
	}

	public static JButton getScrollDownButton() {
		return scrollDownButton;
	}

	public static void setScrollDownButton(JButton scrollDownButton) {
		DemoPanel.scrollDownButton = scrollDownButton;
	}

	public static JButton getCalculateButton() {
		return calculateButton;
	}

	public static void setCalculateButton(JButton calculateButton) {
		DemoPanel.calculateButton = calculateButton;
	}

	public static JPanel getContentTextAreaCont() {
		return contentTextAreaCont;
	}

	public static void setContentTextAreaCont(JPanel contentTextAreaCont) {
		DemoPanel.contentTextAreaCont = contentTextAreaCont;
	}

	public static JTextArea getContentTextArea() {
		return contentTextArea;
	}

	public static void setContentTextArea(JTextArea contentTextArea) {
		DemoPanel.contentTextArea = contentTextArea;
	}

	public static JProgressBar getContentScroll() {
		return contentScroll;
	}

	public static void setContentScroll(JProgressBar contentScroll) {
		DemoPanel.contentScroll = contentScroll;
	}

	public Color getCIRCUIT_COLOR() {
		return CIRCUIT_COLOR;
	}

	public Cursor getHAND_CURSOR() {
		return HAND_CURSOR;
	}

	public Cursor getTEXT_CURSOR() {
		return TEXT_CURSOR;
	}

	public String getSECTION_BREAK() {
		return SECTION_BREAK;
	}

	public String[] getSCENARIOS() {
		return SCENARIOS;
	}

	public String[][] getSCENARIO_LABELS() {
		return SCENARIO_LABELS;
	}

	public int[][] getDEFAULT_VALUES() {
		return DEFAULT_VALUES;
	}

	public String[][] getRESULT_STRINGS() {
		return RESULT_STRINGS;
	}

	public String[] getDEFAULT_RESULT_STRINGS() {
		return DEFAULT_RESULT_STRINGS;
	}

	// toString method
	@Override
	public String toString() {
		return "DemoPanel [CIRCUIT_COLOR=" + CIRCUIT_COLOR + ", HAND_CURSOR=" + HAND_CURSOR + ", TEXT_CURSOR="
				+ TEXT_CURSOR + ", SECTION_BREAK=" + SECTION_BREAK + ", SCENARIOS=" + Arrays.toString(SCENARIOS)
				+ ", SCENARIO_LABELS=" + Arrays.toString(SCENARIO_LABELS) + ", DEFAULT_VALUES="
				+ Arrays.toString(DEFAULT_VALUES) + ", RESULT_STRINGS=" + Arrays.toString(RESULT_STRINGS)
				+ ", DEFAULT_RESULT_STRINGS=" + Arrays.toString(DEFAULT_RESULT_STRINGS) + ", title1=" + title1
				+ ", title2=" + title2 + ", subtitle1a=" + subtitle1a + ", subtitle1b=" + subtitle1b
				+ ", selectionList=" + selectionList + ", functionLabels=" + Arrays.toString(functionLabels)
				+ ", outputHeadLabel=" + outputHeadLabel + ", functionTextFields=" + Arrays.toString(functionTextFields)
				+ "]";
	}

}
