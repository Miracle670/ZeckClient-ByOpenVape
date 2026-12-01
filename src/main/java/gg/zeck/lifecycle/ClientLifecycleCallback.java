package gg.zeck.lifecycle;

public interface ClientLifecycleCallback {
    void log(String message);

    void close();
}
