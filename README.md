# 📝 JetNote - Ứng Dụng Ghi Chú Hiện Đại

JetNote là một ứng dụng ghi chú đơn giản nhưng mạnh mẽ dành cho Android. Ứng dụng được xây dựng hoàn toàn bằng các công nghệ hiện đại nhất của hệ sinh thái Android, mang lại trải nghiệm mượt mà và giao diện đẹp mắt.

## ✨ Tính Năng Nổi Bật

- **Tạo và Chỉnh Sửa Ghi Chú**: Dễ dàng tạo mới hoặc chỉnh sửa các ghi chú hiện có.
- **Tuỳ Biến Màu Sắc**: Hỗ trợ tuỳ chỉnh màu nền, màu tiêu đề và màu nội dung của từng ghi chú, giúp bạn dễ dàng phân loại và cá nhân hoá.
- **Ghim Ghi Chú**: Ghim các ghi chú quan trọng lên đầu danh sách (Pin Note).
- **Tìm Kiếm Nhanh**: Tích hợp thanh tìm kiếm thông minh giúp bạn tìm lại ghi chú nhanh chóng.
- **Thao Tác Nhanh (Swipe to Dismiss)**: Vuốt để xoá ghi chú một cách tiện lợi.
- **Hoàn Tác (Undo)**: Hỗ trợ hoàn tác (undo) ngay sau khi xoá để tránh việc xoá nhầm dữ liệu.
- **Giao Diện Đẹp Mắt**: Thiết kế theo phong cách Material Design 3, hỗ trợ hiển thị lưới (Staggered Grid).

## 🛠️ Công Nghệ & Kiến Trúc Sử Dụng

Dự án được xây dựng với các công nghệ và thư viện mới nhất:

- **Ngôn ngữ**: [Kotlin](https://kotlinlang.org/) (100%)
- **Giao diện (UI)**: [Jetpack Compose](https://developer.android.com/jetpack/compose) - Toolkit hiện đại để xây dựng giao diện Android tự nhiên (Native UI).
- **Thiết kế**: [Material 3](https://m3.material.io/) - Hệ thống thiết kế mới nhất của Google.
- **Kiến trúc**: MVVM (Model-View-ViewModel) kết hợp với StateFlow để quản lý trạng thái.
- **Cơ sở dữ liệu cục bộ**: [Room Database](https://developer.android.com/training/data-storage/room) - Lưu trữ dữ liệu an toàn và hiệu quả ngay trên thiết bị.
- **Dependency Injection (Tiêm phụ thuộc)**: [Dagger Hilt](https://dagger.dev/hilt/) - Giúp quản lý các module và component dễ dàng.
- **Xử lý bất đồng bộ**: [Coroutines](https://kotlinlang.org/docs/coroutines-overview.html) & [Flow](https://kotlin.org/docs/flow.html) - Xử lý luồng dữ liệu mượt mà, không gây block UI.
- **Điều hướng**: [Navigation Compose](https://developer.android.com/jetpack/compose/navigation) - Quản lý việc chuyển đổi giữa các màn hình trong ứng dụng.

## 📁 Cấu Trúc Thư Mục

Dự án được tổ chức theo cấu trúc rõ ràng:
- `components/`: Chứa các thành phần UI dùng chung (Reusable Composables).
- `data/`: Chứa định nghĩa CSDL Room (Database, DAO).
- `di/`: Chứa các module cung cấp Dependency Injection (Hilt).
- `model/`: Chứa các data class mô hình hoá dữ liệu (VD: `Note`).
- `navigation/`: Chứa cấu hình điều hướng của ứng dụng.
- `repository/`: Tầng trung gian giao tiếp giữa ViewModel và Data Source.
- `screen/`: Chứa các màn hình chính (UI) và ViewModel tương ứng (VD: HomeScreen, AddEditNoteScreen).
- `util/`: Chứa các hàm tiện ích (Format thời gian, Helper functions,...).

## 🚀 Hướng Dẫn Cài Đặt

Để chạy dự án này trên máy tính của bạn:

1. **Yêu cầu hệ thống**: Đảm bảo bạn đã cài đặt [Android Studio](https://developer.android.com/studio) (phiên bản mới nhất được khuyến nghị).
2. **Clone repository**:
   ```bash
   git clone https://github.com/your-username/JetNote.git
   ```
3. Mở Android Studio và chọn **Open an existing Android Studio project**.
4. Trỏ đường dẫn tới thư mục `JetNote` vừa clone.
5. Đợi Android Studio đồng bộ (Sync) các file Gradle.
6. Kết nối thiết bị Android của bạn hoặc chạy máy ảo (Emulator).
7. Nhấn nút **Run** (mũi tên xanh lá cây) trên thanh công cụ để build và cài đặt ứng dụng.

## 🤝 Đóng Góp (Contributing)

Mọi đóng góp nhằm cải thiện ứng dụng đều được chào đón! Bạn có thể:
- Mở [Issues](issues) để báo cáo lỗi hoặc đề xuất tính năng mới.
- Tạo [Pull Requests](pulls) để đóng góp mã nguồn.

---
*Được phát triển với ❤️ bằng Jetpack Compose.*
