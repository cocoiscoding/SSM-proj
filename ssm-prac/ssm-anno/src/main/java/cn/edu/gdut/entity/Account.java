package cn.edu.gdut.entity;

import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class Account {
    private int id;
    private String name;
    private double money;

    @Override
    public String toString() {
        return id + "\t" + name + "\t" + money;
    }
}
