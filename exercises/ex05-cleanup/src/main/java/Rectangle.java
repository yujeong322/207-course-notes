/** A class describing rectangle. */
public class Rectangle {
  private double width;
  private double height;

  /**
   *  Creates a rectangle with width and height.
   *
   * @param w the width of the rectangle
   * @param h the height of the rectangle
   */
  public Rectangle(double w, double h) {
    this.width = w;
    this.height = h;
  }

  /**
   * Return the area of the rectangle.
   *
   * @return the area of the rectangle
   */
  public double area() {
    return width * height;
  }

  /**
   * Scales the rectangle with the factor.
   *
   * @param factor the scale factor of width and height of the rectangle
   */
  public void scale(double factor) {
    width = width * factor;
    height = height * factor;
  }

  /**
   * Returns whether the rectangle is larger than the other rectangle.
   *
   * @param other the other rectangle for comparison
   * @return the boolean value of whether the rectangle is larger than the other rectangle.
   */
  public boolean isLargerThan(Rectangle other) {
    if (area() > other.area()) {
      return true;
    } else {
      return false;
    }
  }
}
