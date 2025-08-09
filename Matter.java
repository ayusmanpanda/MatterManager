public class Matter {
    private final String name;
    private String state;

    public Matter(String name) {
        this.name = name;
        this.state = "gas";
    }

    public String getName() {
        return name;
    }

    public String getState() {
        return state;
    }

    public boolean changeState() {
        switch (state) {
            case "gas":
                state = "liquid";
                return true;
            case "liquid":
                state = "solid";
                return true;
            case "solid":
                return false; // irreversible
            default:
                return false;
        }
    }
}
