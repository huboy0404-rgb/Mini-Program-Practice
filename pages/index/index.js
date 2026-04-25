const app = getApp();

Page({
  data: {
    posts: [],
    loading: false,
    currentUser: null,
    isAdmin: false
  },

  onShow() {
    const user = app.globalData.currentUser;
    this.setData({
      currentUser: user,
      isAdmin: !!user && user.role === "admin"
    });
    this.fetchPosts();
  },

  fetchPosts() {
    this.setData({ loading: true });
    wx.request({
      url: `${app.globalData.baseUrl}/api/posts`,
      method: "GET",
      success: (res) => {
        if (res.statusCode === 200 && Array.isArray(res.data)) {
          this.setData({ posts: res.data });
          return;
        }
        wx.showToast({
          title: "加载失败",
          icon: "none"
        });
      },
      fail: () => {
        wx.showToast({
          title: "请先启动后端",
          icon: "none"
        });
      },
      complete: () => {
        this.setData({ loading: false });
      }
    });
  },

  goToPublish() {
    wx.switchTab({ url: "/pages/publish/publish" });
  },

  goToAbout() {
    wx.navigateTo({
      url: "/pages/about/about"
    });
  },

  onPullDownRefresh() {
    this.fetchPosts();
    wx.stopPullDownRefresh();
  },

  deletePost(event) {
    const id = event.currentTarget.dataset.id;
    const user = this.data.currentUser;
    if (!user || user.role !== "admin") {
      wx.showToast({
        title: "仅管理员可删除",
        icon: "none"
      });
      return;
    }

    wx.showModal({
      title: "确认删除",
      content: "删除后不可恢复，是否继续？",
      success: (modalRes) => {
        if (!modalRes.confirm) {
          return;
        }
        wx.request({
          url: `${app.globalData.baseUrl}/api/posts/${id}`,
          method: "DELETE",
          header: {
            "X-User-Id": String(user.id)
          },
          success: (res) => {
            if (res.statusCode === 200) {
              wx.showToast({ title: "删除成功" });
              this.fetchPosts();
              return;
            }
            wx.showToast({
              title: (res.data && res.data.message) || "删除失败",
              icon: "none"
            });
          },
          fail: () => {
            wx.showToast({
              title: "无法连接后端",
              icon: "none"
            });
          }
        });
      }
    });
  }
});
