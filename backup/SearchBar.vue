<template>
  <section class="search-section">
    <form @submit.prevent="handleSubmit">
      <input
          type="text"
          placeholder="搜索地区、民族、人物、时间"
          v-model="searchTerm"
          @keypress.enter="handleSubmit"
      />
      <button
          v-if="showAdvanced"
          type="button"
          class="advanced-search-button"
      >
        搜索
      </button>
      <button
          v-if="showAdvanced"
          type="button"
          class="advanced-search-button"
          @click="toggleAdvancedSearch"
      >
        高级检索
      </button>
    </form>

    <div v-if="showAdvancedPanel" id="advancedPanel" class="advanced-panel">
      <!-- 高级搜索表单内容 -->
      <div class="form-group">
        <label for="regionInput">地区</label>
        <select id="regionInput" v-model="advancedFilters.region">
          <option value="">所有地区</option>
          <option v-for="region in regions" :key="region" :value="region">{{ region }}</option>
        </select>
      </div>

      <div class="form-group">
        <label for="ethnicInput">民族</label>
        <select id="ethnicInput" v-model="advancedFilters.ethnic_group">
          <option value="">所有民族</option>
          <option v-for="group in ethnicGroups" :key="group" :value="group">{{ group }}</option>
        </select>
      </div>

      <div class="form-group">
        <label for="characterInput">人物</label>
        <input type="text" id="characterInput" v-model="advancedFilters.character">
      </div>

      <div class="form-group">
        <label for="startDate">开始时间</label>
        <input type="date" id="startDate" v-model="advancedFilters.start_date">
      </div>

      <div class="form-group">
        <label for="endDate">结束时间</label>
        <input type="date" id="endDate" v-model="advancedFilters.end_date">
      </div>

      <button type="button" @click="performAdvancedSearch">搜索</button>
    </div>
  </section>
</template>

<script>
export default {
  name: 'SearchBar',
  props: {
    showAdvanced: {
      type: Boolean,
      default: false
    }
  },
  data() {
    return {
      searchTerm: '',
      showAdvancedPanel: false,
      regions: [],
      ethnicGroups: [],
      advancedFilters: {
        region: '',
        ethnic_group: '',
        character: '',
        start_date: '',
        end_date: ''
      }
    }
  },
  async created() {
    if (this.showAdvanced) {
      await this.initializeFilters();
    }
  },
  methods: {
    async initializeFilters() {
      try {
        const response = await fetch(`${this.API_BASE_URL}/search/filters`);
        const data = await response.json();
        this.regions = data.regions || [];
        this.ethnicGroups = data.ethnic_groups || [];
      } catch (error) {
        console.error('加载过滤器选项失败:', error);
      }
    },
    toggleAdvancedSearch() {
      this.showAdvancedPanel = !this.showAdvancedPanel;
    },
    handleSubmit() {
      this.$emit('search', { q: this.searchTerm });
    },
    performAdvancedSearch() {
      const filters = { ...this.advancedFilters };
      if (this.searchTerm) filters.q = this.searchTerm;
      this.$emit('search', filters);
    }
  }
}
</script>

<style scoped>
.search-section {
  display: flex;
  justify-content: center;
  margin-bottom: 20px;
}

.search-section form {
  display: flex;
  align-items: center;
  width: 60%;
}

.search-section input[type="text"] {
  padding: 10px;
  border: 1px solid #a4a1a1;
  border-radius: 20px;
  width: 100%;
  margin-right: 10px;
}

.search-section button {
  padding: 10px 20px;
  border: 1px solid #a4a1a1;
  background-color: #ffffff;
  border-radius: 20px;
  cursor: pointer;
}

.search-section .advanced-search-button {
  white-space: nowrap;
  padding: 10px 20px;
  border: none;
  background-color: #ffffff;
  color: #a4a1a1;
  font-size: 1em;
  cursor: pointer;
  border-radius: 20px;
  transition: all 0.3s ease;
  min-width: 100px;
  margin-left: 10px;
}

.search-button:hover, .advanced-search-button:hover {
  background-color: #a4a1a1;
  color: #ffffff;
}

.advanced-panel {
  display: grid;
  grid-template-columns: repeat(auto-fill, minmax(200px, 1fr));
  gap: 15px;
  margin-top: 20px;
  padding: 20px;
  background-color: #ffffff;
  border-radius: 10px;
  box-shadow: 0 4px 8px rgba(0, 0, 0, 0.1);
}

.form-group {
  display: flex;
  flex-direction: column;
}

.form-group label {
  margin-bottom: 5px;
  font-weight: bold;
}

.form-group input, .form-group select {
  padding: 8px;
  border: 1px solid #ccc;
  border-radius: 4px;
}
</style>