const app = getApp();

Page({
  data: {
    username: "",
    roleIndex: 0,
    roleOptions: [
      { label: "普通用户（user）", value: "user" },
      { label: "管理员（admin）", value: "admin" }
    ],
    currentUser: null,
    isAdmin: false,
    loggingIn: false,
    loginStatusText: ""
  },

  onShow() {
    const user = app.globalData.currentUser;
    this.setData({
      currentUser: user,
      isAdmin: !!user && user.role === "admin"
    });
  },

  onInputUsername(event) {
    this.setData({ username: event.detail.value });
  },

  onRoleChange(event) {
    this.setData({ roleIndex: Number(event.detail.value) });
  },

  simLogin() {
    const username = this.data.username.trim();
    const role = this.data.roleOptions[this.data.roleIndex].value;
    if (!username) {
      wx.showToast({ title: "请输入用户名", icon: "none" });
      return;
    }

    this.setData({
      loggingIn: true,
      loginStatusText: "正在请求后端登录..."
    });

    wx.request({
      url: `${app.globalData.baseUrl}/api/auth/sim-login`,
      method: "POST",
      data: { username, role },
      timeout: 10000,
      success: (res) => {
        if (res.statusCode !== 200 || !res.data || !res.data.id) {
          const msg = (res.data && res.data.message) || "登录失败";
          this.setData({
            loginStatusText: `登录失败：${msg}`
          });
          wx.showModal({
            title: "登录失败",
            content: msg,
            showCancel: false
          });
          return;
        }
        app.globalData.currentUser = res.data;
        wx.setStorageSync("currentUser", res.data);
        this.setData({
          currentUser: res.data,
          isAdmin: res.data.role === "admin",
          loginStatusText: `登录成功：${res.data.username}（${res.data.role}）`
        });
        wx.showToast({ title: "登录成功" });
      },
      fail: () => {
        const msg = "无法连接后端，请确认后端已启动";
        this.setData({
          loginStatusText: msg
        });
        wx.showModal({
          title: "登录失败",
          content: msg,
          showCancel: false
        });
      },
      complete: () => {
        this.setData({
          loggingIn: false
        });
      }
    });
  },

  logout() {
    app.globalData.currentUser = null;
    wx.removeStorageSync("currentUser");
    this.setData({
      currentUser: null,
      isAdmin: false,
      loginStatusText: "已退出登录"
    });
    wx.showToast({ title: "已退出" });
  },

  goToAbout() {
    wx.navigateTo({
      url: "/pages/about/about"
    });
  }
});
