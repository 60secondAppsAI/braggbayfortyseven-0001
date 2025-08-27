
<template>
  <div class="content">
    <div class="row">
      <div class="col-12">
        <card>
          <template slot="header">
            <div class="row justify-content-between align-items-between mx-3">

              <h5 class="card-title">Reported Items</h5>
              
              <div>
                  <base-button class="btn btn-primary" @click="modalReportedItems = true">Add</base-button>
	              <base-button class="btn btn-primary" @click="toggleView">Toggle View</base-button>
              </div>
              
              <modal :show.sync="modalReportedItems">
                <template slot="header">
                  <h5 class="modal-title" id="exampleModalLabel">Add ReportedItem</h5>
                </template>
                <div>
                  <form @submit.prevent>
  <base-input label="ReportedItemId" type="text" placeholder="Enter ReportedItemId" v-model="reportedItemToAdd.reportedItemId"></base-input>
  <base-input label="ReportReason" type="text" placeholder="Enter ReportReason" v-model="reportedItemToAdd.reportReason"></base-input>
  <base-input label="ReportDate" type="text" placeholder="Enter ReportDate" v-model="reportedItemToAdd.reportDate"></base-input>
                  </form>
                </div>
                <template slot="footer">
                  <base-button type="primary" @click="handleAddSubmitted()">Save</base-button>
                </template>
              </modal>
            </div>
          </template>
<div>
          <span class="table-title">ReportedItems</span>
          <span>({{this.totalElements}})</span>
          <span><a-pagination
				      :current="pagination.current"
				      :total="pagination.total"
				      :pageSize="pagination.pageSize"
				      @change="onTableChange"
				      show-size-changer
				      :pageSizeOptions="['5','10', '20', '30', '40']"
				      @showSizeChange="handleSizeChange"
				    /></span>
</div>
			<div class="toggle-view">
				<base-button class="btn btn-primary" @click="toggleView">Toggle View</base-button>
			</div>

          <!-- Conditionally render the view based on the 'isTableView' flag -->
          <div v-if="isTableView">
            <!-- Render the existing Table View -->
            <a-table :columns="columnsBound" :data-source="reportedItems" :row-key="record => record.ReportedItemId" :pagination="false"
              :loading="searchLoading" @change="onTableChange" :scroll="{ x: 'max-content' }">

	              <template slot="reportedItemId" slot-scope="dataIndex">
	              	<router-link  :to="`/reportedItem/${dataIndex}`"><a >{{ dataIndex }}</a></router-link>
	              </template>



             <template slot="lastModified" slot-scope="dataIndex">
              	{{ formatTime(dataIndex) }}
              </template>
              <template slot="createdOn" slot-scope="dataIndex">
              	{{ formatTime(dataIndex) }}
              </template>
              <template slot="endedOn" slot-scope="dataIndex">
              	{{ formatTime(dataIndex) }}
              </template>
              <template slot="blackOutStartDate" slot-scope="dataIndex">
              	{{ formatDate(dataIndex) }}
              </template>
            </a-table>
          </div>
          <div v-else>
            <!-- Render the Picture View  -->
            <ReportedItemPictureView :reportedItems="reportedItems" />
          </div>

        </card>
      </div>
    </div>

  </div>
</template>

<script>
import Modal from "@/components/Modal";
import BaseButton from "@/components/BaseButton";
import BaseInput from "@/components/BaseInput";
import NotificationTemplate from "@/pages/Notifications/NotificationTemplate";
import { Card } from "@/components/Card";
import ReportedItemService from "../services/ReportedItemService";
import { ASelect, ASelectOption, AButton, Table, Pagination } from "ant-design-vue";
import ReportedItemPictureView from './ReportedItemPictureView.vue';
import { formatDate, formatTime, formatCurrency, buildColumnsBound, toggleView, onTableChange, handleSizeChange, initializeColumns } from "@/utils/tvHelpers";


const reportedItemsColumns = [
  "reportedItemId",
  "reportedItemId"
]

export default {
  props: {
    reportedItems: {
      type: Array,
      required: true,
    },
    totalElements: {
      type: Number,
      required: true,
    },
    page: {
      type: Number,
      required: true,
    },
  },
  components: {
    Card,
    Modal,
    BaseButton,
    BaseInput,
    Table,

    Pagination,
    ReportedItemPictureView
  },

  data() {
    return {
      modalReportedItems: false,
        isTableView: false,

      columns: [
        {
          title: 'Reported Item Id',
		dataIndex: 'reportedItemId',
          visible: true,
          scopedSlots: { customRender: 'reportedItemId' },
          sorter: true
          //sorter: (a, b) => a.reportedItemId - b.reportedItemId,
          //sorter: (a, b) => a.reportedItemId.localeCompare(b.reportedItemId),
        },
        {
          title: 'Report Reason',
		dataIndex: 'reportReason',
          visible: true,
          scopedSlots: { customRender: 'reportReason' },
          sorter: true
          //sorter: (a, b) => a.reportReason - b.reportReason,
          //sorter: (a, b) => a.reportReason.localeCompare(b.reportReason),
        },
        {
          title: 'Report Date',
		dataIndex: 'reportDate',
          visible: true,
          scopedSlots: { customRender: 'reportDate' },
          sorter: true
          //sorter: (a, b) => a.reportDate - b.reportDate,
          //sorter: (a, b) => a.reportDate.localeCompare(b.reportDate),
        },
      ],
			pagination: {
				current: 1,
				pageSize: 10,
				total: 0,
				showSizeChanger: true,
				showQuickJumper: true,
				showTotal: (total) => `Total ${total} reportedItems`,
			},

			reportedItems: [],
			reportedItemToAdd: {},

			reportedItemsTable: {
				columns: [...reportedItemsColumns],
				data: [],
			},

			// New properties for sorting and searching
			sortBy: 'reportedItemId',           // Column to sort by
			sortOrder: 'desc',     // Sort order (asc or desc)
			searchQuery: '',      // Search query
			searchLoading: false, // Initialize searchLoading property

			requestPageSize: null,
			requestPage: null,
		};
	},

	watch: {
		searchQuery: {
			handler: "handleSearchQueryChanged", // Call the fetchData method when searchQuery changes
			immediate: true, // Trigger immediately when the component is mounted
		},
		page(newPage) {
			this.pagination.current = newPage;
		},
		totalElements(newTotal) {
			this.pagination.total = newTotal;
		},
		pageSize(newSize) {
			this.pagination.pageSize = newSize;
		},
	},

	methods: {

		formatDate,
		formatTime,
	    formatCurrency,
		onTableChange,
		handleSizeChange,
		toggleView,
		initializeColumns,
  
		handleSearchQueryChanged() {
			console.log("handleSearchQueryChanged CALLED FROM @search")
			this.$root.$emit('searchQueryForReportedItemsChanged', this.searchQuery);
		},
		onSearch(value) {
			console.log(value);
			this.searchQuery = value; // Update searchQuery when the user types
		},

		async renderReportedItemsTable() {
			this.searchLoading = true; // Set searchLoading to true while fetching data
			this.searchLoading = false;
			
			this.pagination.total = this.totalElements;
			this.pagination.current = this.page;
			
			let reportedItemsTableData = [];
			for (let i = 0; i < this.reportedItems.length; i++) {
				reportedItemsTableData.push({
					id: i,
					reportedItemId: this.reportedItems[i].reportedItemId,
					reportedItemId: this.reportedItems[i].reportedItemId,
				});
			}
			this.searchLoading = false;
		},

		async emitPageRequest() {
			this.$emit('get-all-reported-items', this.sortBy, this.sortOrder, this.requestPage, this.requestPageSize);
		},

	    routingToUserDetail(id) {
	      this.$router.push({ name: 'UserDetail', params: { userId: id.toString() }})
	    },
	    routingToProductDetail(id) {
	      this.$router.push({ name: 'ProductDetail', params: { productId: id.toString() }})
	    },
	    routingToBidDetail(id) {
	      this.$router.push({ name: 'BidDetail', params: { bidId: id.toString() }})
	    },
	    routingToAuctionDetail(id) {
	      this.$router.push({ name: 'AuctionDetail', params: { auctionId: id.toString() }})
	    },
	    routingToCategoryDetail(id) {
	      this.$router.push({ name: 'CategoryDetail', params: { categoryId: id.toString() }})
	    },
	    routingToProductCategoryDetail(id) {
	      this.$router.push({ name: 'ProductCategoryDetail', params: { productCategoryId: id.toString() }})
	    },
	    routingToFeedbackDetail(id) {
	      this.$router.push({ name: 'FeedbackDetail', params: { feedbackId: id.toString() }})
	    },
	    routingToWatchlistDetail(id) {
	      this.$router.push({ name: 'WatchlistDetail', params: { watchlistId: id.toString() }})
	    },
	    routingToTransactionDetail(id) {
	      this.$router.push({ name: 'TransactionDetail', params: { transactionId: id.toString() }})
	    },
	    routingToPaymentDetail(id) {
	      this.$router.push({ name: 'PaymentDetail', params: { paymentId: id.toString() }})
	    },
	    routingToAddressDetail(id) {
	      this.$router.push({ name: 'AddressDetail', params: { addressId: id.toString() }})
	    },
	    routingToMessageDetail(id) {
	      this.$router.push({ name: 'MessageDetail', params: { messageId: id.toString() }})
	    },
	    routingToNotificationDetail(id) {
	      this.$router.push({ name: 'NotificationDetail', params: { notificationId: id.toString() }})
	    },
	    routingToReportedItemDetail(id) {
	      this.$router.push({ name: 'ReportedItemDetail', params: { reportedItemId: id.toString() }})
	    },
	    routingToDiscountDetail(id) {
	      this.$router.push({ name: 'DiscountDetail', params: { discountId: id.toString() }})
	    },
	    routingToReviewDetail(id) {
	      this.$router.push({ name: 'ReviewDetail', params: { reviewId: id.toString() }})
	    },
	    routingToAdministratorDetail(id) {
	      this.$router.push({ name: 'AdministratorDetail', params: { administratorId: id.toString() }})
	    },
	    routingToSubscriptionDetail(id) {
	      this.$router.push({ name: 'SubscriptionDetail', params: { subscriptionId: id.toString() }})
	    },
	    routingToInquiryDetail(id) {
	      this.$router.push({ name: 'InquiryDetail', params: { inquiryId: id.toString() }})
	    },
    
		async handleAddSubmitted() {
	      this.modalReportedItems = false;
	
	      const currentDate = new Date().getTime();
	      this.reportedItemToAdd.created = currentDate;
	
	      const jsonData = JSON.stringify(this.reportedItemToAdd);
	      console.log(jsonData);
	      
	      const res = await ReportedItemService.addReportedItem(jsonData);
	
	      if (res.status === 200) {
	        this.$notify({
	          component: NotificationTemplate,
	          icon: "tim-icons icon-bell-55",
	          type: "success",
	          timeout: 3000,
	        });
	      }
		},
	},
	computed: {
	    columnsBound() {
	      return buildColumnsBound(this.columns, this.sortBy, this.sortOrder);
	    }
	},
	mounted() {
	  	this.initializeColumns();
	    this.renderReportedItemsTable();
	}
};
</script>

<style>
.modal-dialog {
  margin-top: -300px;
}
.ant-table-row  {
	text-align: center;
}
.ant-table-thead th span {
	text-align: center;
	width: 100%
}
.ant-table-fixed td span {
    text-align: center;
}

.table-title {
	font-size: 1.75rem;
	font-weight: bold;
	font-style: italic;
	color: rgb(52, 152, 219); 
	text-align: left;
	padding: 0px 15px;
}

.reportedItem-link {
	color: #11ba81;
}

</style>
