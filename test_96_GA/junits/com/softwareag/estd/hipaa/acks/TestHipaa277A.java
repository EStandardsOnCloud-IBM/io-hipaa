package com.softwareag.estd.hipaa.acks;

import org.junit.Test;

import com.softwareag.estd.hipaa.common.HipaaService;
import com.softwareag.estd.hipaa.common.utils.HIPAAUtils;
import com.wm.data.IData;
import com.wm.data.IDataFactory;
import com.wm.data.ValuesEmulator;
import junit.framework.TestCase;
/**
 * Test cases for 277A resonse for 837 transaction claims are rejected based on validation errors in 837 
 * @author VIHE
 *
 */
public class TestHipaa277A extends TestCase
{
	private String hipaaFileCorrectData = "./com/softwareag/estd/hipaa/acks/5010_837x222A1-277Ack.txt";
	private String hipaaFileInvalidRecId = "./com/softwareag/estd/hipaa/acks/5010_837x222A1-277Ack_invalid_rec_id.txt";
	private String hipaaFileInvalidHL = "./com/softwareag/estd/hipaa/acks/5010_837x222A1-277Ack_invalid_HL_seg.txt";
	private String hipaaFileInvalidNm1Il = "./com/softwareag/estd/hipaa/acks/5010_837x222A1-277Ack_invalid_NM1_IL.txt";
	private String hipaaFileInvalidSbr = "./com/softwareag/estd/hipaa/acks/5010_837x222A1-277Ack_invalid_SBR.txt";
	private String hipaaFile834transaction = "./com/softwareag/estd/hipaa/validation/validate834/5010_834x220A1-valid-example-error.txt";
	private String hipaaFilevalidLooping = "./com/softwareag/estd/hipaa/acks/5010_837x222A1-277Ack_valid_2000D_Loop_repeat.txt";
	private String hipaaInvalidMessage = "./com/softwareag/estd/hipaa/acks/5010_837x222A1-277Ack_invalid_message.txt";
	private String hipaaInvalidotherSubscriber = "./com/softwareag/estd/hipaa/acks/5010_837x222A1-277Ack2_valid_other_subscriber.txt";
	/**
	 * valid message contains STC*A1 A1 in STC segment means claims are accepted
	 * @throws Exception
	 */
	@Test
	public void testGenerateValid277A() throws Exception 
	{
		String hipaaAck277A = validateMessageAndGetValidationInfo(hipaaFileCorrectData);
		boolean billingProvider = hipaaAck277A.contains("NM1*85*2*BEN KILDAR E SERVICE*****XX*1543210904~");
		boolean stcSegment = hipaaAck277A.contains("STC*A1:19:PR");
		assertEquals(billingProvider, true);
		assertEquals(stcSegment, true);
	}
	/**
	 * invalid rejected claims because of 837 transaction validation errors receiver NM1*41 has invalid info
	 * @throws Exception
	 */
	@Test
	public void testGenerateInValid277AwithOtherSubscriber() throws Exception 
	{
		String hipaaAck277A = validateMessageAndGetValidationInfo(hipaaInvalidotherSubscriber);
		boolean stcSegment = hipaaAck277A.contains("NM1*QC");
		boolean amtSegment = hipaaAck277A.contains("AMT*YU");
		boolean qtySegment = hipaaAck277A.contains("QTY*90");
		assertEquals(stcSegment, true);
		assertEquals(amtSegment, true);
		assertEquals(qtySegment, true);
	}
	/**
	 * negative test cases
	 * invalid rejected claims because of 837 transaction validation errors receiver NM1*41 has invalid info
	 * @throws Exception
	 */
	@Test
	public void testGenerateInValid277AInvalidReceiverId() throws Exception 
	{
		String hipaaAck277A = validateMessageAndGetValidationInfo(hipaaFileInvalidRecId);
		boolean stcSegment = hipaaAck277A.contains("STC*A3:153:41");
		boolean stcSegmentforApprovedClaim = hipaaAck277A.contains("STC*A1");
		boolean amtSegment = hipaaAck277A.contains("AMT*YY");
		boolean qtySegment = hipaaAck277A.contains("QTY*AA");
		assertEquals(stcSegment, true);
		assertEquals(amtSegment, true);
		assertEquals(qtySegment, true);
		assertEquals(stcSegmentforApprovedClaim, false);
	}
	/**negative test case 
	 * 277A response is generated only for 837 transactions input has missing GS Segment
	 * @throws Exception
	 */
	@Test
	public void testGenerate277AInvalidMessage() throws Exception 
	{
		String hipaaAck277A = validateMessageAndGetValidationInfo(hipaaInvalidMessage);
		assertEquals(hipaaAck277A, "");
	}
	/**negative test case 
	 * 277A response is generated only for 837 transactions input transaction is not 837 here
	 * @throws Exception
	 */
	@Test
	public void testGenerate277AonlyFor837() throws Exception 
	{
		String hipaaAck277A = validateMessageAndGetValidationInfo(hipaaFile834transaction);
		assertEquals(hipaaAck277A, "");
	}
	/**
	 * claims are rejected if HL segment value is invalid
	 * @throws Exception
	 */
	@Test
	public void testGenerateInValid277AInvalidHLSegment() throws Exception 
	{
		String hipaaAck277A = validateMessageAndGetValidationInfo(hipaaFileInvalidHL);
		boolean stcSegment1 = hipaaAck277A.contains("A3:21:85");
		boolean stcSegment2 = hipaaAck277A.contains("A3:21:HK");
		boolean stcSegment3 = hipaaAck277A.contains("A3:21:03");
		assertEquals(stcSegment1, true);
		assertEquals(stcSegment2, true);
		assertEquals(stcSegment3, true);
	}
	/**
	 * method to get 277A response from Hipaa Service 
	 * @param hipaaFile test file location this function validates 837 transaction and generates 277A response
	 * @return
	 * @throws Exception
	 */
	protected static String validateMessageAndGetValidationInfo(String hipaaFile) throws Exception 
	{
		IData validateOutput = IDataFactory.create();
		HipaaService.getInstance().validate(HIPAAUtils.getMessage(hipaaFile), null, validateOutput);
		String resp277A[] = ValuesEmulator.getStringArray(validateOutput, "277A");
		return resp277A.length > 0 ? resp277A[0]:"";
	}
	/**
	 * invalid SBR Segment in 837 transaction causes rejection of claim A3 in STC SEgment means rejected
	 * @throws Exception
	 */
	@Test
	public void testGenerateInValid277AInvalidSBR() throws Exception 
	{
		String hipaaAck277A = validateMessageAndGetValidationInfo(hipaaFileInvalidSbr);
		boolean stcSegment = hipaaAck277A.contains("STC*A3:480:HK");
		assertEquals(stcSegment, true);
	}
	
	/**
	 * 837 message validation will have errors so claim is rejected A3 claim, 153 invalid field and rejected HK subscriber
	 * @throws Exception
	 */
	@Test
	public void testGenerateInValid277AInvalidSubscriber() throws Exception 
	{
		String hipaaAck277A = validateMessageAndGetValidationInfo(hipaaFileInvalidNm1Il);
		boolean stcSegment = hipaaAck277A.contains("STC*A3:153:HK");
		assertEquals(stcSegment, true);
	}
	
	/**
	 * valid example for 2000D loop repeated 2 times
	 * @throws Exception
	 */
	@Test
	public void testGenerateValidloop2000D() throws Exception 
	{
		String hipaaAck277A = validateMessageAndGetValidationInfo(hipaaFilevalidLooping);
		String []segments = hipaaAck277A.split("~");
		int segmentCount = 0;
		for(String segment: segments){
			if(segment.contains("NM1*QC"))
				++segmentCount;
		}
		assertEquals(segmentCount, 2);
	}
}
