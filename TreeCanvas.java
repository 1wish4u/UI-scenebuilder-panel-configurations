package ypalacios22lab06;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;

import javax.swing.JButton;
import javax.swing.JPanel;
/**
 * This class represents a custom JPanel for drawing a tree using the Tree object.
 */

public class TreeCanvas extends JPanel{

	Tree tree;

	/**
     * Constructs a TreeCanvas with a reference to a Tree object.
     *
     * @param tree The Tree object to be drawn on this canvas.
     */
    
	public TreeCanvas(Tree tree) {
		super();
		this.tree = tree;
		
	}
	/**
     * Override of the paint method to draw the tree on the canvas.
     *
     * @param gfx The graphics context used for drawing.
     */
	@Override
	public void paint(Graphics gfx) {
		System.out.println("painting");
		gfx.setColor(Color.white);
		gfx.fillRect(0, 0, this.getWidth(), this.getHeight());
		gfx.drawOval(0, 0, WIDTH/2, HEIGHT/2); //if messed up , check this
		super.paint(gfx);
        // Draw the tree on the canvas starting at the center horizontally and at a specific y-coordinate.
		tree.drawOn((Graphics2D)gfx, this.getWidth()/2, 500);
		
	}

}
