package ypalacios22lab06;

import java.awt.FlowLayout;
import java.awt.event.FocusEvent;
import java.awt.event.FocusListener;
import javax.swing.JLabel;
import javax.swing.JSpinner;
import javax.swing.JTextField;
import javax.swing.SpinnerNumberModel;
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

/**
 * This class represents a panel for configuring the number of segments and split angle for a tree.
 */

public class SegmentsAnglePanel  extends SubPanel {
	JSpinner segments;
	JTextField angle;
	SpinnerNumberModel value;
	JLabel segLabel,angLabel;
	
	 /**
     * Constructs a SegmentsAnglePanel with components for setting the maximum segments and split angle for a tree.
     *
     * @param tree The tree to associate with this panel.
     */
	
	public SegmentsAnglePanel(Tree tree) {
		super();
		FlowLayout flow = new FlowLayout();

		 // Create a SpinnerNumberModel for the segments spinner with a range from 0 to 100 with a step of 1.
		value = new SpinnerNumberModel(0,0,100,1);
		segments = new JSpinner(value);
		segments.setName("spinner");

		angle = new JTextField(3);
		
		segLabel = new JLabel("Segments");
		angLabel = new JLabel("Angle");
		
		// Add a ChangeListener to the segments spinner
		segments.addChangeListener((ChangeListener) new ChangeListener() {

			@Override
			public void stateChanged(ChangeEvent e) {
				// Set the maximum segments on the associated tree to the new value from the spinner
				tree.setMaxSegments((int) segments.getValue());
			}
			
		});
		
		// Add a FocusListener to the angle text field
		angle.addFocusListener((FocusListener) new FocusListener() {

			

			@Override
			public void focusGained(FocusEvent e) {
				// TODO Auto-generated method stub
				
			}

			@Override
			public void focusLost(FocusEvent e) {
				// Set the split angle on the associated tree to the integer value entered in the text field
				tree.setSplitAngle(Integer.parseInt(angle.getText()));
				
			}
			
		});
		
		/**
		 * adds all the things to the panel 
		 */
		this.add(segLabel);
		
		this.add("spinner",segments);
		
		this.add(angLabel);
		this.add(angle);
		this.setLayout(flow);
	}
	
	 /**
     * Get the current integer value from the segments spinner.
     *
     * @return The current value from the segments spinner.
     */
	
	public int getInt() {
		return (Integer) segments.getValue();
	}

}
