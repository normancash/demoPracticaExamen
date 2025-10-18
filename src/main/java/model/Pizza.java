package model;

import jakarta.persistence.*;
import org.hibernate.annotations.UuidGenerator;

@Entity
@Table(name="Pizza")
@NamedQueries(
        {
                @NamedQuery(name="Pizza.All",
                        query = "select e from Pizza e")
        }
)
public class Pizza extends BaseEntity {

    private String name;
    private String description;
    private Double price;



    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Double getPrice() {
        return price;
    }

    public void setPrice(Double price) {
        this.price = price;
    }

   @Override
    public String toString() {
        return "Pizza{" +
                "id='" + super.getId() + '\'' +
                ", name='" + name + '\'' +
                ", description='" + description + '\'' +
                ", price=" + price +
                '}';
    }
}
