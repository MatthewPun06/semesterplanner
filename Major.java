public enum Major {
    CMPSC("cmpsc"),
    MATH("math"),
    MATHCS("math-cs"),
    GENED("gen-ed"),
    PLA("pla");
    private String name;

    Major(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return name;
    }
    
    public static Major parseMajor(String s) {
        for (Major m : Major.values()) {
            if (m.toString().equalsIgnoreCase(s)) {
                return m;
            }
        }
        return null;
    } 
}
