# Bài tập kiểm thử phần mềm

`PassingScores` đếm số điểm đạt trong hai điểm nguyên. Phương thức
`countPassingScores` dùng vòng lặp `for` để duyệt hai điểm và dùng `if` để
tăng bộ đếm khi điểm từ 50 trở lên.

## Chạy chương trình

Dùng JDK 17 trở lên, chạy từ thư mục gốc của kho.

```sh
java src/main/java/example/PassingScores.java
```

Chương trình dùng hai điểm mẫu `50` và `75` nên in ra `2`.

## Chạy kiểm thử JUnit 5

Dùng Maven 3.9, chạy lệnh sau từ thư mục gốc của kho.

```sh
mvn clean verify
```

Mở báo cáo tại `target/site/jacoco/index.html`. Ca `(50, 75)` thực thi
câu lệnh tăng bộ đếm trong `if`. Ca kiểm thử `main` xác nhận chương trình
in ra `2`. Kết hợp hai ca này bao phủ mọi câu lệnh của `PassingScores`.
