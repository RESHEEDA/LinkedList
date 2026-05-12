import java.util.LinkedList;
public class FileAttenteBanque {
    public static void main(String[] args) {
        // 1. Créer une LinkedList et ajouter les clients
        LinkedList<Client> file = new LinkedList<>();
        
        file.add(new Client(1, "Ali AL"));
        file.add(new Client(2, "Karim KR"));
        file.add(new Client(3, "Sara SA"));
        
        System.out.println("1. L'ajout des clients");
        for (Client c : file) {
            System.out.println(c);
        }
        
        System.out.println("\n2. L'affichage de la file");
        for (int i = 0; i < file.size(); i++) {
            System.out.println((i+1) + ". Client " + file.get(i));
        }
        
        System.out.println("\n3. Le service du premier client");
        Client servi = file.removeFirst();
        System.out.println("Client servi " + servi);
        
        System.out.println("\n4. L'ajout d'un nouveau client");
        file.addLast(new Client(4, "Loubna LB"));
        System.out.println("Nouveau client ajouté en fin de file " + file.getLast());
        System.out.println("\nFile après l'ajout :");
        for (int i = 0; i < file.size(); i++) {
            System.out.println((i+1) + ". " + file.get(i));
        }
        
        System.out.println("\n5. Le client en tête de file");
        System.out.println(file.getFirst());
    }
}