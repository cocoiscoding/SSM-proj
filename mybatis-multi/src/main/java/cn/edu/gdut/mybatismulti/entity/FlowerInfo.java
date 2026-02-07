package cn.edu.gdut.mybatismulti.entity;

import lombok.*;

@Data
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class FlowerInfo {
    private String id;
    private String scientific_name;
    private String family;
    private String genus;
    private String native_region;
    private String conservation_status;
    private String height_cm;

//    private int flower_id;
    private Flower flower;
}
