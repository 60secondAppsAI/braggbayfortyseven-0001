import http from "../http-common"; 

class InquiryService {
  getAllInquirys(searchDTO) {
    console.log(searchDTO)
    return this.getRequest(`/inquiry/inquirys`, searchDTO);
  }
 

  get(inquiryId) {
    return this.getRequest(`/inquiry/${inquiryId}`, null);
  }

  findByField(matchData) {
    return this.getRequest(`/inquiry?field=${matchData}`, null);
  }

  addInquiry(data) {
    return http.post("/inquiry/addInquiry", data);
  }

  update(data) {
  	return http.post("/inquiry/updateInquiry", data);
  }
  
  uploadImage(data,inquiryId) {
  	return http.postForm("/inquiry/uploadImage/"+inquiryId, data);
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

export default new InquiryService();
