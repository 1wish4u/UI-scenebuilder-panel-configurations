package ypalacios22lab06;

import java.awt.BorderLayout;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JSlider;
import javax.swing.JSpinner;

/**
 * The TreeFrame class represents the main JFrame for the Recursive Trees program.
 */

public class TreeFrame extends JFrame implements ActionListener{

	private final int WIDTH = 1000;
	private final int HEIGHT = 700;
	

	private SubPanel RefreshExit;
	private Tree tree;
	private LeftPanel leftPanel;
	private SubPanel NoisePanel;
	
	TreeCanvas Canvas;

	
	SubPanel subPanel;
	
	JSpinner spinner;
	
	
	/**
     * Constructs a TreeFrame, initializes the main components, and sets up the user interface.
     */
	public TreeFrame() {
		
		super("Recursive Trees");
			
		tree = new Tree();
		Canvas = new TreeCanvas(tree); //parameters tree,this 
		leftPanel = new LeftPanel(tree);
		RefreshExit = new RefreshExit(this,Canvas);
		
		BorderLayout border = new BorderLayout();
		this.setLayout(border);
		this.add(Canvas,BorderLayout.CENTER);
		this.add(RefreshExit,BorderLayout.SOUTH); //Center Canvas, West LeftPanel
		this.add(leftPanel,BorderLayout.WEST);
		
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setVisible(true);
		this.setPreferredSize(new Dimension(WIDTH,HEIGHT));

		this.pack();
	}
	
	@Override
	public void actionPerformed(ActionEvent e) {
		
	}	
	
	/**
    * Get a specific grandchild component by name from a parent component.
    */	
	public Component getGChild(Component parent, String childName, String grandChildName) {
		Component handle = new JSpinner();
		for (Component a:((JPanel)parent).getComponents()) {
			if(a.getName()!=null && a.getName().equals(childName)) {
				for (Component b:((JPanel)a).getComponents()) {
					if(b.getName()!=null && b.getName().equals(grandChildName)) {
						handle = b;
					}
				}
			}
		}
		return handle;
	}
}
