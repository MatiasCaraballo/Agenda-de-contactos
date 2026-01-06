import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Scanner;
import java.util.TreeMap;
public class main {
    public static void main(String[] args) {

        boolean loop = true;


        LinkedHashMap<Integer,Contacts> contacts = new LinkedHashMap<>();

        contacts.put(1, new Contacts("Alicia", 12345678));
        contacts.put(2, new Contacts("Lucas", 87654321));        
        contacts.put(3, new Contacts("Charly", 11223344));

        while (loop) {
            Scanner input = new Scanner(System.in);

            System.out.println("Seleccione una opción:");
            System.out.println("1. Ver la lista de contactos");
            System.out.println("2. Buscar un contacto por ID");
            System.out.println("3. Agregar un nuevo contacto");
            System.out.println("4. Mostrar a los usuarios ordenados por dni (de menor a mayor)");
            System.out.println("Cualquier otra tecla para salir");

            String choice = input.nextLine();

            switch (choice) {
                case "1":
                    for (Integer id : contacts.keySet()) {
                        System.out.println("ID: " + id + ", Nombre: " + contacts.get(id).getName() + ", DNI: " + contacts.get(id).getDni());
                    }
                    break;
                case "2":
                    Scanner scanner = new Scanner(System.in);

                    System.out.print("Ingresa el ID del contacto que deseas buscar: ");

                    int id = scanner.nextInt();

                    if (!contacts.containsKey(id)) {
                        System.out.println("El contacto no existe en la lista.");
                    } 
                    else {
                        System.out.println("Contacto con ID: " + id + " Nombre: " + contacts.get(id).getName() + " DNI: " + contacts.get(id).getDni());
                    }
                    break;
                case "3":
                    int size = contacts.size();
                    for (int i = 1; i <= contacts.size(); i++) {
                        if (i == size) {
                            Scanner inputName = new Scanner(System.in);
                            System.out.print("Ingresa el nombre del nuevo contacto: ");
                            String name = inputName.nextLine(); 

                            Scanner inputDni = new Scanner(System.in);
                            System.out.print("Ingresa el DNI del nuevo contacto: ");
                            Integer dni = inputDni.nextInt();
                            contacts.put(size + 1 , new Contacts(name,dni));
                            System.out.println("Contacto agregado con ID " + (size + 1) + ": " + "nombre:" + contacts.get(size + 1).getName() + " DNI " + contacts.get(size + 1).getDni());
                            break;
                        }
                    }
                    break;
                case "4":
                    System.out.println("Usuarios ordenados por DNI (de menor a mayor):");
                    Map<Integer,String> sortedDniContacts = new TreeMap<>();
                    for (Map.Entry<Integer, Contacts> entry : contacts.entrySet()) {
                        sortedDniContacts.put(entry.getValue().getDni(), entry.getValue().getName());
                    }
                    for (Map.Entry<Integer, String> entry : sortedDniContacts.entrySet()) {
                        System.out.println("DNI: " + entry.getKey() + ", Nombre: " + entry.getValue());
                    }
                    break;
                default:
                    loop = false;
                    System.out.println("Saliendo del programa.");
                    input.close();
                    break;
            }
        }
    }
}