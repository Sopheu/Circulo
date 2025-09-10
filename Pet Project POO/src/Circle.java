class Circle {
    private double radius;

    private static final double PI = 3.14159;

    public Circle() {
        this.radius = 1.0;
    }

    public Circle(double initialRadius) {
        this.radius = initialRadius;
    }

    public double area() {
        return PI * radius * radius;
    }

    public void increase(int delta) {
        this.radius += delta;
    }

    public void increase(double percent) {
        this.radius += percent * this.radius;
    }

    public String resume() {
        return String.format("Raio: %.2f Área: %.2f", radius, area());
    }
}
