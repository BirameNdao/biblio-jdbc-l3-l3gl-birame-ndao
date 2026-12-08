package sn.isi.biblio.model;
import java.time.LocalDate;

public class Loan {

        private int id;
        private Student student;      // qui emprunte
        private Book book;            // quel livre
        private LocalDate loanDate;   // date d'emprunt
        private LocalDate dueDate;    // date de retour prévue
        private LocalDate returnDate; // date de retour réelle
        private int penalty;          // pénalité en FCFA

        public Loan() {
        }

        public Loan(Student student, Book book) {
            this.student = student;
            this.book = book;
            this.loanDate = LocalDate.now();        // aujourd'hui
            this.dueDate = loanDate.plusDays(14);   // + 14 jours
        }

    public Student getStudent() {
        return student;
    }

    public void setStudent(Student student) {
        this.student = student;
    }

    public Book getBook() {
        return book;
    }

    public void setBook(Book book) {
        this.book = book;
    }

    public LocalDate getLoanDate() {
        return loanDate;
    }

    public void setLoanDate(LocalDate loanDate) {
        this.loanDate = loanDate;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    public void setDueDate(LocalDate dueDate) {
        this.dueDate = dueDate;
    }

    public LocalDate getReturnDate() {
        return returnDate;
    }

    public void setReturnDate(LocalDate returnDate) {
        this.returnDate = returnDate;
    }

    public int getPenalty() {
        return penalty;
    }

    public void setPenalty(int penalty) {
        this.penalty = penalty;
    }

    @Override
    public String toString() {
        return "Loan{" +
                "student=" + student +
                ", book=" + book +
                ", loanDate=" + loanDate +
                ", dueDate=" + dueDate +
                ", returnDate=" + returnDate +
                ", penalty=" + penalty +
                '}';
    }
}

