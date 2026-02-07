package cn.edu.gdut.springtxanno.entity;

import lombok.*;

@Data
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class Account {
    private String name;
    private double money;
}
