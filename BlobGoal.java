package assignment3;

import java.awt.Color;

public class BlobGoal extends Goal{

	public BlobGoal(Color c) {
		super(c);
	}

	@Override
	public int score(Block board) {
		// Flatten the block to get the unit cells
		Color[][] unitCells = board.flatten();
		int rows = unitCells.length;
		int cols = unitCells[0].length;

		// Initialize the visited array
		boolean[][] visited = new boolean[rows][cols];

		int maxBlobSize = 0;

		// Iterate over all cells
		for (int i = 0; i < rows; i++) {
			for (int j = 0; j < cols; j++) {
				// If the cell is of the target color and not visited
				if (!visited[i][j] && unitCells[i][j].equals(this.targetGoal)) {
					// Calculate the blob size starting from this cell
					int blobSize = undiscoveredBlobSize(i, j, unitCells, visited);

					// Update the maximum blob size if necessary
					if (blobSize > maxBlobSize) {
						maxBlobSize = blobSize;
					}
				}
			}
		}

		// Return the maximum blob size as the score
		return maxBlobSize;
	}

	@Override
	public String description() {
		return "Create the largest connected blob of " + GameColors.colorToString(targetGoal) 
		+ " blocks, anywhere within the block";
	}


	public int undiscoveredBlobSize(int i, int j, Color[][] unitCells, boolean[][] visited) {
		// Check for out-of-bounds indices
		if (i < 0 || i >= unitCells.length || j < 0 || j >= unitCells[0].length) {
			return 0;
		}

		// If the cell has already been visited, return 0
		if (visited[i][j]) {
			return 0;
		}

		// If the cell is not of the target color, return 0
		if (!unitCells[i][j].equals(this.targetGoal)) {
			return 0;
		}

		// Mark the cell as visited
		visited[i][j] = true;

		// Initialize the size of the blob (counting this cell)
		int size = 1;

		// Recursively explore orthogonally adjacent cells

		// Up
		size += undiscoveredBlobSize(i - 1, j, unitCells, visited);

		// Down
		size += undiscoveredBlobSize(i + 1, j, unitCells, visited);

		// Left
		size += undiscoveredBlobSize(i, j - 1, unitCells, visited);

		// Right
		size += undiscoveredBlobSize(i, j + 1, unitCells, visited);

		// Return the total size of the blob
		return size;

	}

}
