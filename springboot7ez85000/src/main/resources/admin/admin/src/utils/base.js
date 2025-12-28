const base = {
    get() {
        return {
            url : "http://localhost:8080/springboot7ez85000/",
            name: "springboot7ez85000",
            // 退出到首页链接
            indexUrl: 'http://localhost:8080/springboot7ez85000/front/h5/index.html'
        };
    },
    getProjectName(){
        return {
            projectName: "视频点播微信小程序"
        } 
    }
}
export default base
