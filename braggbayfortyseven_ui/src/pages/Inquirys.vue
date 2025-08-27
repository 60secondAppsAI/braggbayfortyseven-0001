<template>
  <div class="content">
    <div class="row">
      <div class="col-12">
        <card class="card-plain">
          <!-- <template slot="header">
            <h4 class="card-title">Table on Plain Background</h4>
            <p class="category">Here is a subtitle for this table</p>
          </template>-->
          <div class="table-full-width text-left">
            <inquiry-table
            v-if="inquirys && inquirys.length > 0"
				:title="table1.title"
				:sub-title="table1.subTitle"
				:inquirys="inquirys"
				:totalElements="totalElements"
				:page="page"
				:columns="table1.columns"
 				@get-all-inquirys="getAllInquirys"
             >

            </inquiry-table>
          </div>
        </card>
      </div>

    </div>
  </div>
</template>
<script>
import { Card } from "@/components/Card";

import InquiryTable from "@/components/InquiryTable";
import InquiryService from "../services/InquiryService";

const tableColumns = [];
const tableData = [
];

export default {
  components: {
    Card,
    InquiryTable,
  },
  data() {
    return {
      inquirys: [],
	  totalElements: 0,
      page: 0,
      searchQuery: '',     
      table1: {
        title: "Simple Table",
        columns: [...tableColumns],
        data: [...tableData],
      },
    };
  },
  methods: {
    async getAllInquirys(sortBy='inquiryId',sortOrder='desc',page="0",size="10") {
      try {
        try {
			const searchDTO = {
				sortBy: sortBy, 
				sortOrder: sortOrder, 
				searchQuery: this.searchQuery,
				page: page, 
				size: size
			};
	        let response = await InquiryService.getAllInquirys(searchDTO);
	        if (!response.data.empty) {
		        if (response.data.inquirys.length) {
					this.inquirys = response.data.inquirys;
				}
      			this.totalElements = response.data.totalElements;
      			this.page = response.data.page;
	        }
        } catch (error) {
          console.error("Error fetching inquirys:", error);
        }
        
      } catch (error) {
        console.error("Error fetching inquiry details:", error);
      }
    },
  },
  mounted() {
    this.getAllInquirys();
  },
  created() {
    this.$root.$on('searchQueryForInquirysChanged', (searchQuery) => {
    	this.searchQuery = searchQuery;
    	this.getAllInquirys();
    }),
    this.$root.$on('selectedPageSizeChanged', (selectedPageSizeChanged) => {
    	this.pageSize = selectedPageSizeChanged;
    	this.page = 0;
    	this.getAllInquirys('inquiryId', 'desc', this.page, this.pageSize);
    })
  }
};
</script>
<style></style>
