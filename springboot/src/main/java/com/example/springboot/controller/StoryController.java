package com.example.springboot.controller;

import com.example.springboot.entity.Story;
import com.example.springboot.mapper.StoryMapper;
import com.example.springboot.service.StoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/story")
public class StoryController {
    @Autowired
    private StoryMapper storyMapper;

    @Autowired
    private StoryService storyService;

    @PostMapping
    public Integer save(@RequestBody Story story){
        return storyService.save(story);
    }

    @GetMapping
    public List<Story> findAll(){
        List<Story> all=storyMapper.findAll();
        return all;
    }

    @DeleteMapping("/{id}")
    public Integer delete(@PathVariable Integer id){
        return storyMapper.deleteById(id);
    }

    //分页查询
    //接口路径：/story/page?pageNum=1&pageSize=10
    @GetMapping("/page")
    public Map<String,Object> findPage(@RequestParam Integer pageNum,
                                       @RequestParam Integer pageSize,
                                       @RequestParam String title){
        pageNum=(pageNum-1)*pageSize;
        title="%"+title+"%";
        List<Story> data=storyMapper.selectPage(pageNum,pageSize,title);
        Integer total = storyMapper.selectTotal(title);
        Map<String,Object> res = new HashMap<>();
        res.put("data",data);
        res.put("total",total);
        return res;
    }
}
