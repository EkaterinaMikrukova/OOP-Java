package org.oop;

import java.util.Objects;

public class User {
    // Нарушение принципа инкапсуляции (хотя напрямую не DRY/KISS/YAGNI, но важно для ООП)
    // Поля должны быть private с геттерами/сеттерами
    public int id;
    public String username;
    public String password;
    public String email;
    public Role role;

    // Два конструктора с дублированием полей - нарушение DRY
    // При изменении набора полей нужно будет менять в нескольких местах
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
        // Сравнение только по id может быть недостаточным - зависит от требований
        // Если это требование - ок, но если нет - нарушение KISS (слишком простое решение)
        return id == user.id;
    }

    @Override
    public int hashCode() {
        // Хэш только по id - соответствует equals, но может давать плохое распределение
        // если id будут последовательными числами
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        // Жестко закодированный формат вывода - нарушение KISS если требования могут меняться
        // Также форматирование строк может быть избыточным (YAGNI), если этот метод используется только для логирования
        return String.format("| %-10d | %-20s | %-30s | %-10s |",
                id, username, email, role.toString());
    }

    // Отсутствие геттеров/сеттеров - нарушение инкапсуляции
    // Это не прямо DRY/KISS/YAGNI, но важно для хорошего ООП дизайна

    // Отсутствие валидации полей - нарушение KISS (простого способа гарантировать корректность состояния)
}

//Рекомендации по улучшению:

//Сделать поля private и добавить геттеры/сеттеры
//Объединить конструкторы или использовать паттерн Builder
//Добавить валидацию в конструкторы/сеттеры
//Рассмотреть, действительно ли нужен такой сложный toString() или можно обойтись простым вариантом
//Рассмотреть, достаточно ли сравнения только по id или нужно учитывать другие поля
//Нарушения YAGNI в данном коде не очень явные, но можно считать, что:
//Сложный формат в toString() может быть избыточным (YAGNI)
//Два конструктора могут быть избыточными, если в коде используется только один из них