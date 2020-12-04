package com.softwareag.estd.hipaa;

import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

import com.softwareag.estd.hipaa.common.utils.HIPAAXMLUtils;
import com.softwareag.estd.hipaa.message.HIPAAEnvelopeWrapper;
import com.softwareag.estd.hipaa.message.HIPAAGroupWrapper;
import com.softwareag.estd.hipaa.message.HIPAAMessageWrapper;
import com.softwareag.estd.hipaa.message.HIPAATransactionWrapper;

public class TestHIPAAMessageWrapper extends HIPAABaseTest {
	
	public void testSingleEnvWrapper() throws Exception{
		String message = HIPAAXMLUtils.readFromFile(WrapperMsgDir + "singleEnv");
		HIPAAMessageWrapper wrapper = new HIPAAMessageWrapper(message);
		assertEquals(message, wrapper.getHipaaMessage());
		assertEquals(1,wrapper.getEnvelopeWrappers().size());
		List<HIPAAGroupWrapper> groupWrappers = wrapper.getEnvelopeWrappers().iterator().next().getGroupWrappers();
		assertEquals(1,groupWrappers.size());
		List<HIPAATransactionWrapper> hipaaTransactionWrappers = groupWrappers.iterator().next().getHipaaTransactionWrappers();
		assertEquals(1, hipaaTransactionWrappers.size());
	}
	
	public void testSingleEnvMultiGroupWrapper() throws Exception{
		String message = HIPAAXMLUtils.readFromFile(WrapperMsgDir + "singleEnvMultiGroup");
		HIPAAMessageWrapper wrapper = new HIPAAMessageWrapper(message);
		assertEquals(message, wrapper.getHipaaMessage());
		assertEquals(1,wrapper.getEnvelopeWrappers().size());
		List<HIPAAGroupWrapper> groupWrappers = wrapper.getEnvelopeWrappers().iterator().next().getGroupWrappers();
		assertEquals(2,groupWrappers.size());
		List<HIPAATransactionWrapper> hipaaTransactionWrappers = groupWrappers.iterator().next().getHipaaTransactionWrappers();
		assertEquals(1, hipaaTransactionWrappers.size());
	}
	
	public void testSingleEnvGroupMultiTransWrapper() throws Exception{
		String message = HIPAAXMLUtils.readFromFile(WrapperMsgDir + "singleEnvGroupMultiTran");
		HIPAAMessageWrapper wrapper = new HIPAAMessageWrapper(message);
		assertEquals(message, wrapper.getHipaaMessage());
		assertEquals(1,wrapper.getEnvelopeWrappers().size());
		HIPAAEnvelopeWrapper envelope = wrapper.getEnvelopeWrappers().iterator().next();
		List<HIPAAGroupWrapper> groupWrappers = envelope.getGroupWrappers();
		assertEquals(1,groupWrappers.size());
		HIPAAGroupWrapper group = groupWrappers.iterator().next();
		List<HIPAATransactionWrapper> hipaaTransactionWrappers = group.getHipaaTransactionWrappers();
		assertEquals(2, hipaaTransactionWrappers.size());
		Iterator<HIPAATransactionWrapper> iterator = hipaaTransactionWrappers.iterator();
		HIPAATransactionWrapper tran1 = iterator.next();
		HIPAATransactionWrapper tran2 = iterator.next();
		assertEquals("20",tran1.getSe_Segment().getNoOfSegments_SE01());
		assertEquals("21",tran2.getSe_Segment().getNoOfSegments_SE01());
	}
	
	public void testSingleEnvMultiGroupMultiTransWrapper() throws Exception{
		String message = HIPAAXMLUtils.readFromFile(WrapperMsgDir + "singleEnvMultiGroupMultiTran.txt");
		HIPAAMessageWrapper wrapper = new HIPAAMessageWrapper(message);
		assertEquals(message, wrapper.getHipaaMessage());
		assertEquals(1,wrapper.getEnvelopeWrappers().size());
		HIPAAEnvelopeWrapper envelope = wrapper.getEnvelopeWrappers().iterator().next();
		List<HIPAAGroupWrapper> groupWrappers = envelope.getGroupWrappers();
		assertEquals(2,groupWrappers.size());
		HIPAAGroupWrapper group = groupWrappers.iterator().next();
		List<HIPAATransactionWrapper> hipaaTransactionWrappers = group.getHipaaTransactionWrappers();
		assertEquals(3, hipaaTransactionWrappers.size());
		Iterator<HIPAATransactionWrapper> iterator = hipaaTransactionWrappers.iterator();
		HIPAATransactionWrapper tran1 = iterator.next();
		HIPAATransactionWrapper tran2 = iterator.next();
		HIPAATransactionWrapper tran3 = iterator.next();
		assertEquals("20",tran1.getSe_Segment().getNoOfSegments_SE01());
		assertEquals("21",tran2.getSe_Segment().getNoOfSegments_SE01());
		assertEquals("22",tran3.getSe_Segment().getNoOfSegments_SE01());
	}

	public void testMultiEnvWrapper() throws Exception{
		String message = HIPAAXMLUtils.readFromFile(WrapperMsgDir + "multiEnv");
		HIPAAMessageWrapper wrapper = new HIPAAMessageWrapper(message);
		assertEquals(message, wrapper.getHipaaMessage());
		List<HIPAAEnvelopeWrapper> envelopeWrappers = wrapper.getEnvelopeWrappers();
		assertEquals(2,envelopeWrappers.size());
		Iterator<HIPAAEnvelopeWrapper> iterator = envelopeWrappers.iterator();
		String iesCtrl = iterator.next().getIeaSegment().getIEA02ControlNumber();
		assertEquals("000000002", iesCtrl);
		iesCtrl = iterator.next().getIeaSegment().getIEA02ControlNumber();
		assertEquals("000000005", iesCtrl);
		HIPAAEnvelopeWrapper envelope = wrapper.getEnvelopeWrappers().iterator().next();
		compareEnv(envelope);
		envelope = wrapper.getEnvelopeWrappers().iterator().next();
		compareEnv(envelope);
	}
	
	public void testMultiEnvWrapperDifferntDelimiters() throws Exception{
		String message = HIPAAXMLUtils.readFromFile(WrapperMsgDir + "multiEnv");
		HIPAAMessageWrapper wrapper = new HIPAAMessageWrapper(message);
		assertEquals(message, wrapper.getHipaaMessage());
		List<HIPAAEnvelopeWrapper> envelopeWrappers = wrapper.getEnvelopeWrappers();
		assertEquals(2,envelopeWrappers.size());
		Iterator<HIPAAEnvelopeWrapper> iterator = envelopeWrappers.iterator();
		String iesCtrl = iterator.next().getIeaSegment().getIEA02ControlNumber();
		assertEquals("000000002", iesCtrl);
		iesCtrl = iterator.next().getIeaSegment().getIEA02ControlNumber();
		assertEquals("000000005", iesCtrl);
		HIPAAEnvelopeWrapper envelope = wrapper.getEnvelopeWrappers().iterator().next();
		compareEnv(envelope);
		envelope = wrapper.getEnvelopeWrappers().iterator().next();
		compareEnv(envelope);
	}

	private void compareEnv(HIPAAEnvelopeWrapper envelope) {
		List<HIPAAGroupWrapper> groupWrappers = envelope.getGroupWrappers();
		assertEquals(1,groupWrappers.size());
		List<HIPAATransactionWrapper> hipaaTransactionWrappers = groupWrappers.iterator().next().getHipaaTransactionWrappers();
		assertEquals(1, hipaaTransactionWrappers.size());
	}
	
	

}
