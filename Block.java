package assignment3;

import java.util.ArrayList;
import java.util.Random;
import java.awt.Color;

public class Block {
	
	private int xCoord;
	private int yCoord;
	private int size; // height/width of the square
	private int level; // the root (outer most block) is at level 0
	private int maxDepth; 
	private Color color;
	private Block[] children; // {UR, UL, LL, LR}

	public static Random gen = new Random(); 
 
 
	/*
	 * These two constructors are here for testing purposes. 
	 */
	public Block() {}


	public Block(int x, int y, int size, int lvl, int  maxD, Color c, Block[] subBlocks) {
		this.xCoord=x;
		this.yCoord=y;
		this.size=size;
		this.level=lvl;
		this.maxDepth = maxD;	
		this.color=c;
		this.children = subBlocks;
	}
 
 
	/*
	 * Creates a random block given its level and a max depth. 
	 * 
	 * xCoord, yCoord, size, and highlighted should not be initialized
	 * (i.e. they will all be initialized by default)
	 */
	public Block(int lvl, int maxDepth) {
		// Initialize the unchanged fields of the block
		this.level = lvl;
		this.maxDepth = maxDepth;

		// Check if the block can be subdivided
		if (lvl < maxDepth) {
			// Generate a random number between [0, 1)
			double rand = gen.nextDouble();

			if (rand < Math.exp(-0.25 * lvl)) {
				// Subdivide into 4 children
				this.children = new Block[4];
				for (int i = 0; i < 4; i ++) {
					this.children[i] = new Block(lvl + 1, maxDepth);
				}
				this.color = null;
			}
			else {
				// Do not subdivide -> assign a random color
				int colorIndex = gen.nextInt(GameColors.BLOCK_COLORS.length);
				// Pick random color and have children refer to array of length 0
				this.color = GameColors.BLOCK_COLORS[colorIndex];
				this.children = new Block[0];
			}
		}
		else {
			// Do not subdivide -> assign a random color
			int colorIndex = gen.nextInt(GameColors.BLOCK_COLORS.length);
			// Pick random color and have children refer to array of length 0
			this.color = GameColors.BLOCK_COLORS[colorIndex];
			this.children = new Block[0];
		}

	}


	/*
	  * Updates size and position for the block and all of its sub-blocks, while
	  * ensuring consistency between the attributes and the relationship of the 
	  * blocks. 
	  * 
	  *  The size is the height and width of the block. (xCoord, yCoord) are the 
	  *  coordinates of the top left corner of the block. 
	 */
	public void updateSizeAndPosition (int size, int xCoord, int yCoord) {
		// Validate that size is positive
		if (size < 0) {
			throw new IllegalArgumentException("Size must be positive.");
		}

//		// Calculate the division factor and apply it
//		int divisionFactor = 1 << (this.maxDepth - this.level);
//		if (size % divisionFactor != 0) {
//			throw new IllegalArgumentException("Size cannot be evenly divided to reach max depth.");
//		}

		int remainingDivisions = maxDepth - this.level;
		int currentSize = size;
		while (remainingDivisions > 0) {
			currentSize = currentSize / 2;
			if (currentSize <= 0) {
				throw new IllegalArgumentException("Size cannot be evenly divided to reach max depth.");
			}
			remainingDivisions--;
		}

		// Update size and position of block
		this.size = size;
		this.xCoord = xCoord;
		this.yCoord = yCoord;

		// Check if block has children
		if (this.children.length == 4) {
			int childSize = size / 2;

			// Upper-right child (children[0])
			this.children[0].updateSizeAndPosition(childSize, xCoord + childSize, yCoord);
			this.children[0].level = this.level + 1;

			// Upper-left child (children[1])
			this.children[1].updateSizeAndPosition(childSize, xCoord, yCoord);
			this.children[1].level = this.level + 1;

			// Lower-left child (children[2])
			this.children[2].updateSizeAndPosition(childSize, xCoord, yCoord + childSize);
			this.children[2].level = this.level + 1;

			// Lower-right child (children[3])
			this.children[3].updateSizeAndPosition(childSize, xCoord + childSize, yCoord + childSize);
			this.children[3].level = this.level + 1;

		}
	}

 
	/*
  	* Returns a List of blocks to be drawn to get a graphical representation of this block.
  	* 
  	* This includes, for each undivided Block:
  	* - one BlockToDraw in the color of the block
  	* - another one in the FRAME_COLOR and stroke thickness 3
  	* 
  	* Note that a stroke thickness equal to 0 indicates that the block should be filled with its color.
  	*  
  	* The order in which the blocks to draw appear in the list does NOT matter.
  	*/
	public ArrayList<BlockToDraw> getBlocksToDraw() {
		ArrayList<BlockToDraw> blocksToDraw = new ArrayList<>();
		collectBlocksToDraw(blocksToDraw);
		return blocksToDraw;
	}


	private void collectBlocksToDraw(ArrayList<BlockToDraw> blocksToDraw) {
		if (this.children.length == 0) {
			// This is an individual block so add it to the list
			blocksToDraw.add(new BlockToDraw(
					this.color,
					this.xCoord,
					this.yCoord,
					this.size,
					0
			));
			// Add the fram with the color and stroke thickness 3
			blocksToDraw.add(new BlockToDraw(
					GameColors.FRAME_COLOR,
					this.xCoord,
					this.yCoord,
					this.size,
					3
			));
		}
		else {
			// This block is subdivided; recursively collect from each child
			for (Block child : this.children) {
				child.collectBlocksToDraw(blocksToDraw);
			}
		}
	}


	/*
	 * This method is provided and you should NOT modify it. 
	 */
	public BlockToDraw getHighlightedFrame() {
		return new BlockToDraw(GameColors.HIGHLIGHT_COLOR, this.xCoord, this.yCoord, this.size, 5);
	}

 
	/*
	 * Return the Block within this Block that includes the given location
	 * and is at the given level. If the level specified is lower than 
	 * the lowest block at the specified location, then return the block 
	 * at the location with the closest level value.
	 * 
	 * The location is specified by its (x, y) coordinates. The lvl indicates 
	 * the level of the desired Block. Note that if a Block includes the location
	 * (x, y), and that Block is subdivided, then one of its sub-Blocks will 
	 * contain the location (x, y) too. This is why we need lvl to identify 
	 * which Block should be returned. 
	 * 
	 * Input validation: 
	 * - this.level <= lvl <= maxDepth (if not throw exception)
	 * - if (x,y) is not within this Block, return null.
	 */
	public Block getSelectedBlock(int x, int y, int lvl) {
		// Check if the level is within valid bounds
		if (lvl < this.level || lvl > this.maxDepth) {
			throw new IllegalArgumentException("Invalid level:" + lvl);
		}

		// Check if coordinates are withing this block
		if (x < this.xCoord || x >= this.xCoord + this.size || y < this.yCoord || y >= this.yCoord + this.size) {
			return null;
		}

		// If current block is at desired level or not subdivided return it
		if (this.level == lvl || this.children.length == 0) {
			return this;
		}

		// Determine which child block contains the (x, y) coordinates
		int childsize = this.size / 2;
		int midX = this.xCoord + childsize;
		int midY = this.yCoord + childsize;
		int index;

		if (x < midX) {
			if (y < midY) {
				// Upper left child
				index = 1;
			} else {
				// Lower left child
				index = 2;
			}
		} else {
			if (y < midY) {
				// Upper right child
				index = 0;
			} else {
				// Lower right child
				index = 3;
			}
		}

		// Recursively search in the appropriate child
		return this.children[index].getSelectedBlock(x, y, lvl);
	}


	/*
	 * Swaps the child Blocks of this Block. 
	 * If input is 1, swap vertically. If 0, swap horizontally. 
	 * If this Block has no children, do nothing. The swap 
	 * should be propagate, effectively implementing a reflection
	 * over the x-axis or over the y-axis.
	 * 
	 */
	public void reflect(int direction) {
		// Validate the direction input
		if (direction != 0 && direction != 1) {
			throw new IllegalArgumentException("Direction must be 0 (horizontal) or 1 (vertical).");
		}

		// If the block has no children, do nothing
		if (this.children.length == 0) {
			return;
		}
		// Swap the children based on the reflection direction
		if (direction == 0) {	// Reflect over the x axis

			Block tmp = this.children[0]; 		 // UR
			this.children[0] = this.children[3]; // Sub UR with LR
			this.children[3] = tmp; 			 // Sub LR with UR

			tmp = this.children[1]; 		 	 // UL
			this.children[1] = this.children[2]; // Sub UL with LL
			this.children[2] = tmp; 			 // Sub LL with UL
		}
		else {	// Reflect over the y axis
			Block tmp = this.children[0]; 		 // UR
			this.children[0] = this.children[3]; // Sub UR with UL
			this.children[3] = tmp; 			 // Sub UL with UR

			tmp = this.children[3]; 		 	 // LR
			this.children[3] = this.children[2]; // Sub LR with LL
			this.children[2] = tmp; 			 // Sub LL with LR
		}
		// Recursively call reflection woith all children
		for (Block child : this.children) {
			child.reflect(direction);
		}

		// Update positions and sizes after reflection
		this.updateSizeAndPosition(this.size, this.xCoord, this.yCoord);
	}
 

	/*
	 * Rotate this Block and all its descendants. 
	 * If the input is 1, rotate clockwise. If 0, rotate 
	 * counterclockwise. If this Block has no children, do nothing.
	 */
	public void rotate(int direction) {
		// Validate the direction input
		if (direction != 0 && direction != 1) {
			throw new IllegalArgumentException("Direction must be 0 (counter-clockwise) or 1 (clockwise).");
		}

		// If the block has no children, do nothing
		if (this.children.length == 0) {
			return;
		}

		// Rotate the children based on the rotation direction
		if (direction == 1) {    // Clockwise rotation

			Block temp = this.children[0];    // UR
			this.children[0] = this.children[1];    // Sub UR with UL
			this.children[1] = this.children[2];    // Sub UL with LL
			this.children[2] = this.children[3];    // Sub LL with LR
			this.children[3] = temp;                // Sub LR with UR
		} else {    // direction == 0, Counter-clockwise rotation

			Block temp = this.children[0];    // UR
			this.children[0] = this.children[3];    // Sub UR with LR
			this.children[3] = this.children[2];    // Sub LR with LL
			this.children[2] = this.children[1];    // Sub LL with UL
			this.children[1] = temp;                // Sub UL with UR
		}
		// Recursively call rotation to all children
		for (Block child : this.children) {
			child.rotate(direction);
		}
		// Update positions and sizes after rotation
		this.updateSizeAndPosition(this.size, this.xCoord, this.yCoord);
	}


	/*
	 * Smash this Block.
	 * 
	 * If this Block can be smashed,
	 * randomly generate four new children Blocks for it.  
	 * (If it already had children Blocks, discard them.)
	 * Ensure that the invariants of the Blocks remain satisfied.
	 * 
	 * A Block can be smashed iff it is not the top-level Block 
	 * and it is not already at the level of the maximum depth.
	 * 
	 * Return True if this Block was smashed and False otherwise.
	 * 
	 */
	public boolean smash() {
		/* Check if the block can be smashed
		by not being the top-level block and not already at max depth
		 */
		if (this.level == 0 || this.level >= this.maxDepth) {
			return false;
		}

		// Set colot to null as the block will be subdivided
		this.color = null;

		// Discard any existing children
		this.children = new Block[4];

		// Randomly generate four new sub-blocks
		for (int i = 0; i < 4; i++) {
			// Create new block with a level + 1
			Block child = new Block(this.level + 1, this.maxDepth);
			this.children[i] = child;
		}

		// Update size and position of this Block and all sub-blocks
		this.updateSizeAndPosition(this.size, this.xCoord, this.yCoord);

		return true;

	}
 
 
	/*
	 * Return a two-dimensional array representing this Block as rows and columns of unit cells.
	 * 
	 * Return and array arr where, arr[i] represents the unit cells in row i, 
	 * arr[i][j] is the color of unit cell in row i and column j.
	 * 
	 * arr[0][0] is the color of the unit cell in the upper left corner of this Block.
	 */
	public Color[][] flatten() {
		int gridSize = (int) Math.pow(2, this.maxDepth);
		Color[][] arrOfColors = new Color[gridSize][gridSize];
		fillGrid(arrOfColors, this, 0, 0, gridSize);
		return arrOfColors;
	}


	private void fillGrid(Color[][] grid, Block block, int x, int y, int size) {
		if (block.children.length == 0) {
			// Leaf node: fill the grid area with the block's color
			for (int i = y; i < y + size; i++) {
				for (int j = x; j < x + size; j++) {
					grid[i][j] = block.color;
				}
			}
		} else {
			// Internal node: recursively process each child
			int childSize = size / 2;

			// Children are in order: UR(0), UL(1), LL(2), LR(3)
			// Upper-right (UR) child: index 0
			fillGrid(grid, block.children[0], x + childSize, y, childSize);

			// Upper-left (UL) child: index 1
			fillGrid(grid, block.children[1], x, y, childSize);

			// Lower-left (LL) child: index 2
			fillGrid(grid, block.children[2], x, y + childSize, childSize);

			// Lower-right (LR) child: index 3
			fillGrid(grid, block.children[3], x + childSize, y + childSize, childSize);
		}
	}
 
 
	// These two get methods have been provided. Do NOT modify them. 
	public int getMaxDepth() {
		return this.maxDepth;
	}
 
	public int getLevel() {
		return this.level;
	}


	/*
	 * The next 5 methods are needed to get a text representation of a block. 
	 * You can use them for debugging. You can modify these methods if you wish.
	 */
	public String toString() {
		return String.format("pos=(%d,%d), size=%d, level=%d", this.xCoord, this.yCoord, this.size, this.level);
	}

	public void printBlock() {
		this.printBlockIndented(0);
	}

	private void printBlockIndented(int indentation) {
		String indent = "";
		for (int i=0; i<indentation; i++) {
			indent += "\t";
		}

		if (this.children.length == 0) {
			// it's a leaf. Print the color!
			String colorInfo = GameColors.colorToString(this.color) + ", ";
			System.out.println(indent + colorInfo + this);   
		} 
		else {
			System.out.println(indent + this);
			for (Block b : this.children)
				b.printBlockIndented(indentation + 1);
		}
	}
 
	private static void coloredPrint(String message, Color color) {
		System.out.print(GameColors.colorToANSIColor(color));
		System.out.print(message);
		System.out.print(GameColors.colorToANSIColor(Color.WHITE));
	}

	public void printColoredBlock(){
		Color[][] colorArray = this.flatten();
		for (Color[] colors : colorArray) {
			for (Color value : colors) {
				String colorName = GameColors.colorToString(value).toUpperCase();
				if(colorName.length() == 0){
					colorName = "\u2588";
				}
				else{
					colorName = colorName.substring(0, 1);
				}
				coloredPrint(colorName, value);
			}
			System.out.println();
		}
	}
}