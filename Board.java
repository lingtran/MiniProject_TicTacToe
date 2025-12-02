/****
 * Summer 2023 Course:
 *  EN.605.201.83
 * @author Ling Tran
 * Description:
 *  Board class responsible for holding cells and drawing a grid reflecting
 *  cells' current state at any given time. Also handles setting and
 *  retrieving cells, individually or in subsets.
 */

import java.util.ArrayList;

public class Board implements Formatter
{
    /***
     * Constructor. Instantiates with creation of a list of cells.
     * @author Ling Tran
     */
    public Board()
    {
        setCells();
    }

    /****
     * Sets the maximum column/row cells as a constant attribute.
     * @author Ling Tran
     */
    private final int MAX_GRID = 4;

    /****
     * Instantiates multi dimensional arraylist of cells as private attribute.
     * @author Ling Tran
     */
    private ArrayList<ArrayList<Cell>> cells = new ArrayList<>();

    /****
     * Iterates through max row and column numbers to instantiate cells which
     * get grouped into subsets of arraylist, reflecting their row position
     * in the board.
     * @author Ling Tran
     */
    public void setCells()
    {
        for (int row = 0; row < MAX_GRID; row++)
        {
            cells.add(row, new ArrayList<>());
            ArrayList<Cell> cellRow = cells.get(row);

            for (int column = 0; column < MAX_GRID; column++)
            {
                cellRow.add(new Cell(row, column));
            }
        }
    }

    /****
     * Getter for cells list private attribute.
     * @return arraylist of cells.
     * @author Ling Tran
     */
    public ArrayList<ArrayList<Cell>> getCells()
    {
        return this.cells;
    }

    /****
     * Getter for a single cell within cells arraylist.
     * @param row = int value of cell's row position.
     * @param column = int value of cell's column position.
     * @return cell in position of given row and column coordinates.
     * @author Ling Tran
     */
    public Cell getCell(int row, int column)
    {
        Cell found = null;
        if (row <= getCells().size() && row >= 0)
        {
            for (Cell cell : getCells().get(row))
            {
                if ((cell.getColumn() == column))
                {
                    found = cell;
                    break;
                }
            }
        }
        return found;
    }

    /****
     * Get subset of cells according to list of coordinates (row, column).
     * @param coordinates = multidimensional array of row-column value pairs.
     * @return arraylist of cells that match given coordinates.
     * @author Ling Tran
     */
    public ArrayList<Cell> getCellsByCoordinates(int[][] coordinates)
    {
        ArrayList<Cell> cells = new ArrayList<>();
        for (int[] cellPosition : coordinates)
        {
            int row = cellPosition[0];
            int column = cellPosition[1];
            Cell cell = getCell(row, column);
            cells.add(cell);
        }
        return cells;
    }

    /****
     * Draws grid representation of board, decorated with divider and borders.
     * @author Ling Tran
     */
    public void draw()
    {
        final String DIVIDER = String.format("%s", "-").repeat(17).trim();
        ArrayList<String> rows = new ArrayList<>();

        rows.add(DIVIDER);
        for (ArrayList<Cell> cellRow : getCells())
        {
            String formatted = formatRow(cellRow);
            rows.add(formatted);
            rows.add(DIVIDER);
        }

        String current = String.join("\n", rows);
        display(current);
    }

    /****
     * Formats a row of cells with correct number of borders.
     * @param cellRow = arraylist of cells within a given row.
     * @return string representation of row
     * @author Ling Tran
     */
    private String formatRow(ArrayList<Cell> cellRow)
    {
        final String BORDER = "|";
        ArrayList<String> found = new ArrayList<>();
        for (Cell cell : cellRow)
        {
            found.add(cell.display());
        }
        String formatted = String.join(BORDER, found);
        return BORDER + formatted + BORDER;
    }

    /****
     * Checks if there are still cells that are not occupied by either
     * player's token.
     * @return boolean value for whether or not there are open spots.
     * @author Ling Tran
     */
    public boolean hasOpenSpots()
    {
        boolean hasOpenSpots = false;
        for (ArrayList<Cell> cells : getCells())
        {
            if (hasOpenSpots)
            {
                break;
            }

            for (Cell cell : cells)
            {
                if (cell.isNotOccupied())
                {
                    hasOpenSpots = true;
                    break;
                }
            }
        }
        return hasOpenSpots;
    }
}
