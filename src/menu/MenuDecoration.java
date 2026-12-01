package menu;

import java.util.List;
import java.util.Scanner;

public class MenuDecoration {

	public static void title() {
		String titleBorder = String.valueOf("=").repeat(24);
		System.out.println(titleBorder + "\nRectangle CLI Calculator\n" + titleBorder);
	}

	public static void border() {
		String border = String.valueOf("-").repeat(24);
		System.out.println(border);
	}

	// Приостанавливаем работу до ввода Enter
	public static void waitEnter(Scanner input) {
		System.out.println("Нажмите Enter, чтобы продолжить...");
		input.nextLine();
	}

	public static void printMenu(List<String> items) {
		for (String item : items) {
			System.out.println(item);
		}
	}
}
