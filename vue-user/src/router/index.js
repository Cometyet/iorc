import {createWebHistory, createRouter} from 'vue-router'

// 公共路由
export const constantRoutes = [
    {
        path: '/redirect',
        hidden: true,
        children: [
            {
                path: '/redirect/:path(.*)',
                component: () => import('@/views/redirect/index.vue')
            }
        ]
    },
    {
        path: '/login',
        component: () => import('@/views/login'),
        hidden: true
    },
    {
        path: '/register',
        component: () => import('@/views/register'),
        hidden: true
    },
    {
        path: "/:pathMatch(.*)*",
        component: () => import('@/views/error/404'),
        hidden: true
    },
    {
        path: '/401',
        component: () => import('@/views/error/401'),
        hidden: true
    },
    {
        path: '/',
        component: () => import('@/views/index'),
        redirect: 'index',
        children: [
            {
                path: 'index',
                component: () => import('@/views/HomePage/index'),
                redirect: '/index/home',
                children: [
                    {
                        path: 'profile',
                        component: () => import('@/views/system/user/profile/index'),
                        hidden: true
                    },
                    {
                        path: 'home',
                        component: () => import('@/views/HomePage/home'),
                        hidden: true,
                    },
                    {
                        path: 'resources',
                        component: () => import('@/views/HomePage/resources/resources.vue'),
                        hidden: true,
                    },
                    {
                        path: 'resourcesDetail/:id',
                        component: () => import('@/views/HomePage/resources/resourcesDetail.vue'),
                        hidden: true,
                    },
                    {
                        path: 'news',
                        component: () => import('@/views/HomePage/news/news.vue'),
                        hidden: true,
                    },
                    {
                        path: 'newsDetail/:id',
                        component: () => import('@/views/HomePage/news/newsDetail.vue'),
                        hidden: true,
                    },
                    {
                        path: 'eventDetail/:id',
                        component: () => import('@/views/HomePage/eventDetail'),
                        hidden: true,
                    },
                    {
                        path: 'hero',
                        component: () => import('@/views/HomePage/hero/hero.vue'),
                        hidden: true,
                    },
                    {
                        path: 'heroDetail/:id',
                        component: () => import('@/views/HomePage/hero/heroDetail.vue'),
                        hidden: true,
                    },
                    {
                        path: 'about',
                        component: () => import('@/views/HomePage/about'),
                        hidden: true,
                    },
                    {
                        path: 'chat',
                        component: () => import('@/views/HomePage/streamChat'),
                        hidden: true,
                    },
                    {
                        path: 'blog',
                        component: () => import('@/views/HomePage/blog/blog.vue'),
                        hidden: true,
                    },
                    {
                        path: 'myCollect',
                        component: () => import('@/views/HomePage/blog/myCollect.vue'),
                        hidden: true,
                    },
                    {
                        path: 'myBlog',
                        component: () => import('@/views/HomePage/blog/myBlog.vue'),
                        hidden: true,
                    },
                ],
                hidden: true
            }
        ]
    },
]


const router = createRouter({
    history: createWebHistory(),
    routes: constantRoutes,
    scrollBehavior(to, from, savedPosition) {
        if (savedPosition) {
            return savedPosition
        }
        return {top: 0}
    },
})

export default router
