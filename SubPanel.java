package ypalacios22lab06;

import java.awt.Color;

import javax.swing.BorderFactory;
import javax.swing.JPanel;
/**
 * A very simple class that extends JPanel, we use this as a template for other panels, essentially it is a blank panel with a 
 * black border that we use in other classes 
 * 
 */
public class SubPanel extends JPanel{

	public SubPanel() {
		this.setVisible(true);
		this.setBackground(Color.white);
		this.setBorder(BorderFactory.createLineBorder(Color.black));
	}
	
	
}
