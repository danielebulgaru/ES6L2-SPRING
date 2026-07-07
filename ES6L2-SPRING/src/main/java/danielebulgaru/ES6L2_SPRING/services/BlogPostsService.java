package danielebulgaru.ES6L2_SPRING.services;

import danielebulgaru.ES6L2_SPRING.entities.BlogPost;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class BlogPostsService {
    private final List<BlogPost> postsList = new ArrayList<>();
    private final AtomicLong counter = new AtomicLong(1);

    public List<BlogPost> getAll() {
        return postsList;
    }

    public BlogPost getById(Long id) {
        return postsList.stream()
                .filter(p -> p.getId().equals(id))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Post con ID " + id + " non trovato!"));
    }

    public BlogPost save(BlogPost newPost) {
        BlogPost post = new BlogPost(
                counter.getAndIncrement(),
                newPost.getCategoria(),
                newPost.getTitolo(),
                newPost.getContenuto(),
                newPost.getTempoDiLettura()
        );
        postsList.add(post);
        return post;
    }

    public BlogPost update(Long id, BlogPost updatedPost) {
        BlogPost existing = this.getById(id);
        existing.setCategoria(updatedPost.getCategoria());
        existing.setTitolo(updatedPost.getTitolo());
        existing.setContenuto(updatedPost.getContenuto());
        existing.setTempoDiLettura(updatedPost.getTempoDiLettura());
        return existing;
    }

    public void delete(Long id) {
        BlogPost existing = this.getById(id);
        postsList.remove(existing);
    }
}
