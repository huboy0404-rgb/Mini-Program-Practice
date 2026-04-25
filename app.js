App({
  onLaunch() {
    console.log("风景分享小程序启动成功");
    const savedUser = wx.getStorageSync("currentUser");
    this.globalData.currentUser = savedUser || null;
  },

  globalData: {
    // 本地调试时请保持和后端一致
    // Android 模拟器常用 10.0.2.2，PC 开发者工具通常可用 localhost
    baseUrl: "http://127.0.0.1:8080",
    currentUser: null
  }
});
