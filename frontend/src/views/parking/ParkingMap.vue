<template>
  <div>
    <h2>停车场地图</h2>
    <el-card>
      <div class="parking-map">
        <div v-for="area in parkingAreas" :key="area.id" class="parking-area">
          <h3>{{ area.name }}</h3>
          <div class="parking-slots">
            <div
              v-for="slot in area.slots"
              :key="slot.id"
              :class="['parking-slot', slot.status]"
              @click="handleSlotClick(slot)"
            >
              <div class="slot-number">{{ slot.number }}</div>
              <div v-if="slot.plateNumber" class="plate-number">{{ slot.plateNumber }}</div>
            </div>
          </div>
        </div>
      </div>
    </el-card>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { getParkingMap } from '../../api/index'
import { ElMessage } from 'element-plus'

const parkingAreas = ref([])

const fetchParkingMap = async () => {
  try {
    const res = await getParkingMap()
    parkingAreas.value = res.data
  } catch (error) {
    ElMessage.error('获取停车场地图失败')
  }
}

const handleSlotClick = (slot) => {
  if (slot.status === 'occupied') {
    ElMessage.info(`车位 ${slot.number} 已被占用，车牌号：${slot.plateNumber}`)
  } else if (slot.status === 'reserved') {
    ElMessage.info(`车位 ${slot.number} 已被预约`)
  } else {
    ElMessage.info(`车位 ${slot.number} 可用`)
  }
}

onMounted(() => {
  fetchParkingMap()
})
</script>

<style scoped lang="scss">
.parking-map {
  padding: 20px;

  .parking-area {
    margin-bottom: 40px;

    h3 {
      margin-bottom: 20px;
      color: #333;
    }

    .parking-slots {
      display: grid;
      grid-template-columns: repeat(auto-fill, minmax(100px, 1fr));
      gap: 15px;
    }

    .parking-slot {
      width: 100px;
      height: 140px;
      border: 2px solid #ddd;
      border-radius: 8px;
      display: flex;
      flex-direction: column;
      align-items: center;
      justify-content: center;
      cursor: pointer;
      transition: all 0.3s;

      &.available {
        background-color: #f0f9ff;
        border-color: #409eff;

        &:hover {
          background-color: #e6f7ff;
          transform: scale(1.05);
        }
      }

      &.occupied {
        background-color: #fff2f0;
        border-color: #ff4d4f;
      }

      &.reserved {
        background-color: #fffbe6;
        border-color: #faad14;
      }

      .slot-number {
        font-size: 18px;
        font-weight: bold;
        margin-bottom: 10px;
      }

      .plate-number {
        font-size: 14px;
        color: #666;
      }
    }
  }
}
</style>
