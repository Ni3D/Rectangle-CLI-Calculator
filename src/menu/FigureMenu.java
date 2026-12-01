package menu;

import java.util.List;
import java.util.Scanner;

import main.InputValidator;
import model.Rectangle;

public class FigureMenu {
	private static final List<String> menuItems = List.of(
			"1) Прямоугольник",
			"2) Треугольник",
			"3) Выход"
			);

	public  static void showFigureMenu(Scanner input) {
		while (true) {

			System.out.print("Выберете фигуру\n\n");
			MenuDecoration.printMenu(menuItems);
			System.out.print("\nВаш выбор: ");

			int choice = InputValidator.validateMenuChoice(input, menuItems.size());

			switch (choice) {
				case 1 -> Rectangle.calc(input);
				case 2 -> System.out.println("Заглушка для треугольника\n");
				case 3 -> {
					System.out.println("Выход");
					return;
				}
			}
		}
	}
}
