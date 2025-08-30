
/**
 * Write a description of class Cell here.
 * 
 * @author Cristian Moreno & Juanita Rubiano  
 * @version version 1, 26/08/25
 */
public class Cell
{
    // instance variables - replace the example below with your own
    private int altura; 
    private int anchura;
    private String color;
    private Rectangle rectangulo;
    private int posicionX;
    private int posicionY;
    
    
    

    /**
     * Constructor for objects of class Cell
     */
    public Cell(int altura, int anchura, String color, int posicionX, int posicionY)
    {
     
        rectangulo = new Rectangle(ancho, alto, x, y, color); 
    }

    /**
     * An example of a method - replace this comment with your own
     * 
     * @param  y   a sample parameter for a method
     * @return     the sum of x and y 
     */
    public int sampleMethod(int y)
    {
        // put your code here
        return x + y;
    }
}