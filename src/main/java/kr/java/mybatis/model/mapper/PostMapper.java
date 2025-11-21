package kr.java.mybatis.model.mapper;

import kr.java.mybatis.model.domain.Post;

import java.util.List;

// CRUD
public interface PostMapper {
    // C : insert
    // R : findById(개별 상세), findAll(전체 조회)
    // U : update
    // D : delete
    int insert(Post post);
    Post findById(Long postId); // 기존에는 username 필드 이번에는 PK
    List<Post> findAll();
    int update(Post post);
    int delete(Long postId);
}
