package com.key_stones.entity;

import java.util.Optional;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name="site_details")
@Data
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Site {
	
	
/*
 * 
 * 	private Long id;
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
 */
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Long id;
	@Column(name="building_name")
	private String building_name;
	@Column(name="building_no")
	private Long buildingNo;
	
	@Column(name="city_name")
	private String cityName;
	@Column(name="country_name")
	private String countryName;
	@Column(name="floor_no")
	private Long floorNo;
	@Column(name="lan_no")
	private Long lanNo;
	@Column(name="land_mark")
	private String landMark;
	@Column(name="room_no")
	private Long roomNo;
	@Column(name="site_name")
	private String siteName;
	@Column(name="state_name")
	private String stateName;
	@Column(name="zip_code")
	private Long zipCode;
	
	@ManyToOne(fetch=FetchType.LAZY)
	@JoinColumn(name="customer_id")
	private Customer customer;



	
	

}
