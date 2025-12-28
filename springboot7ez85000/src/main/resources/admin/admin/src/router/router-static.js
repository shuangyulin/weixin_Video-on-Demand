import Vue from 'vue';
//配置路由
import VueRouter from 'vue-router'
Vue.use(VueRouter);
//1.创建组件
import Index from '@/views/index'
import Home from '@/views/home'
import Login from '@/views/login'
import NotFound from '@/views/404'
import UpdatePassword from '@/views/update-password'
import pay from '@/views/pay'
import register from '@/views/register'
import center from '@/views/center'
import adminexam from '@/views/modules/exampaperlist/exam'
	import news from '@/views/modules/news/list'
	import examfailrecord from '@/views/modules/examfailrecord/list'
	import xuesheng from '@/views/modules/xuesheng/list'
	import examquestion from '@/views/modules/examquestion/list'
	import shipindianbo from '@/views/modules/shipindianbo/list'
	import discussshipindianbo from '@/views/modules/discussshipindianbo/list'
	import exampaper from '@/views/modules/exampaper/list'
	import storeup from '@/views/modules/storeup/list'
	import chat from '@/views/modules/chat/list'
	import exampaperlist from '@/views/modules/exampaperlist/list'
	import shipinfenlei from '@/views/modules/shipinfenlei/list'
	import config from '@/views/modules/config/list'
	import examrecord from '@/views/modules/examrecord/list'
	import newstype from '@/views/modules/newstype/list'


//2.配置路由   注意：名字
export const routes = [{
	path: '/',
	name: '系统首页',
	component: Index,
	children: [{
		// 这里不设置值，是把main作为默认页面
		path: '/',
		name: '系统首页',
		component: Home,
		meta: {icon:'', title:'center', affix: true}
	}, {
		path: '/updatePassword',
		name: '修改密码',
		component: UpdatePassword,
		meta: {icon:'', title:'updatePassword'}
	}, {
		path: '/pay',
		name: '支付',
		component: pay,
		meta: {icon:'', title:'pay'}
	}, {
		path: '/center',
		name: '个人信息',
		component: center,
		meta: {icon:'', title:'center'}
	}
	,{
		path: '/news',
		name: '系统公告',
		component: news
	}
	,{
		path: '/examfailrecord',
		name: '错题本',
		component: examfailrecord
	}
	,{
		path: '/xuesheng',
		name: '学生',
		component: xuesheng
	}
	,{
		path: '/examquestion',
		name: '试题管理',
		component: examquestion
	}
	,{
		path: '/shipindianbo',
		name: '视频点播',
		component: shipindianbo
	}
	,{
		path: '/discussshipindianbo',
		name: '视频点播评论',
		component: discussshipindianbo
	}
	,{
		path: '/exampaper',
		name: '知识答题管理',
		component: exampaper
	}
	,{
		path: '/storeup',
		name: '我的收藏',
		component: storeup
	}
	,{
		path: '/chat',
		name: '智能AI',
		component: chat
	}
	,{
		path: '/exampaperlist',
		name: '知识答题列表',
		component: exampaperlist
	}
	,{
		path: '/shipinfenlei',
		name: '视频分类',
		component: shipinfenlei
	}
	,{
		path: '/config',
		name: '轮播图管理',
		component: config
	}
	,{
		path: '/examrecord',
		name: '答题记录',
		component: examrecord
	}
	,{
		path: '/newstype',
		name: '系统公告分类',
		component: newstype
	}
	]
	},
	{
		path: '/adminexam',
		name: 'adminexam',
		component: adminexam,
		meta: {icon:'', title:'adminexam'}
	},
	{
		path: '/login',
		name: 'login',
		component: Login,
		meta: {icon:'', title:'login'}
	},
	{
		path: '/register',
		name: 'register',
		component: register,
		meta: {icon:'', title:'register'}
	},
	{
		path: '*',
		component: NotFound
	}
]
//3.实例化VueRouter  注意：名字
const router = new VueRouter({
	mode: 'hash',
	/*hash模式改为history*/
	routes // （缩写）相当于 routes: routes
})
const originalPush = VueRouter.prototype.push
//修改原型对象中的push方法
VueRouter.prototype.push = function push(location) {
	return originalPush.call(this, location).catch(err => err)
}
export default router;
