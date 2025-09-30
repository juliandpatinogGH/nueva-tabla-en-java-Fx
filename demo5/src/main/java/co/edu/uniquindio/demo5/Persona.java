package co.edu.uniquindio.demo5;

public class Persona {
    private String name;
    private String sex;
    private String city;

public Persona(String name, String sex, String city){
    this.name=name;
    this.sex=sex;
    this.city=city;
}

    public String getName() {
    return name;
    }

    public String getSex() {
    return sex;
    }

    public String getCity() {
    return city;
    }

    public void setName(String name) {
    this.name = name;
    }

    public void setSex(String sex) {
    this.sex = sex;
    }

    public void setCity(String city) {
    this.city = city;
    }

    @Override
    public String toString() {
        return "Persona{" +
                "name='" + name + '\'' +
                ", sex='" + sex + '\'' +
                ", city='" + city + '\'' +
                '}';
    }
}
