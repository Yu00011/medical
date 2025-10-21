import axios from "@/http/http";

// 获取所有城市信息
export function getAllCity(name, currentPage, pageSize) {
    return axios({
        method: 'get',
        url: '/city/getAllCity',
        params: {
            name: name,
            currentPage: currentPage,
            pageSize: pageSize
        },
        headers: {
            token: localStorage.getItem("token"),
        }
    })
}

// 根据id获取城市信息
export function getCityById(cityId) {
    return axios({
        method: 'get',
        url: '/city/getCityById/' + cityId,
        headers: {
            token: localStorage.getItem("token"),
        }
    })
}

// 添加城市信息
export function addCity(cityNumber){
    return axios({
        method: 'post',
        url: '/city/addCity',
        data: {
            cityNumber: cityNumber
        },
        headers: {
            token: localStorage.getItem("token"),
        }
    })
}

// 删除城市信息
export function deleteCity(cityId) {
    return axios({
        method: 'delete',
        url: '/city/deleteCity/' + cityId,
        headers: {
            token: localStorage.getItem("token"),
        }
    })
}