package org.oop;
//KISS / Инкапсуляция
//Сейчас у сущности Article все поля публичные.
// Это усложняет контроль над состоянием объекта,
// так как его можно менять из любого места.
// Рекомендация: сделать поля private и добавить getters/setters,
// чтобы убрать прямую работу с полями и упростить контроль над изменениями.

public class Article {
    public Long id;
    public String title;
    public String content;
    public Long authorId;

    // Конструктор по умолчанию
    public Article() {
    }

    // Конструктор с параметрами
    public Article(Long id, String title, String content, Long authorId) {
        this.id = id;
        this.title = title;
        this.content = content;
        this.authorId = authorId;
    }

    @Override
    public String toString() {
        return "ID: " + id + " | Заголовок: " + title + "\nСодержимое: " + content;
    }
}
