class Hillstations {

    void famousfood() {
        System.out.println("Hill station famous food");
    }

    void famousfor() {
        System.out.println("Hill station famous for");
    }
}

class Manali extends Hillstations {
    void famousfood() {
        System.out.println("Manali: Siddu");
    }

    void famousfor() {
        System.out.println("Manali: Snow mountains");
    }
}


class Mussoorie extends Hillstations {
    void famousfood() {
        System.out.println("Mussoorie: Momos");
    }

    void famousfor() {
        System.out.println("Mussoorie: Scenic beauty");
    }
}


class Gulmarg extends Hillstations {
    void famousfood() {
        System.out.println("Gulmarg: Kashmiri food");
    }

    void famousfor() {
        System.out.println("Gulmarg: Skiing");
    }
}

public class Main2 {
    public static void main(String[] args) {

        Hillstations h;

        h = new Manali();
        h.famousfood();
        h.famousfor();

        h = new Mussoorie();
        h.famousfood();
        h.famousfor();

        h = new Gulmarg();
        h.famousfood();
        h.famousfor();
    }
}