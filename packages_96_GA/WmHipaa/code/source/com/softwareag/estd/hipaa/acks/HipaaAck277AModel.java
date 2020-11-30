package com.softwareag.estd.hipaa.acks;

import java.util.ArrayList;
import java.util.HashMap;
/**
 * model class to store all extracted information from request to generate 277A response
 * @author VIHE
 *
 */
public class HipaaAck277AModel {

	private ArrayList<HashMap<String,String>> listOf2000DSegmentLoop;
	private ArrayList<String> listOf2000CSegmentLoop;
	private String totalClaimStr;
	private String nm1_40;
	private String nm1_41;
	private String noOfClaimSegment;
	private String hipaaFieldBht03;
	public HipaaAck277AModel(ArrayList<HashMap<String, String>> listOf2000DSegmentLoop,
			ArrayList<String> listOf2000CSegmentLoop, String totalClaimStr, String nm1_40, String nm1_41,
			String noOfClaimSegment,String hipaaFieldBht03) {
		super();
		this.listOf2000DSegmentLoop = listOf2000DSegmentLoop;
		this.listOf2000CSegmentLoop = listOf2000CSegmentLoop;
		this.totalClaimStr = totalClaimStr;
		this.nm1_40 = nm1_40;
		this.nm1_41 = nm1_41;
		this.noOfClaimSegment = noOfClaimSegment;
		this.hipaaFieldBht03=hipaaFieldBht03;
	}
	
	public HipaaAck277AModel() {
		super();
	}

	public String getHipaaFieldBht03() {
		return hipaaFieldBht03;
	}

	public ArrayList<HashMap<String, String>> getListOf2000DSegmentLoop() {
		return listOf2000DSegmentLoop;
	}

	public ArrayList<String> getListOf2000CSegmentLoop() {
		return listOf2000CSegmentLoop;
	}

	public String getTotalClaimStr() {
		return totalClaimStr;
	}

	public String getNm1_40() {
		return nm1_40;
	}

	public String getNm1_41() {
		return nm1_41;
	}

	public String getNoOfClaimSegment() {
		return noOfClaimSegment;
	}

	
	
}
