/**
 * Class to represent a rectangle.
 */
public class Rectangle {
  private double width;
  private double height;

  /**
   * Constructor for the Rectangle.
   *
   * @param w width
   * @param h height
   */
  public Rectangle(double w, double h) {
    this.width = w;
    this.height = h;
  }

  /**
   * Returns area of the Rectangle.
   */
  public double area() {
    return width * height;
  }

  /**
   * Scales the Rectangle.
   *
   * @param factor coefficient with which to scale
   */
  public void scale(double factor) {
    width = width * factor;
    height = height * factor;
  }

  /**
   * Returns whether this Rectangle is larger than another Rectangle.
   *
   * @param other Rectangle to compare to
   */
  public boolean isLargerThan(Rectangle other) {
    if (area() > other.area()) {
      return true;
    } else {
      return false;
    }
  }
}
