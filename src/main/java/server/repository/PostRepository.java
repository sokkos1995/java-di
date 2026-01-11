package server.repository;

import server.domain.Post;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class PostRepository {
    private final List<Post> posts = new CopyOnWriteArrayList<>();
    private final AtomicLong counter = new AtomicLong(1);

    public List<Post> all() {
        return posts;
    }

    public Optional<Post> getById(long id) {
        return posts.stream().filter(p -> p.getId() == id).findFirst();
    }

    public Post save(Post post) {
        if (post.getId() == 0) {
            post.setId(counter.getAndIncrement());
            posts.add(post);
        } else {
            posts.replaceAll(p -> p.getId() == post.getId() ? post : p);
        }
        return post;
    }

    public void removeById(long id) {
        posts.removeIf(p -> p.getId() == id);
    }
}