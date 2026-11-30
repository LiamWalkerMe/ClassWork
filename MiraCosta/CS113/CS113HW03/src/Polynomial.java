import java.util.ArrayList;

public class Polynomial {
    private ArrayList<Term> terms = new ArrayList<>();

    public Polynomial() {
    }

    public Polynomial(Polynomial other) {
        this.terms = new ArrayList<>();
        for (Term t : other.terms) {
            this.terms.add(new Term(t)); // deep copy
        }
    }

    public int getNumTerms() {
        return terms.size();
    }

    public Term getTerm(int index) {
        return terms.get(index);
    }

    public void addTerm(Term newTerm) {
        for (int i = 0; i < terms.size(); i++) {
            if (terms.get(i).getExponent() == newTerm.getExponent()) {
                int newCoef = terms.get(i).getCoefficient() + newTerm.getCoefficient();
                if (newCoef == 0) {
                    terms.remove(i);
                } else {
                    terms.set(i, new Term(newCoef, newTerm.getExponent()));
                }
                return;
            }
        }

        int index = 0;
        for (Term t : terms) {
            if (newTerm.compareTo(t) > 0) break;
            index++;
        }
        terms.add(index, new Term(newTerm));
    }

    public void add(Polynomial other) {
        for (Term newTerm : other.terms) {
            boolean merged = false;
            for (int i = 0; i < terms.size(); i++) {
                Term t = terms.get(i);
                if (t.getExponent() == newTerm.getExponent()) {
                    int newCoef = t.getCoefficient() + newTerm.getCoefficient();
                    if (newCoef == 0) {
                        terms.remove(i);
                    } else {
                        terms.set(i, new Term(newCoef, newTerm.getExponent()));
                    }
                    merged = true;
                    break;
                }
            }

            if (!merged) {
                int index = 0;
                for (Term t : terms) {
                    if (newTerm.compareTo(t) > 0) break;
                    index++;
                }
                terms.add(index, new Term(newTerm));
            }
        }
    }

    public void clear() {
        terms.clear();
    }

    public String toString() {
        if (terms.isEmpty()) return "0";

        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < terms.size(); i++) {
            Term t = terms.get(i);
            if (t.getCoefficient() == 0) continue;

            String termStr = t.toString();

            if (i == 0) {
                // Remove leading '+' sign from the first term if it exists
                if (termStr.startsWith("+")) {
                    termStr = termStr.substring(1);
                }
                sb.append(termStr);
            } else {
                sb.append(termStr);
            }
        }

        return sb.toString();
    }
}