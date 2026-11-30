public class Term implements Comparable<Term> {
    private int exponent;
    private int coefficient;

    public Term() {
        this.coefficient = 1;
        this.exponent = 1;
    }

    public Term(int coefficient, int exponent) {
        this.setAll(coefficient, exponent);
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
        if (coefficient == 0) return "";

        StringBuilder sb = new StringBuilder();

        // Sign always shown
        if (coefficient > 0) sb.append("+");
        else sb.append("-");

        int absCoef = Math.abs(coefficient);

        // Show coefficient only if it's not 1 or exponent is 0
        if (absCoef != 1 || exponent == 0) {
            sb.append(absCoef);
        }

        if (exponent != 0) {
            sb.append("x");
            if (exponent != 1) {
                sb.append("^").append(exponent);
            }
        }

        return sb.toString();
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Term)) return false;
        Term other = (Term) obj;
        return this.exponent == other.exponent && this.coefficient == other.coefficient;
    }

    @Override
    public int compareTo(Term other) {
        return Integer.compare(this.exponent, other.exponent);
    }
}