# Bài Tập Java - IE303 Công Nghệ Java

Đây là repository chứa các bài tập lập trình Java cho môn IE303 Công Nghệ Java.

## Các Bài Tập

### Bai1.java
- **Mô tả**: Tính xấp xỉ diện tích hình tròn bằng phương pháp tích phân.
- **Chức năng**: Nhập bán kính r, tính diện tích hình tròn sử dụng tích phân với số khoảng chia lớn (1,000,000).
- **Công thức**: Diện tích = 4 * ∫(0 đến r) √(r² - x²) dx

### Bai2.java
- **Mô tả**: Tính xấp xỉ giá trị số π (pi) bằng phương pháp tích phân.
- **Chức năng**: Sử dụng tích phân để tính diện tích dưới đường cong y = √(1 - x²) từ 0 đến 1, sau đó nhân với 4 để có giá trị pi.
- **Công thức**: π ≈ 4 * ∫(0 đến 1) √(1 - x²) dx

### Bai3.java
- **Mô tả**: Tìm bao lồi (convex hull) của một tập các điểm trên mặt phẳng.
- **Chức năng**: Nhập số lượng điểm và tọa độ của chúng, sau đó tính toán và xuất ra các điểm nằm trên bao lồi.
- **Thuật toán**: Sử dụng thuật toán Jarvis march (gift wrapping) để tìm bao lồi.

### Bai4.java
- **Mô tả**: Tìm dãy con dài nhất có tổng bằng một giá trị mục tiêu k.
- **Chức năng**: Nhập mảng số nguyên và giá trị k, tìm dãy con có tổng bằng k với độ dài lớn nhất.
- **Thuật toán**: Sử dụng dynamic programming để giải quyết bài toán knapsack-like.

## Cách Chạy

Để chạy từng bài tập, sử dụng lệnh:

```
javac BaiX.java
java BaiX
```

Thay X bằng số bài tập (1-4).

## Yêu Cầu

- Java Development Kit (JDK) phiên bản 8 trở lên.
- Input được nhập từ bàn phím theo định dạng yêu cầu của từng bài.