package com.example.springboot.service;

import com.example.springboot.entity.Story;
import com.example.springboot.mapper.StoryMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class StoryService {
    @Autowired
    private StoryMapper storyMapper;

    public int save(Story story){
        if(story.getId()==null){//新增
            return storyMapper.insert(story);
        }
        else{//更新
            return storyMapper.update(story);
        }
    }
}
