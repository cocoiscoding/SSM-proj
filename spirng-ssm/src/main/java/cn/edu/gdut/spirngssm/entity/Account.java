package cn.edu.gdut.spirngssm.entity;

import lombok.*;

@Data
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class Account {
    private int id;
    private String name;
    private double money;
}
