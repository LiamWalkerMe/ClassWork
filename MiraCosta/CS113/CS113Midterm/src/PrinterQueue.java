import java.util.LinkedList;
import java.util.Queue;
public class PrinterQueue {

    private Queue<Document> queue;

    public PrinterQueue() {
        queue = new LinkedList<>();
    }

    /**
     * Adds document to queue, no error check
     * @param document
     */
    public void addDocument(Document document) {
        queue.offer(document);
    }

    /**
     * Removes first occurence of document from queue, no error check
     * @param document
     */
    public void removeDocument(Document document) {
        queue.remove(document);
    }

    public Document getDocument(int index) {
        return queue.element();
    }

    /**
     * Prints the document at the front of the printer queue and removes it from the queue.
     * @return Document
     */
    public Document printDocument() {
        return queue.poll();
    }

    /**
     * Return the size of the queue
     * @return int size
     */
    public int getQueueSize() {
        return queue.size();
    }

    /**
     * Returns the PrinterQueue itself
     * @return Queue<Document>
     */
    private Queue<Document> getQueue() {
        return queue;
    }

    @Override
    public String toString() {
        String queueString = "";
        int iteration = 1;

        for(Document document : this.queue) {
            queueString += iteration + ". " + document.toString() + "\n";
            iteration++;
        }
        return queueString;
    }



}
