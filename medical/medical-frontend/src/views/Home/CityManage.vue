<!-- 城市信息管理 -->
<template>
  <el-container>
    <!-- 头部区域 -->
    <el-header height="76px">
      <h2>城市信息管理</h2>
      <!-- 面包屑导航区域 -->
      <el-breadcrumb separator="/">
        <el-breadcrumb-item :to="{ path: '/home/wel' }">首页</el-breadcrumb-item>
        <el-breadcrumb-item>城市信息管理</el-breadcrumb-item>
      </el-breadcrumb>
    </el-header>
    <!-- 主体内容区域 -->
    <el-main>
      <!--header -->
      <div class="main-title">
        <h3>城市信息列表</h3>
        <el-button type="primary" @click="addFormVisible = true">新增</el-button>
      </div>
      <!-- 搜索 -->
      <el-row :gutter="20" style="margin-top: 20px;">
        <el-col :span="23" class="search-col">
          <keep-alive>
            <el-input
                placeholder="查询（输入要查询的城市名称或编号）"
                v-model="keyword"
                @input="handleQuery"
            >
            </el-input>
          </keep-alive>
        </el-col>
      </el-row>
      <!-- 表格 -->
      <el-table
          stripe
          highlight-current-row
          :default-sort="{prop: 'cityNumber', order: 'descending'}"
          :data="cityData"
      >
        <el-table-column prop="cityNumber" label="城市编号" sortable></el-table-column>
        <el-table-column prop="province" label="所属省" sortable></el-table-column>
        <el-table-column prop="city" label="城市名称"></el-table-column>
        <el-table-column prop="cityOperation" label="操作">
          <!-- 通过slot-scope拿到对应行的数据 -->
          <template slot-scope="scope">
            <el-button size="mini" type="danger" @click="handleDeleteCity(scope.row.cityId)">删除</el-button>
          </template>
        </el-table-column>
      </el-table>
      <!-- 分页 -->
      <div class="pagination">
        <pagination
            :page.sync="currentPage"
            :layout="'total,prev,pager,next,jumper'"
            :total="total"
            :page-size.sync="pageSize"
        ></pagination>
      </div>
    </el-main>
    <!-- 点击新增后的弹窗 -->
    <el-dialog
        title="新增城市"
        :visible.sync="addFormVisible"
        :modal-append-to-body="false"
        @close="handleAddClose"
    >
      <el-form :model="addForm" hide-required-asterisk ref="addForm">
        <el-form-item
            label="城市名称"
            :label-width="formLabelWidth"
            prop="cityNumber"
            :rules="rules.requiredRules"
        >
          <el-cascader
              size="large"
              :options="options"
              v-model="addForm.cityNumber"
          >
          </el-cascader>
        </el-form-item>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button @click="addFormVisible = false">取 消</el-button>
        <el-button type="primary" @click="handleAddCity">确 定</el-button>
      </div>
    </el-dialog>
  </el-container>
</template>

<script>
import {getAllCity, addCity, deleteCity} from '@/apis/city';
import Pagination from "@/layout/components/Pagination.vue";
import rules from "../../utils/validator";
import {provinceAndCityData} from "element-china-area-data"; // 地区联动插件

export default {
  name: "CityManage",
  components: {
    Pagination,
  },
  data() {
    return {
      addForm: {
        cityNumber: [],
      },
      formLabelWidth: "110px",
      options: provinceAndCityData, //element-china-area-data组件
      addFormVisible: false, // 控制新增城市信息弹窗的显示
      cityData: [],
      keyword: "", // 搜索关键词
      total: 0,
      currentPage: 1, // 当前页码
      pageSize: 10, // 每页显示的条数
      rules, // 封装好的表单验证
    }
  },
  methods: {
    // 删除城市信息
    handleDeleteCity(cityId) {
      this.$confirm('此操作将永久删除该城市信息, 是否继续?', '提示', {
        confirmButtonText: '确定',
        cancelButtonText: '取消',
        type: 'warning'
      }).then(() => {
        deleteCity(cityId).then(res => {
          if (res.code === 200) {
            this.$message.success(res.message)
            this.getCityInfo(); // 重新加载数据
          } else {
            this.$message.error(res.message);
          }
        })
      })
    },
    // 每次关闭表单的时候重置表单
    handleAddClose() {
      this.$refs.addForm.resetFields();
    },
    // 新增城市信息
    handleAddCity() {
      this.addFormVisible = false;
      addCity(this.addForm.cityNumber[1]).then(res => {
        if (res.code === 200) {
          this.$message.success(res.message);
          this.getCityInfo()
        }
      })
    },
    // 搜索
    handleQuery() {
      this.getCityInfo();
    },
    // 获取城市信息
    getCityInfo() {
      let name = this.keyword;
      let currentPage = this.currentPage;
      let pageSize = this.pageSize;
      getAllCity(name, currentPage, pageSize).then(res => {
        if (res.code === 200) {
          this.cityData = res.data.records;
          this.total = res.data.total;
        }
      })
    },
  },
  mounted() {
    this.getCityInfo();
  },
  // 监听分页参数的变化
  watch: {
    pageSize: {
      // 监听每页显示的条数变化时，触发getCityInfo方法
      handler: "getCityInfo"
    },
    currentPage: {
      handler: "getCityInfo"
    }
  }
};

</script>

<style scoped lang="less">
.pagination {
  text-align: center;
  margin-top: 5px;
}
</style>