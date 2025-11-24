package jdbc.mvc.main;

import jdbc.mvc.view.Menu;

public class Main {
	public static void main(String[] args) {
		Menu menu = Menu.getMenu();
		menu.displayMenu();
	}
}