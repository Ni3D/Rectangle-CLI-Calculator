package model;
import java.util.List;
import java.util.Scanner;

import calculation.CalculateRectangle;
import main.InputValidator;
import menu.MenuDecoration;

public class Rectangle {

	// Класс-хранитель для введённых параметров
	private record Params(double a, double b) {}

	// Список возможных действий
	private static final List<String> menuItems = List.of(
			"1) Периметр P = 2(a + b)",
			"2) Площадь  S = a * b",
			"3) Диагональ d = sqrt(a^2 + b^2)",
			"4) Длина описанной окружности C = π * d",
			"5) Радиус вписанной окружности (только квадрат)",
			"6) Ввести новые параметры",
			"7) Выход"
			);

	public static void calc(Scanner input) {
		Params p = inputParams(input);
		showParams(p);

		while (true) {
			System.out.println("Выберите действие:");
			showMenu();

			// Выбор пункта меню
			int choice = InputValidator.validateMenuChoice(input, menuItems.size());

			switch (choice) {

				case 1 -> {
					CalculateRectangle.perimeter(p.a(), p.b());
					MenuDecoration.waitEnter(input);
				}

				case 2 -> {
					CalculateRectangle.area(p.a(), p.b());
					MenuDecoration.waitEnter(input);
				}

				case 3 -> {
					CalculateRectangle.diagonal(p.a(), p.b());
					MenuDecoration.waitEnter(input);
				}

				case 4 -> {
					CalculateRectangle.circumcircleLength(p.a(), p.b());
					MenuDecoration.waitEnter(input);
				}

				case 5 -> {
					CalculateRectangle.inradius(p.a(), p.b());
					MenuDecoration.waitEnter(input);
				}

				case 6 -> {
					System.out.println("\nВвести новые параметры:");
					p = inputParams(input);
					showParams(p);
				}

				case 7 -> {
					System.out.println("Выход");
					return;
				}

				default -> System.out.println("Неизвестное действие!");
			}
		}
	}

	// Показ меню выбора действий
	private static void showMenu() {
		for (String item : menuItems) {
			System.out.println(item);
		}
		System.out.printf("%nВаш выбор: ");
	}

	// Запрос параметров фигуры
	private static Params inputParams(Scanner input) {

		System.out.print("Введите длину прямоугольника: ");
		double a = InputValidator.validateInputParams(input);

		System.out.print("Введите ширину прямоугольника: ");
		double b = InputValidator.validateInputParams(input);

		return new Params(a, b);
	}

	// Вывод параметров фигуры
	private static void showParams(Params p) {
		MenuDecoration.border();
		System.out.printf("Параметры прямоугольника: a = %.2f, b = %.2f%n", p.a(), p.b());
		MenuDecoration.border();
	}
}
