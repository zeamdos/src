
 public class ReligiousHoliday {
    // ENCAPSULATION: Private fields that can't be accessed directly
    private String name;
    private String date;
    private String traditionalFood;

    // Constructor
    public ReligiousHoliday(String name, String date, String traditionalFood) {
        this.name = name;
        this.date = date;
        this.traditionalFood = traditionalFood;
    }

    // ENCAPSULATION: Public Getters and Setters
    public String getName() { return name; }
    public String getDate() { return date; }
    public String getFood() { return traditionalFood; }

    // Method to be overridden (Polymorphism)
    public void celebrate() {
        System.out.println("Celebrating " + name + " on " + date);
    }
}

// INHERITANCE: Specific Holiday Classes
class Gena extends ReligiousHoliday {
    public Gena() {
        super("Gena", "Tahsas 29", "Doro Wat");
    }

    @Override
    public void celebrate() {
        System.out.println( getName() );
    }
}

class Eid extends ReligiousHoliday {
    public Eid() {
        super("Eid al-Fitr", "1st of Shawwal", "Mushebek / Sweet Dates");
    }

    @Override
    public void celebrate() {
        System.out.println(" Eid Mubarak! ");
    }
}

class Fasika extends ReligiousHoliday {
    public Fasika() {
        super("Fasika", "Moving Date", "Defo Dabo and Doro Wat");
    }

    @Override
    public void celebrate() {
        System.out.println(" Fasika is here!");
    }
}

class Buhe extends ReligiousHoliday {
    public Buhe() {
        super("Buhe", "Nahase 13", "Mulmul Dabo");
    }

    @Override
    public void celebrate() {
        System.out.println(" Buhe-belu! ");
    }
}

class Arefa extends ReligiousHoliday {
    public Arefa() {
        super("Arefa");
    }

    @Override
    public void celebrate() {
        System.out.println("🐑 Arefa (Eid al-Adha) celebration! Commemorating the sacrifice and sharing meat.");
    }
}

// Main Class to run the program
public class Main {
    public static void main(String[] args) {
        // Creating an array of holidays (Polymorphism)
        ReligiousHoliday[] myHolidays = {
            new Gena(),
            new Eid(),
            new Fasika(),
            new Buhe(),
            new Arefa()
        };

        System.out.println("--- Ethiopian Religious Holidays ---\n");

        for (ReligiousHoliday h : myHolidays) {
            h.celebrate(); // Calls the specific version of the method
            System.out.println("Traditional Food: " + h.getFood());
            System.out.println("Standard Date: " + h.getDate());
            System.out.println("------------------------------------");
        }
    }
}

