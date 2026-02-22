package com.example.Spring_Data_JPA_Employee.repository;

import com.example.Spring_Data_JPA_Employee.entity.Employee;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

// Репозиторії, зокрема, призначені визначення логіки для шару збереження.
// JpaRepository приймає клас сутності, а також тип даних ID,
// який він повинен використовувати для запиту.
@Repository
@Qualifier("userRepository")
public interface EmployeeRepository extends JpaRepository<Employee, Long> {
    // Кастомний SQL-запит, який використовує анотацію @Query
    // для підтримання порядку виборки за id
    @Query("SELECT e FROM Employee e ORDER BY e.id ASC")
    Optional<List<Employee>> getAllEmployees();

    // Значення частин назви методу findFirstByOrderByIdDesc():
    // - find повідомляє Spring Data JPA створити запит на вибірку.
    // Метод починається з find, щоб синтаксичний аналізатор
    // запиту (парсер) розумів, що йому потрібно реалізувати цей контракт
    // запиту.
    // - First вказує, що потрібно отримати перший запис із набору
    // результатів.
    // - By після попереднього ключового слова (First) сигналізує про те,
    // що інформація про критерій(ї) буде наступною в назві методу.
    // - OrderByIdDesc означає, що хочемо відсортувати записи
    // у низпадаючому порядку за властивістю id сутності Employee.
    //
    // Тут, Spring Data JPA інтелектуально оцінює назву методу.
    // Спочатку сортуються записи в порядку спадання за id.
    // Таким чином, останній запис розміщується на початку результату.
    // Потім, findFirst інтерпретується для повернення першого елемента
    // відсортованих записів.
    // Результат: маємо отримати останній запис таблиці.
    Optional<Employee> findFirstByOrderByIdDesc();

    // Значення частин назви методу findByFirstName(String firstName):
    // - find повідомляє Spring Data JPA створити запит на вибірку.
    // Метод починається з find, щоб синтаксичний аналізатор
    // запиту (парсер) розумів, що йому потрібно реалізувати цей контракт
    // запиту.
    // - By після попереднього ключового слова (find) сигналізує про те,
    // що інформація про критерій(ї) буде наступною в назві методу.
    // - FirstName вказує, що потрібно отримати запис(и) із набору
    // результатів за властивістю firstName сутності Employee,
    // що має збігатися зі значенням параметру firstName цього методу.
    // Параметр String firstName реалізація запиту має використовувати
    // як фактичний критерій фільтра.
    // Результат: маємо отримати колекцію відповідних записів.
    Optional<List<Employee>> findByFirstName(String firstName);

    // Значення частин назви методу findByLastName(String lastName):
    // - find повідомляє Spring Data JPA створити запит на вибірку.
    // Метод починається з find, щоб синтаксичний аналізатор
    // запиту (парсер) розумів, що йому потрібно реалізувати цей контракт
    // запиту.
    // - By після попереднього ключового слова (find) сигналізує про те,
    // що інформація про критерій(ї) буде наступною в назві методу.
    // - LastName вказує, що потрібно отримати запис(и) із набору
    // результатів за властивістю lastName сутності Employee,
    // що має збігатися зі значенням параметру lastName цього методу.
    // Параметр String lastName реалізація запиту має використовувати
    // як фактичний критерій фільтра.
    // Результат: маємо отримати колекцію відповідних записів.
    Optional<List<Employee>> findByLastName(String lastName);
}
