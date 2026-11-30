public class Document {
    private String name;
    private int pages;

    /**
     * Default Constructor
     */
    Document() {

    }
    /**
     * Paramater Constructor
     * @param name
     * @param pages
     */
    Document(String name, int pages) {
        this.name = name;
        this.pages = pages;
    }

    /**
     * Copy constructor
     * @param other document for copy
     */
    Document(Document other) {
        this.pages = other.getPages();
        this.name = other.getName();
    }

    /**
     * Returns name
     * @return name
     */
    public String getName() {
        return this.name;
    }

    /**
     * Returns # of pages
     * @return pages
     */
    public int getPages() {
        return this.pages;
    }

    /**
     * Sets name of document, contains error check for null Strings
     * @param name
     * @return false if value null, else return true
     */
    public boolean setName(String name) {
        if(name != null) {
            this.name = name;
            return true;
        }

        return false;
    }

    /**
     * Sets number of pages, no error check
     * @param pages
     */
    public void setPages(int pages) {
        this.pages = pages;
    }

    /**
     *
     * @return String containing name of book, and the number of pages
     */
    @Override
    public String toString() {
        return "Document: " + name + ", number of pages: " + pages;
    }


}
