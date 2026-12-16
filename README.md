# 虚拟 GPS 助手 Android 原型
将本目录全部内容上传到 GitHub 仓库根目录，确保 `.github/workflows/build-apk.yml` 在仓库根目录。
进入 Actions，运行 Build Virtual GPS APK，成功后下载 `virtual-gps-debug-apk` artifact，解压得到 `app-debug.apk`。
安装后，在 Android 开发者选项的“选择模拟位置信息应用”中选择“虚拟GPS助手”。输入纬度、经度、精度，点击开始模拟；结束后点击停止模拟。
本原型支持手动输入坐标，不含地图 SDK/地点搜索，尚未在 OPPO Find X6 / ColorOS 16 实机验证。仅用于自有或获授权设备测试。第三方应用可能检测或拒绝模拟位置；不隐藏 mock 标记、不绕过风控或到场真实性校验。
