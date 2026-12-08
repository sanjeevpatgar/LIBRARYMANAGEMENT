package com.library;

import com.library.model.*;
import com.library.service.LibraryService;
import com.sun.net.httpserver.HttpServer;
import java.io.*;
import java.net.InetSocketAddress;
import java.nio.file.*;

/**
 * Built-in Java HTTP Server hosting the Library Management System web interface.
 */
public class LibraryWebServer {
    public static void main(String[] args) throws IOException {
        LibraryService service = new LibraryService();
        seedSampleData(service);

        int port = 8080;
        HttpServer server = HttpServer.create(new InetSocketAddress(port), 0);

        server.createContext("/", exchange -> {
            Path htmlPath = Paths.get("src/main/resources/static/index.html");
            byte[] response = Files.readAllBytes(htmlPath);
            exchange.getResponseHeaders().set("Content-Type", "text/html; charset=UTF-8");
            exchange.sendResponseHeaders(200, response.length);
            try (OutputStream os = exchange.getResponseBody()) {
                os.write(response);
            }
        });

        server.setExecutor(null);
        System.out.println("====================================================");
        System.out.println(" Library Management System running at:");
        System.out.println(" http://localhost:" + port);
        System.out.println("====================================================");
        server.start();
    }

    private static void seedSampleData(LibraryService service) {
        service.addItem(new Book("BK-101", "Effective Java", "Joshua Bloch", "Computer Science", "978-0134685991", 416, 1.50));
        service.addItem(new Book("BK-102", "Clean Code", "Robert C. Martin", "Software Engineering", "978-0132350884", 464, 1.50));
        service.addItem(new Book("BK-103", "Design Patterns", "Erich Gamma et al.", "Architecture", "978-0201633610", 395, 2.00));
        service.addItem(new Magazine("MG-201", "ACM Queue", "ACM Publications", "Technology", 42, "October 2026", 0.75));
        service.addItem(new Magazine("MG-202", "IEEE Software", "IEEE Computer Society", "Engineering", 19, "November 2026", 0.75));

        service.registerMember(new Member("MEM-01", "Aarav Sharma", "aarav.sharma@library.org", "Faculty"));
        service.registerMember(new Member("MEM-02", "Priya Nair", "priya.nair@library.org", "Student"));
        service.registerMember(new Member("MEM-03", "Rohan Kulkarni", "rohan.k@library.org", "Researcher"));
    }
}
