package org.example;

// свое исключение для ошибок файла
class FileReadException extends Exception {
    public FileReadException(String message) {
        super(message);
    }
}