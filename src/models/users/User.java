package models.users;

public abstract class User{
    private int id;
    private String name;
    private double rating;
    private String email;
    private String phone;


    User(int id,String name,String email,String phone){
        this.id = id;
        this.name = name;
        this.email = email;
        this.phone = phone;
    }

    public int getId(){ return id; }
    public String getName(){ return name;}
    public double getRating(){ return rating;}
    public String getEmail() { return email;}
    public String getPhone() { return phone;}

    public void setRating(double rating) {this.rating = rating; }

    public void getProfile(){
        System.out.println("\nID: "+id);
        System.out.println("\nName: "+name);
        System.out.println("\nRating: "+rating);
    }

    public abstract String getRole();
    
}


