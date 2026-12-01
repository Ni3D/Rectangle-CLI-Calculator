package main;
import java.util.Scanner;

import menu.FigureMenu;
import menu.MenuDecoration;

public class App {
	public static void main(String[] args) {
		MenuDecoration.title();

		Scanner input = new Scanner(System.in);
		FigureMenu.showFigureMenu(input);
	}
}
