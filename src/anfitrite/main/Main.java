package anfitrite.main;

import anfitrite.menu.Menu;
import anfitrite.sistema.SistemaAnfitrite;

public class Main {
    public static void main(String[] args) {
        SistemaAnfitrite sistema = new SistemaAnfitrite();
        Menu menu = new Menu(sistema);
        menu.iniciar();
    }
}
