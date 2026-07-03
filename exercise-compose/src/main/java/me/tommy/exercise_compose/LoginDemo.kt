package me.tommy.exercise_compose

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Checkbox
import androidx.compose.material3.LocalTextStyle
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp


@Composable
fun LoginDemo(onClickLogin: (String, String) -> Unit) {
    var username by remember { mutableStateOf("") }
    var pwd by remember { mutableStateOf("") }
    var checked by remember { mutableStateOf(false) }
    Column(modifier = Modifier.fillMaxWidth()) {
        TextField(
            modifier = Modifier.fillMaxWidth().padding(8.dp, 128.dp,8.dp, 8.dp),
            value = if (checked) username else "",
            onValueChange = { username = it },
            label = { Text("username") }
        )
        TextField(
            modifier = Modifier.fillMaxWidth().padding(8.dp),
            value = pwd,
            onValueChange = { pwd = it },
            label = { Text("password") },
            visualTransformation = PasswordVisualTransformation(),
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password)
        )

        Row(verticalAlignment = Alignment.CenterVertically) {
            Checkbox(
                checked = checked,
                onCheckedChange = { checked = it },
            )
            Text("Hold username")
        }

        Box(
            modifier = Modifier
                .padding(8.dp)
                .height(64.dp)
                .width(128.dp)
                .background(Color.Green)
                .align(Alignment.CenterHorizontally)
                .clickable { onClickLogin(username, pwd) },
            contentAlignment = Alignment.Center // 使子元素在 Box 中居中
        ) {
            Text(
                text = "Login",
                color = Color.White, // 颜色改为白色
                fontSize = 20.sp    // 字体大小改为 20sp
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewLogin() {
    LoginDemo(onClickLogin = { _, _ -> })
}
