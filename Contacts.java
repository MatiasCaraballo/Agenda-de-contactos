public class Contacts {
    private String name;
    private Integer dni;
    
    public Contacts(String name, Integer dni) {
        this.name = name;
        this.dni = dni;
    }
    public String getName() {
        return name;
    }
    public Integer getDni() {
        return dni;
    }
}