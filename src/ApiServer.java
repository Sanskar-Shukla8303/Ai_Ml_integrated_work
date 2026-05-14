import com.sun.net.httpserver.HttpServer;
import com.sun.net.httpserver.HttpHandler;
import com.sun.net.httpserver.HttpExchange;
import java.io.IOException;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.util.List;

import data.VectorPoint;
import index.KDTree;
import util.CSVLoader;

public class ApiServer {


    private static KDTree kdTree;
    private static List<VectorPoint> dataset;

    public static void main(String[] args) throws IOException {

        System.out.println("Starting Server... Loading Data...");
        String FILE_PATH = "C:\\Users\\sansk\\IdeaProjects\\VectorSearchEngine\\Dataset\\real_images_features.csv";


        dataset = CSVLoader.loadVectors(FILE_PATH, 3);
        kdTree = new KDTree(dataset, 3780);
        System.out.println("KD-Tree built. Ready for web requests!");


        HttpServer server = HttpServer.create(new InetSocketAddress(8080), 0);

        server.createContext("/search", new SearchHandler());
        server.setExecutor(null);
        server.start();

        System.out.println("Server is running! Open your browser to http://localhost:8080");
    }

    static class SearchHandler implements HttpHandler {
        @Override
        public void handle(HttpExchange exchange) throws IOException {
            exchange.getResponseHeaders().add("Access-Control-Allow-Origin", "*");

            try {

                String query = exchange.getRequestURI().getQuery();
                int searchId = Integer.parseInt(query.split("=")[1]);


                VectorPoint target = dataset.get(searchId);
                long startTime = System.nanoTime();
                VectorPoint bestMatch = kdTree.findNearest(target);
                long endTime = System.nanoTime();


                double timeMs = (endTime - startTime) / 1_000_000.0;
                String response = String.format(
                        "{\"matchId\": %d, \"distance\": %f, \"timeMs\": %f}",
                        bestMatch.getId(), bestMatch.distanceSquared(target), timeMs
                );


                exchange.sendResponseHeaders(200, response.length());
                OutputStream os = exchange.getResponseBody();
                os.write(response.getBytes());
                os.close();

            } catch (Exception e) {
                String error = "Error processing search.";
                exchange.sendResponseHeaders(500, error.length());
                OutputStream os = exchange.getResponseBody();
                os.write(error.getBytes());
                os.close();
            }
        }
    }
}