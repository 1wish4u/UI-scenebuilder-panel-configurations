package ypalacios22lab06;

import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.awt.event.MouseEvent;
import java.awt.event.MouseMotionListener;

import javax.swing.JLabel;
import javax.swing.JSlider;

/**
 * NoisePanel simply creates the NoisePanel GUI, adds sliders labels , and sets a layout for it as well 
 * 
 */
public class NoisePanel extends SubPanel{

	JSlider slider,sliderSplit;
	JLabel BranchLabel,splitLabel;
	/**
	 * Noise panel constructor to initialize and create every slider we need as well as labeling them 
	 * @param tree
	 */
	public NoisePanel(Tree tree) {
		
		BranchLabel = new JLabel("Branch Length Noise"); 
		splitLabel = new JLabel("Split Angle Noise");
		slider = new JSlider(JSlider.HORIZONTAL,0,100,1); //creates slider for branch length 
		GridLayout grid = new GridLayout(2,2);
		/*
		 * creates and initializes the settings for the slider, sets tickspace etc 
		 */
		slider.setPaintTicks(true);
		slider.setMinorTickSpacing(10);
		
		slider.setPaintTrack(true);
		slider.setMajorTickSpacing(25);
		
		slider.setPaintLabels(true);
		/*
		 * New slider below 
		 */
		sliderSplit = new JSlider(JSlider.HORIZONTAL,0,100,1); //creates second slider for the split 
		
		/*
		 * creates and initializes the settings for the second slider , sets tickspace etc 
		 */
		
		sliderSplit.setPaintTicks(true);
		sliderSplit.setMinorTickSpacing(10);
		
		sliderSplit.setPaintTrack(true);
		sliderSplit.setMajorTickSpacing(25);
		
		sliderSplit.setPaintLabels(true);
		
		/**
		 * allows us to recieve the value that the user slides the slider to 
		 *
		 */
		slider.addMouseMotionListener((MouseMotionListener) new MouseMotionListener() {

			@Override
			public void mouseDragged(MouseEvent e) {
				tree.setMaxBranchNoise(slider.getValue());
			}

			@Override
			public void mouseMoved(MouseEvent e) {
				
			}
			
		});
		/**
		 * allows us to recieve the value that the user slides the second slider to 
		 *
		 */
		sliderSplit.addMouseMotionListener((MouseMotionListener) new MouseMotionListener() {

			@Override
			public void mouseDragged(MouseEvent e) {
				tree.setMaxAngleNoise(sliderSplit.getValue());
			}

			@Override
			public void mouseMoved(MouseEvent e) {
				
			}
			
		});
		
		/**
		 * Simply adds all the objects we created so that they show up and sets the layout of the panel
		 */
		
		this.add(BranchLabel);

		this.add(slider);
		
		this.add(splitLabel);

		this.add(sliderSplit);
		
		this.setLayout(grid);
	}
}
