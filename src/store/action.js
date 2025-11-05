import ajax from '../config/ajax'

export default {
	addNum({ commit, state }, id) {
		//点击下一题，记录答案id，判断是否是最后一题，如果不是则跳转下一题
		commit('REMBER_ANSWER', id);
		if (state.itemNum < state.itemDetail.length) {
			commit('ADD_ITEMNUM', 1);
		}
	},
	//点击进入上一题
	reduceNum({ commit, state }) {
		if (state.itemNum > 1) {
			commit('REDUCE_ITEMNUM', 1);
		}
	},
	//跳转到指定题目
	goToItem({ commit, state }, num) {
		commit('ADD_ITEMNUM', num - state.itemNum);
	},
	//初始化信息
	initializeData({ commit }) {
		commit('INITIALIZE_DATA');
	}
}