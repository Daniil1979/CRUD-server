package ru.netology.repository;

import org.springframework.stereotype.Repository;
import ru.netology.exception.NotFoundException;
import ru.netology.model.Post;

import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import java.util.stream.Collectors;

@Repository
public class PostRepository {
    private final ConcurrentHashMap<Long, Post> posts = new ConcurrentHashMap<>();
    private final AtomicLong idCounter = new AtomicLong(1);

    public List<Post> all() {
        return posts.values().stream().collect(Collectors.toList());
    }

    public Post getById(long id) {
        final Post post = posts.get(id);
        if (post == null) {
            throw new NotFoundException("Post with id=" + id + " not found");
        }
        return post;
    }

    public Post save(Post post) {
        if (post.getId() == 0) {
            long newId = idCounter.getAndIncrement();
            post.setId(newId);
            posts.put(newId, post);
        } else {
            if (!posts.containsKey(post.getId())) {
                throw new NotFoundException("Post with id=" + post.getId() + " does not exist");
            }
            posts.put(post.getId(), post);
        }
        return post;
    }

    public void removeById(long id) {
        if (posts.remove(id) == null) {
            throw new NotFoundException("Post with id=" + id + " not found");
        }
    }
}