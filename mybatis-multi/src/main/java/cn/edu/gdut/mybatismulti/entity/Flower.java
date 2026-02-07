package cn.edu.gdut.mybatismulti.entity;

import lombok.*;

import java.util.List;

@Data
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class Flower {
    private int id;
    private String flower_name;
    private String color;
    private String bloom_season;
    private String meaning;
    private String environment;
    private String main_use;

    private List<FlowerVariety> flowerVarietyList;
}
