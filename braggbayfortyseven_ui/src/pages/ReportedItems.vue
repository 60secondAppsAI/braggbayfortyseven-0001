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
            <reportedItem-table
            v-if="reportedItems && reportedItems.length > 0"
				:title="table1.title"
				:sub-title="table1.subTitle"
				:reportedItems="reportedItems"
				:totalElements="totalElements"
				:page="page"
				:columns="table1.columns"
 				@get-all-reported-items="getAllReportedItems"
             >

            </reportedItem-table>
          </div>
        </card>
      </div>

    </div>
  </div>
</template>
<script>
import { Card } from "@/components/Card";

import ReportedItemTable from "@/components/ReportedItemTable";
import ReportedItemService from "../services/ReportedItemService";

const tableColumns = [];
const tableData = [
];

export default {
  components: {
    Card,
    ReportedItemTable,
  },
  data() {
    return {
      reportedItems: [],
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
    async getAllReportedItems(sortBy='reportedItemId',sortOrder='desc',page="0",size="10") {
      try {
        try {
			const searchDTO = {
				sortBy: sortBy, 
				sortOrder: sortOrder, 
				searchQuery: this.searchQuery,
				page: page, 
				size: size
			};
	        let response = await ReportedItemService.getAllReportedItems(searchDTO);
	        if (!response.data.empty) {
		        if (response.data.reportedItems.length) {
					this.reportedItems = response.data.reportedItems;
				}
      			this.totalElements = response.data.totalElements;
      			this.page = response.data.page;
	        }
        } catch (error) {
          console.error("Error fetching reportedItems:", error);
        }
        
      } catch (error) {
        console.error("Error fetching reportedItem details:", error);
      }
    },
  },
  mounted() {
    this.getAllReportedItems();
  },
  created() {
    this.$root.$on('searchQueryForReportedItemsChanged', (searchQuery) => {
    	this.searchQuery = searchQuery;
    	this.getAllReportedItems();
    }),
    this.$root.$on('selectedPageSizeChanged', (selectedPageSizeChanged) => {
    	this.pageSize = selectedPageSizeChanged;
    	this.page = 0;
    	this.getAllReportedItems('reportedItemId', 'desc', this.page, this.pageSize);
    })
  }
};
</script>
<style></style>
