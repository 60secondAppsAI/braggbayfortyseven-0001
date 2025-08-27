<template> 


    <div>
        <div class="row card-container">
            <div class="col reportedItem-card" v-for="reportedItem in reportedItems" :key="reportedItem.reportedItemId">
                <div class="reportedItem-info">
                
                         <div class="reportedItem-image">
                            <img :src="require('@/assets/a01.png')" alt="ReportedItem image" class="reportedItem-img" />
                        </div>

        		<div class="reportedItem-name"><a :href="'#reportedItem/' +  reportedItem.reportedItemId"  target="_blank" class="reportedItem-link">{{ reportedItem.reportReason }}</a></div>
		  	        		<div class="reportedItem-detail">{{ reportedItem.reportDate }}</div>
	  
                </div>
            </div>
        </div>
    </div>
</template>
  
<script>

export default {
    components: {
    },
    props: {
        reportedItems: Array,
    },

    methods: {

    },
};
</script>
  
<style scoped>
.card-container {
    display: flex;
    column-gap: 15px;
    flex-wrap: wrap;
    margin: 5px;

}

.card {
    max-width: 230px;

}

.reportedItem-picture-view {
    margin-bottom: 15px;
    /* Separate each row from the content below */
}

.reportedItem-card {
    max-width: 250px;
    min-width: 250px;
    border-radius: 30px;
    padding: 0px;
    margin-bottom: 25px;
    /* Separate each card */
}

.reportedItem-image {
	width: 250px;
	height: 200px;
	border-radius: 4px;
}

.reportedItem-info {
    margin-top: 0px;
}

.reportedItem-name {
    font-weight: bold;
    font-size: 16px;
    margin-bottom: 2px;
    line-height: 1.2;
}

.reportedItem-details p {
    margin-top: 0px;
    text-align: left;
}

.reportedItem-link {
    display: inline;
    margin-top: 5px;
    color: #1890ff;
}

.reportedItem-image {
	height: 200px;

}

.reportedItem-img {
  width: 250px;
  height: 200px;
  object-fit: cover;
  border-radius: 15px;
}

</style>
  
