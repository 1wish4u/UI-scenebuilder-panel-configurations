package ypalacios22lab06;

import java.awt.Dimension;

import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JLabel;
import javax.swing.JSpinner;
/**
 * This class simply organizes/ sets/ and creates every panel that we previously created on other classes
 * 
 */
public class LeftPanel extends SubPanel{

	private SubPanel noisePanel; //creates noise panel object 
	private Tree tree; //holds tree 
	private SubPanel segAngPanel; //creates seg and angel panel object
	private SubPanel LeafShapePanel; //creates leaf and shape panel object
	private SubPanel FruitPanel; //creates fruit panel object
	/**
	 * Constructor for the LeftPanel, simply creates the objects and initializes them with object names 
	 * @param tree
	 */
	public LeftPanel(Tree tree) {
		super();
		
		BoxLayout box = new BoxLayout(this,BoxLayout.Y_AXIS); //creates the layout in a box format
		this.setLayout(box); //sets the layout 

		segAngPanel = new SegmentsAnglePanel(tree); //creates the object so we can use it..
		segAngPanel.setName("segAngPanel"); //creates a name so we can refer to it in other classes for info
		this.add("segAngPanel",segAngPanel); //simply the panel to the LeftPanel
		
		
		noisePanel = new NoisePanel(tree);
		this.add(noisePanel);

		LeafShapePanel = new LeafShapePanel(tree);
		this.add(LeafShapePanel);
		
		FruitPanel = new FruitPanel(tree);
		this.add(FruitPanel);
		this.add(Box.createRigidArea(new Dimension(0,10))); // spaces out the rest
		//add the NoiseLabel and Panel
		

		
	}
	
}
