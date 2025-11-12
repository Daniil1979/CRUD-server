package ru.netology.controller;

import com.google.gson.Gson;
import org.springframework.stereotype.Component;
import ru.netology.exception.NotFoundException;
import ru.netology.model.Post;
import ru.netology.service.PostService;
import ru.netology.util.ContentType;

import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.Reader;

@Component
public class PostController {
    private final PostService service;
    private final Gson gson = new Gson();

    public PostController(PostService service) {
        this.service = service;
    }

    public void all(HttpServletResponse response) throws IOException {
        response.setContentType(ContentType.APPLICATION_JSON);
        response.getWriter().print(gson.toJson(service.all()));
    }

    public void getById(long id, HttpServletResponse response) throws IOException {
        try {
            final var post = service.getById(id);
            response.setContentType(ContentType.APPLICATION_JSON);
            response.getWriter().print(gson.toJson(post));
        } catch (NotFoundException e) {
            response.setStatus(HttpServletResponse.SC_NOT_FOUND);
            response.setContentType(ContentType.APPLICATION_JSON);
            response.getWriter().print(gson.toJson(e.getMessage()));
        }
    }

    public void save(Reader body, HttpServletResponse response) throws IOException {
        response.setContentType(ContentType.APPLICATION_JSON);
        final var post = gson.fromJson(body, Post.class);
        final var saved = service.save(post);
        response.getWriter().print(gson.toJson(saved));
    }

    public void removeById(long id, HttpServletResponse response) throws IOException {
        try {
            service.removeById(id);
            response.setContentType(ContentType.APPLICATION_JSON);
            response.setStatus(HttpServletResponse.SC_OK);
            response.getWriter().print("{}");
        } catch (NotFoundException e) {
            response.setStatus(HttpServletResponse.SC_NOT_FOUND);
            response.setContentType(ContentType.APPLICATION_JSON);
            response.getWriter().print(gson.toJson(e.getMessage()));
        }
    }
}