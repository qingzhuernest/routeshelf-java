# 项目命名

- GitHub 仓库、Gradle 根项目：`routeshelf-java`。
- 应用启动器、页面标题、通知、隐私说明和日志报告：**RouteShelf**。
- 当前 Android 版本：**2.0**，内部版本码 **29**，仍为开发预览。
- 工件、日志导出文件使用 `routeshelf-` 前缀；应用显示名不加编程语言后缀。
- 新下载目录：`Downloads/RouteShelf`。旧下载不搬动、不删除，已有文件仍可由其系统 URI 打开。
- Windows 窗口显示名：**RouteShelf**；内部工程标识：`RouteShelf.Java.Windows`，共享组件/测试：`RouteShelf.Java.Core`、`RouteShelf.Java.Tests`。

## 搜索旧名称时保留的兼容内容

以下是安装或数据格式标识，不是应用显示名；直接全局替换会导致旧版无法升级、授权不匹配或丢失现有配置：

- Android 的 `dev.gdirect.lite.preview` 包名、Java 命名空间、组件/服务 Intent action，以及旧主包/离线检查器的标识。
- 保留签名的 `GDIRECT_` 构建环境变量、GitHub Secret 名称、签名配置和通知频道 ID。不会生成新私钥。
- Windows 已有 DPAPI 账户文件的 `%LOCALAPPDATA%/GDirectLite/Windows/account.dpapi` 路径；只改程序名，不清除或改写账户文件。
- 进程内部的缓存格式、线程名称和私有文件标识。它们不作为产品名称展示。

版权署名、链接许可原文、上游引用 URL、历史 ZIP、历史文档与 Git 提交中的原名称保留。改名不删除作者归属，也不改写历史提交。GitHub 当前链接均使用本仓库地址。

Google 自己的授权页面中，应用名称由现有 Google Cloud 项目的 Branding 配置控制；APK 的改名不会修改该外部设置，兼容更新也不需要新建 OAuth 客户端。

## 本轮搜索范围

检查当前 Android/检查器资源和代码、Windows 窗口和工程、Gradle 项目、CI 工件名、打包/校验脚本、日志文件名及当前文档。当前界面、下载路径和交付名称已统一；剩余旧名称按上述兼容或来源记录保留。打包时还会核对实际 APK 的 `application-label`，而不是仅检查文件名。
