public class Etudiant {
    private int id;
    private String nom;
    private String prenom;
    private int age;
//constructeur
    public Etudiant(int id, String nom, String prenom, int age){
        this.id = id;
        this.nom = nom;
        this.prenom = prenom;
        this.age = age;

    }
    
// Getters : lire les infos
    public int getId() {return id;}
    public String getNom(){return nom;}
    public String getPrenom(){return prenom;}
    public int getAge(){return age;}

// Setters : modifier les infos
    public void setNom(String nom) {this.nom = nom;} 
    public void setPrenom(String prenom) {this.prenom = prenom;}
    public void setAge(int age) {
        if(age > 0){ 
        this.age = age;
        } else {
        System.out.println("Âge invalide : " + age);
    }
    }

    @Override 
    public String toString(){
        return id + " - " + prenom + " " + nom + " (" + age + " ans)";
    }

}
