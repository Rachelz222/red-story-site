package com.example.springboot.mapper;

import com.example.springboot.entity.Story;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface StoryMapper {
    @Select("SELECT * from stories")
    List<Story> findAll();

    @Insert("INSERT into stories(title) VALUES(#{title})")
    int insert(Story story);

    @Update("update stories set title = #{title} where id = #{id}")
    int update(Story story);

    @Delete("delete from stories where id = #{id}")
    Integer deleteById(@Param("id") Integer id);

    @Select("SELECT * from stories where title like #{title} limit #{pageNum},#{pageSize}")
    List<Story> selectPage(@Param("pageNum") Integer pageNum,
                           @Param("pageSize") Integer pageSize,
                           @Param("title") String title);

    @Select("select count(*) from stories where title like #{title}")
    Integer selectTotal(String title);
}
