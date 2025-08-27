<template> 


    <div>
        <div class="row card-container">
            <div class="col administrator-card" v-for="administrator in administrators" :key="administrator.administratorId">
                <div class="administrator-info">
                
                         <div class="administrator-image">
                            <img :src="require('@/assets/a01.png')" alt="Administrator image" class="administrator-img" />
                        </div>

        		<div class="administrator-name"><a :href="'#administrator/' +  administrator.administratorId"  target="_blank" class="administrator-link">{{ administrator.permissions }}</a></div>
		  	  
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
        administrators: Array,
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

.administrator-picture-view {
    margin-bottom: 15px;
    /* Separate each row from the content below */
}

.administrator-card {
    max-width: 250px;
    min-width: 250px;
    border-radius: 30px;
    padding: 0px;
    margin-bottom: 25px;
    /* Separate each card */
}

.administrator-image {
	width: 250px;
	height: 200px;
	border-radius: 4px;
}

.administrator-info {
    margin-top: 0px;
}

.administrator-name {
    font-weight: bold;
    font-size: 16px;
    margin-bottom: 2px;
    line-height: 1.2;
}

.administrator-details p {
    margin-top: 0px;
    text-align: left;
}

.administrator-link {
    display: inline;
    margin-top: 5px;
    color: #1890ff;
}

.administrator-image {
	height: 200px;

}

.administrator-img {
  width: 250px;
  height: 200px;
  object-fit: cover;
  border-radius: 15px;
}

</style>
  
