import java.util.concurrent.*;

// Concurrency Essentials: Callable, Future, CompletableFuture for async tasks

class ConcurrencyEssentials {
    public static void main(String[] args) throws Exception {
        // ExecutorService + Callable + Future (Callable can return a value unlike Runnable)
        ExecutorService pool = Executors.newFixedThreadPool(2);

        Callable<String> task = () -> {
            Thread.sleep(100);
            return "Task finished on " + Thread.currentThread().getName();
        };

        Future<String> future = pool.submit(task);
        System.out.println("Doing other work while task runs...");
        System.out.println("Result from Future: " + future.get()); // waits until done
        pool.shutdown();

        // CompletableFuture: non-blocking async chaining
        CompletableFuture<String> userTask = CompletableFuture.supplyAsync(() -> "Rahul")
                .thenApply(name -> "Welcome, " + name)
                .exceptionally(ex -> "Guest User");

        // Combining two independent async tasks
        CompletableFuture<Integer> priceTask = CompletableFuture.supplyAsync(() -> 500);
        CompletableFuture<Integer> taxTask = CompletableFuture.supplyAsync(() -> 90);

        CompletableFuture<Integer> totalTask = priceTask.thenCombine(taxTask, (p, t) -> p + t);

        System.out.println(userTask.join());
        System.out.println("Total price with tax: " + totalTask.join());
    }
}
