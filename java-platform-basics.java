// Java Platform Basics: JDK, JRE, JVM and how Java runs

class JavaPlatformBasics {
    public static void main(String[] args) {
        // JDK = JRE + dev tools (javac compiler, debugger)
        // JRE = JVM + core libraries to run Java apps
        // JVM = runs the compiled .class bytecode on any OS

        // Flow: .java file -> javac compiles to .class bytecode -> JVM executes it

        System.out.println("Java Version: " + System.getProperty("java.version"));
        System.out.println("OS: " + System.getProperty("os.name"));
        System.out.println("Java Home: " + System.getProperty("java.home"));

        // Checking JVM memory using Runtime
        Runtime rt = Runtime.getRuntime();
        long mb = 1024 * 1024;
        System.out.println("CPU Cores: " + rt.availableProcessors());
        System.out.println("Max Heap Memory: " + (rt.maxMemory() / mb) + " MB");
        System.out.println("Free Heap Memory: " + (rt.freeMemory() / mb) + " MB");
    }
}
