import java.util.ArrayList;
import java.util.Collections;

public class Polynomial {
    private ArrayList<Term> terms = new ArrayList<>();

    public Polynomial() {

    }
    public Polynomial(Polynomial other) {
        this.terms = new ArrayList<>();
        for (Term t : other.terms) {
            this.terms.add(new Term(t)); // assumes Term has a copy constructor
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
                terms.set(i, newTerm); // override existing term
                return;
            }
        }

        // Insert in correct position if no match
        int index = 0;
        for (Term t : terms) {
            if (newTerm.compareTo(t) == 1) break;
            index++;
        }
        terms.add(index, newTerm);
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
                        terms.set(i, new Term(newCoef, t.getExponent()));
                    }
                    merged = true;
                    break;
                }
            }

            if (!merged) {
                // Insert in correct position
                int index = 0;
                for (Term t : terms) {
                    if (newTerm.compareTo(t) == 1) break;
                    index++;
                }
                terms.add(index, new Term(newTerm));
            }
        }
    }

    public void remove(int index) {
        terms.remove(index);
    }

    public void clear() {
        terms.clear();
    }

    public String toString() {
        if(terms.isEmpty()) {
            return "0";
        }

        String polynomial = "";


        for (Term term : terms) {
            if(term != terms.getFirst() && term.getCoefficient() > 0) {
                polynomial += " + ";
            }
            polynomial += term.toString();


        }
        return polynomial;
    }


}
