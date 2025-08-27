import http from "../http-common"; 

class ReportedItemService {
  getAllReportedItems(searchDTO) {
    console.log(searchDTO)
    return this.getRequest(`/reportedItem/reportedItems`, searchDTO);
  }
 

  get(reportedItemId) {
    return this.getRequest(`/reportedItem/${reportedItemId}`, null);
  }

  findByField(matchData) {
    return this.getRequest(`/reportedItem?field=${matchData}`, null);
  }

  addReportedItem(data) {
    return http.post("/reportedItem/addReportedItem", data);
  }

  update(data) {
  	return http.post("/reportedItem/updateReportedItem", data);
  }
  
  uploadImage(data,reportedItemId) {
  	return http.postForm("/reportedItem/uploadImage/"+reportedItemId, data);
  }




	postRequest(url, data) {
		return http.post(url, data);
      };

	getRequest(url, params) {
        return http.get(url, {
        	params: params
        });
    };

}

export default new ReportedItemService();
