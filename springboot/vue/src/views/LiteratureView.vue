<template>
  <div>
    <header>
      <div class="header-content">
        <h1>铸牢中华民族共同体意识数据平台</h1>
        <nav>
          <ul>
            <li><router-link to="/">首页</router-link></li>
            <li><router-link to="/literature" class="active">文献检索</router-link></li>
            <li><router-link to="/graph">知识图谱</router-link></li>
            <li><router-link to="/map">故事地图</router-link></li>
          </ul>
        </nav>
      </div>
    </header>


    <el-main>
      <div style="padding: 10px 0;text-align: center">
        <el-input style="width: 600px" placeholder="请输入地区、民族、人物" suffix-icon="el-icon-search" v-model="title"></el-input>
        <el-button class="ml-5" @click="load">搜索</el-button>
      </div>

      <div class="content-area">

        <el-table :data="tableData" border stripe :header-cell-class-name="headerBg">
          <el-table-column prop="id" label="序号" width="140">
          </el-table-column>
          <el-table-column prop="title" label="标题">
            <template slot-scope="scope">
              <keep-alive>
                <span
                    class="goDetail"
                    v-hasPermi="['article:detail']"
                    @click="go2Detail()"
                >
                  {{ scope.row.title }}
                </span>
              </keep-alive>
            </template>
          </el-table-column>
        </el-table>

        <div style="padding: 10px 0">
          <el-pagination
              @size-change="handleSizeChange"
              @current-change="handleCurrentChange"
              :current-page="pageNum"
              :page-sizes="[5, 10, 15]"
              :page-size="pageSize"
              layout="total, sizes, prev, pager, next"
              :total="total">
          </el-pagination>
        </div>

      </div>
    </el-main>
  </div>
</template>

<script>
export default {
  name: 'LiteratureView',
  data() {
    return {
      tableData:[],
      total:0,
      pageNum:1,
      pageSize:10,
      title: "",
      headerBg:"headerBg"
    }
  },
  created(){
    this.load()
  },
  methods: {
    load(){
      fetch("http://localhost:9090/story/page?pageNum="+this.pageNum +"&pageSize="+this.pageSize + "&title=" + this.title)
          .then(res => res.json())
          .then(res => {console.log(res)
            this.tableData=res.data
            this.total=res.total})
          .catch(error => console.error('请求失败:', error));
    },
    handleSizeChange(pageSize){
      this.pageSize=pageSize
      this.load()
    },
    handleCurrentChange(pageNum){
      this.pageNum=pageNum
      this.load()
    },
    go2Detail() {
      console.log('点击了详情！');
      this.$router.push('/detail');
    },
  },
}
</script>

<style>
header {
  padding: 20px 0;
  text-align: center;
}

.header-content {
  display: flex;
  justify-content: space-between;
  align-items: center;
  max-width: 1200px;
  margin: 0 auto;
}

header h1 {
  margin: 0;
  color: #ffffff;
  font-size: 2em;
}

nav ul {
  list-style-type: none;
  padding: 0;
  display: flex;
}

nav ul li {
  margin: 0 15px;
}

nav ul li a {
  color: #fff;
  text-decoration: none;
  padding: 10px;
}

nav ul li a.active {
  background-color: transparent;
  color: #fffb00;
  border-radius: 20px;
}

.headerBg{
  background-color: #FFDB58!important;
}
.content-area {
  padding: 5%;
  border: 1px solid #a4a1a1;
  background-color: #ffffff;
  border-radius: 20px;
  margin: 30px auto;
  width: 80%;
  /*max-width: 1200px;*/
  min-height: 450px;
  display: flex;
  flex-direction: column;
  justify-content: space-between;
}

</style>
