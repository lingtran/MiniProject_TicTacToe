/****
 * Summer 2023 Course:
 *  EN.605.201.83
 * @author Ling Tran
 * Description:
 *  Formatter interface with wrapper methods of system output to handle
 *  presentation of content.
 */

public interface Formatter
{
    /****
     * Wrapper around system output of content with new line.
     *
     * @param content = string input
     * @author Ling Tran
     */
    default void display(String content)
    {
        System.out.println(content);
    }

    /****
     * Wrapper around system output of content inline.
     *
     * @param content = string input
     * @author Ling Tran
     */
    default void displayInline(String content)
    {
        System.out.print(content);
    }

    /****
     * Stringifies character letter.
     *
     * @param letter = character input
     * @return String value of character input
     * @author Ling Tran
     */
    default String toString(char letter)
    {
        return String.valueOf(letter);
    }
}
