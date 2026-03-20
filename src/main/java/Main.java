import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoDatabase;
import com.mongodb.client.MongoCollection;
import org.bson.Document;

public class Main {
    public static void main(String[] args) {
        // 1. Establish Connection
        String uri = "mongodb://localhost:27017";
        MongoClient client = MongoClients.create(uri);

        // 2. Access Database
        MongoDatabase database = client.getDatabase("javaconnection");

        // 3. Access Collection
        MongoCollection<Document> collection = database.getCollection("java");

        // -----------------------------------
        // (a) Send MongoDB Statements
        // -----------------------------------

        // Insert documents
        Document doc1 = new Document("name", "yamini")
                .append("age", 20)
                .append("branch", "CSE");

        Document doc2 = new Document("name", "harsha")
                .append("age", 22)
                .append("branch", "ECE");

        collection.insertOne(doc1);
        collection.insertOne(doc2);

        System.out.println("Data Inserted Successfully!");

        // -----------------------------------
        // (b) Retrieve and Process Results
        // -----------------------------------

        System.out.println("\nRetrieved Data:");

        for (Document doc : collection.find()) {
            String name = doc.getString("name");
            int age = doc.getInteger("age");
            String branch = doc.getString("branch");

            System.out.println("Name: " + name + ", Age: " + age + ", Branch: " + branch);
        }

        // Close connection
        client.close();
    }
}