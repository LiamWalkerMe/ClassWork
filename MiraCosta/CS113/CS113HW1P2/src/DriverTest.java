
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class DriverTest {

    @Test
    public void testAddPolynomials_SimpleCase() {
        Polynomial p1 = new Polynomial();
        p1.addTerm(new Term("3x^2"));
        p1.addTerm(new Term("2x"));

        Polynomial p2 = new Polynomial();
        p2.addTerm(new Term("5x^2"));
        p2.addTerm(new Term("4"));

        Polynomial result = Driver.addPolynomials(p1, p2);

        assertEquals("8x^2 + 2x + 4", result.toString());
    }

    @Test
    public void testAddPolynomials_DifferentDegrees() {
        Polynomial p1 = new Polynomial();
        p1.addTerm(new Term("7x^3"));
        p1.addTerm(new Term("x"));

        Polynomial p2 = new Polynomial();
        p2.addTerm(new Term("2x^5"));
        p2.addTerm(new Term("5"));

        Polynomial result = Driver.addPolynomials(p1, p2);

        assertEquals("2x^5 + 7x^3 + x + 5", result.toString());
    }

    @Test
    public void testAddPolynomials_EmptyPolynomials() {
        Polynomial p1 = new Polynomial();
        Polynomial p2 = new Polynomial();

        Polynomial result = Driver.addPolynomials(p1, p2);

        assertEquals("0", result.toString());
    }

    @Test
    public void testAddPolynomials_NegativeCoefficients() {
        Polynomial p1 = new Polynomial();
        p1.addTerm(new Term("-3x^2"));
        p1.addTerm(new Term("x"));

        Polynomial p2 = new Polynomial();
        p2.addTerm(new Term("5x^2"));
        p2.addTerm(new Term("-2x"));

        Polynomial result = Driver.addPolynomials(p1, p2);

        assertEquals("2x^2 - x", result.toString());
    }

    @Test
    public void testAddPolynomials_CombineLikeTerms() {
        Polynomial p1 = new Polynomial();
        p1.addTerm(new Term("2x^2"));

        Polynomial p2 = new Polynomial();
        p2.addTerm(new Term("3x^2"));

        Polynomial result = Driver.addPolynomials(p1, p2);

        assertEquals("5x^2", result.toString());
    }
}
