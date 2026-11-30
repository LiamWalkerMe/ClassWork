import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class PrinterQueueTest {

    private PrinterQueue pq;
    private Document doc1;
    private Document doc2;

    @BeforeEach
    public void setUp() {
        pq = new PrinterQueue();
        doc1 = new Document("Doc1", 5);
        doc2 = new Document("Doc2", 10);
    }

    @Test
    public void testAddDocument() {
        pq.addDocument(doc1);
        assertEquals(1, pq.getQueueSize());
    }

    @Test
    public void testRemoveDocument() {
        pq.addDocument(doc1);
        pq.addDocument(doc2);
        pq.removeDocument(doc1);
        assertEquals(1, pq.getQueueSize());
        assertEquals(doc2, pq.printDocument());
    }

    @Test
    public void testPrintDocument() {
        pq.addDocument(doc1);
        Document printed = pq.printDocument();
        assertEquals(doc1, printed);
        assertEquals(0, pq.getQueueSize());
    }

    @Test
    public void testQueueSize() {
        assertEquals(0, pq.getQueueSize());
        pq.addDocument(doc1);
        pq.addDocument(doc2);
        assertEquals(2, pq.getQueueSize());
    }
}