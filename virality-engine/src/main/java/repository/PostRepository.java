package com.sarthak.virality_engine.repository;

import com.sarthak.virality_engine.entity.Post;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PostRepository extends JpaRepository<Post, Long> {

    List<Post> findTop5ByOrderByViralScoreDesc();
}