package com.example.openai_demo.repository;

import com.example.openai_demo.entity.ChatCompletionEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
@Repository
public interface ChatCompletionRepository extends JpaRepository<ChatCompletionEntity,
        Long> {
// JpaRepository 已经提供了 save, findById, deleteById 等方法
}