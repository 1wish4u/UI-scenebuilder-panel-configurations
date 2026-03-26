package ypalacios22lab06;

import java.awt.Color;
import java.awt.GridLayout;
import java.awt.event.FocusEvent;
import java.awt.event.FocusListener;

import javax.swing.JCheckBox;
import javax.swing.JComboBox;
/**
 * In this Class, we are creating the GUI for the FruitPanel which holds the showfruit checkbox, the Color selection combobox
 * these objects allow us to display on this section of the GUI a combo box and a checkbox, we also give it the ability to
 * update the tree panel to display fruit, change fruit colors etc. 
 */


public class FruitPanel extends SubPanel{

	JCheckBox showFruit;
	JComboBox ColorSelection;
	String[]Colors;
	Color color;
	
	/**
	 * Where we create the combo box, the Checkbox and create arrays for the colors for selection purposes
	 * 
	 * @param tree
	 */
	public FruitPanel(Tree tree) {
		showFruit = new JCheckBox("Show Fruit"); //creates the checkbox object 
		
		Color[]Colors = { Color.red, Color.blue, Color.CYAN, Color.orange, Color.black }; // temporary color  selection
		ColorSelection = new JComboBox(Colors); //creates the combo box object 
		
		ColorSelection.setSelectedIndex(1); 

		GridLayout grid = new GridLayout(2,2); //formats the GUI in a grid layout 
		this.add(showFruit); //adds the fruit combo box to the GUI Panel
		this.add(ColorSelection);//adds the Color selection combo box to the GUI panel
		this.setLayout(grid);//sets layout 
		
		/**
		 *  This  adds a FocusListener to the "showFruit" component. 
		 */
		showFruit.addFocusListener((FocusListener)new FocusListener() {

			@Override
			public void focusGained(FocusEvent e) {	// Do nothing when the component gains focus
			
			}
			

			@Override
			public void focusLost(FocusEvent e) {// Toggle the "showFruit" flag in the "tree" object when the component loses focus
				tree.setShowFruit(!tree.isShowFruit());
			}
			
		});
		/**
		 * Simply adds a focuslistener to "Color selection" component 
		 */
		ColorSelection.addFocusListener((FocusListener)new FocusListener() {

			@Override
			public void focusGained(FocusEvent e) {//does nothing when focus is gained
				
			}

			@Override
			public void focusLost(FocusEvent e) {//updates the color of the fruits when focus is lost
				tree.setFruitColor((Color) ColorSelection.getModel().getSelectedItem());
			}
			
		});
		
		
	}
}
