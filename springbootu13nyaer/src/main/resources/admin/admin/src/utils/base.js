const base = {
    get() {
        return {
            url : "http://localhost:8080/springbootu13nyaer/",
            name: "springbootu13nyaer",
            // 退出到首页链接
            indexUrl: 'http://localhost:8080/springbootu13nyaer/front/h5/index.html'
        };
    },
    getProjectName(){
        return {
            projectName: "基于springboot的旅游线路定制微信小程序"
        } 
    }
}
export default base
