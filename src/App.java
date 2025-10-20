public class App {
    public static void main(String[] args) throws Exception {
        ListaSimple lista = new ListaSimple();

        lista.addSong("Hula Hoop", 323);
        lista.addSong("King", 215);

        lista.printPlaylist();
        
    }
}
