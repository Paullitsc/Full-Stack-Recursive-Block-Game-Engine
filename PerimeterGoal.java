package assignment3;

import java.awt.Color;

public class PerimeterGoal extends Goal{

	public PerimeterGoal(Color c) {
		super(c);
	}

	@Override
	public int score(Block board) {
		// Flatten the block to get the unit cells
		Color[][] unitCells = board.flatten();
		int size = unitCells.length;
		int score = 0;

		// Iterate over the perimeter cells
		for (int i = 0; i < size; i++) {
			for (int j = 0; j < size; j++) {
				// Check if the cell is on the perimeter
				if (i == 0 || i == size - 1 || j == 0 || j == size - 1) {
					if (unitCells[i][j] != null && unitCells[i][j].equals(this.targetGoal)) {
						// Check if it's a corner cell
						if ((i == 0 && j == 0) || (i == 0 && j == size -1) ||
								(i == size -1 && j == 0) || (i == size -1 && j == size -1)) {
							// Corner cell counts as 2 points
							score += 2;
						} else {
							// Edge cell counts as 1 point
							score += 1;
						}
					}
				}
			}
		}

		return score;
	}

	@Override
	public String description() {
		return "Place the highest number of " + GameColors.colorToString(targetGoal) 
		+ " unit cells along the outer perimeter of the board. Corner cell count twice toward the final score!";
	}

}
