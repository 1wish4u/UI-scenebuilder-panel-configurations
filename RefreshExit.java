package ypalacios22lab06;

import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
/**
 * Refresh and exit, we are simply creating two buttons and giving them the ability to exit upon clicking exit and 
 * refresh to update canvas 
 */
public class RefreshExit extends SubPanel{

	JButton refresh,exit;
	/**
	 * Refresh and exit constructor so that we can create set the location of the buttons 
	 * @param frame
	 * @param canvas
	 */
	public RefreshExit(TreeFrame frame, TreeCanvas canvas) {
	super();
	//Creating the buttons with Names
	refresh = new JButton("Refresh");
	exit = new JButton("Exit");
	
	refresh.setBounds(900,635,80,25); //sets button location
	exit.setBounds(815,635,80,25); //sets button location
	
	
	refresh.addActionListener(new ActionListener() {
		@Override
		public void actionPerformed(ActionEvent e) {
			canvas.repaint(); //repaints canvas when clicked 
			
		}
	});
	
	FlowLayout flow = new FlowLayout(); //creates a flow 

	exit.addActionListener(new ActionListener() {

		@Override
		public void actionPerformed(ActionEvent e) {
			frame.dispose(); //exits the frame as a whole when clicked 
		}
		
	});
	
	//Adding the layout and the buttons so they appear on the GUI 
	this.setLayout(flow);
	this.add(refresh);
	this.add(exit);
	}

}

