package cn.edu.gdut.springjdbc.domain;

public class Flower {
    private int id;
    private String flower_name;
    private String color;
    private String bloom_season;
    private String meaning;
    private String environment;
    private String main_use;

    public Flower() {
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getFlower_name() {
        return flower_name;
    }

    public void setFlower_name(String flower_name) {
        this.flower_name = flower_name;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public String getBloom_season() {
        return bloom_season;
    }

    public void setBloom_season(String bloom_season) {
        this.bloom_season = bloom_season;
    }

    public String getMeaning() {
        return meaning;
    }

    public void setMeaning(String meaning) {
        this.meaning = meaning;
    }

    public String getEnvironment() {
        return environment;
    }

    public void setEnvironment(String environment) {
        this.environment = environment;
    }

    public String getMain_use() {
        return main_use;
    }

    public void setMain_use(String main_use) {
        this.main_use = main_use;
    }

    @Override
    public String toString() {
        return "=========== " + id + " | " +  flower_name + " | " + color + " | " + bloom_season + " | "
                +  meaning + " | " + environment + " | " + main_use;
    }
}
