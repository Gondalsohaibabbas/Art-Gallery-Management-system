import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;

abstract class Person{
    private int id;
    private String name;

    Person(int id,String name){
        this.id = id;
        this.name=name;

    }

    // setters and getters
    public void setId(int id){
        this.id = id;
    }
    public void setName(String n){
        name=n;
    }
    public int getId(){
        return id;
    }
    public String getName(){
        return name;
    }

    abstract String toFileString();
    abstract void display();

}
class Artist extends Person{
    private String specialization;

    Artist(int id,String n,String sp){
        super(id,n);
        specialization=sp;

    }
    public void setSpecialization(String sp){
        specialization=sp;
    }
    public String getSpecialization(){
        return specialization;
    }

    @Override
    public String toFileString() {
        return getId()+","+getName()+","+getSpecialization() ;
    }

    @Override
    void display() {
        System.out.println("Artist name :"+getName()+"\n"+getName()+" id :"+getId()+"\n"+getName()+" Specialization :"+specialization);
    }
}


class ArtistManager implements Manageable {
    Scanner input = new Scanner(System.in);
    ArrayList<Artist> artists = new ArrayList<>();

    File f1 = new File("artist.txt");



    @Override
    public void add() {
        System.out.println("Enter the name :");
        String name = input.nextLine();
        System.out.println("Enter the ID :");
        int id = input.nextInt();
        input.nextLine();
        System.out.println("Enter Specialization :");
        String sp = input.nextLine();
        artists.add(new Artist(id ,name,sp));

    }

    @Override
    public void view() {
        for(Artist ar:artists){
            ar.display();
        }
    }

    @Override
    public void update() {
        System.out.println("Enter Artist ID :");
        int id = input.nextInt();
        boolean artistfound = false;

        for (Artist ar : artists) {
            if (id == ar.getId()) {
                artistfound=true;
                int num;
                do {
                    System.out.println("1. Update Name\t2. Update Specialization");
                    num = input.nextInt();
                    if (num != 1 && num != 2) {
                        System.out.println("Incorrect option try again.");
                    }
                } while (num != 1 && num != 2);
                if (num == 1) {
                    input.nextLine();
                    System.out.println("Enter new Name:");
                    ar.setName(input.nextLine());
                    System.out.println("Name updated successfully!");
                    break;
                } else if (num == 2) {
                    input.nextLine();
                    System.out.println("Enter new Specialization:");
                    ar.setSpecialization(input.nextLine());
                    System.out.println("Specialization updated successfully!");
                    break;
                }


            }

        }if(!artistfound){
            System.out.println("Artist not Found!");
        }
    }

    @Override
    public void delete() {
        System.out.println("Enter artist ID:");
        int id = input.nextInt();
        boolean removed = artists.removeIf(ar->ar.getId()==id);

        if (removed)
            System.out.println("Artist removed successfully!");
        else
            System.out.println("Artist not found!");
    }

    public void save(){
        try{
            f1.createNewFile();
        } catch (IOException e) {
            System.out.println("Error while creating the file.");
        }
        try{
            FileWriter w1 = new FileWriter("artist.txt");
            for(Artist ar : artists){
                w1.write(ar.toFileString()+"\n");

            }
            w1.close();

        }catch (IOException e) {
            System.out.println("Error while writing the file.");
        }

    }
}
class ArtWork{
    private int id;
    private String title;
    private double price;
    private int artistId;

    ArtWork(int id,String title,double price,int artistId){
        this.id=id;
        this.title=title;
        this.price=price;
        this.artistId=artistId;
    }

    // setter and getter
    public void setId(int id){
        this.id=id;
    }
    public void setTitle(String title){
        this.title=title;
    }
    public void setPrice(double price){
        this.price=price;
    }
    public void setArtistId(int artistId){
        this.artistId=artistId;
    }

    public int getId(){
        return id;
    }
    public String getTitle(){
        return title;
    }
    public double getPrice(){
        return price;
    }
    public int getArtistIdId(){
        return artistId;
    }

    public String toFileString(){
        return id+","+title+","+price+","+artistId;
    }

    public void display(){
        System.out.println(id+"\t"+title+"\t"+price+"\tArtist ID:"+artistId);
    }

}

class ArtWorkManager implements Manageable {
    Scanner input = new Scanner(System.in);
    ArrayList<ArtWork> works = new ArrayList<>();

    File f1 = new File("artworks.txt");

    @Override
    public void add() {
        System.out.println("Enter the id:");
        int id = input.nextInt();
        input.nextLine();
        System.out.println("Enter the title:");
        String title = input.nextLine();
        System.out.println("Enter the price:");
        double price = input.nextDouble();
        System.out.println("Enter ArtistId:");
        int arId = input.nextInt();
        works.add(new ArtWork(id,title,price,arId));

    }

    @Override
    public void view() {
        for (ArtWork w:works){
            w.display();
        }
    }

    @Override
    public void update() {
        System.out.println("Enter ArtWork ID :");
        int id = input.nextInt();
        boolean artWorkFound=false;
        for (ArtWork w : works) {
            if (id == w.getId()) {
                artWorkFound=true;
                int num;
                do {
                    System.out.println("1. Update title\t2. Update price\t3. Update ArtistId");
                    num = input.nextInt();
                    if (num != 1 && num != 2 && num != 3) {
                        System.out.println("Incorrect option try again.");
                    }
                } while (num != 1 && num != 2 && num != 3);
                if (num == 1) {
                    input.nextLine();
                    System.out.println("Enter new title:");
                    w.setTitle(input.nextLine());
                    System.out.println("Title updated successfully!");
                    break;
                } else if (num == 2) {
                    input.nextLine();
                    System.out.println("Enter new price:");
                    w.setPrice(input.nextDouble());
                    System.out.println("Price updated successfully!");
                    break;
                } else if (num == 3) {
                    input.nextLine();
                    System.out.println("Enter new Artist ID:");
                    w.setArtistId(input.nextInt());
                    System.out.println("ArtistID updated successfully!");
                    break;
                }
            }

        }
        if(!artWorkFound){System.out.println("ArtWork not found!");}
    }

    @Override
    public void delete() {
        System.out.println("Enter ArtWork ID:");
        int id = input.nextInt();
        boolean removed = works.removeIf(wr->wr.getId()==id);

        if (removed)
            System.out.println("ArtWork removed successfully!");
        else
            System.out.println("ArtWork not found!");
    }

    public void save(){
        try{
            f1.createNewFile();
        } catch (IOException e) {
            System.out.println("Error while creating the file !");
        }
        try{
            FileWriter w1 = new FileWriter("artworks.txt");
            for (ArtWork w :works){
                w1.write(w.toFileString()+"\n");

            }
            w1.close();
        } catch (IOException e) {
            System.out.println("Error while writing in the file!");
        }

    }
}
class Exhibition {
    private int id;
    private int ArtWorkId;
    private String status;

    Exhibition(int id, int ArtWorkId,String status){
        this.id=id;
        this.ArtWorkId=ArtWorkId;
        this.status=status;

    }
    public void setId(int id){
        this.id=id;
    }
    public void setArtWorkId(int ArtWorkId){
        this.ArtWorkId=ArtWorkId;
    }
    public void setStatus(String status){
        this.status=status;
    }
    public int getId(){
        return id;
    }
    public int getArtWorkId(){
        return ArtWorkId;
    }
    public String getStatus(){
        return status;
    }

    public String toFileString(){
        return id+","+ArtWorkId+","+status;
    }

    public void display(){
        System.out.println(id+"\t"+ArtWorkId+"\t"+status);
    }

}

class ExhibitionManager implements Manageable {
    Scanner input = new Scanner(System.in);
    ArrayList<Exhibition> exi = new ArrayList<>();

    File f1 = new File("exhibition.txt");

    @Override
    public void add() {
        System.out.println("Enter the id:");
        int id = input.nextInt();
        System.out.println("Enter the ArtWork ID:");
        int ArtWorkId = input.nextInt();
        input.nextLine();
        System.out.println("Enter the status:");
        String status = input.nextLine();
        exi.add(new Exhibition(id,ArtWorkId,status));

    }

    @Override
    public void view() {
        for (Exhibition ex: exi){
            ex.display();
        }
    }

    @Override
    public void update() {
        System.out.println("Enter Exhibition ID :");
        int id = input.nextInt();
        boolean exiFound = false;
        for (Exhibition ex : exi) {
            if (id == ex.getId()) {
                exiFound=true;
                int num;
                do {
                    System.out.println("1. Update ArtWorkId\n2. Update status");
                    num = input.nextInt();
                    if (num != 1 && num != 2) {
                        System.out.println("Incorrect option try again.");
                    }
                } while (num != 1 && num != 2);
                if (num == 1) {
                    input.nextLine();
                    System.out.println("Enter new ArtWorkId:");
                    ex.setArtWorkId(input.nextInt());
                    System.out.println("ArtWorkId updated successfully!");
                    break;
                } else if (num == 2) {
                    input.nextLine();
                    System.out.println("Enter new status:");
                    ex.setStatus(input.nextLine());
                    System.out.println("Status updated successfully!");
                    break;
                }
            }

        }if(!exiFound){
            System.out.println("Exhibition not found!");
        }

    }

    @Override
    public void delete() {
        System.out.println("Enter Exhibition ID:");
        int id = input.nextInt();
        boolean removed = exi.removeIf(ex->ex.getId()==id);

        if (removed)
            System.out.println("Exhibition removed successfully!");
        else
            System.out.println("Exhibition not found!");
    }

    public void save(){
        try{
            f1.createNewFile();
        } catch (IOException e) {
            System.out.println("Error while creating the file !");
        }
        try{
            FileWriter w1 = new FileWriter("exhibition.txt");
            for (Exhibition ex: exi){
                w1.write(ex.toFileString()+"\n");

            }
            w1.close();
        } catch (IOException e) {
            System.out.println("Error while writing in the file!");
        }

    }
}
interface Manageable {
    void add();
    void view();
    void update();
    void delete();

}

public class Main {
    public static void main(String[] args) {
        Manageable ar = new ArtistManager();
        Manageable wr = new ArtWorkManager();
        Manageable ex = new ExhibitionManager();

        Scanner input = new Scanner(System.in);
        int number;
        do {
            System.out.println("\n1. Artists\t2. ArtWorks\t3. Exhibition\t4. Exit");
            number = input.nextInt();
            if(number!=1&& number!=2&& number!=3&& number!=4){
                System.out.println("Invalid input try again!\n");
            }
            if(number==1){
                int num;
                do {
                    System.out.println("\n1. Add\t2. View\t3. Update\t4. Delete");
                    num = input.nextInt();
                    if(num!=1&& num!=2&& num!=3&& num!=4){
                        System.out.println("Invalid input try again!\n");
                    }
                }while(num!=1&& num!=2&& num!=3&& num!=4);
                if (num==1){
                    ar.add();
                } else if (num==2) {
                    ar.view();
                } else if (num==3) {
                    ar.update();
                } else if (num==4) {
                    ar.delete();
                }
            } else if (number==2) {
                int num;
                do {
                    System.out.println("\n1. Add\t2. View\t3. Update\t4. Delete");
                    num = input.nextInt();
                    if(num!=1&& num!=2&& num!=3&& num!=4){
                        System.out.println("Invalid input try again!\n");
                    }
                }while(num!=1&& num!=2&& num!=3&& num!=4);
                if (num==1){
                    wr.add();
                } else if (num==2) {
                    wr.view();
                } else if (num==3) {
                    wr.update();
                } else if (num==4) {
                    wr.delete();
                }

            } else if (number==3) {
                int num;
                do {
                    System.out.println("\n1. Add\t2. View\t3. Update\t4. Delete");
                    num = input.nextInt();
                    if(num!=1&& num!=2&& num!=3&& num!=4){
                        System.out.println("Invalid input try again!\n");
                    }
                }while(num!=1&& num!=2&& num!=3&& num!=4);
                if (num==1){
                    ex.add();
                } else if (num==2) {
                    ex.view();
                } else if (num==3) {
                    ex.update();
                } else if (num==4) {
                    ex.delete();
                }

            } else if (number==4) {
                ((ArtistManager) ar).save();
                ((ArtWorkManager) wr).save();
                ((ExhibitionManager) ex).save();
                System.out.println("Data Saved. Goodbye!");
                break;

            }

        }while(true);

    }

}
