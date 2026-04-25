const app = getApp();

Page({
  data: {
    title: "",
    description: "",
    imageLocalPath: "",
    submitting: false,
    currentUser: null
  },

  onShow() {
    this.setData({
      currentUser: app.globalData.currentUser
    });
  },

  onInputTitle(event) {
    this.setData({ title: event.detail.value });
  },

  onInputDescription(event) {
    this.setData({ description: event.detail.value });
  },

  chooseImage() {
    if (!this.data.currentUser) {
      wx.showToast({ title: "请先登录", icon: "none" });
      return;
    }

    wx.chooseMedia({
      count: 1,
      mediaType: ["image"],
      sourceType: ["album", "camera"],
      success: (res) => {
        const file = res.tempFiles && res.tempFiles[0];
        if (!file) {
          return;
        }
        this.setData({ imageLocalPath: file.tempFilePath });
      }
    });
  },

  async submitPost() {
    const { title, description, imageLocalPath, currentUser } = this.data;
    if (!currentUser) {
      wx.showToast({
        title: "请先到我的页面登录",
        icon: "none"
      });
      return;
    }

    if (!title.trim() || !description.trim() || !imageLocalPath) {
      wx.showToast({
        title: "请先填写完整信息",
        icon: "none"
      });
      return;
    }

    this.setData({ submitting: true });
    try {
      const imageUrl = await this.uploadImage(imageLocalPath, currentUser.id);
      await this.createPost({
        title: title.trim(),
        description: description.trim(),
        imageUrl
      });
      wx.showToast({ title: "发布成功" });
      setTimeout(() => {
        wx.switchTab({ url: "/pages/index/index" });
      }, 600);
    } catch (error) {
      wx.showToast({
        title: error.message || "发布失败",
        icon: "none"
      });
    } finally {
      this.setData({ submitting: false });
    }
  },

  uploadImage(filePath, userId) {
    return new Promise((resolve, reject) => {
      wx.uploadFile({
        url: `${app.globalData.baseUrl}/api/upload/image`,
        filePath,
        name: "file",
        header: {
          "X-User-Id": String(userId)
        },
        success: (res) => {
          if (res.statusCode !== 200) {
            reject(new Error("图片上传失败"));
            return;
          }
          let data;
          try {
            data = JSON.parse(res.data);
          } catch (_e) {
            reject(new Error("上传返回格式错误"));
            return;
          }
          if (!data.imageUrl) {
            reject(new Error("未返回图片地址"));
            return;
          }
          resolve(data.imageUrl);
        },
        fail: () => reject(new Error("无法连接后端"))
      });
    });
  },

  createPost(payload) {
    const user = this.data.currentUser;
    return new Promise((resolve, reject) => {
      wx.request({
        url: `${app.globalData.baseUrl}/api/posts`,
        method: "POST",
        data: payload,
        header: {
          "X-User-Id": String(user.id)
        },
        success: (res) => {
          if (res.statusCode === 200) {
            resolve(res.data);
            return;
          }
          reject(new Error((res.data && res.data.message) || "发布失败"));
        },
        fail: () => reject(new Error("无法连接后端"))
      });
    });
  }
});
