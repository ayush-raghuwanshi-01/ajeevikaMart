package com.mapit.sup.controller;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.channels.Channels;
import java.nio.channels.ReadableByteChannel;
import java.nio.channels.WritableByteChannel;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.security.web.DefaultRedirectStrategy;
import org.springframework.security.web.RedirectStrategy;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.mapit.sup.bean.DemographyBean;
import com.mapit.sup.bean.DemographyTypeBean;
import com.mapit.sup.bean.DepartmentBean;
import com.mapit.sup.bean.SubDepartmentBean;
import com.mapit.sup.constants.Constants;
import com.mapit.sup.service.CommonService;
import com.mapit.sup.service.DashBordService;
import com.mapit.sup.service.SchoolMasterService;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;


@RestController
@RequestMapping(value = { "/ws/*"})
public class DashbordWebServiceController {
	
	private RedirectStrategy redirectStrategy = new DefaultRedirectStrategy();
	
	public static final Logger logger = LoggerFactory.getLogger(ForgotPasswordController.class);
	
	@Autowired
	DashBordService dashBordService;
	
	@Autowired
	CommonService commonService;
	
	@Autowired
	SchoolMasterService schoolMasterService;
	
	@Value("${document.root}")
	private String documentsPath;
	
	/*
	 * @RequestMapping(value = {"/getSulmSHG"}, method = RequestMethod.GET, produces
	 * = MediaType.APPLICATION_JSON_VALUE) public @ResponseBody List<Map<String,
	 * String>> getAllSupplier(@RequestParam String tokenId, HttpServletRequest
	 * request) { if(null != tokenId) { if(StringUtils.equals(tokenId,
	 * Constants.TOKEN_ID)) { return dashBordService.getSulmSHG(); }else {
	 * 
	 * return null;
	 * 
	 * } } return null; }
	 */

	/*
	 * @RequestMapping(value = {"/getSchool"}, method = RequestMethod.GET, produces
	 * = MediaType.APPLICATION_JSON_VALUE) public @ResponseBody List<Map<String,
	 * String>> getSchool(@RequestParam String tokenId,@RequestParam(value =
	 * "sessionId", required=false) String sessionId, HttpServletRequest request) {
	 * if(null != tokenId) { if(StringUtils.equals(tokenId, Constants.TOKEN_ID)) {
	 * 
	 * if(org.apache.commons.lang3.StringUtils.isNotBlank(sessionId)) {
	 * 
	 * } else { sessionId = schoolMasterService.fetchDefaultSessionId(); }
	 * 
	 * return dashBordService.getSchool(sessionId); }else {
	 * 
	 * return null;
	 * 
	 * } } return null; }
	 */
	
	
	@RequestMapping(value = {"/getDepartmentUsers"}, method = RequestMethod.GET, produces = MediaType.APPLICATION_JSON_VALUE)
	public @ResponseBody List<Map<String, String>>  getDepartmentUsers(@RequestParam String tokenId, HttpServletRequest request)		 {
		 if(null != tokenId) {
              if(StringUtils.equals(tokenId, Constants.TOKEN_ID)) {
                    return dashBordService.getDepartmentUsers();
              }else {

                  return null;

              }
          }
          return null;
	 }
	
		/*
		 * @RequestMapping(value = {"/getSchoolClassDetails"}, method =
		 * RequestMethod.GET, produces = MediaType.APPLICATION_JSON_VALUE)
		 * public @ResponseBody List<Map<String, String>>
		 * getSchoolClassDetails(@RequestParam String tokenId, @RequestParam(value =
		 * "sessionId", required=false) String sessionId, HttpServletRequest request) {
		 * if(null != tokenId) { if(StringUtils.equals(tokenId, Constants.TOKEN_ID)) {
		 * 
		 * 
		 * if(org.apache.commons.lang3.StringUtils.isNotBlank(sessionId)) {
		 * 
		 * } else { sessionId = schoolMasterService.fetchDefaultSessionId(); }
		 * 
		 * return dashBordService.getSchoolClassDetails(sessionId); }else {
		 * 
		 * return null;
		 * 
		 * } } return null; }
		 */
	
	@RequestMapping(value = {"/getSrlmSHG"}, method = RequestMethod.GET, produces = MediaType.APPLICATION_JSON_VALUE)
	public @ResponseBody List<Map<String, String>>  getSrlmSHG(@RequestParam String tokenId, HttpServletRequest request)		 {
		 if(null != tokenId) {
              if(StringUtils.equals(tokenId, Constants.TOKEN_ID)) {
                    return dashBordService.getSrlmSHG();
              }else {

                  return null;

              }
          }
          return null;
	 }
//***********************removing WCDSHG reference*****************************************************	
/*	@RequestMapping(value = {"/getWCDSHG"}, method = RequestMethod.GET, produces = MediaType.APPLICATION_JSON_VALUE)
	public @ResponseBody List<Map<String, String>>  getWCDSHG(@RequestParam String tokenId, HttpServletRequest request)		 {
		 if(null != tokenId) {
              if(StringUtils.equals(tokenId, Constants.TOKEN_ID)) {
                    return dashBordService.getWCDSHG();
              }else {

                  return null;

              }
          }
          return null;
	 } */
//*****************************************************************************************************
		/*
		 * @RequestMapping(value = {"/getUniformOrder"}, method = RequestMethod.GET,
		 * produces = MediaType.APPLICATION_JSON_VALUE) public @ResponseBody
		 * List<Map<String, String>> getUniformOrder(@RequestParam String
		 * tokenId, @RequestParam(value = "sessionId", required=false) String sessionId,
		 * HttpServletRequest request) { if(null != tokenId) {
		 * if(StringUtils.equals(tokenId, Constants.TOKEN_ID)) {
		 * 
		 * if(org.apache.commons.lang3.StringUtils.isNotBlank(sessionId)) {
		 * 
		 * } else { sessionId = schoolMasterService.fetchDefaultSessionId(); }
		 * 
		 * return dashBordService.getUniformOrder(sessionId); }else {
		 * 
		 * return null;
		 * 
		 * } } return null; }
		 */
	
	@RequestMapping(value = {"/getDemography"}, method = RequestMethod.GET, produces = MediaType.APPLICATION_JSON_VALUE)
	public @ResponseBody List<DemographyBean>  getDemography(@RequestParam String tokenId, HttpServletRequest request)		 {
		 if(null != tokenId) {
              if(StringUtils.equals(tokenId, Constants.TOKEN_ID)) {
                    return dashBordService.getDemography();
              }else {

                  return null;

              }
          }
          return null;
	 }
	
	@RequestMapping(value = {"/getDemographyType"}, method = RequestMethod.GET, produces = MediaType.APPLICATION_JSON_VALUE)
	public @ResponseBody List<DemographyTypeBean>  getDemographyType(@RequestParam String tokenId, HttpServletRequest request)		 {
		 if(null != tokenId) {
              if(StringUtils.equals(tokenId, Constants.TOKEN_ID)) {
                    return dashBordService.getDemographyType();
              }else {

                  return null;

              }
          }
          return null;
	 }
	
	@RequestMapping(value = {"/getDepatment"}, method = RequestMethod.GET, produces = MediaType.APPLICATION_JSON_VALUE)
	public @ResponseBody List<DepartmentBean> getDepatment(@RequestParam String tokenId, HttpServletRequest request)		 {
		 if(null != tokenId) {
              if(StringUtils.equals(tokenId, Constants.TOKEN_ID)) {
                    return dashBordService.getDepatment();
              }else {

                  return null;

              }
          }
          return null;
	 }
	
	@RequestMapping(value = {"/getSubDepartment"}, method = RequestMethod.GET, produces = MediaType.APPLICATION_JSON_VALUE)
	public @ResponseBody List<SubDepartmentBean> getSubDepartment(@RequestParam String tokenId, HttpServletRequest request)		 {
		 if(null != tokenId) {
              if(StringUtils.equals(tokenId, Constants.TOKEN_ID)) {
                    return dashBordService.getSubDepartment();
              }else {

                  return null;

              }
          }
          return null;
	 }
	
		/*
		 * @RequestMapping(value = {"/generateReport"}, method = RequestMethod.GET,
		 * produces = MediaType.APPLICATION_JSON_VALUE) public String
		 * generateReport(@RequestParam String tokenId, HttpServletRequest request) {
		 * 
		 * if(null != tokenId) { if(StringUtils.equals(tokenId, Constants.TOKEN_ID)) {
		 * String fromDate = request.getParameter("tillDate"); Long dateIndex =1L; try {
		 * dateIndex = Long.parseLong(request.getParameter("dateIndex")); }catch
		 * (Exception e) { }
		 * 
		 * // System.out.println("Index value"+dateIndex);
		 * 
		 * dateIndex =(dateIndex!=null && dateIndex>=0 && dateIndex<=50)?dateIndex:20;
		 * SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd"); Date dateNow
		 * = new Date(); fromDate = ("".equals(fromDate) || null ==
		 * fromDate)?formatter.format(dateNow):fromDate; return
		 * dashBordService.generateMatrixReport(dateIndex); }else { return null; } }
		 * return null; }
		 */
	 
	 
	 @RequestMapping(value = {"/updateCache"}, method = RequestMethod.GET, produces = MediaType.APPLICATION_JSON_VALUE)
	  public String  updateCache(@RequestParam String tokenId, HttpServletRequest request) {

		 if(null != tokenId) {
             if(StringUtils.equals(tokenId, Constants.TOKEN_ID)) {
            	 commonService.updateCache();
             }else {
                 return null;
             }
         }
         return "Processed";
    }
	 
		@RequestMapping(value = "/downloadDocs/{name}/{type}", method = RequestMethod.GET)
		public void downloadInspectionDocument(@PathVariable String name,@PathVariable String type, HttpServletRequest request,
				HttpServletResponse response) throws Exception {
					
			//String fileName = signedFilePath + File.separator + docsPath+File.separator+name+"."+type;
			Path path =Paths.get(documentsPath);//Paths.get(documentRootPath+signedDocPath); 
			String fileName = path.toString() + Constants.SLASH + name+"."+type;
			
			
			if (fileName != null) {
				File file = new File(fileName);
				try
				{
				InputStream is = new FileInputStream(file);
				
				// MIME type of the file
				if("mp4".equals(type))
				response.setContentType("application/mp4");
				else
				response.setContentType("application/octet-stream");
				// Response header
				response.setHeader("Content-Disposition", "attachment; filename=\"" + file.getName() + "\"");
				// Read from the file and write into the response
				OutputStream os = response.getOutputStream();
				byte[] buffer = new byte[1024];
				int len;
				while ((len = is.read(buffer)) != -1) {
					os.write(buffer, 0, len);
				}
				os.flush();
				os.close();
				is.close();
				}catch(Exception e) {
					logger.error("Error in downloadInspectionReport in  download errror message = "+e);
					redirectStrategy.sendRedirect(request, response, "/404");
				}
			}
		}
		
		@RequestMapping(value = "/downloadReport/{name}/{session}/{type}", method = RequestMethod.GET)
		public void downloadReport(@PathVariable String name,@PathVariable String session,@PathVariable String type, HttpServletRequest request,	HttpServletResponse response) throws Exception {
	        response.setContentType("text/csv");
	        String colSeprater = null;
	        File file = null;
	        String headerKey = "Content-Disposition";
	        
	        List<String> selectColumnsList=new ArrayList<>();
	        
	        String dndTitle="District Name,No of School(Total),No. of Students (Total),No. of  Order Placed,No. of Students(Order Placed),No. of Uniform " + 
	        		"(Order Placed),% Progress (Order Placed ),"
					+ "No. of Students -Order Placed-SULM,No. of Students Order Placed-SRLM,No. of Students Order Placed-WCD, Orders Placed (Total Amount), Total Fund Released,% Percentage Fund Released ,Amount Released (SRLM),"
					+ "Amount Released(SULM),Amount Released (WCD)";
	        String columnName = "district,school_total,total_students,school_total_order_2020,order_placed_student,order_placed_uniform,order_placed_student,order_percentage," + 
	        		"order_placed_student_sulm,order_placed_student_srlm,order_placed_student_wcd,order_created_total_amt,order_amount_released_,fund_release_percentage," + 
	        		"sulm_advance_payment_issued_total_amt,srlm_advance_payment_issued_total_amt,wcd_advance_payment_issued_total_amt";
	        String[] selectColumnsArr = dndTitle.trim().split(",");	
	        selectColumnsList = Arrays.asList(selectColumnsArr);	
			String SelectSql = "(SELECT " + 
					"district," + 
					"COALESCE(SUM(school_total), 0) AS school_total," + 
					"COALESCE(SUM(boys+girls), 0) AS total_students," + 
					"COALESCE(SUM(school_total_order_2020), 0) AS school_total_order_2020," + 
					"ROUND(COALESCE(SUM((sulm_work_order_created_total_qty+srlm_work_order_created_total_qty+wcd_work_order_created_total_qty))) / 2 ,0) AS order_placed_student, " + 
					"COALESCE(SUM((sulm_work_order_created_total_qty+srlm_work_order_created_total_qty+wcd_work_order_created_total_qty)))  AS order_placed_uniform, " + 
					"COALESCE(ROUND(ROUND(COALESCE(SUM((sulm_work_order_created_total_qty+srlm_work_order_created_total_qty+wcd_work_order_created_total_qty))) / 2 ,0)/SUM(boys+girls) * 100,2),0) AS order_percentage," + 
					"ROUND(COALESCE(SUM(sulm_work_order_created_total_qty)/2, 0),0) AS order_placed_student_sulm," + 
					"ROUND(COALESCE(SUM(srlm_work_order_created_total_qty)/2, 0),0) AS order_placed_student_srlm, " + 
					"ROUND(COALESCE(SUM(wcd_work_order_created_total_qty)/2, 0),0) AS order_placed_student_wcd, " + 
					"COALESCE(SUM(sulm_work_order_created_total_amt+srlm_work_order_created_total_amt+wcd_work_order_created_total_amt), 0) AS order_created_total_amt, " + 
					"COALESCE(SUM(sulm_advance_payment_issued_total_amt+srlm_advance_payment_issued_total_amt+wcd_advance_payment_issued_total_amt+sulm_intermediate_payment_issued_total_amt+srlm_intermediate_payment_issued_total_amt+wcd_intermediate_payment_issued_total_amt+sulm_final_payment_issued_total_amt+srlm_final_payment_issued_total_amt+wcd_final_payment_issued_total_amt), 0) AS order_amount_released_, " + 
					"COALESCE(ROUND(SUM(sulm_advance_payment_issued_total_amt+srlm_advance_payment_issued_total_amt+wcd_advance_payment_issued_total_amt+sulm_intermediate_payment_issued_total_amt+srlm_intermediate_payment_issued_total_amt+wcd_intermediate_payment_issued_total_amt+sulm_final_payment_issued_total_amt+srlm_final_payment_issued_total_amt+wcd_final_payment_issued_total_amt)" + 
					"/SUM(sulm_work_order_created_total_amt+srlm_work_order_created_total_amt+wcd_work_order_created_total_amt) * 100,2),0) AS fund_release_percentage," + 
					"COALESCE(SUM(sulm_advance_payment_issued_total_amt+sulm_intermediate_payment_issued_total_amt+sulm_final_payment_issued_total_amt), 0) AS sulm_advance_payment_issued_total_amt, " + 
					"COALESCE(SUM(srlm_advance_payment_issued_total_amt+srlm_intermediate_payment_issued_total_amt+srlm_final_payment_issued_total_amt), 0) AS srlm_advance_payment_issued_total_amt, " + 
					"COALESCE(SUM(wcd_advance_payment_issued_total_amt+wcd_intermediate_payment_issued_total_amt+wcd_final_payment_issued_total_amt), 0) AS wcd_advance_payment_issued_total_amt" + 
					" FROM report_general_counts AS A WHERE 1  AND session_id = "+session+" AND A.state_demography_id = 1 " + 
					" GROUP BY district_demography_id ORDER BY district DESC )\r\n" + 
					" UNION " + 
					" ( " + 
					" SELECT 'Total' AS district, " + 
					"COALESCE(SUM(school_total), 0) AS school_total, " + 
					"COALESCE(SUM(boys+girls), 0) AS total_students, " + 
					"COALESCE(SUM(school_total_order_2020), 0) AS school_total_order_2020, " + 
					"ROUND(COALESCE(SUM((sulm_work_order_created_total_qty+srlm_work_order_created_total_qty+wcd_work_order_created_total_qty))) / 2 ,0) AS order_placed_student, " + 
					"COALESCE(SUM((sulm_work_order_created_total_qty+srlm_work_order_created_total_qty+wcd_work_order_created_total_qty)))  AS order_placed_uniform, " + 
					"COALESCE(ROUND(SUM(school_total_order_2020)/SUM(school_total) * 100,2),0) AS order_percentage, " + 
					"ROUND(COALESCE(SUM(sulm_work_order_created_total_qty)/2, 0),0) AS order_placed_student_sulm, " + 
					"ROUND(COALESCE(SUM(srlm_work_order_created_total_qty)/2, 0),0) AS order_placed_student_srlm, " + 
					"ROUND(COALESCE(SUM(wcd_work_order_created_total_qty)/2, 0),0) AS order_placed_student_wcd, " + 
					"COALESCE(SUM(sulm_work_order_created_total_amt+srlm_work_order_created_total_amt+wcd_work_order_created_total_amt), 0) AS order_created_total_amt, " + 
					"COALESCE(SUM(sulm_advance_payment_issued_total_amt+srlm_advance_payment_issued_total_amt+wcd_advance_payment_issued_total_amt+sulm_intermediate_payment_issued_total_amt+srlm_intermediate_payment_issued_total_amt+wcd_intermediate_payment_issued_total_amt+sulm_final_payment_issued_total_amt+srlm_final_payment_issued_total_amt+wcd_final_payment_issued_total_amt), 0) AS order_amount_released_, " + 
					"COALESCE(ROUND(SUM(sulm_advance_payment_issued_total_amt+srlm_advance_payment_issued_total_amt+wcd_advance_payment_issued_total_amt+sulm_intermediate_payment_issued_total_amt+srlm_intermediate_payment_issued_total_amt+wcd_intermediate_payment_issued_total_amt+sulm_final_payment_issued_total_amt+srlm_final_payment_issued_total_amt+wcd_final_payment_issued_total_amt) " + 
					"/SUM(sulm_work_order_created_total_amt+srlm_work_order_created_total_amt+wcd_work_order_created_total_amt) * 100,2),0) AS fund_release_percentage," + 
					"COALESCE(SUM(sulm_advance_payment_issued_total_amt+sulm_intermediate_payment_issued_total_amt+sulm_final_payment_issued_total_amt), 0) AS sulm_advance_payment_issued_total_amt, " + 
					"COALESCE(SUM(srlm_advance_payment_issued_total_amt+srlm_intermediate_payment_issued_total_amt+srlm_final_payment_issued_total_amt), 0) AS srlm_advance_payment_issued_total_amt, " + 
					"COALESCE(SUM(wcd_advance_payment_issued_total_amt+wcd_intermediate_payment_issued_total_amt+wcd_final_payment_issued_total_amt), 0) AS wcd_advance_payment_issued_total_amt " + 
					" FROM report_general_counts AS A WHERE 1 AND session_id = "+session+" AND A.state_demography_id = 1 " + 
					" ) " ;
	        List<Map<String, String>> detailLogList = dashBordService.getData(null,SelectSql,columnName); 
			FileWriter writer;
			DateFormat df = new SimpleDateFormat("yyyyMMdd");
			String fileName = "report" +name+ "_"+ "_" + df.format(new Date()) + ".csv";
			fileName = fileName.replace(" ", "_");
			file = new File(fileName);
			writer = new FileWriter(file);
		
	        for (String col : selectColumnsList) {
					writer.append(col);
					writer.append(",");
				}
				
				writer.append('\n');
//				if(colSeprater ==null || colSeprater.trim().equals("")) {
//					colSeprater=",";
//				}        
			
			if(detailLogList != null)
				for (int i = 0; i < detailLogList.size(); i++) {
					Iterator it = detailLogList.get(i).entrySet().iterator();
				    while (it.hasNext()) {
				        Map.Entry pairs = (Map.Entry)it.next();
				        System.out.println(pairs.getKey() + " = " + pairs.getValue());
				        writer.append('"');
				        writer.append( (CharSequence) pairs.getValue());
				        writer.append('"');
				        if(it.hasNext())
						writer.append(',');
				    }
				    
				    writer.append('\n');
				}		
			 String headerValue = "attachment; filename="+fileName;
		        response.setHeader(headerKey, headerValue); 
		        writer.close();
			InputStream is = new FileInputStream(fileName);
			OutputStream os = response.getOutputStream();
			byte[] buffer = new byte[1024];
			int len;
			while ((len = is.read(buffer)) != -1) {
				os.write(buffer, 0, len);
			}
			os.flush();
			os.close();
			is.close(); 
	    } 
		
		private long stream(InputStream input, OutputStream output) throws IOException {

		    try (ReadableByteChannel inputChannel = Channels.newChannel(input); WritableByteChannel outputChannel = Channels.newChannel(output)) {
		        ByteBuffer buffer = ByteBuffer.allocate(10240);
		        long size = 0;

		        while (inputChannel.read(buffer) != -1) {
		            buffer.flip();
		            size += outputChannel.write(buffer);
		            buffer.clear();
		        }
		        return size;
		    }
		}
}
