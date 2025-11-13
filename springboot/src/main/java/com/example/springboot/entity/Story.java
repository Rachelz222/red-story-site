package com.example.springboot.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class Story {
    private Integer id;
    private String title;
    private String nation;
    private String region;
    private String figure;
}
