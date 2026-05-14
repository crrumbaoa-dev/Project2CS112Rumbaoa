package cs112.project2.CountryGDP;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import javax.swing.border.*;

public class GUI extends JFrame {

	private JLabel countryL, GDPL, RankL, GrowthL, GDPFullValueL, GDPPerCapitaL;
	private JTextField countryTF, GDPTF, RankTF, GrowthTF, GDPFullValueTF, GDPPerCapitaTF;
	private JButton enterB, displayB, searchB, searchByRankB, deleteB, sortAscB, sortDescB, analysisB, saveB;
	private JTextArea outputTA;
	private Container myCP;
	private CountryList countryList;

	private Color darkBlue = new Color(26, 54, 93);
	private Color midBlue = new Color(44, 90, 160);
	private Color lightBlue = new Color(210, 228, 255);
	private Color white = new Color(255, 255, 255);
	private Color textColor = new Color(20, 30, 60);

	private Font labelFont = new Font("Dialog", Font.BOLD, 13);
	private Font fieldFont = new Font("Dialog", Font.PLAIN, 13);
	private Font buttonFont = new Font("Dialog", Font.BOLD, 13);
	private Font titleFont = new Font("Dialog", Font.BOLD, 22);
	private Font outputFont = new Font("Dialog", Font.PLAIN, 13);

	public GUI() {
		super("Country GDP");
		setSize(560, 750);
		setLocation(100, 100);

		DatabaseHelper.createTable();
		countryList = new CountryList();
		countryList.setList(DatabaseHelper.loadAll());

		myCP = getContentPane();
		myCP.setBackground(darkBlue);
		myCP.setLayout(new BorderLayout(10, 10));

		JPanel titlePanel = new JPanel();
		titlePanel.setBackground(darkBlue);
		titlePanel.setBorder(new EmptyBorder(20, 20, 10, 20));
		JLabel titleLabel = new JLabel("Country GDP Tracker");
		titleLabel.setFont(titleFont);
		titleLabel.setForeground(white);
		titlePanel.add(titleLabel);
		myCP.add(titlePanel, BorderLayout.NORTH);

		JPanel centerPanel = new JPanel();
		centerPanel.setBackground(darkBlue);
		centerPanel.setLayout(new BorderLayout(10, 10));
		centerPanel.setBorder(new EmptyBorder(0, 20, 10, 20));

		JPanel formPanel = new JPanel(new GridLayout(6, 2, 10, 10));
		formPanel.setBackground(midBlue);
		formPanel.setBorder(new CompoundBorder(
			new LineBorder(lightBlue, 1, true),
			new EmptyBorder(15, 15, 15, 15)
		));

		countryL = makeLabel("Country Name:");
		countryTF = makeField();
		formPanel.add(countryL); formPanel.add(countryTF);

		GDPL = makeLabel("GDP (Billions):");
		GDPTF = makeField();
		formPanel.add(GDPL); formPanel.add(GDPTF);

		RankL = makeLabel("Rank:");
		RankTF = makeField();
		formPanel.add(RankL); formPanel.add(RankTF);

		GrowthL = makeLabel("Growth (%):");
		GrowthTF = makeField();
		formPanel.add(GrowthL); formPanel.add(GrowthTF);

		GDPFullValueL = makeLabel("GDP Full Value:");
		GDPFullValueTF = makeField();
		formPanel.add(GDPFullValueL); formPanel.add(GDPFullValueTF);

		GDPPerCapitaL = makeLabel("GDP Per Capita:");
		GDPPerCapitaTF = makeField();
		formPanel.add(GDPPerCapitaL); formPanel.add(GDPPerCapitaTF);

		centerPanel.add(formPanel, BorderLayout.NORTH);

		JPanel buttonPanel = new JPanel(new GridLayout(5, 2, 10, 10));
		buttonPanel.setBackground(darkBlue);
		buttonPanel.setBorder(new EmptyBorder(10, 0, 10, 0));

		enterB = makeButton("Enter");
		enterB.addActionListener(new EnterHandler());
		buttonPanel.add(enterB);

		displayB = makeButton("Display");
		displayB.addActionListener(new DisplayHandler());
		buttonPanel.add(displayB);

		searchB = makeButton("Search by Name");
		searchB.addActionListener(new SearchHandler());
		buttonPanel.add(searchB);

		searchByRankB = makeButton("Search by Rank");
		searchByRankB.addActionListener(new SearchByRankHandler());
		buttonPanel.add(searchByRankB);

		deleteB = makeButton("Delete by Name");
		deleteB.addActionListener(new DeleteHandler());
		buttonPanel.add(deleteB);

		sortAscB = makeButton("Sort GDP Ascending");
		sortAscB.addActionListener(new SortAscHandler());
		buttonPanel.add(sortAscB);

		sortDescB = makeButton("Sort GDP Descending");
		sortDescB.addActionListener(new SortDescHandler());
		buttonPanel.add(sortDescB);

		analysisB = makeButton("Analysis");
		analysisB.addActionListener(new AnalysisHandler());
		buttonPanel.add(analysisB);

		saveB = makeButton("Save");
		saveB.addActionListener(new SaveHandler());
		buttonPanel.add(saveB);

		centerPanel.add(buttonPanel, BorderLayout.CENTER);

		outputTA = new JTextArea(6, 20);
		outputTA.setEditable(false);
		outputTA.setFont(outputFont);
		outputTA.setBackground(lightBlue);
		outputTA.setForeground(textColor);
		outputTA.setBorder(new EmptyBorder(10, 10, 10, 10));
		outputTA.setLineWrap(true);
		outputTA.setWrapStyleWord(true);

		JScrollPane scrollPane = new JScrollPane(outputTA);
		scrollPane.setBorder(new LineBorder(lightBlue, 1, true));
		centerPanel.add(scrollPane, BorderLayout.SOUTH);

		myCP.add(centerPanel, BorderLayout.CENTER);

		setVisible(true);
		addWindowListener(new WindowAdapter() {
			public void windowClosing(WindowEvent e) {
				System.exit(0);
			}
		});
	}

	private JLabel makeLabel(String text) {
		JLabel label = new JLabel(text);
		label.setFont(labelFont);
		label.setForeground(white);
		return label;
	}

	private JTextField makeField() {
		JTextField field = new JTextField();
		field.setFont(fieldFont);
		field.setBackground(lightBlue);
		field.setForeground(textColor);
		field.setBorder(new CompoundBorder(
			new LineBorder(midBlue, 1, true),
			new EmptyBorder(5, 8, 5, 8)
		));
		return field;
	}

	private JButton makeButton(String text) {
		JButton button = new JButton(text);
		button.setFont(buttonFont);
		button.setBackground(midBlue);
		button.setForeground(white);
		button.setFocusPainted(false);
		button.setBorder(new CompoundBorder(
			new LineBorder(lightBlue, 1, true),
			new EmptyBorder(8, 10, 8, 10)
		));
		button.setCursor(new Cursor(Cursor.HAND_CURSOR));
		button.addMouseListener(new MouseAdapter() {
			public void mouseEntered(MouseEvent e) {
				button.setBackground(new Color(70, 120, 200));
			}
			public void mouseExited(MouseEvent e) {
				button.setBackground(midBlue);
			}
		});
		return button;
	}

	private Country getCountryFromFields() {
		String name = countryTF.getText();
		int gdp = Integer.parseInt(GDPTF.getText());
		int rank = Integer.parseInt(RankTF.getText());
		double growth = Double.parseDouble(GrowthTF.getText());
		long gdpFull = Long.parseLong(GDPFullValueTF.getText());
		long gdpCap = Long.parseLong(GDPPerCapitaTF.getText());
		return new Country(name, gdp, rank, growth, gdpFull, gdpCap);
	}

	private class EnterHandler implements ActionListener {
		public void actionPerformed(ActionEvent e) {
			countryList.add(getCountryFromFields());
			outputTA.setText("Country added!");
		}
	}

	private class DisplayHandler implements ActionListener {
		public void actionPerformed(ActionEvent e) {
			outputTA.setText(countryList.display());
		}
	}

	private class SearchHandler implements ActionListener {
		public void actionPerformed(ActionEvent e) {
			Country found = countryList.searchByName(countryTF.getText());
			if(found != null) {
				outputTA.setText("Found: " + found.toString());
			} else {
				outputTA.setText("Country not found.");
			}
		}
	}

	private class SearchByRankHandler implements ActionListener {
		public void actionPerformed(ActionEvent e) {
			try {
				int rank = Integer.parseInt(RankTF.getText());
				Country found = countryList.searchByRank(rank);
				if(found != null) {
					outputTA.setText("Found: " + found.toString());
				} else {
					outputTA.setText("Country not found.");
				}
			} catch(NumberFormatException ex) {
				outputTA.setText("Please enter a valid rank number.");
			}
		}
	}

	private class DeleteHandler implements ActionListener {
		public void actionPerformed(ActionEvent e) {
			countryList.deleteByName(countryTF.getText());
			outputTA.setText("Deleted (if it existed).");
		}
	}

	private class SortAscHandler implements ActionListener {
		public void actionPerformed(ActionEvent e) {
			countryList.sortGDPAscending();
			outputTA.setText("Sorted ascending. Press Display to see.");
		}
	}

	private class SortDescHandler implements ActionListener {
		public void actionPerformed(ActionEvent e) {
			countryList.sortGDPDescending();
			outputTA.setText("Sorted descending. Press Display to see.");
		}
	}

	private class AnalysisHandler implements ActionListener {
		public void actionPerformed(ActionEvent e) {
			outputTA.setText(countryList.analysis());
		}
	}

	private class SaveHandler implements ActionListener {
		public void actionPerformed(ActionEvent e) {
			DatabaseHelper.saveAll(countryList.getList());
			outputTA.setText("Saved to database!");
		}
	}

	public static void main(String[] args) {
		GUI myApp = new GUI();
	}
}