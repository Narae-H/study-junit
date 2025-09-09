# Lombok

## Constructor

### @NoArgsConstructor
파라미터가 없는 디폴트 생성자를 생성

- `@NoArgsConstructor`를 사용한 코드 예시
```java
@NoArgsConstructor
public class Person {
  private String name;
  private int age;
}
```

=> 위 코드는 실질적으로 아래처럼 **기본 생성자**를 생성한 것과 동일하게 동장
```java
public class Person {
  private String name;
  private int age;

  public Person() {
  }
}
```

### @AllArgsConstructor
모든 필드 값을 파라미터로 받는 생성자를 생성

- `@AllArgsConstructor`를 사용한 코드 예시
```java
@AllArgsConstructor
public class Person {
  private String name;
  private int age;
}
```

=> 위 코드는 실질적으로 아래처럼 **기본 생성자**를 생성한 것과 동일하게 동장
```java
public class Person {
  private String name;
  private int age;

  public Person(String name, int age) {
    this.name = name;
    this.age = age;
  }
}
```

### @RequiredArgsConstructor
`final` 이나 `@NonNull` 으로 선언된 필드만을 파라미터로 받는 생성자를 생성

- `@RequiredArgsConstructor`를 사용한 코드 예시
```java
@RequiredArgsConstructor
public class Person {
  private String name;
  private int age;

  @NonNull(message = )
  privaate final Long id
  private String address;
}
```

=> 위 코드는 실질적으로 아래처럼 **기본 생성자**를 생성한 것과 동일하게 동장
```java
public class Person {
  private final String name;
  private final int age;
  private String address;

	public Person(final String name, final int age, Long id) {
    this.name = name;
    this.age = age;
    this.id = Id
  }
}
```

<br/>

# JPA
### JPA LocalDateTime 자동으로 생성하는 법
총 3개의 @의 사용이 필요: `@EnableJpaAuditing`, `@EntityListeners(AuditingEntityListener.class)`, `@CreatedDate / @LastModifiedDate`

1. `@EnableJpaAuditing` (Main 클래스)
  ```java
  @EnableJpaAuditing
  @SpringBootApplication
  public class BankApplication {
    public static void main(String[] args) {
      SpringApplication.run(BankApplication.class, args);
    }
  }
  ```

<br/>

2. `@EntityListeners(AuditingEntityListener.class)` (Entity 클래스)
  ```java
  @EntityListeners(AuditingEntityListener.class)
  @Table(name = "user_tb")
  @Entity
  public class User {
    ...

    @CreatedDate // Insert data
    @Column(nullable = false)
    private LocalDateTime createdAt;
    
    @LastModifiedDate // Insert/Update data
    @Column(nullable = false)
    private LocalDateTime updatedAt;
  }
  ```