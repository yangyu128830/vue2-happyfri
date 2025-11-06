import App from '../App'

export default [{
    path: '/login',
    component: r => require.ensure([], () => r(require('../page/login')), 'login')
}, {
    path: '/register',
    component: r => require.ensure([], () => r(require('../page/register')), 'register')
}, {
    path: '/',
    component: App,
    meta: { requiresAuth: true },
    children: [{
        path: '',
        component: r => require.ensure([], () => r(require('../page/home')), 'home')
    }, {
        path: '/item',
        component: r => require.ensure([], () => r(require('../page/item')), 'item')
    }, {
        path: '/score',
        component: r => require.ensure([], () => r(require('../page/score')), 'score')
    }]
}]