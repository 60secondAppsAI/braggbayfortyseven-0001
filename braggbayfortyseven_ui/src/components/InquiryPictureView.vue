<template> 


    <div>
        <div class="row card-container">
            <div class="col inquiry-card" v-for="inquiry in inquirys" :key="inquiry.inquiryId">
                <div class="inquiry-info">
                
                         <div class="inquiry-image">
                            <img :src="require('@/assets/a01.png')" alt="Inquiry image" class="inquiry-img" />
                        </div>

        		<div class="inquiry-name"><a :href="'#inquiry/' +  inquiry.inquiryId"  target="_blank" class="inquiry-link">{{ inquiry.question }}</a></div>
		  	        		<div class="inquiry-detail">{{ inquiry.inquiryDate }}</div>
	  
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
        inquirys: Array,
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

.inquiry-picture-view {
    margin-bottom: 15px;
    /* Separate each row from the content below */
}

.inquiry-card {
    max-width: 250px;
    min-width: 250px;
    border-radius: 30px;
    padding: 0px;
    margin-bottom: 25px;
    /* Separate each card */
}

.inquiry-image {
	width: 250px;
	height: 200px;
	border-radius: 4px;
}

.inquiry-info {
    margin-top: 0px;
}

.inquiry-name {
    font-weight: bold;
    font-size: 16px;
    margin-bottom: 2px;
    line-height: 1.2;
}

.inquiry-details p {
    margin-top: 0px;
    text-align: left;
}

.inquiry-link {
    display: inline;
    margin-top: 5px;
    color: #1890ff;
}

.inquiry-image {
	height: 200px;

}

.inquiry-img {
  width: 250px;
  height: 200px;
  object-fit: cover;
  border-radius: 15px;
}

</style>
  
