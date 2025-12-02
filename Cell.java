/****
 * Summer 2023 Course:
 *  EN.605.201.83
 * @author Ling Tran
 * Description:
 *  Cell class responsible for source of truth for board coordinates. Also
 *  can hold a player's token.
 */

public class Cell
{
    /****
     * Constructor that initializes with row, column and token values.
     * @param row = int value representing row position.
     * @param column = int value representing column position.
     * @author Ling Tran
     */
    public Cell(int row, int column)
    {
        setRow(row);
        setColumn(column);
        setToken("");
    }

    /****
     * Private object attributes.
     */
    private int row;
    private int column;
    private String token;

    /****
     * Setter for row attribute.
     * @param row = int value representing row position.
     * @author Ling Tran.
     */
    private void setRow(int row)
    {
        this.row = row;
    }

    /****
     * Getter for column attribute.
     * @return int value representing column position.
     * @author Ling Tran
     */
    public int getColumn()
    {
        return this.column;
    }

    /****
     * Setter for column attribute.
     * @param column = int value representing column position.
     * @author Ling Tran
     */
    private void setColumn(int column)
    {
        this.column = column;
    }

    /****
     * Getter for token attribute.
     * @return string value of player's token occupying the cell.
     * @author Ling Tran
     */
    public String getToken()
    {
        return this.token;
    }

    /****
     * Setter for token attribute.
     * @param token = string value representing player's token.
     * @author Ling Tran
     */
    public void setToken(String token)
    {
        this.token = token;
    }

    /****
     * Present token with appropriate amount of whitespace padding.
     * @return string value of formatted token.
     * @author Ling Tran
     */
    public String display()
    {
        String content = getToken().isEmpty() ? " %s  " : " %s ";
        return String.format(content, getToken());
    }

    /****
     * Cell is considered unoccupied if the string token value is empty.
     * @return boolean value representing whether or not cell is occupied.
     * @author Ling Tran
     */
    public boolean isNotOccupied()
    {
        return getToken().isEmpty();
    }
}
