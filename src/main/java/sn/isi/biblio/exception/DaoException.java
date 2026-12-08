package sn.isi.biblio.exception;

public class DaoException extends RuntimeException {   // 1
    public DaoException(String message) {
        super(message);                                // 2
    }
}