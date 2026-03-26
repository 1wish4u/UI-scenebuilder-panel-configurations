package ypalacios22lab06;
import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.geom.AffineTransform;

/**
 * This class represents a tree with various properties that can be drawn on a graphics context.
 */

public class Tree {

	double splitAngle;

	int maxSegments;

	double maxBranchNoise;

	double maxAngleNoise;

	int leafParts;

	boolean showFruit;

	Color fruitColor;
	/**
     * Constructs a Tree object with default properties.
     */
	public Tree() {
		super();
		this.splitAngle = 50; //default 20
		this.maxSegments = 10; //default 10
		this.maxBranchNoise = 0.0; //default 0
		this.maxAngleNoise = 0.0; //default 0
		this.leafParts = 3; //default 1 can be 1 2 3 
		this.showFruit = false; //default false
		this.fruitColor = Color.PINK; //default red
	}
	
	/**
     * Draw the tree on the given graphics context starting at coordinates (x, y)
     *
     * @param g Graphics context to draw on
     * @param x Starting x-coordinate
     * @param y Starting y-coordinate
     */
	public void drawOn(Graphics2D g, int x, int y) {
		
		double bAngle = 0;
		int segsRemaining = this.maxSegments;
		this.drawTree(g, x, y, bAngle, segsRemaining);
	}
	
	/**
     * Recursive method to draw the tree with branches and leaves
     *
     * @param g             Graphics context to draw on
     * @param sx            Starting x-coordinate
     * @param sy            Starting y-coordinate
     * @param bAngle        Branch angle
     * @param segsRemaining Remaining segments to draw
     */
	public void drawTree(Graphics2D g, int sx, int sy, double bAngle, int segsRemaining) {
		if(segsRemaining<=4) {

			this.drawLeaf(g, sx, sy, segsRemaining);
		}
		
		if(segsRemaining>0) {

			BasicStroke stroke = new BasicStroke(segsRemaining);
			g.setStroke(stroke);
			
			int newX = (int)(sx+(Math.sin(Math.toRadians(bAngle))*this.branchLength(segsRemaining)));
			int newY = (int)(sy-(Math.cos(Math.toRadians(bAngle))*this.branchLength(segsRemaining)));

			g.setColor(Color.black);
			g.drawLine(sx, sy, newX, newY);
			
			
			double newAngleNoise = ((int)(Math.random()*this.maxAngleNoise));
					
			double newAngle1 = (bAngle+this.getSplitAngle()+newAngleNoise);// random angle noise
			double newAngle2 = (bAngle-this.getSplitAngle()-newAngleNoise);
			
			this.drawTree(g, newX, newY, newAngle2, segsRemaining-1);
			this.drawTree(g, newX, newY, newAngle1, segsRemaining-1);
		}

	}

	/**
     * Draw a leaf on the graphics context at the given coordinates and angle.
     *
     * @param g     Graphics context to draw on.
     * @param x     x-coordinate of the leaf.
     * @param y     y-coordinate of the leaf.
     * @param theta Angle at which the leaf should be drawn.
     */
	
	public void drawLeaf(Graphics2D g, int x, int y, double theta) {

		AffineTransform xf = g.getTransform();

		g.translate(x, y);
		g.rotate(theta);

		g.setColor(this.fruitColor);
		
		if(this.leafParts==1) {
			if(this.isShowFruit()) {
				g.setColor(this.fruitColor);
				g.fillOval(0, 0, 10, 10);
			}
			g.setColor(Color.green);
			g.drawOval(0, 2, 10, 4); 
			//draws bigger leafs ^ 
		}else if(this.leafParts==2) {
			if(this.isShowFruit()) {
				g.setColor(this.fruitColor);
				g.fillOval(0, 0, 10, 10);
			}
			g.setColor(Color.green);
			g.drawOval(-10,2,10,4);
			g.drawOval(0, 2, 10, 4);
		}else if(this.leafParts==3) {
			if(this.isShowFruit()) {
				g.setColor(this.fruitColor);
				g.fillOval(0, 0, 10, 10);
			}
			g.setColor(Color.green);
			g.drawOval(-2,10,4,10);
			g.drawOval(-10,2,10,4);
			g.drawOval(0, 2, 10, 4);
		}
		g.setTransform(xf);
	}

	/**
     * Calculate the length of a branch with noise.
     *
     * @param segsRemaining Number of segments remaining.
     * @return Length of the branch.
     */
	public int branchLength(int segsRemaining) {

		int lengthNoise = (int)(Math.random()*this.maxBranchNoise);
		return (20*segsRemaining)+lengthNoise;//add random noise
	}
	
	/**
	 * GETTERS AND SETTERS 
	 * @return
	 */
		public double getSplitAngle() {
			return splitAngle;
		}

		public void setSplitAngle(double splitAngle) {
			this.splitAngle = splitAngle;
		}

		public int getMaxSegments() {
			return maxSegments;
		}

		public void setMaxSegments(int maxSegments) {
			this.maxSegments = maxSegments;
		}

		public double getMaxBranchNoise() {
			return maxBranchNoise;
		}

		public void setMaxBranchNoise(double maxBranchNoise) {
			this.maxBranchNoise = maxBranchNoise;
		}

		public double getMaxAngleNoise() {
			return maxAngleNoise;
		}

		public void setMaxAngleNoise(double maxAngleNoise) {
			this.maxAngleNoise = maxAngleNoise;
		}

		public int getLeafParts() {
			return leafParts;
		}

		public void setLeafParts(int leafParts) {
			this.leafParts = leafParts;
		}

		public boolean isShowFruit() {
			return showFruit;
		}

		public void setShowFruit(boolean showFruit) {
			this.showFruit = showFruit;
		}

		public Color getFruitColor() {
			return fruitColor;
		}

		public void setFruitColor(Color fruitColor) {
			this.fruitColor = fruitColor;
		}
		
}
