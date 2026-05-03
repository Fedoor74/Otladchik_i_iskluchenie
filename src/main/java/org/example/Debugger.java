package org.example;

// класс для отладки чтобы видеть что происходит
class Debugger {
    public static boolean DEBUG = true; // можно выключить если надо

    public static void log(String message) {
        if (DEBUG) {
            System.err.println("[DEBUG] " + message);
        }
    }
}