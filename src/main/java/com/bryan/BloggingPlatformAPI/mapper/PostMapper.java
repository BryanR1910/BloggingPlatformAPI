package com.bryan.BloggingPlatformAPI.mapper;

import com.bryan.BloggingPlatformAPI.model.Post;
import org.springframework.jdbc.core.RowMapper;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;

public class PostMapper implements RowMapper<Post> {

    public Post mapRow(ResultSet resultSet,int i ) throws SQLException {
        Post post = new Post();
        post.setId(resultSet.getInt("id"));
        post.setCategory(resultSet.getString("category"));
        post.setTitle(resultSet.getString("title"));
        post.setContent(resultSet.getString("content"));
        String[] tags = (String[]) resultSet.getArray("tags").getArray();
        post.setTags(tags);
        post.setCreatedAt(resultSet.getTimestamp("created_at").toLocalDateTime().toLocalDate());
        Timestamp timestamp = resultSet.getTimestamp("updated_at");
        if (timestamp != null) {
            post.setUpdatedAt(timestamp.toLocalDateTime().toLocalDate());
        } else {
            post.setUpdatedAt(null);
        }
        return  post;
    }
}
