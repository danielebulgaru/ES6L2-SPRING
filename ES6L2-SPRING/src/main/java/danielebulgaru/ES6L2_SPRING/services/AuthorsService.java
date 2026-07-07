package danielebulgaru.ES6L2_SPRING.services;

import danielebulgaru.ES6L2_SPRING.entities.Author;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class AuthorsService {
    private final List<Author> authorsList = new ArrayList<>();
    private final AtomicLong counter = new AtomicLong(1); // Simula l'ID Auto-incrementale del DB

    public List<Author> getAll() {
        return authorsList;
    }

    public Author getById(Long id) {
        return authorsList.stream()
                .filter(a -> a.getId().equals(id))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Autore con ID " + id + " non trovato!"));
    }

    public Author save(Author newAuthor) {
        Author author = new Author(
                counter.getAndIncrement(),
                newAuthor.getNome(),
                newAuthor.getCognome(),
                newAuthor.getEmail(),
                newAuthor.getDataDiNascita()
        );
        authorsList.add(author);
        return author;
    }

    public Author update(Long id, Author updatedAuthor) {
        Author existing = this.getById(id);
        existing.setNome(updatedAuthor.getNome());
        existing.setCognome(updatedAuthor.getCognome());
        existing.setEmail(updatedAuthor.getEmail());
        existing.setDataDiNascita(updatedAuthor.getDataDiNascita());
        existing.setAvatar("https://ui-avatars.com/api/?name=" + updatedAuthor.getNome() + "+" + updatedAuthor.getCognome());
        return existing;
    }

    public void delete(Long id) {
        Author existing = this.getById(id);
        authorsList.remove(existing);
    }
}