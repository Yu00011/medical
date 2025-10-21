<!-- 药品信息管理 -->
<template>
  <el-container>
    <!-- 头部区域 -->
    <el-header height="76px">
      <h2>药品信息管理</h2>
      <!-- 面包屑导航区域 -->
      <el-breadcrumb separator="/">
        <el-breadcrumb-item :to="{ path: '/home/wel' }">首页</el-breadcrumb-item>
        <el-breadcrumb-item>药品信息管理</el-breadcrumb-item>
      </el-breadcrumb>
    </el-header>
    <!-- 主体内容区域 -->
    <el-main>
      <!--header -->
      <div class="main-title">
        <h3>药品信息列表</h3>
        <el-button type="primary" @click="getSales">新增药品</el-button>
      </div>
      <!-- 搜索 -->
      <el-row :gutter="20" style="margin-top: 20px;">
        <el-col :span="23" class="search-col">
          <keep-alive>
            <el-input
                placeholder="查询（输入要查询的药品名称）"
                v-model="keyword"
                @input="handleQuery"
                empty-text="暂无药品信息"
            >
            </el-input>
          </keep-alive>
        </el-col>
      </el-row>
      <!-- 表格 -->
      <el-table
          stripe
          highlight-current-row
          :default-sort="{ prop: 'drugId', order: 'descending' }"
          :data="drugData"
      >
        <el-table-column type="expand">
          <template slot-scope="scope">
            <el-form label-position="left" inline class="demo-table-expand">
              <el-form-item label="药品信息">
                <span>{{ scope.row.drugInfo }}</span>
              </el-form-item>
              <br>
              <el-form-item label="药品功效">
                <span>{{ scope.row.drugEffect }}</span>
              </el-form-item>
            </el-form>
          </template>
        </el-table-column>
        <el-table-column prop="drugId" label="药品编号"/>
        <el-table-column prop="drugImg" label="药品图片">
          <template slot-scope="scope">
            <el-image
                style="width: 150px; height: 100px"
                :src="scope.row.drugImg"
                fit="contain"
            ></el-image>
          </template>
        </el-table-column>
        <el-table-column prop="drugName" label="药品名称"/>
        <el-table-column prop="sales" label="销售地点">
          <template slot-scope="scope">
            <span v-for="i in scope.row.sales" :key="i.salaId">{{ i.saleName }}&nbsp;&nbsp;</span>
          </template>
        </el-table-column>
        <el-table-column prop="publisher" label="发布者" sortable/>
        <el-table-column label="操作">
          <template slot-scope="scope">
            <el-button size="mini" @click="handleModifyFormVisible(
                  scope.row
                )">修改
            </el-button>
            <el-button size="mini" type="danger" @click="handleDeleteDrug(scope.row.drugId)">删除</el-button>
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
        title="新增药品"
        :visible.sync="addFormVisible"
        :modal-append-to-body="false"
        @close="handleAddClose"
    >
      <el-form
          :model="addForm"
          hide-required-asterisk
          ref="addForm"
          label-width="110px"
      >
        <el-form-item label="药品名称" prop="drugName" :rules="rules.nameRules">
          <el-input
              v-model.trim="addForm.drugName"
              autocomplete="off"
              required
          ></el-input>
        </el-form-item>
        <el-form-item label="药品信息" prop="drugInfo" :rules="rules.infoRules">
          <el-input
              v-model.trim="addForm.drugInfo"
              autocomplete="off"
              required
              autosize
              type="textarea"
          ></el-input>
        </el-form-item>
        <el-form-item
            label="药品功效"
            prop="drugEffect"
            :rules="rules.infoRules"
        >
          <el-input
              v-model.trim="addForm.drugEffect"
              autocomplete="off"
              required
              autosize
              type="textarea"
          ></el-input>
        </el-form-item>
        <el-form-item
            label="药品图片"
            prop="drugImg"
            :rules="rules.requiredRules"
        >
          <el-upload
              class="drugimg-uploader"
              :action="actionUrl"
              :headers="{ Authorization: token }"
              :show-file-list="false"
              :on-success="handleUploadSuccess"
              :on-error="handleUploadError"
              :before-upload="beforeImgUpload"
          >
            <el-image
                v-if="addForm.drugImg"
                class="drugimg"
                :src="addForm.drugImg"
                fit="contain"
            ></el-image>
            <i v-else class="el-icon-plus drugimg-uploader-icon"></i>
          </el-upload>
        </el-form-item>
        <el-form-item
            label="销售药店"
            prop="saleIds"
            :rules="rules.requiredRules"
        >
          <el-select
              v-model="addForm.saleIds"
              multiple
              placeholder="请选择销售地点"
          >
            <el-option
                v-for="sale in sales"
                :key="sale.saleId"
                :label="sale.saleName"
                :value="sale.saleId"
            >
            </el-option>
          </el-select>
        </el-form-item>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button @click="addFormVisible = false">取 消</el-button>
        <el-button type="primary" @click="handleAddDrug('addForm')"
        >确 定
        </el-button
        >
      </div>
    </el-dialog>

    <!--  修改药品信息  -->
    <el-dialog
        title="修改药品信息"
        :visible.sync="modifyFormVisible"
        :modal-append-to-body="false"
        @close="handleModifyClose"
    >
      <el-form
          :model="modifyForm"
          hide-required-asterisk
          ref="modifyForm"
          label-width="110px"
      >
        <el-form-item label="药品名称" prop="drugName" :rules="rules.nameRules">
          <el-input
              v-model.trim="modifyForm.drugName"
              autocomplete="off"
              required
          ></el-input>
        </el-form-item>
        <el-form-item label="药品信息" prop="drugInfo" :rules="rules.infoRules">
          <el-input
              v-model.trim="modifyForm.drugInfo"
              autocomplete="off"
              required
              autosize
              type="textarea"
          ></el-input>
        </el-form-item>
        <el-form-item
            label="药品功效"
            prop="drugEffect"
            :rules="rules.infoRules"
        >
          <el-input
              v-model.trim="modifyForm.drugEffect"
              autocomplete="off"
              required
              autosize
              type="textarea"
          ></el-input>
        </el-form-item>
        <el-form-item
            label="药品图片"
            prop="drugImg"
            :rules="rules.requiredRules"
        >
          <el-upload
              class="drugimg-uploader"
              :action="actionUrl"
              :headers="{ Authorization: token }"
              :show-file-list="false"
              :on-success="handleUploadSuccess"
              :on-error="handleUploadError"
              :before-upload="beforeImgUpload"
          >
            <el-image
                v-if="modifyForm.drugImg"
                class="drugimg"
                :src="modifyForm.drugImg"
                fit="contain"
            ></el-image>
            <i v-else class="el-icon-plus drugimg-uploader-icon"></i>
          </el-upload>
        </el-form-item>
        <el-form-item
            label="销售药店"
            prop="saleIds"
            :rules="rules.requiredRules"
        >
          <el-select
              v-model="modifyForm.saleIds"
              multiple
              placeholder="请选择销售地点"
          >
            <el-option
                v-for="sale in sales"
                :key="sale.saleId"
                :label="sale.saleName"
                :value="sale.saleId"
            >
            </el-option>
          </el-select>
        </el-form-item>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button @click="modifyFormVisible = false">取 消</el-button>
        <el-button type="primary" @click="handleUpdateDrug('modifyForm')"
        >确 定
        </el-button
        >
      </div>
    </el-dialog>
  </el-container>
</template>

<script>
import {getAllDrug, addDrug, updateDrug, deleteDrug} from '@/apis/drug';
import Pagination from "@/layout/components/Pagination.vue";
import axios from "@/http/http";
import rules from "@/utils/validator";

export default {
  name: "DrugManage",
  components: {
    Pagination,
  },
  data() {
    return {
      imageUrl: '',
      token: localStorage.getItem("token"),
      actionUrl: "http://localhost:8080/api/base/upload",
      uploading: false, // 是否显示上传进度条
      percentage: 0, // 进度条进度
      status: null, // 进度条状态
      rules: {
        nameRules: rules.nameRules,
        infoRules: rules.infoRules,
        requiredRules: rules.requiredRules,
      },
      sales: [],
      addForm: {
        drugId: "",
        drugName: "",
        drugInfo: "",
        drugEffect: "",
        drugImg: "",
        publisher: "",
        saleIds: "",
      },
      modifyForm: {
        drugId: "",
        drugName: "",
        drugInfo: "",
        drugEffect: "",
        drugImg: "",
        publisher: "",
        saleIds: "",
      },
      formLabelWidth: "110px",
      addFormVisible: false, // 控制新增药品信息弹窗的显示
      modifyFormVisible: false,
      drugData: [],
      keyword: "", // 搜索关键词
      total: 0, // 总条数
      currentPage: 1, // 当前页码
      pageSize: 10, // 每页显示的条数

    }
  },
  methods: {
    handleUploadSuccess(res, file) {
      this.imageUrl = URL.createObjectURL(file.raw);
    },
    beforeImgUpload(file) {
      const isJPG = file.type === 'image/jpeg';
      const isLt2M = file.size / 1024 / 1024 < 2;

      if (!isJPG) {
        this.$message.error('上传头像图片只能是 JPG 格式!');
      }
      if (!isLt2M) {
        this.$message.error('上传头像图片大小不能超过 2MB!');
      }
      return isJPG && isLt2M;
    },
    // 删除药品信息
    handleDeleteDrug(drugId) {
      this.$confirm('此操作将永久删除该药品信息, 是否继续?', '提示', {
        confirmButtonText: '确定',
        cancelButtonText: '取消',
        type: 'warning'
      }).then(() => {
        deleteDrug(drugId).then(res => {
          if (res.code === 200) {
            this.$message.success(res.message)
            this.getDrugInfo(); // 重新加载数据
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
    handleModifyClose() {
      this.$refs.modifyForm.resetFields();
    },
    // 修改药品信息
    handleUpdateDrug() {
      updateDrug(this.modifyForm).then(res => {
        if (res.code === 200) {
          this.$message.success(res.message);
          this.getDrugInfo()
        }
      })
    },
    handleModifyFormVisible(
        row
    ){
      console.log(row)
      this.modifyFormVisible = true;
      // this.modifyForm = {
      //   drugId: drugId,
      //   drugName: drugName,
      //   drugInfo: drugInfo,
      //   drugEffect: drugEffect,
      //   drugImg: drugImg,
      //   publisher: publisher,
      //   saleIds: sales,
      // }
    },
    // 新增药品信息表单
    handleAddDrug() {
      addDrug(this.addForm).then(res => {
        if (res.code === 200) {
          this.$message.success(res.message);
          this.getDrugInfo()
        }
      })
      this.addFormVisible = false;
    },
    // 获取所有销售信息
    getSales() {
      this.addFormVisible = true;
      const obj = JSON.parse(localStorage.getItem("LoginUser"));
      // 获取发布者
      this.addForm.publisher = obj.realName;
      // 获取所有销售信息
      axios.get("/sale/getSaleAll", {
        headers: {
          token: localStorage.getItem("token"),
        }
      }).then(res => {
        this.sales = res.data.records
        console.log(this.sales);
      })
    },
    // 搜索
    handleQuery() {
      this.getDrugInfo();
    },
    // 获取药品信息
    getDrugInfo() {
      let keyword = this.keyword;
      let currentPage = this.currentPage;
      let pageSize = this.pageSize;
      getAllDrug(keyword, currentPage, pageSize).then(res => {
        if (res.code === 200) {
          this.drugData = res.data.records;
          this.total = res.data.total;
          console.log(this.drugData)
        }
      })
    }
  },
  mounted() {
    this.getDrugInfo();
  },
  // 监听分页参数的变化
  watch: {
    pageSize: {
      // 监听每页显示的条数变化时，触发getDrugInfo方法
      handler: "getDrugInfo"
    },
    currentPage: {
      handler: "getDrugInfo"
    }
  }
};

</script>

<style scoped lang="less">
.pagination {
  text-align: center;
  margin-top: 5px;
}

.drugimg-uploader {
  width: 178px;
  height: 178px;
  border: 1px dashed #d9d9d9;
  border-radius: 6px;
  cursor: pointer;
  position: relative;
  overflow: hidden;
}

.drugimg-uploader-icon {
  font-size: 28px;
  color: #8c939d;
  width: 178px;
  height: 178px;
  line-height: 178px;
  text-align: center;
}

.drugimg {
  width: 100%;
  height: 100%;
  display: block;
}
</style>