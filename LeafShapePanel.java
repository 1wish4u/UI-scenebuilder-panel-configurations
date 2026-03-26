package ypalacios22lab06;

import java.awt.GridLayout;
import java.awt.event.FocusEvent;
import java.awt.event.FocusListener;

import javax.swing.ButtonGroup;
import javax.swing.JLabel;
import javax.swing.JRadioButton;
/**
 * in this class we are creating the Leafshape panel which holds the JRadio buttons of single,double,triple leaf options
 * We also add Focuslisteners which 
 */
public class LeafShapePanel extends SubPanel{

	JRadioButton SingleLeaf,DoubleLeaf,TripleLeaf;
	ButtonGroup group;
	
	/**
	 * This class represents a panel for selecting the number of leaf parts on a tree.
	 */
	public LeafShapePanel(Tree tree) {
		SingleLeaf = new JRadioButton("Single Leaf");
		DoubleLeaf = new JRadioButton("Double Leaf");
		TripleLeaf = new JRadioButton("Triple Leaf");
		
		group = new ButtonGroup();
		group.add(SingleLeaf);
		group.add(DoubleLeaf);
		group.add(TripleLeaf);
		
		GridLayout grid = new GridLayout(3,3);// Changes columns to 3

		this.add(SingleLeaf);
		this.add(DoubleLeaf);
		this.add(TripleLeaf);
		setLayout(grid);
		
		/**
		 * Adds an action listener to single leaf which allows it to update the tree once clicked by user 
		 */
		SingleLeaf.addFocusListener((FocusListener)new FocusListener() {

			@Override
			public void focusGained(FocusEvent e) {
				// TODO Auto-generated method stub
				
			}

			@Override
			public void focusLost(FocusEvent e) {
				// TODO Auto-generated method stub
				tree.setLeafParts(1);
				 // Set the number of leaf parts on the associated tree to 1
			}
			
		});
		/**
		 * adds action listener to double leaf 
		 */
		DoubleLeaf.addFocusListener((FocusListener)new FocusListener() {

			@Override
			public void focusGained(FocusEvent e) {
				// TODO Auto-generated method stub
				
			}

			@Override
			public void focusLost(FocusEvent e) {
				// TODO Auto-generated method stub
				tree.setLeafParts(2);// Set the number of leaf parts on the associated tree to 2
			}
			
		});
		/**
		 * Adds action listener triple leaf
		 */
		TripleLeaf.addFocusListener((FocusListener)new FocusListener() {

			@Override
			public void focusGained(FocusEvent e) {
				// TODO Auto-generated method stub
				
			}

			@Override
			public void focusLost(FocusEvent e) {
				// TODO Auto-generated method stub
				tree.setLeafParts(3);// Set the number of leaf parts on the associated tree to 3
			}
			
		});
		
		}
}
