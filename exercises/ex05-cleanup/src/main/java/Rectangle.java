/**
 * This is a Javadoc.
 */
public class Rectangle {
  private double width;
  private double height;

  /**
   * Constructor.
   *
   * @param w width
   * @param h height
   */
  public Rectangle(double w, double h) {
    this.width = w;
    this.height = h;
  }

  /**
   * Area.
   *
   * @return the area
   */
  public double area() {
    return width * height;
  }

  /**
   * Scales the rectangle.
   *
   * @param factor the factor to scale by
   */
  public void scale(double factor) {
    width = width * factor;
    height = height * factor;
  }

  /**
   * Comparison.
   *
   * @param other another rectangle
   * @return whether this rectangle is larger than other
   */
  public boolean isLargerThan(Rectangle other) {
    return area() > other.area();
  }
}
