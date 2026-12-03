package com.key_stones.DTO;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Data
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SiteDTO {
	
	/*
	 * 
	 * 
	 *   "id": 1,
  "siteName": "jcs",
  "lanNo": 1,
  "buildingName": "jcs techno",
  "buildingNo": 1,
  "floorNo": 1,
  "roomNo": 1,
  "cityName": "Kolkata",
  "stateName": "West Bengal",
  "landMark": "Solt lack sector 5",
  "countryName": "India",
  "zipCode": 743211,
  "customerId": 1
	 */
	
//	private Long id;
	
	
	private String building_name;
	private Long building_no;
	private String city_name;
	private String country_name;
	private Long floor_no;
	private Long lan_no;
	private String land_mark;
	private Long room_no;
	private String site_name;
	private String state_name;
	private Long zip_code;
	private Long customer_id;
	


}

