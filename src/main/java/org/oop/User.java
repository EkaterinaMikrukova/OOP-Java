package org.oop;

import java.util.Objects;
//KISS / Инкапсуляция
//Все поля User публичные, как и в Article.
// Это нарушает инкапсуляцию и в будущем усложнит поддержку
// (любое место кода может менять пользователя).
// Рекомендация: сделать поля private и использовать
// геттеры/сеттеры.
// Это также упростит добавление валидации и логики
// при изменении полей.

public class User {
    public int id;
    public String username;
    public String password;
    public String email;
    public Role role;

    public User(int id, String username, String password, String email, Role role) {
        this.id = id;
        this.username = username;
        this.password = password;
        this.email = email;
        this.role = role;
    }

    public User(String username, String password, String email, Role role) {
        this.username = username;
        this.password = password;
        this.email = email;
        this.role = role;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        User user = (User) o;
        return id == user.id;
    }
//KISS
//equals и hashCode завязаны только на id, который может быть 0 для новых пользователей.
// Это может вести к неожиданным коллизиям при работе в
// коллекциях. Для учебного примера можно либо явно
// документировать это, либо использовать уникальные поля
// (например, username), чтобы поведение было проще и
// предсказуемее.
    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        return String.format("| %-10d | %-20s | %-30s | %-10s |",
                id, username, email, role.toString());
    }
}