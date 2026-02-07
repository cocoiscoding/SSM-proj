package cn.edu.gdut.mybatismulti.entity;

import lombok.*;

@Data
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class FlowerVariety {
    private int variety_id;
    private String variety_name;
    private String specific_color;
    private String bloom_time;
    private String special_features;
    private String price_range;
    private int popularity_rating;

    private int flower_id;
}
