package com.proyectojava.marketplace.app.usuarios.infraestructure.database.entity;

import org.springframework.data.annotation.Id;
import lombok.Getter;
import lombok.Setter;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;

@Document(collection = "profiles")
@Getter
@Setter
public class ProfileEntity {

    @Id
    private String id;
    private String user;
    private String displayName;
    private String name;
    private String lastName;
    private String photo;
    private String phone;
    private String document;
    private String birthdate;
    private LocalDateTime createdAt;
    private LocalDateTime auditDate;

    public void onCreate() {
        this.createdAt = LocalDateTime.now();
        this.auditDate = LocalDateTime.now();
    }

    public void onUpdate() {
        this.auditDate = LocalDateTime.now();
    }

    @Override
    public String toString() {
        return "ProfileEntity{" +
                "id='" + id + '\'' +
                ", user='" + user + '\'' +
                ", displayName='" + displayName + '\'' +
                ", name='" + name + '\'' +
                ", lastName='" + lastName + '\'' +
                ", photo='" + photo + '\'' +
                ", phone='" + phone + '\'' +
                ", document='" + document + '\'' +
                ", birthdate='" + birthdate + '\'' +
                ", createdAt='" + createdAt + '\'' +
                ", auditDate='" + auditDate + '\'' +
                '}';
    }
}
