package com.bryan.BloggingPlatformAPI.repository;

import com.bryan.BloggingPlatformAPI.mapper.PostMapper;
import com.bryan.BloggingPlatformAPI.model.Post;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class PostRepo {
    private final JdbcTemplate jdbcTemplate;

    private final String SQL_INSERT_POST="insert into post(title, content, category, tags, created_at, updated_at) " +
            "values (?, ?, ?, ?, ?, ?) RETURNING id";
    private final String SQL_FIND_POST="select * FROM post WHERE id = ?";
    private final String SQL_UPDATE_POST="update post set title = ?, content = ?, tags = ?, category = ?, updated_at = ? WHERE id = ?";
    private final String SQL_DELETE_POST="delete from post WHERE id = ?";
    private final String SQL_GET_ALL="select * from post";
    private final String SQL_GET_BY_TERM="select * from post where title ilike ? or content ilike ? or category ilike ?";

    public PostRepo(JdbcTemplate jdbcTemplate){
        this.jdbcTemplate = jdbcTemplate;
    }

    public Integer add(Post post){
         return jdbcTemplate.queryForObject(SQL_INSERT_POST,Integer.class, post.getTitle(), post.getContent(), post.getCategory(), post.getTags(), post.getCreatedAt(), post.getUpdatedAt());
    }

    public Optional<Post> getPostById(int id){
        try{
            return Optional.ofNullable(jdbcTemplate.queryForObject(SQL_FIND_POST, new PostMapper(), id));

        }catch (EmptyResultDataAccessException ex){
            return Optional.empty();
        }
    }

    public List<Post> getAll(){
        return jdbcTemplate.query(SQL_GET_ALL, new PostMapper());
    }

    public boolean update(Post post) {

        return jdbcTemplate.update(SQL_UPDATE_POST,post.getTitle(), post.getContent(), post.getTags(), post.getCategory(), post.getUpdatedAt(), post.getId()) > 0;
    }

    public void deleteById(Post post) {
        jdbcTemplate.update(SQL_DELETE_POST, post.getId());
    }

    public List<Post> findAllByTerm(String term) {
        return jdbcTemplate.query(SQL_GET_BY_TERM, new PostMapper(), term, term, term);
    }
}
