//
// Title:			Window Frame
// Author:			Sid Shenoy
// Description:		A frame for displaying facts, information, and interactive demos relating to the field of machine learning in finance.
// Usage:			new WindowFrame()
// Note:			Some portions of this code were imported from the previous SDP and were used with modifications.
//

package frame;

// Import modules
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Desktop;
import java.awt.Font;
import java.awt.Image;
import java.awt.Rectangle;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.net.URI;
import java.net.URL;
import java.util.Arrays;
import java.util.Calendar;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextArea;
import javax.swing.border.Border;
import javax.swing.border.LineBorder;

import demopanel.DemoPanel;

@SuppressWarnings("serial")
// AgeDistributionFrame class
public class WindowFrame extends JFrame implements ActionListener {

	// Fields for icons, colours, cursors, borders, and fonts
	private final ImageIcon IMAGEICON_LOGO = new ImageIcon("images/logo.png");
	private final ImageIcon[] INTRO_IMAGES = {
			new ImageIcon("images/frame1.png"),
			new ImageIcon("images/frame2.png"),
			new ImageIcon("images/frame3.png"),
			new ImageIcon("images/frame4.png"),
			new ImageIcon("images/frame5.png"),
	};
	private final Image IMAGE_LOGO = IMAGEICON_LOGO.getImage();
	private final Color MAIN_BKCOLOR = new Color(20, 180, 220);
	private final Color INFO_BKCOLOR = new Color(120, 220, 240);
	private final Cursor HAND_CURSOR = new Cursor(Cursor.HAND_CURSOR);
	private final Cursor TEXT_CURSOR = new Cursor(Cursor.TEXT_CURSOR);
	private final Border BOLD_BORDER = new LineBorder(Color.BLACK);
	private final Border DEFAULT_BORDER = new LineBorder(Color.GRAY);
	private final Font TITLE_FONT = new Font("Arial", Font.BOLD, 36);
	private final Font SUBTITLE_FONT = new Font("Arial", Font.BOLD, 24);
	private final Font MEDIUM_FONT = new Font("Arial", Font.PLAIN, 20);
	private final Font BUTTON_FONT = new Font("Arial", Font.BOLD, 18);
	private final Font LINK_FONT = new Font("Arial", Font.ITALIC, 14);
	private final Font NORMAL_FONT = new Font("Arial", Font.PLAIN, 16);

	// Fields for value constants
	private final String[] LETTERS = { "a", "b", "c", "d", "e", "f", "g", "h", "i", "j" };
	private final String INSTRUCTIONS = "Use the tab buttons to switch between tabs.\n\nYou can view the right panel for more\ninformation and links related to each topic.";
	private final Rectangle[] BTN_BIG_POSITIONS = new Rectangle[4];
	private final Rectangle[] BTN_SMALL_POSITIONS = new Rectangle[4];
	private final Rectangle[] TABBTN_BIG_POSITIONS = new Rectangle[5];
	private final Rectangle[] TABBTN_SMALL_POSITIONS = new Rectangle[5];
	private final String WINDOW_TITLE = "Machine Learning in Finance";
	private final String[] tabButtonText = { "Intro to ML", "Machine Learning Quiz", "Test it Out!", "Guessing Game" };
	private final String[] tabButtonTooltips = { "Introduction to Machine Learning", "Trivia quiz!",
			"Live demonstations", "Value guessing game" };
	// Intro fields
	private final String TAB = "        ";
	private final String[] INTRO_DESCRIPTIONS = {
			TAB + "As humans, we often learn best through trying out and experiencing things firsthand. Whether we do something differently and end up performing exceptionally well or make a mistake that results in an unwanted result, we gain insights based on the quality of the experience. However, despite having the ability to think critically, the average human brain can only process data at a rate of 60 bits per second."
					+ "\n\n" + TAB
					+ "On the other hand, we have machines to assist us in performing many of our duties. Although some of today's modern supercomputers can process up to 5.5 gigabytes every second, it is argued that they lack the common sense and real-world experience to make decisions. A machine can only produce output based on input provided by humans."
					+ "\n\n" + TAB
					+ "Despite the differences between humans and bots, do you believe that both can work in harmony to achieve maximum potential?",
			TAB + "And this is where machine learning makes its entry. This vast field attempts to simulate the human brain in various different ways to make informed predictions and/or decisions. Doing so combines the speed of machines with some degree of human intelligence to quickly produce meaningful and human-like outputs. Many chatbots like Bing AI, Google Bard, and ChatGPT are using machine learning as an integral part of their products."
					+ "\n\n" + TAB
					+ "Most computer programs use data and algorithms specified by developers to make decisions. However, what distinguishes artificial intelligence is that it obtains massive amounts of data from a source which it uses to create its own algorithms. This allows machine learning to assist us in a variety of tasks, such as making predictions/recommendations and optimizing results.",
			TAB + "Due to its extensible and versatile nature, more fields are beginning to incorporate machine learning into their work processes. As decisions based on money are almost always quantitative, many fields in finance have been among the first to implement machine learning. Even in banks, these algorithms assist in making profitable decisions and detecting suspicious and/or fraudulent behaviour."
					+ "\n\n" + TAB
					+ "One of the most significant applications of machine learning in finance is the process of optimization. By using this technique, alorithms can predict an input value that will maximize/minimize an output value. Such applications can play a major role in maximizing profits and/or reducing the level of risk."
					+ "\n\n" + TAB
					+ "Right now, there are a few software applications that claim to know how to \"smartly invest\" money. These apps process data from a huge bank of stocks, and use it to extrapolate potential future values. It must still be considered that that these technologies come with a lot of risks and therefore have mixed user-reviews.",
			TAB + "Of course, these algorithms will still need a reasonable level of human intervention to perform to the best of their ability. As a general rule of thumb, more unverified data creates a greater risk of the AI producing undesired results. Software developers must therefore exercise extreme caution in this field, as a single mistake can result in a irreversible decision or outcome."
					+ "\n\n" + TAB
					+ "To counter these risks, most countries have regulations outlining the safe and ethical use of computer software. Documents such as the CIPS (Canada's Association of Information Technology) act as \"codes of conduct\" for developers, with reasonable demands to act in a manner that benefits all parties involved."
					+ "\n\n" + TAB
					+ "However, this does not change the fact that nearly a fifth of the workforce is worried about their careers becoming obsolete. Experts are however quoting that artificial intelligence can be linked to the analogy of a car. Despite cars having the potential to transport humans at a faster rate than walking, they still require a human behind the wheel. Similarly, many people foresee AI making their jobs easier rather that replacing them entirely.",
			TAB + "In finance, applications of machine learning include cybersecurity, working with cryptocurrencies, and making investments. It is estimated that by 2030, the majority of major banks will be using machine learning to optimize interest rates."
					+ "\n\n" + TAB
					+ "If you're worried about losing your job or being replaced by a robot, keep in mind that machines cannot replace certain human traits such as consciousness and the ability to think originally. To learn more about this topic, you can use the links on the bottom-right of the page."
	};
	// Quiz fields
	private final String[] QUIZ_QUESTIONS = {
			"Markowitz's Mean-Variance Optimization is an algorithm in finance that maximizes the ___ based on the ___.",
			"What is the name of the measure used to calculate the overall ratio of accurate over total observations?",
			"When working with large datasets in finance, how are similar sets of information often grouped together?",
			"The process of compressing financial datasets through machine learning is referred to as ___.",
			"In the process of algorithmic trading, algorithms analyze stock graphs to ___ values.",
			"How do machine learning algorithms perform backtesting to obtain current trends",
			"When multiple machine learning algorithms are put together, this is known as learning through ___.",
			"Which of the following activities are potentially capable of being detected by machine learning models?",
			"One of the most common uses of machine learning in finance is ___",
			"When can machine learning be relied on as valid source of information?"
	};
	private final String[][] QUIZ_OPTIONS = {
			{ "profit, enpenditure", "returns, risk", "reliability, action", "profitability, amount of work" },
			{ "efficiency", "scalability", "precision", "exactness" },
			{ "by creating a curve of best fit", "by dividing the matrix into subsections",
					"by removing outliers in order", "through a clustering analysis" },
			{ "polarization", "linear sorting", "dimensionality reduction", "data grouping" },
			{ "extrapolate", "simulate", "calculate", "interpolate" },
			{ "by comparing random values", "based on current values", "by making predictions from previous values",
					"through trial and error" },
			{ "nested algorithms", "combined algorithms", "unification", "ensemble learning" },
			{ "credit fraud", "identity theft", "suspicious activity", "all of the above" },
			{ "maximizing revenues", "maximizing profit", "reducing risks", "calculating payments" }, { "always",
					"only if a large number of datasets is used", "only when data is verified by humans", "never" }
	};
	private final int[] QUIZ_CORRECT_ANSWERS = { 1, 2, 3, 2, 0, 2, 3, 3, 1, 2 };
	private final String[] QUIZ_ANSWERFEEDBACK = { "After all, even the best in their fields take risks.",
			"Precision is a measure of the success rate (passed attempts / total attempts).",
			"Large chunks of data must define something...",
			"That's machine learning... the art of creating algorithms from data.",
			"Extrapolation is the process of predicting values outside of a given range.",
			"It always helps to have information about the past.",
			"Sometimes, one algorithm just won't cut it.",
			"Machine learning plays an important role in financial security.",
			"That's why it's frequently used in business and other financial activities.",
			"Humans will continue to play a role in AI-assisted algorithms." };
	private final String[] QUIZ_FEEDBACK = { "Better luck next time...", // 0 to 2 points
			"You probably made a few lucky guesses...", // 3 to 4 points
			"Not bad, but still room for improvement...", // 5 to 7 points
			"Well played!\n\nYou seem to have good knowledge on machine learning.", // 8 to 9 points
			"Congratulations! You obtained a perfect score!\n\nBe sure to share the knowledge with others..." // 10
																												// points
	};
	// Information panel text and link fields
	private final String[][] WEB_LINK_TEXT = {
			{ "AI Finance Banking Companies | BuiltIn", "Applications of ML in Finance | CFI",
					"Machine Learning in Finance | Coursera" },
			{ "50+ Machine Learning Quizzes | Kaggle", "Machine Learning IT Quiz | SkillValue",
					"10 Machine Learning Facts | HuffPost" },
			{ "Machine Learning Algorithms | ScienceDirect", "Regression Modeling Algorithm | OpenStax",
					"Optimization Algorithms in ML | TDS" },
			{ "Graphing Calculator | Desmos", "Maximum and Minimum Values | ThoughtCo",
					"Computers versus Brains | ScientificAmerican" } };
	private final String[][] WEB_LINKS = {
			{ "https://builtin.com/artificial-intelligence/ai-finance-banking-applications-companies",
					"https://corporatefinanceinstitute.com/resources/data-science/machine-learning-in-finance/",
					"https://www.coursera.org/articles/machine-learning-in-finance" },
			{ "https://www.kaggle.com/general/274373",
					"https://skillvalue.com/en/quiz/machine-learning/",
					"https://www.huffpost.com/entry/machine-learning-10-facts-everyone-needs-to-understand_b_59af169ee4b0d0c16bb5285a" },
			{ "https://www.sciencedirect.com/topics/engineering/machine-learning-algorithm",
					"https://openstax.org/books/introductory-statistics/pages/12-3-the-regression-equation",
					"https://towardsdatascience.com/understanding-optimization-algorithms-in-machine-learning-edfdb4df766b" },
			{ "https://www.desmos.com/calculator",
					"https://www.thoughtco.com/what-are-the-maximum-and-minimum-3126236",
					"https://www.scientificamerican.com/article/computers-vs-brains/" } };
	private final String[] LEARN_MORE_INFO = {
			"Ever since computers became an indispensable part of our lives, these gadgets have drastically changed how we perform everyday tasks. By assisting us with a wide variety of computational processes, technology is undoubtedly playing a bigger role in many of our responsibilities as humans.\n\n"
					+ "In the 1980s, owning a personal computer made you the talk of the town. Later in the 2000s, people gradually grew accustomed to using technology for leisure activities. And now in 2023, intelligent systems like ChatGPT and Bing AI are already becoming capable of generating human-like responses to queries.\n\n"
					+ "This has all been made possible due to machine learning; the branch of artificial intelligence that uses datasets to create structured algorithms. Apart from its vital role in computer science, machine learning is also applied in a variety of finance-based fields to aid in making optimal decisions.\n\n",
			"If you think you know all there is about machine learning or would like to test your knowledge of the subject, take our interactive quiz! Mind you though, it certainly isn't easy!\n\n"
					+ "You will be asked ten multiple-choice questions about the impacts of and key terms regarding machine learning concepts in finance. Each question only has one correct answer. You can retake the quiz as many times as you wish or until you obtain a perfect score.\n\n"
					+ "Although machine learning is one of the most advanced fields in computer science, having a better understanding of the topic can also enable us to predict the future of our world and the role that this incredible technology will play in our lives.\n\n",
			"And here comes the best part! Despite the complexity of many machine learning algorithms, we have taken a simpler one and broken it down into easily understandable chunks.\n\n"
					+ "The algorithm of recursive differentiation often comes in incredibly handy for analyzing coordinate-based data (x/y value pairs). For simplicity, this demonstration uses equal intervals across input values to make predictions of output values.\n\n"
					+ "Just pick a scenario, punch in values of your choosing, and let the algorithm perform its magic! For clarity, all steps of the process are displayed in detail within an embedded slideshow. Apart from the provided examples, this algorithm can also be used in various real-life situations.\n\n",
			"By using recursive differentiation, computers can predict a value based on its surrounding values. By how does this algorithm compare to human-made predictions?\n\n"
					+ "This test will help you find out how similarly you think compared to the algorithm. For each question, you will receive a score from 1 (for guessing the farthest value) to 10 (for guessing the closest value). Your objective is to try as score as many points as possible, up to 100.\n\n"
					+ "If you have not already done so, it is highly recommended that you review the demonstrations before proceeding with the test. The test can only be taken once, so give it your best shot!\n\n"
	};
	// Guessing test fields
	private final int[][] TEST_Y_VALUES = {
			{ 3, 5, 7, 4 },
			{ 6, 8, 9, 2 },
			{ 7, 8, 6, 3 },
			{ 4, 9, 3, 1 },
			{ 2, 5, 4, 3 },
			{ 1, 9, 8, 6 },
			{ 4, 5, 4, 3 },
			{ 8, 9, 7, 5 },
			{ 4, 7, 8, 6 },
			{ 5, 6, 2, 1 }
	};
	private final String[][] TEST_OPTIONS = {
			{
					"2.68", "1.62", "3.91", "2.48", "3.07"
			},
			{
					"3.12", "2.74", "1.09", "2.61", "3.78"
			},
			{
					"2.45", "3.17", "1.74", "1.44", "2.01"
			},
			{
					"2.84", "3.16", "2.38", "3.89", "1.76"
			},
			{
					"2.09", "3.05", "1.85", "2.48", "3.14"
			},
			{
					"3.49", "1.79", "2.27", "1.13", "3.29"
			},
			{
					"1.88", "3.72", "1.85", "2.46", "2.97"
			},
			{
					"3.25", "1.71", "3.27", "2.47", "3.37"
			},
			{
					"2.63", "3.46", "1.59", "2.88", "3.06"
			},
			{
					"1.58", "2.64", "1.78", "3.46", "2.54"
			}
	};
	private final int[] TEST_CORRECT_ANSWERS = {
			4, 1, 2, 4, 0, 2, 2, 1, 3, 0
	};
	private final String[] TEST_FEEDBACK = { "You're the next human supercomputer!",
			"You're thinking like some sort of machine. Good work!",
			"Not the best, but not the worst either...",
			"A fair attempt...",
			"Were you guessing minimums instead of maximums?" };

	// Fields for menu
	private JMenuBar menuBar = new JMenuBar();
	private JMenu homeMenu = new JMenu("Home");
	private JMenu helpMenu = new JMenu("Help");
	private JMenu otherMenu = new JMenu("Other Frames");
	private JMenuItem[] homeMenuItems = new JMenuItem[2];
	private JMenuItem[] helpMenuItems = new JMenuItem[1];
	private JMenuItem[] otherMenuItems = new JMenuItem[3];

	// Fields for main and information sections of display
	private JPanel mainSection = new JPanel();
	private JPanel infoSection = new JPanel();

	// Fields for main section
	private JLabel iconLabel = new JLabel(IMAGEICON_LOGO);
	private JLabel mainTitle = new JLabel(WINDOW_TITLE);
	private JPanel mainSectionDisplay = new JPanel();
	private JButton[] tabButtons = new JButton[4];
	private JPanel[] tabPanels = new JPanel[4];

	// Fields for information section
	private JLabel infoTitle1 = new JLabel("More Info");
	private JLabel infoTitle2 = new JLabel("Related Links");
	private JPanel infoTextCont1 = new JPanel();
	private JPanel infoTextCont2 = new JPanel();
	private JTextArea infoTextArea1 = new JTextArea();
	private JTextArea infoTextArea2 = new JTextArea();
	private JButton[] linkButtons = new JButton[3];

	// Fields for first panel (introduction)
	private JLabel chartTitle = new JLabel("Introduction to Machine Learning");
	private JButton[] introTabButtons = new JButton[5];
	private JButton introPrevButton = new JButton("<");
	private JButton introNextButton = new JButton(">");
	private JLabel sourceLabel = new JLabel("All images have been labelled as free for use by Google.");
	private JLabel[] introPictures = new JLabel[5];
	private JPanel introTextCont = new JPanel();
	private JTextArea introTextArea = new JTextArea();

	// Fields for second panel (quiz)
	private JLabel quizTitle = new JLabel("Machine Learning Quiz - Finance Edition");
	private JLabel questionLabel = new JLabel("Click the \"START QUIZ\" button to begin!");
	private JButton quizStartButton = new JButton("START QUIZ!");
	private JButton[] optionButtons = new JButton[4];
	private JLabel quizNumLabel = new JLabel("Question: ---");
	private JLabel quizScoreLabel = new JLabel("Score: ---");
	private int quizScore = 0;
	private int quizQuestionIndex = -1; // Quiz has not yet been started

	// Fields for third panel (age slider)
	private JLabel demoTitle = new JLabel("Interactive ML demo - RECURSIVE DIFFERENTIATION algorithm");
	private JPanel demoPanel = new DemoPanel();

	// Fields for fourth panel (guessing game)
	private JLabel selfTestTitle = new JLabel("Guessing Game - Maximum Values");
	private JLabel questionLabel2 = new JLabel("Click the \"START TEST\" button to begin!");
	private JButton quizStartButton2 = new JButton("START TEST!");
	private JButton quizHelpButton = new JButton("?");
	private JButton[] optionButtons2 = new JButton[5];
	private JLabel quizNumLabel2 = new JLabel("Question: ---");
	private JLabel quizScoreLabel2 = new JLabel("Score: ---");
	private int quizScore2 = 0;
	private int quizQuestionIndex2 = -1; // Test has not yet been started

	// Indexes of current tabs displayed
	private int currentTab = 0;
	private int currentIntroTab = 0;

	// Constructor
	public WindowFrame() {

		// Setup window properties
		setTitle(WINDOW_TITLE);
		setSize(1920, 1080);
		setResizable(false);
		setIconImage(IMAGE_LOGO);
		setLayout(null);

		// Create and add options to home menu
		homeMenuItems[0] = new JMenuItem("Refresh");
		homeMenuItems[0].addActionListener(this);
		homeMenuItems[1] = new JMenuItem("Exit");
		homeMenuItems[1].addActionListener(this);

		for (JMenuItem currentItem : homeMenuItems) {
			homeMenu.add(currentItem);
		}

		// Create and add options to help menu
		helpMenuItems[0] = new JMenuItem("Directions");
		helpMenuItems[0].addActionListener(this);

		for (JMenuItem currentItem2 : helpMenuItems) {
			helpMenu.add(currentItem2);
		}

		// Create and add options to other frames menu
		otherMenuItems[0] = new JMenuItem("Switch to 1");
		otherMenuItems[0].addActionListener(this);
		otherMenuItems[1] = new JMenuItem("Switch to 2");
		otherMenuItems[1].addActionListener(this);
		otherMenuItems[2] = new JMenuItem("Switch to 3");
		otherMenuItems[2].addActionListener(this);

		for (JMenuItem currentItem3 : otherMenuItems) {
			otherMenu.add(currentItem3);
		}

		// Add all menus to main menu
		menuBar.add(homeMenu);
		menuBar.add(helpMenu);

		// Add the menu bar
		setJMenuBar(menuBar);
		menuBar.setVisible(true);

		// Add the main section panel
		mainSection.setBounds(0, 0, 1521, 1080);
		mainSection.setBackground(MAIN_BKCOLOR);
		mainSection.setBorder(DEFAULT_BORDER);
		mainSection.setVisible(true);
		mainSection.setLayout(null);
		add(mainSection);

		// Add the info section panel
		infoSection.setBounds(1520, 0, 400, 1080);
		infoSection.setBackground(INFO_BKCOLOR);
		infoSection.setBorder(DEFAULT_BORDER);
		infoSection.setVisible(true);
		infoSection.setLayout(null);
		add(infoSection);

		// Add the main section icon
		iconLabel.setBounds(50, 40, 64, 64);
		mainSection.add(iconLabel);

		// Add the main section title
		mainTitle.setBounds(150, 25, 1200, 100);
		mainTitle.setFont(TITLE_FONT);
		mainSection.add(mainTitle);

		// Add the main section display
		mainSectionDisplay.setBounds(50, 200, 1400, 750);
		mainSectionDisplay.setBorder(DEFAULT_BORDER);
		mainSectionDisplay.setLayout(null);
		mainSection.add(mainSectionDisplay);

		// Configure and add the tab buttons and tab panels
		for (int count = 0; count < 4; count++) {

			// Add current tab button
			BTN_BIG_POSITIONS[count] = new Rectangle(50 + (count * 350), 150, 350, 50);
			BTN_SMALL_POSITIONS[count] = new Rectangle(50 + (count * 350), 160, 350, 40);
			tabButtons[count] = new JButton(tabButtonText[count]);
			tabButtons[count].setToolTipText(tabButtonTooltips[count]);
			tabButtons[count].setBounds(BTN_BIG_POSITIONS[count]);
			tabButtons[count].setCursor(HAND_CURSOR);
			tabButtons[count].setBorder(DEFAULT_BORDER);
			tabButtons[count].setFont(BUTTON_FONT);
			tabButtons[count].addActionListener(this);
			mainSection.add(tabButtons[count]);

			// Add current tab panel
			tabPanels[count] = new JPanel();
			tabPanels[count].setBounds(0, 0, 1400, 750);
			tabPanels[count].setBackground(new Color(150 + (count * 25), 250, 250 - (count * 25)));
			tabPanels[count].setBorder(DEFAULT_BORDER);
			tabPanels[count].setLayout(null);
			mainSectionDisplay.add(tabPanels[count]);

		}

		// Setup the first panel (introduction)
		chartTitle.setFont(SUBTITLE_FONT);
		chartTitle.setBounds(500, 20, 1000, 50);
		tabPanels[0].add(chartTitle);

		for (int count = 0; count < 5; count++) {

			// Add images
			introPictures[count] = new JLabel(INTRO_IMAGES[count]);
			introPictures[count].setBounds(40, 100, 580, 580);
			introPictures[count].setBorder(BOLD_BORDER);
			tabPanels[0].add(introPictures[count]);

			// Add tab buttons
			TABBTN_BIG_POSITIONS[count] = new Rectangle(620 + (count * 148), 90, 148, 50);
			TABBTN_SMALL_POSITIONS[count] = new Rectangle(620 + (count * 148), 100, 148, 40);
			String countString = Integer.toString(count + 1);
			introTabButtons[count] = new JButton(countString);
			introTabButtons[count].setToolTipText("Slide " + countString);
			introTabButtons[count].setBounds(TABBTN_BIG_POSITIONS[count]);
			introTabButtons[count].setCursor(HAND_CURSOR);
			introTabButtons[count].setBorder(DEFAULT_BORDER);
			introTabButtons[count].setFont(BUTTON_FONT);
			introTabButtons[count].addActionListener(this);
			tabPanels[0].add(introTabButtons[count]);

		}
		;

		introTextCont.setBounds(619, 140, 741, 540);
		introTextCont.setBorder(BOLD_BORDER);
		introTextCont.setBackground(new Color(255, 255, 255));
		introTextCont.setCursor(TEXT_CURSOR);
		introTextCont.setLayout(null);
		tabPanels[0].add(introTextCont);

		introTextArea.setBounds(31, 30, 680, 450);
		introTextArea.setFont(MEDIUM_FONT);
		introTextArea.setEditable(false);
		introTextArea.setLineWrap(true);
		introTextArea.setWrapStyleWord(true);
		introTextCont.add(introTextArea);

		introPrevButton.setBounds(30, 480, 100, 30);
		introPrevButton.setCursor(HAND_CURSOR);
		introPrevButton.setToolTipText("Previous slide");
		introPrevButton.setFont(BUTTON_FONT);
		introPrevButton.addActionListener(this);
		introTextCont.add(introPrevButton);

		introNextButton.setBounds(610, 480, 100, 30);
		introNextButton.setCursor(HAND_CURSOR);
		introNextButton.setToolTipText("Next slide");
		introNextButton.setFont(BUTTON_FONT);
		introNextButton.addActionListener(this);
		introTextCont.add(introNextButton);

		sourceLabel.setFont(LINK_FONT);
		sourceLabel.setBounds(10, 720, 500, 30);
		tabPanels[0].add(sourceLabel);

		// Setup the second panel (quiz)
		quizTitle.setFont(SUBTITLE_FONT);
		quizTitle.setBounds(25, 10, 1000, 50);
		tabPanels[1].add(quizTitle);

		questionLabel.setFont(SUBTITLE_FONT);
		questionLabel.setBounds(25, 100, 1350, 60);
		tabPanels[1].add(questionLabel);

		quizStartButton.setFont(SUBTITLE_FONT);
		quizStartButton.setBounds(540, 30, 400, 60);
		quizStartButton.setCursor(HAND_CURSOR);
		quizStartButton.setToolTipText("Start the quiz!");
		quizStartButton.addActionListener(this);
		tabPanels[1].add(quizStartButton);

		quizNumLabel.setFont(SUBTITLE_FONT);
		quizNumLabel.setBounds(1125, 20, 275, 40);
		tabPanels[1].add(quizNumLabel);

		quizScoreLabel.setFont(SUBTITLE_FONT);
		quizScoreLabel.setBounds(1125, 50, 275, 60);
		tabPanels[1].add(quizScoreLabel);

		// Add option buttons
		for (int count = 0; count < 4; count++) {
			optionButtons[count] = new JButton("---");
			optionButtons[count].setEnabled(false);
			optionButtons[count].setBounds(50, 200 + (count * 120), 1300, 120);
			optionButtons[count].setCursor(HAND_CURSOR);
			optionButtons[count].setFont(BUTTON_FONT);
			optionButtons[count].setFocusPainted(false);
			optionButtons[count].addActionListener(this);
			tabPanels[1].add(optionButtons[count]);
		}

		// Setup the third panel (demo panel)
		demoTitle.setFont(SUBTITLE_FONT);
		demoTitle.setBounds(25, 10, 1000, 50);
		tabPanels[2].add(demoTitle);

		// Add the demo panel
		tabPanels[2].add(demoPanel);

		// Setup the fourth panel (guessing game)
		selfTestTitle.setFont(SUBTITLE_FONT);
		selfTestTitle.setBounds(25, 10, 400, 50);
		tabPanels[3].add(selfTestTitle);

		questionLabel2.setFont(SUBTITLE_FONT);
		questionLabel2.setBounds(25, 100, 1250, 60);
		tabPanels[3].add(questionLabel2);

		quizStartButton2.setFont(SUBTITLE_FONT);
		quizStartButton2.setBounds(540, 30, 400, 60);
		quizStartButton2.setCursor(HAND_CURSOR);
		quizStartButton2.setToolTipText("Start the test!");
		quizStartButton2.addActionListener(this);
		tabPanels[3].add(quizStartButton2);

		quizHelpButton.setFont(SUBTITLE_FONT);
		quizHelpButton.setBounds(1290, 120, 60, 60);
		quizHelpButton.setCursor(HAND_CURSOR);
		quizHelpButton.setToolTipText("Help");
		quizHelpButton.addActionListener(this);
		tabPanels[3].add(quizHelpButton);

		quizNumLabel2.setFont(SUBTITLE_FONT);
		quizNumLabel2.setBounds(1125, 20, 275, 40);
		tabPanels[3].add(quizNumLabel2);

		quizScoreLabel2.setFont(SUBTITLE_FONT);
		quizScoreLabel2.setBounds(1125, 50, 275, 60);
		tabPanels[3].add(quizScoreLabel2);

		// Add option buttons
		for (int count = 0; count < 5; count++) {
			optionButtons2[count] = new JButton("[ ??? ]");
			optionButtons2[count].setEnabled(false);
			optionButtons2[count].setBounds(50, 200 + (count * 100), 1300, 100);
			optionButtons2[count].setCursor(HAND_CURSOR);
			optionButtons2[count].setFont(BUTTON_FONT);
			optionButtons2[count].setFocusPainted(false);
			optionButtons2[count].addActionListener(this);
			tabPanels[3].add(optionButtons2[count]);
		}

		// Add the information titles
		infoTitle1.setBounds(140, 0, 400, 100);
		infoTitle1.setFont(SUBTITLE_FONT);
		infoSection.add(infoTitle1);

		infoTitle2.setBounds(120, 740, 400, 100);
		infoTitle2.setFont(SUBTITLE_FONT);
		infoSection.add(infoTitle2);

		// Add the information text containers and boxes
		infoTextCont1.setBounds(25, 100, 340, 640);
		infoTextCont1.setBorder(DEFAULT_BORDER);
		infoTextCont1.setBackground(new Color(255, 255, 255));
		infoTextCont1.setCursor(TEXT_CURSOR);
		infoTextCont1.setLayout(null);
		infoSection.add(infoTextCont1);

		infoTextArea1.setBounds(10, 10, 320, 620);
		infoTextArea1.setFont(NORMAL_FONT);
		infoTextArea1.setEditable(false);
		infoTextArea1.setLineWrap(true);
		infoTextArea1.setWrapStyleWord(true);
		infoTextCont1.add(infoTextArea1);

		infoTextCont2.setBounds(25, 840, 340, 150);
		infoTextCont2.setBorder(DEFAULT_BORDER);
		infoTextCont2.setBackground(new Color(255, 255, 255));
		infoTextCont2.setLayout(null);
		infoSection.add(infoTextCont2);

		infoTextArea2.setBounds(10, 10, 320, 130);
		infoTextArea2.setFont(NORMAL_FONT);
		infoTextArea2.setEditable(false);
		infoTextArea2.setLineWrap(true);
		infoTextArea2.setWrapStyleWord(true);
		infoTextCont2.add(infoTextArea2);

		// Configure and add the link buttons
		for (int count = 0; count < 3; count++) {
			linkButtons[count] = new JButton(tabButtonText[count]);
			linkButtons[count].setBounds(10, 10 + (count * 40), 300, 30);
			linkButtons[count].setCursor(HAND_CURSOR);
			linkButtons[count].setBorder(DEFAULT_BORDER);
			linkButtons[count].setFont(LINK_FONT);
			linkButtons[count].setForeground(Color.BLUE);
			linkButtons[count].setBorderPainted(false);
			linkButtons[count].setBackground(Color.WHITE);
			linkButtons[count].addActionListener(this);
			infoTextArea2.add(linkButtons[count]);
		}

		// Show the window
		setVisible(true);

		// Open first tab by default
		setCurrentTab(0);
		setCurrentIntroTab(0);

		// Show instructions
		JOptionPane.showMessageDialog(this, "Welcome!\n\n" + INSTRUCTIONS);

	}

	// Utility methods
	private void openLink(String urlString) {
		try {
			URL url = new URL(urlString.toString());
			URI uri = url.toURI();
			Desktop.getDesktop().browse(uri);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private void nextQuestion(int answerGiven) {

		// Validate answer given (unless quiz was just started)
		if (answerGiven != -1) {
			int correctAnswerIndex = QUIZ_CORRECT_ANSWERS[quizQuestionIndex];
			if (answerGiven == correctAnswerIndex) {
				JOptionPane.showMessageDialog(this, "Correct (+1)!\n\n" + QUIZ_ANSWERFEEDBACK[quizQuestionIndex]);
				quizScore++;
			} else {
				JOptionPane.showMessageDialog(this,
						"Wrong...\n\nThe correct answer is:\n" + QUIZ_OPTIONS[quizQuestionIndex][correctAnswerIndex]
								+ "\n\n" + QUIZ_ANSWERFEEDBACK[quizQuestionIndex]);
			}
		} else {
			quizStartButton.setEnabled(false);
		}

		// Check whether quiz has ended
		if (quizQuestionIndex == 9) {

			// Announce result with feedback message
			int feedbackIndex;
			if (quizScore == 10) {
				feedbackIndex = 4;
			} else if (quizScore >= 8) {
				feedbackIndex = 3;
			} else if (quizScore >= 5) {
				feedbackIndex = 2;
			} else if (quizScore >= 3) {
				feedbackIndex = 1;
			} else {
				feedbackIndex = 0;
			}

			JOptionPane.showMessageDialog(this, "Your score is " + quizScore + "!\n\n" + QUIZ_FEEDBACK[feedbackIndex]);
			quizQuestionIndex = -1;
			quizScore = 0;
			questionLabel.setText("Click the button above for an opportunity to improve your score.");
			quizNumLabel.setText("Question: ---");
			quizStartButton.setText("RETRY QUIZ");
			for (int count = 0; count < 4; count++) {
				optionButtons[count].setEnabled(false);
				optionButtons[count].setText("---");
			}
			quizStartButton.setEnabled(true);

		} else {

			// Go to next question and update labels
			quizQuestionIndex++;
			quizNumLabel.setText("Question: " + (quizQuestionIndex + 1) + " of 10");

			// Display next question with answers
			questionLabel.setText((quizQuestionIndex + 1) + ") " + QUIZ_QUESTIONS[quizQuestionIndex]);
			for (int count = 0; count < 4; count++) {
				optionButtons[count].setEnabled(true);
				optionButtons[count].setText(QUIZ_OPTIONS[quizQuestionIndex][count]);
			}

		}

		// Update score label
		quizScoreLabel.setText("Score: " + Integer.toString(quizScore));

	}

	private void nextTestQuestion(int answerGiven) {

		// Add points based on answer
		if (answerGiven != -1) {

			if (answerGiven == TEST_CORRECT_ANSWERS[quizQuestionIndex2]) {
				quizScore2 += 10;
			} else {
				quizScore2 += 1 + (int) Math.floor(Math.random() * 4);
			}

			// Disable all option buttons
			for (int count = 0; count < 5; count++) {
				optionButtons2[count].setEnabled(false);
				if (quizQuestionIndex2 == 9) {
					optionButtons2[count].setText("---");
				}
			}

		} else {

			quizStartButton2.setText("IN PROGRESS...");
			quizStartButton2.setEnabled(false);

		}

		// Check whether quiz has ended
		if (quizQuestionIndex2 == 9) {

			// Announce result with feedback message
			int feedbackIndex;
			if (quizScore2 >= 80) {
				feedbackIndex = 0;
			} else if (quizScore2 >= 60) {
				feedbackIndex = 1;
			} else if (quizScore2 >= 40) {
				feedbackIndex = 2;
			} else if (quizScore2 >= 20) {
				feedbackIndex = 3;
			} else {
				feedbackIndex = 4;
			}

			JOptionPane.showMessageDialog(this,
					"Your accuracy score is " + quizScore2 + "%!\n\n" + TEST_FEEDBACK[feedbackIndex]);
			quizQuestionIndex2 = -1;
			questionLabel2.setText("Thank you for taking the self test.");
			quizNumLabel2.setText("Question: N/A");
			quizStartButton2.setText("TEST COMPLETE");
			quizStartButton2.setToolTipText("You cannot repeat the test...");
			quizStartButton2.setEnabled(false);

		} else {

			// Load next question after a brief delay
			new java.util.Timer().schedule(new java.util.TimerTask() {

				@Override
				public void run() {

					// Go to next question and update labels
					quizQuestionIndex2++;
					quizNumLabel2.setText("Question: " + (quizQuestionIndex2 + 1) + " of 10");

					// Display next question with answers
					String currentLetter = LETTERS[quizQuestionIndex2];
					String questionText = "{ " + currentLetter + "(1) = " + TEST_Y_VALUES[quizQuestionIndex2][0]
							+ ", " + currentLetter + "(2) = " + TEST_Y_VALUES[quizQuestionIndex2][1]
							+ ", " + currentLetter + "(3) = " + TEST_Y_VALUES[quizQuestionIndex2][2]
							+ ", " + currentLetter + "(4) = " + TEST_Y_VALUES[quizQuestionIndex2][3]
							+ " } -> maximum curve value between " + currentLetter + "(1) and " + currentLetter
							+ "(4) occurs when x = ___";
					questionLabel2.setText((quizQuestionIndex2 + 1) + ") " + questionText);
					for (int count = 0; count < 5; count++) {
						optionButtons2[count].setEnabled(true);
						optionButtons2[count].setText(TEST_OPTIONS[quizQuestionIndex2][count]);
					}

				}
			}, 100);

		}

		// Update score label
		quizScoreLabel2.setText("Score: " + Integer.toString(quizScore2) + "%");

	}

	@Override
	public void actionPerformed(ActionEvent e) {

		// Find out which component was clicked
		Object target = e.getSource();

		// Handle selection of menu options
		if (target.equals(homeMenuItems[0])) {

			// Reset current tabs
			setCurrentTab(0);
			setCurrentIntroTab(0);

		} else if (target.equals(homeMenuItems[1])) {

			// Hide window
			int answer = JOptionPane.showConfirmDialog(null,
					"Are you sure you want to quit?\n\nAll data from this session will be cleared.");
			if (answer == 0) {
				System.exit(0);
			}

		} else if (target.equals(helpMenuItems[0])) {

			// Show instructions
			JOptionPane.showMessageDialog(this, INSTRUCTIONS);

		}

		// Handle switching tabs by clicking buttons
		if (target.equals(tabButtons[0])) {
			// Show JFreeChart
			setCurrentTab(0);
		} else if (target.equals(tabButtons[1])) {
			// Show quiz panel
			setCurrentTab(1);
		} else if (target.equals(tabButtons[2])) {
			// Show demo panel
			setCurrentTab(2);
		} else if (target.equals(tabButtons[3])) {
			// Show self test panel
			setCurrentTab(3);
		}

		// Handle switching intro tabs by selecting tabs
		if (target.equals(introTabButtons[0])) {
			setCurrentIntroTab(0);
		} else if (target.equals(introTabButtons[1])) {
			setCurrentIntroTab(1);
		} else if (target.equals(introTabButtons[2])) {
			setCurrentIntroTab(2);
		} else if (target.equals(introTabButtons[3])) {
			setCurrentIntroTab(3);
		} else if (target.equals(introTabButtons[4])) {
			setCurrentIntroTab(4);
		}

		// Handle switching intro tabs by clicking left/right buttons
		if (target.equals(introPrevButton)) {
			setCurrentIntroTab(currentIntroTab - 1);
		} else if (target.equals(introNextButton)) {
			setCurrentIntroTab(currentIntroTab + 1);
		}

		// Handle quiz panel actions
		if (target.equals(quizStartButton)) {
			nextQuestion(-1);
		}
		for (int count = 0; count < 4; count++) {
			if (target.equals(optionButtons[count])) {
				nextQuestion(count);
				break;
			}
		}

		// Handle self test panel actions
		if (target.equals(quizStartButton2)) {
			nextTestQuestion(-1);
		}
		for (int count = 0; count < 5; count++) {
			if (target.equals(optionButtons2[count])) {
				nextTestQuestion(count);
				break;
			}
		}
		if (target.equals(quizHelpButton)) {
			JOptionPane.showMessageDialog(this,
					"Not sure how it works?\n\nReturn to the previous frame to learn more\nabout the recursive differentiation algorithm.");
			setCurrentTab(2);
		}

		// Handle opening links by clicking buttons
		for (int count = 0; count < 3; count++) {
			if (target.equals(linkButtons[count])) {
				openLink(WEB_LINKS[currentTab][count]);
			}
		}

	}

	// Getters and setters
	public void setMenuBar(JMenuBar menuBar) {
		this.menuBar = menuBar;
	}

	public JMenu getHomeMenu() {
		return homeMenu;
	}

	public void setHomeMenu(JMenu homeMenu) {
		this.homeMenu = homeMenu;
	}

	public JMenu getHelpMenu() {
		return helpMenu;
	}

	public void setHelpMenu(JMenu helpMenu) {
		this.helpMenu = helpMenu;
	}

	public JMenu getOtherMenu() {
		return otherMenu;
	}

	public void setOtherMenu(JMenu otherMenu) {
		this.otherMenu = otherMenu;
	}

	public JMenuItem[] getHomeMenuItems() {
		return homeMenuItems;
	}

	public void setHomeMenuItems(JMenuItem[] homeMenuItems) {
		this.homeMenuItems = homeMenuItems;
	}

	public JMenuItem[] getHelpMenuItems() {
		return helpMenuItems;
	}

	public void setHelpMenuItems(JMenuItem[] helpMenuItems) {
		this.helpMenuItems = helpMenuItems;
	}

	public JMenuItem[] getOtherMenuItems() {
		return otherMenuItems;
	}

	public void setOtherMenuItems(JMenuItem[] otherMenuItems) {
		this.otherMenuItems = otherMenuItems;
	}

	public JPanel getMainSection() {
		return mainSection;
	}

	public void setMainSection(JPanel mainSection) {
		this.mainSection = mainSection;
	}

	public JPanel getInfoSection() {
		return infoSection;
	}

	public void setInfoSection(JPanel infoSection) {
		this.infoSection = infoSection;
	}

	public JLabel getIconLabel() {
		return iconLabel;
	}

	public void setIconLabel(JLabel iconLabel) {
		this.iconLabel = iconLabel;
	}

	public JLabel getMainTitle() {
		return mainTitle;
	}

	public void setMainTitle(JLabel mainTitle) {
		this.mainTitle = mainTitle;
	}

	public JPanel getMainSectionDisplay() {
		return mainSectionDisplay;
	}

	public void setMainSectionDisplay(JPanel mainSectionDisplay) {
		this.mainSectionDisplay = mainSectionDisplay;
	}

	public JButton[] getTabButtons() {
		return tabButtons;
	}

	public void setTabButtons(JButton[] tabButtons) {
		this.tabButtons = tabButtons;
	}

	public JPanel[] getTabPanels() {
		return tabPanels;
	}

	public void setTabPanels(JPanel[] tabPanels) {
		this.tabPanels = tabPanels;
	}

	public JLabel getInfoTitle1() {
		return infoTitle1;
	}

	public void setInfoTitle1(JLabel infoTitle1) {
		this.infoTitle1 = infoTitle1;
	}

	public JLabel getInfoTitle2() {
		return infoTitle2;
	}

	public void setInfoTitle2(JLabel infoTitle2) {
		this.infoTitle2 = infoTitle2;
	}

	public JPanel getInfoTextCont1() {
		return infoTextCont1;
	}

	public void setInfoTextCont1(JPanel infoTextCont1) {
		this.infoTextCont1 = infoTextCont1;
	}

	public JPanel getInfoTextCont2() {
		return infoTextCont2;
	}

	public void setInfoTextCont2(JPanel infoTextCont2) {
		this.infoTextCont2 = infoTextCont2;
	}

	public JTextArea getInfoTextArea1() {
		return infoTextArea1;
	}

	public void setInfoTextArea1(JTextArea infoTextArea1) {
		this.infoTextArea1 = infoTextArea1;
	}

	public JTextArea getInfoTextArea2() {
		return infoTextArea2;
	}

	public void setInfoTextArea2(JTextArea infoTextArea2) {
		this.infoTextArea2 = infoTextArea2;
	}

	public JButton[] getLinkButtons() {
		return linkButtons;
	}

	public void setLinkButtons(JButton[] linkButtons) {
		this.linkButtons = linkButtons;
	}

	public JLabel getChartTitle() {
		return chartTitle;
	}

	public void setChartTitle(JLabel chartTitle) {
		this.chartTitle = chartTitle;
	}

	public JButton[] getIntroTabButtons() {
		return introTabButtons;
	}

	public void setIntroTabButtons(JButton[] introTabButtons) {
		this.introTabButtons = introTabButtons;
	}

	public JButton getIntroPrevButton() {
		return introPrevButton;
	}

	public void setIntroPrevButton(JButton introPrevButton) {
		this.introPrevButton = introPrevButton;
	}

	public JButton getIntroNextButton() {
		return introNextButton;
	}

	public void setIntroNextButton(JButton introNextButton) {
		this.introNextButton = introNextButton;
	}

	public JLabel getSourceLabel() {
		return sourceLabel;
	}

	public void setSourceLabel(JLabel sourceLabel) {
		this.sourceLabel = sourceLabel;
	}

	public JLabel[] getIntroPictures() {
		return introPictures;
	}

	public void setIntroPictures(JLabel[] introPictures) {
		this.introPictures = introPictures;
	}

	public JPanel getIntroTextCont() {
		return introTextCont;
	}

	public void setIntroTextCont(JPanel introTextCont) {
		this.introTextCont = introTextCont;
	}

	public JTextArea getIntroTextArea() {
		return introTextArea;
	}

	public void setIntroTextArea(JTextArea introTextArea) {
		this.introTextArea = introTextArea;
	}

	public JLabel getQuizTitle() {
		return quizTitle;
	}

	public void setQuizTitle(JLabel quizTitle) {
		this.quizTitle = quizTitle;
	}

	public JLabel getQuestionLabel() {
		return questionLabel;
	}

	public void setQuestionLabel(JLabel questionLabel) {
		this.questionLabel = questionLabel;
	}

	public JButton getQuizStartButton() {
		return quizStartButton;
	}

	public void setQuizStartButton(JButton quizStartButton) {
		this.quizStartButton = quizStartButton;
	}

	public JButton[] getOptionButtons() {
		return optionButtons;
	}

	public void setOptionButtons(JButton[] optionButtons) {
		this.optionButtons = optionButtons;
	}

	public JLabel getQuizNumLabel() {
		return quizNumLabel;
	}

	public void setQuizNumLabel(JLabel quizNumLabel) {
		this.quizNumLabel = quizNumLabel;
	}

	public JLabel getQuizScoreLabel() {
		return quizScoreLabel;
	}

	public void setQuizScoreLabel(JLabel quizScoreLabel) {
		this.quizScoreLabel = quizScoreLabel;
	}

	public int getQuizScore() {
		return quizScore;
	}

	public void setQuizScore(int quizScore) {
		this.quizScore = quizScore;
	}

	public int getQuizQuestionIndex() {
		return quizQuestionIndex;
	}

	public void setQuizQuestionIndex(int quizQuestionIndex) {
		this.quizQuestionIndex = quizQuestionIndex;
	}

	public JLabel getDemoTitle() {
		return demoTitle;
	}

	public void setDemoTitle(JLabel demoTitle) {
		this.demoTitle = demoTitle;
	}

	public JPanel getDemoPanel() {
		return demoPanel;
	}

	public void setDemoPanel(JPanel demoPanel) {
		this.demoPanel = demoPanel;
	}

	public JLabel getSelfTestTitle() {
		return selfTestTitle;
	}

	public void setSelfTestTitle(JLabel selfTestTitle) {
		this.selfTestTitle = selfTestTitle;
	}

	public JLabel getQuestionLabel2() {
		return questionLabel2;
	}

	public void setQuestionLabel2(JLabel questionLabel2) {
		this.questionLabel2 = questionLabel2;
	}

	public JButton getQuizStartButton2() {
		return quizStartButton2;
	}

	public void setQuizStartButton2(JButton quizStartButton2) {
		this.quizStartButton2 = quizStartButton2;
	}

	public JButton getQuizHelpButton() {
		return quizHelpButton;
	}

	public void setQuizHelpButton(JButton quizHelpButton) {
		this.quizHelpButton = quizHelpButton;
	}

	public JButton[] getOptionButtons2() {
		return optionButtons2;
	}

	public void setOptionButtons2(JButton[] optionButtons2) {
		this.optionButtons2 = optionButtons2;
	}

	public JLabel getQuizNumLabel2() {
		return quizNumLabel2;
	}

	public void setQuizNumLabel2(JLabel quizNumLabel2) {
		this.quizNumLabel2 = quizNumLabel2;
	}

	public JLabel getQuizScoreLabel2() {
		return quizScoreLabel2;
	}

	public void setQuizScoreLabel2(JLabel quizScoreLabel2) {
		this.quizScoreLabel2 = quizScoreLabel2;
	}

	public int getQuizScore2() {
		return quizScore2;
	}

	public void setQuizScore2(int quizScore2) {
		this.quizScore2 = quizScore2;
	}

	public int getQuizQuestionIndex2() {
		return quizQuestionIndex2;
	}

	public void setQuizQuestionIndex2(int quizQuestionIndex2) {
		this.quizQuestionIndex2 = quizQuestionIndex2;
	}

	public ImageIcon getIMAGEICON_LOGO() {
		return IMAGEICON_LOGO;
	}

	public ImageIcon[] getINTRO_IMAGES() {
		return INTRO_IMAGES;
	}

	public Image getIMAGE_LOGO() {
		return IMAGE_LOGO;
	}

	public Color getMAIN_BKCOLOR() {
		return MAIN_BKCOLOR;
	}

	public Color getINFO_BKCOLOR() {
		return INFO_BKCOLOR;
	}

	public Cursor getHAND_CURSOR() {
		return HAND_CURSOR;
	}

	public Cursor getTEXT_CURSOR() {
		return TEXT_CURSOR;
	}

	public Border getBOLD_BORDER() {
		return BOLD_BORDER;
	}

	public Border getDEFAULT_BORDER() {
		return DEFAULT_BORDER;
	}

	public Font getTITLE_FONT() {
		return TITLE_FONT;
	}

	public Font getSUBTITLE_FONT() {
		return SUBTITLE_FONT;
	}

	public Font getMEDIUM_FONT() {
		return MEDIUM_FONT;
	}

	public Font getBUTTON_FONT() {
		return BUTTON_FONT;
	}

	public Font getLINK_FONT() {
		return LINK_FONT;
	}

	public Font getNORMAL_FONT() {
		return NORMAL_FONT;
	}

	public String[] getLETTERS() {
		return LETTERS;
	}

	public String getINSTRUCTIONS() {
		return INSTRUCTIONS;
	}

	public Rectangle[] getBTN_BIG_POSITIONS() {
		return BTN_BIG_POSITIONS;
	}

	public Rectangle[] getBTN_SMALL_POSITIONS() {
		return BTN_SMALL_POSITIONS;
	}

	public Rectangle[] getTABBTN_BIG_POSITIONS() {
		return TABBTN_BIG_POSITIONS;
	}

	public Rectangle[] getTABBTN_SMALL_POSITIONS() {
		return TABBTN_SMALL_POSITIONS;
	}

	public String getWINDOW_TITLE() {
		return WINDOW_TITLE;
	}

	public String[] getTabButtonText() {
		return tabButtonText;
	}

	public String[] getTabButtonTooltips() {
		return tabButtonTooltips;
	}

	public String getTAB() {
		return TAB;
	}

	public String[] getINTRO_DESCRIPTIONS() {
		return INTRO_DESCRIPTIONS;
	}

	public String[] getQUIZ_QUESTIONS() {
		return QUIZ_QUESTIONS;
	}

	public String[][] getQUIZ_OPTIONS() {
		return QUIZ_OPTIONS;
	}

	public int[] getQUIZ_CORRECT_ANSWERS() {
		return QUIZ_CORRECT_ANSWERS;
	}

	public String[] getQUIZ_ANSWERFEEDBACK() {
		return QUIZ_ANSWERFEEDBACK;
	}

	public String[] getQUIZ_FEEDBACK() {
		return QUIZ_FEEDBACK;
	}

	public String[][] getWEB_LINK_TEXT() {
		return WEB_LINK_TEXT;
	}

	public String[][] getWEB_LINKS() {
		return WEB_LINKS;
	}

	public String[] getLEARN_MORE_INFO() {
		return LEARN_MORE_INFO;
	}

	public int[][] getTEST_Y_VALUES() {
		return TEST_Y_VALUES;
	}

	public String[][] getTEST_OPTIONS() {
		return TEST_OPTIONS;
	}

	public int[] getTEST_CORRECT_ANSWERS() {
		return TEST_CORRECT_ANSWERS;
	}

	public String[] getTEST_FEEDBACK() {
		return TEST_FEEDBACK;
	}

	public int getCurrentTab() {
		return currentTab;
	}

	public int getCurrentIntroTab() {
		return currentIntroTab;
	}

	// Set the current tab
	public void setCurrentTab(int currentTab) {

		this.currentTab = currentTab;
		for (int count = 0; count < 4; count++) {
			JButton btn = tabButtons[count];
			Rectangle bounds = (currentTab == count) ? BTN_BIG_POSITIONS[count] : BTN_SMALL_POSITIONS[count];
			btn.setBounds(bounds);
			tabPanels[count].setVisible(false);
			if (currentTab == count) {

				// Update information text and link buttons
				for (int linkCount = 0; linkCount < 3; linkCount++) {
					linkButtons[linkCount].setText(WEB_LINK_TEXT[count][linkCount]);
					linkButtons[linkCount].setToolTipText(WEB_LINKS[count][linkCount]);
					String leftPadding = "                                      ";
					infoTextArea1.setText(leftPadding + "***\n\n" + LEARN_MORE_INFO[count] + leftPadding + "***\n\n");
				}

				// Show correct panel
				tabPanels[count].setVisible(true);

			}
		}

	}

	// Set the current intro tab
	public void setCurrentIntroTab(int currentIntroTab) {

		this.currentIntroTab = currentIntroTab;
		for (int count = 0; count < 5; count++) {
			JButton btn = introTabButtons[count];
			Rectangle bounds = (currentIntroTab == count) ? TABBTN_BIG_POSITIONS[count] : TABBTN_SMALL_POSITIONS[count];
			btn.setBounds(bounds);
			introPictures[count].setVisible(false);
			if (currentIntroTab == count) {

				// Update information text and image
				introTextArea.setText(INTRO_DESCRIPTIONS[count]);
				introPictures[count].setVisible(true);

			}
		}

		// Enable/disable previous and next buttons as required
		introPrevButton.setEnabled(currentIntroTab > 0);
		introNextButton.setEnabled(currentIntroTab < 4);

	}

	// toString method
	@Override
	public String toString() {
		return "WindowFrame [IMAGEICON_LOGO=" + IMAGEICON_LOGO + ", INTRO_IMAGES=" + Arrays.toString(INTRO_IMAGES)
				+ ", IMAGE_LOGO=" + IMAGE_LOGO + ", MAIN_BKCOLOR=" + MAIN_BKCOLOR + ", INFO_BKCOLOR=" + INFO_BKCOLOR
				+ ", HAND_CURSOR=" + HAND_CURSOR + ", TEXT_CURSOR=" + TEXT_CURSOR + ", BOLD_BORDER=" + BOLD_BORDER
				+ ", DEFAULT_BORDER=" + DEFAULT_BORDER + ", TITLE_FONT=" + TITLE_FONT + ", SUBTITLE_FONT="
				+ SUBTITLE_FONT + ", MEDIUM_FONT=" + MEDIUM_FONT + ", BUTTON_FONT=" + BUTTON_FONT + ", LINK_FONT="
				+ LINK_FONT + ", NORMAL_FONT=" + NORMAL_FONT + ", LETTERS=" + Arrays.toString(LETTERS)
				+ ", INSTRUCTIONS=" + INSTRUCTIONS + ", BTN_BIG_POSITIONS=" + Arrays.toString(BTN_BIG_POSITIONS)
				+ ", BTN_SMALL_POSITIONS=" + Arrays.toString(BTN_SMALL_POSITIONS) + ", TABBTN_BIG_POSITIONS="
				+ Arrays.toString(TABBTN_BIG_POSITIONS) + ", TABBTN_SMALL_POSITIONS="
				+ Arrays.toString(TABBTN_SMALL_POSITIONS) + ", WINDOW_TITLE=" + WINDOW_TITLE + ", tabButtonText="
				+ Arrays.toString(tabButtonText) + ", tabButtonTooltips=" + Arrays.toString(tabButtonTooltips)
				+ ", TAB=" + TAB + ", INTRO_DESCRIPTIONS=" + Arrays.toString(INTRO_DESCRIPTIONS) + ", QUIZ_QUESTIONS="
				+ Arrays.toString(QUIZ_QUESTIONS) + ", QUIZ_OPTIONS=" + Arrays.toString(QUIZ_OPTIONS)
				+ ", QUIZ_CORRECT_ANSWERS=" + Arrays.toString(QUIZ_CORRECT_ANSWERS) + ", QUIZ_ANSWERFEEDBACK="
				+ Arrays.toString(QUIZ_ANSWERFEEDBACK) + ", QUIZ_FEEDBACK=" + Arrays.toString(QUIZ_FEEDBACK)
				+ ", WEB_LINK_TEXT=" + Arrays.toString(WEB_LINK_TEXT) + ", WEB_LINKS=" + Arrays.toString(WEB_LINKS)
				+ ", LEARN_MORE_INFO=" + Arrays.toString(LEARN_MORE_INFO) + ", TEST_Y_VALUES="
				+ Arrays.toString(TEST_Y_VALUES) + ", TEST_OPTIONS=" + Arrays.toString(TEST_OPTIONS)
				+ ", TEST_CORRECT_ANSWERS=" + Arrays.toString(TEST_CORRECT_ANSWERS) + ", TEST_FEEDBACK="
				+ Arrays.toString(TEST_FEEDBACK) + ", menuBar=" + menuBar + ", homeMenu=" + homeMenu + ", helpMenu="
				+ helpMenu + ", otherMenu=" + otherMenu + ", homeMenuItems=" + Arrays.toString(homeMenuItems)
				+ ", helpMenuItems=" + Arrays.toString(helpMenuItems) + ", otherMenuItems="
				+ Arrays.toString(otherMenuItems) + ", mainSection=" + mainSection + ", infoSection=" + infoSection
				+ ", iconLabel=" + iconLabel + ", mainTitle=" + mainTitle + ", mainSectionDisplay=" + mainSectionDisplay
				+ ", tabButtons=" + Arrays.toString(tabButtons) + ", tabPanels=" + Arrays.toString(tabPanels)
				+ ", infoTitle1=" + infoTitle1 + ", infoTitle2=" + infoTitle2 + ", infoTextCont1=" + infoTextCont1
				+ ", infoTextCont2=" + infoTextCont2 + ", infoTextArea1=" + infoTextArea1 + ", infoTextArea2="
				+ infoTextArea2 + ", linkButtons=" + Arrays.toString(linkButtons) + ", chartTitle=" + chartTitle
				+ ", introTabButtons=" + Arrays.toString(introTabButtons) + ", introPrevButton=" + introPrevButton
				+ ", introNextButton=" + introNextButton + ", sourceLabel=" + sourceLabel + ", introPictures="
				+ Arrays.toString(introPictures) + ", introTextCont=" + introTextCont + ", introTextArea="
				+ introTextArea + ", quizTitle=" + quizTitle + ", questionLabel=" + questionLabel + ", quizStartButton="
				+ quizStartButton + ", optionButtons=" + Arrays.toString(optionButtons) + ", quizNumLabel="
				+ quizNumLabel + ", quizScoreLabel=" + quizScoreLabel + ", quizScore=" + quizScore
				+ ", quizQuestionIndex=" + quizQuestionIndex + ", demoTitle=" + demoTitle + ", demoPanel=" + demoPanel
				+ ", selfTestTitle=" + selfTestTitle + ", questionLabel2=" + questionLabel2 + ", quizStartButton2="
				+ quizStartButton2 + ", quizHelpButton=" + quizHelpButton + ", optionButtons2="
				+ Arrays.toString(optionButtons2) + ", quizNumLabel2=" + quizNumLabel2 + ", quizScoreLabel2="
				+ quizScoreLabel2 + ", quizScore2=" + quizScore2 + ", quizQuestionIndex2=" + quizQuestionIndex2
				+ ", currentTab=" + currentTab + ", currentIntroTab=" + currentIntroTab + "]";
	}

}