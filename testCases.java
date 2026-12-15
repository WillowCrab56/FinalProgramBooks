public class testCases {
    /**
 * Simple test program for the Library and Book classes.
 */
    public static void main(String[] args) {
        Library library = new Library();
        library.loadbooks("librarybooks.txt");

        System.out.println("Total books: " + library.getAllbooks().size());
        System.out.println("Book 17: " + library.getbooksById(17));
        System.out.println("Book 111: " + library.getbooksById(111));

        System.out.println("\nBooks by F. Scott Fitzgerald:");
        for (books b : library.getAllbooksByAuthor("F. Scott Fitzgerald")) {
            System.out.println("  " + b);
        }

        System.out.println("\nbooks with keyword 'COMEDY':");
        System.out.println("  " + library.getAllbooksWithKeyword("COMEDY").size() + " found");

        System.out.println("\nTitles containing 'percy':");
        for (books b : library.getAllbooksWithTitleLike("percy")) {
            System.out.println("  " + b.getTitle());
        }

        System.out.println("\nUnique keywords: " + library.getAllKeywords().size());

        books first = library.getbookById(34);
        library.removebooks(first);
        System.out.println("\nAfter removing book 34: " + library.getAllbooks().size()
                + " books, getBookById(34) = " + library.getbooksById(34));
    }
}

