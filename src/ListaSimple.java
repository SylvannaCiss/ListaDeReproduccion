public class ListaSimple {

    private Node head;

    public void addSong(String name, int duration) {
        Node newSong = new Node(name, duration);
        if (head == null) {
            head = newSong;
        } else {
            Node temp = head;
            while (temp.next != null) {
                temp = temp.next;
            }
            temp.next = newSong;
        }
    }

    public void removeSong(String name) {
        if (head == null) return;

        if (head.name.equals(name)) {
            head = head.next;
            return;
        }

        Node temp = head;
        while (temp.next != null && !temp.next.name.equals(name)) {
            temp = temp.next;
        }

        if (temp.next != null) {
            temp.next = temp.next.next;
        }
    }

     public int getTotalDuracion() {
        int total = 0;
        Node temp = head;
        while (temp != null) {
            total += temp.duracion;
            temp = temp.next;
        }
        return total;
    }

    public void printPlaylist() {
        System.out.println("Lista actual:");
        Node temp = head;
        int index = 1;
        while (temp != null) {
            System.out.println(index + ". " + temp.name + " (" + temp.duracion + " s)");
            temp = temp.next;
            index++;
        }
        System.out.println("Duración total: " + getTotalDuracion() + " s");
    }
}

