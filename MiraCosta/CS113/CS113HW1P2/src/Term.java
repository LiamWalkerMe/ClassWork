public class Term {
    private int exponent;
    private int coefficient;

    private static int parseCoefficientString(String s) {
        s = s.replace("x", "");
        if (s.equals("") || s.equals("+")) return 1;
        if (s.equals("-")) return -1;
        return Integer.parseInt(s);
    }


    public Term(int coefficient, int exponent) {
        this.setAll(coefficient, exponent);
    }

    public Term(String term) {
        int coefficient = 0, exponent = 0;

        if (!term.isEmpty()) {
            if (term.contains("^")) {
                String[] splitTerm = term.split("\\^");
                coefficient = parseCoefficientString(splitTerm[0]);
                exponent = Integer.parseInt(splitTerm[1]);
            } else if (term.contains("x")) {
                coefficient = parseCoefficientString(term);
                exponent = 1;
            } else {
                coefficient = Integer.parseInt(term);
                exponent = 0;
            }
        }

        this.setAll(coefficient,exponent);
    }

    public Term(Term other) {
        this.coefficient = other.coefficient;
        this.exponent = other.exponent;
    }


    public void setAll(int coefficient, int exponent) {
        this.coefficient = coefficient;
        this.exponent = exponent;
    }

    public int getExponent() {
        return exponent;
    }

    public int getCoefficient() {
        return coefficient;
    }

    public void setExponent(int exponent) {
        this.exponent = exponent;
    }
    public void setCoefficient(int coefficient) {
        this.coefficient = coefficient;
    }

    @Override
    public String toString() {
        String exponentSymbol = "^";
        String exponentString = "" + exponent;
        String coefficientString = "" + coefficient;
        String xSymbol = "x";

        if(exponent == 0) {
            exponentSymbol = "";
            xSymbol = "";
            exponentString = "";
        }

        if(coefficient == 0) coefficientString = "";
        if(coefficient == 1) coefficientString = "";
        if(coefficient == -1) coefficientString = " - ";
        if(exponent == 1) {
            exponentString = "";
            exponentSymbol = "";
        }

        return coefficientString + xSymbol + exponentSymbol + exponentString;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Term other = (Term) obj;
        return this.exponent == other.exponent;
    }

    public int compareTo(Term other) {
        return Integer.compare(this.exponent, other.exponent);
    }

}
