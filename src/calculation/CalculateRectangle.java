package calculation;

public class CalculateRectangle {

	// Расчёт и вывод периметра
	public static void perimeter(double a, double b) {
		double perim = 2 * (a + b);
		System.out.printf("%nПериметр:%nP = 2(a + b) = 2(%.2f + %.2f) = %.2f%n%n", a, b, perim);
	}

	// Расчёт и вывод площади
	public static void area(double a, double b) {
		double area = a * b;
		System.out.printf("%nПлощадь:%nS = a * b = %.2f * %.2f = %.2f%n%n", a, b, area);
	}

	// Расчёт диагонали
	private static double computeDiagonal(double a, double b) {
		return Math.sqrt(a * a + b * b);
	}

	// Вывод диагонали
	public static void diagonal(double a, double b) {
		double diagonal = computeDiagonal(a, b);
		System.out.printf("%nДиагональ:%nd = sqrt(a^2 + b^2) = sqrt(%.2f^2 + %.2f^2) = %.2f%n%n", a, b, diagonal);
	}

	// Расчёт и вывод длины описанной окружности
	public static void circumcircleLength(double a, double b) {
		double diagonal = computeDiagonal(a, b);
		double ccLength = diagonal * 3.14;
		System.out.printf("%nДлина описанной окружности:%nC = π * d = 3,14 * %.2f = %.2f%n%n", diagonal, ccLength);
	}

	// Расчёт радиуса вписанной окружности
	public static void inradius(double a, double b) {
		try {
			if (a != b) {
				throw new IllegalArgumentException();
			} else {
				double radius = a / 2;
				System.out.printf("%nРадиус вписанной окружности:%n r = a / 2 = %.2f / 2 = %.2f%n%n", a, radius);
			}
		} catch(IllegalArgumentException e) {
			System.out.println("Радиус вписанной окружности возможно рассчитать только для квадрата.");
		}
	}
}
