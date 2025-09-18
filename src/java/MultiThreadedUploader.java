import java.io.*;
import java.util.concurrent.*;

public class MultiThreadedUploader {
    private static final int CHUNK_SIZE = 1024 * 1024; // 1 MB
    private static final int THREAD_COUNT = 4; // number of threads

    public static void main(String[] args) throws Exception {
        File file = new File("../../largefile.txt"); // replace with your test file
        ExecutorService executor = Executors.newFixedThreadPool(THREAD_COUNT);

        FileInputStream fis = new FileInputStream(file);
        byte[] buffer = new byte[CHUNK_SIZE];
        int bytesRead;
        int chunkNumber = 0;

        while ((bytesRead = fis.read(buffer)) > 0) {
            final byte[] chunkData = buffer.clone();
            final int currentChunk = chunkNumber;

            executor.submit(() -> {
                try {
                    // Upload chunkData here
                    System.out.println("Uploading chunk " + currentChunk);
                    // retry logic can be added here
                } catch (Exception e) {
                    e.printStackTrace();
                }
            });
            chunkNumber++;
        }

        fis.close();
        executor.shutdown();
        executor.awaitTermination(Long.MAX_VALUE, TimeUnit.NANOSECONDS);

        System.out.println("All chunks uploaded!");
    }
}
