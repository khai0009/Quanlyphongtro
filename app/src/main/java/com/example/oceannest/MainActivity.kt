package com.example.oceannest

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.oceannest.ui.theme.QuanlyphongtroTheme
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.* // Sử dụng các Composable của Material 3
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation // Để ẩn mật khẩu
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen // Import thư viện này

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        val splashScreen = installSplashScreen()
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            QuanlyphongtroTheme {
                LoginScreen()
                }
            }
        }
    }


@Composable
fun LoginScreen() {
    // State để lưu trữ nội dung người dùng nhập vào
    var emailOrUsername by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }

    // Column dùng để sắp xếp các Composable con theo chiều dọc
    Column(
        modifier = Modifier
            .fillMaxSize() // Chiếm toàn bộ diện tích màn hình
            .padding(24.dp), // Thêm khoảng lề xung quanh
        horizontalAlignment = Alignment.CenterHorizontally, // Căn giữa các phần tử theo chiều ngang
        verticalArrangement = Arrangement.Center // Căn giữa các phần tử theo chiều dọc trên màn hình
    ) {
        // Tiêu đề hoặc Logo ứng dụng
        Text(
            text = "OceanNest",
            fontSize = 32.sp, // Kích thước chữ lớn
            style = MaterialTheme.typography.headlineLarge, // Áp dụng style chữ lớn
            color = MaterialTheme.colorScheme.primary, // Sử dụng màu chủ đạo (Primary color) của Theme
            modifier = Modifier.padding(bottom = 48.dp) // Khoảng cách dưới tiêu đề
        )

        // Ô nhập liệu Email hoặc Tên đăng nhập
        OutlinedTextField( // OutlinedTextField có viền xung quanh, dễ nhìn hơn
            value = emailOrUsername,
            onValueChange = { emailOrUsername = it }, // Cập nhật state khi văn bản thay đổi
            label = { Text("Email hoặc Tên đăng nhập") }, // Gợi ý cho người dùng nhập
            modifier = Modifier
                .fillMaxWidth() // Chiếm toàn bộ chiều rộng có thể
                .padding(bottom = 16.dp) // Khoảng cách dưới ô nhập liệu này
        )

        // Ô nhập liệu Mật khẩu
        OutlinedTextField(
            value = password,
            onValueChange = { password = it },
            label = { Text("Mật khẩu") },
            visualTransformation = PasswordVisualTransformation(), // Ẩn ký tự mật khẩu
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password), // Bàn phím kiểu mật khẩu
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 24.dp) // Khoảng cách dưới ô nhập liệu mật khẩu
        )

        // Nút Đăng nhập
        Button(
            onClick = {
                // TODO: Xử lý logic đăng nhập ở đây
                // Ví dụ: Lấy emailOrUsername.value và password.value để gửi lên server hoặc kiểm tra
                println("Đăng nhập với: $emailOrUsername / $password")
            },
            modifier = Modifier
                .fillMaxWidth() // Nút chiếm toàn bộ chiều rộng
                .height(56.dp) // Chiều cao cố định cho nút
        ) {
            Text("Đăng nhập", fontSize = 18.sp) // Chữ trên nút
        }

        // (Tùy chọn) Liên kết Quên mật khẩu
        TextButton(onClick = {
            // TODO: Điều hướng đến màn hình Quên mật khẩu
        }) {
            Text("Quên mật khẩu?")
        }

        // (Tùy chọn) Liên kết Đăng ký
        TextButton(onClick = {
            // TODO: Điều hướng đến màn hình Đăng ký
        }) {
            Text("Đăng ký tài khoản mới")
        }
    }
}

// Hàm Preview giúp xem trước giao diện ngay trong Android Studio
@Preview(showBackground = true)
@Composable
fun LoginScreenPreview() {
    // Để xem preview với Theme của bạn, bọc LoginScreen trong Theme của project
    // Ví dụ: OceanNestTheme { LoginScreen() }
    // (Bạn cần đảm bảo Theme của bạn đã được cấu hình màu primary là xanh da trời)
    // Nếu chưa có Theme, có thể tạm xem với nền trắng
    LoginScreen()
}