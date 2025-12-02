/****
 * Summer 2023 Course:
 *  EN.605.201.83
 * @author Ling Tran
 * Description:
 *  Player class responsible for holding knowledge related to player names
 *  and tokens.
 */

public class Player implements Formatter
{
    /****
     * Constructor.
     * @param name = string value for player's name.
     * @param token = string value for player's token, which gets set on board.
     * @author Ling Tran
     */
    public Player(String name, char token)
    {
        setName(name);
        setToken(token);
    }

    /****
     * Player attributes.
     * @author Ling Tran
     */
    protected String name;

    /****
     * Setter for name attribute.
     * @param name = string value representing name.
     * @author Ling Tran
     */
    protected void setName(String name)
    {
        this.name = name;
    }

    /****
     * Getter for name attribute.
     * @return string value of name.
     * @author ling Tran
     */
    protected String getName()
    {
        return this.name;
    }

    /****
     * Player's token attribute, which gets set for any cell positions they
     * make a move to occupy on the board.
     * @author Ling Tran
     */
    protected char token;

    /****
     * Setter for token attribute.
     * @param token = char representing player's mark (aka token).
     * @author Ling Tran
     */
    protected void setToken(char token)
    {
        this.token = token;
    }

    /****
     * Getter for token attribute.
     * @return char representing player's mark (aka token).
     * @author Ling Tran
     */
    protected char getToken()
    {
        return this.token;
    }

    /****
     * Passes stringified token to target cell to occupy,
     * @param cell = target cell.
     * @author Ling Tran
     */
    protected void placeToken(Cell cell)
    {
        cell.setToken(toString(getToken()));
    }
}
