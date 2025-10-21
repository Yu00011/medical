import axios from "@/http/http";

// 获取所有药品信息
export function getAllDrug(keyword, currentPage, pageSize) {
    return axios({
        method: 'get',
        url: '/drg/getAllDrug',
        params: {
            keyword: keyword,
            currentPage: currentPage,
            pageSize: pageSize
        },
        headers: {
            token: localStorage.getItem("token"),
        }
    })
}

// 添加药品信息
export function addDrug(drug) {
    return axios({
        method: 'post',
        url: '/drg/addDrug',
        data: {
            drugId: drug.drugId,
            drugName: drug.drugName,
            drugInfo: drug.drugInfo,
            drugEffect: drug.drugEffect,
            drugImg: drug.drugImg,
            publisher: drug.publisher,
            saleIds: drug.saleIds,
        },
        headers: {
            token: localStorage.getItem("token"),
        }
    })
}

// 修改药品信息
export function updateDrug(drug) {
    return axios({
        method: 'post',
        url: '/drg/updateDrug',
        data: {
            drugId: drug.drugId,
            drugName: drug.drugName,
            drugInfo: drug.drugInfo,
            drugEffect: drug.drugEffect,
            drugImg: drug.drugImg,
            publisher: drug.publisher,
            saleIds: drug.saleIds,
        },
        headers: {
            token: localStorage.getItem("token"),
        }
    })
}

// 删除药品信息
export function deleteDrug(drugId) {
    return axios({
        method: 'delete',
        url: '/drg/deleteDrug/' + drugId,
        headers: {
            token: localStorage.getItem("token"),
        }
    })
}
