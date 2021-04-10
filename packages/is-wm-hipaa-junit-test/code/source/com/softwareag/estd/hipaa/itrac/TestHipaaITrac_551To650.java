package com.softwareag.estd.hipaa.itrac;

import com.softwareag.estd.hipaa.HIPAABaseTest;
import com.softwareag.estd.hipaa.common.HIPAAConstants;
import com.softwareag.estd.hipaa.common.HipaaService;
import com.softwareag.estd.hipaa.mocks.HipaaConfigMock;
import com.softwareag.estd.hipaa.report.HIPAAReportProcessor;
import com.softwareag.estd.hipaa.validation.error.HipaaError;
import com.softwareag.estd.hipaa.validation.info.*;
import com.wm.data.IData;
import com.wm.data.IDataFactory;
import com.wm.data.ValuesEmulator;

import java.util.Iterator;
import java.util.Set;

public class TestHipaaITrac_551To650 extends HIPAABaseTest {

    String itracWMH554 = "./com/softwareag/estd/hipaa/itrac/20200701_125120858_837_111111155.DEID.X12";
    public void test_itracWMH554() throws Exception {
        HipaaConfigMock.setValue(HIPAAConstants.ROUNDOFF_PATTERN_KEY, null);
        IData validateOutput = IDataFactory.create();
        HipaaService.getInstance().validate(getMessage(itracWMH554),null,validateOutput);
        String xmlReport = ValuesEmulator.getString(validateOutput, "XML_Report");
        System.out.println(xmlReport);
        HIPAAMessageValidationInfo validationInfo = HIPAAReportProcessor.getValidationInfo(xmlReport);
        assertEquals(15, validationInfo.getTotalNumberOfErrors());

        HIPAAInterchangeValidationInfo interchangeValidationInfo = validationInfo.getInterchangeInfoList().iterator().next();
        HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
        Iterator<HIPAATransactionValidationInfo> transactionValidationInfoItr = groupValidationInfo.getTransactionInfoList().iterator();
        HIPAATransactionValidationInfo transactionValidationInfo = transactionValidationInfoItr.next();
        Iterator<HIPAASegmentValidationInfo> segmentValidationInfoItr = transactionValidationInfo.getSegmentInfoList().iterator();
        HIPAASegmentValidationInfo segmentValidationInfo = segmentValidationInfoItr.next();
        HIPAADataElementValidationInfo dataElementInfo = segmentValidationInfo.getDataElementInfoList().iterator().next();
        Set<HipaaError> errors = dataElementInfo.getErrors();
        assertEquals(1, errors.size());
        HipaaError error = errors.iterator().next();
        assertEquals("ERROR_INVALID_US_ZIPPLUS4_CODE", error.getErrorCode());
        assertEquals("The data 17111 is not in valid format. The expected format for US zip code consists of 9 digit.", error.getErrorMsg());
        assertEquals("N4*Centerville*MO*17111~", error.getHipaaData());
        assertEquals("17111", error.getErrorFieldData());
        assertEquals("N4_BillingProviderCityStateZIPCode_2010AA%%N403__BillingProviderPostalZoneOrZIPCode", error.getSegmentName());
        assertEquals("2", error.getSnipLevel());
        assertEquals("03", error.getPosition());
        
        segmentValidationInfoItr.next();
        segmentValidationInfoItr.next();
        segmentValidationInfo = segmentValidationInfoItr.next();
        dataElementInfo = segmentValidationInfo.getDataElementInfoList().iterator().next();
        errors = dataElementInfo.getErrors();
        assertEquals(1, errors.size());
        error = errors.iterator().next();
        assertEquals("ERROR_INVALID_US_ZIPPLUS4_CODE", error.getErrorCode());
        assertEquals("The data 17111 is not in valid format. The expected format for US zip code consists of 9 digit.", error.getErrorMsg());
        assertEquals("N4*Centerville*MO*17111~", error.getHipaaData());
        assertEquals("17111", error.getErrorFieldData());
        assertEquals("N4_ServiceFacilityLocationCityStateZIPCode_2310C%%N403__LaboratoryOrFacilityPostalZoneOrZIPCode", error.getSegmentName());
        assertEquals("2", error.getSnipLevel());
        assertEquals("03", error.getPosition());

        // Verifying 999
        String[]  ia = (String[])ValuesEmulator.get(validateOutput, "999");
        String iaSegments = ia[0].substring(ia[0].indexOf("ST*"),ia[0].indexOf("GE*"));
        assertEquals("ST*999*0001*005010X231A1~AK1*HC*21765*005010X222A1~AK2*837*000021765*005010X222A1~IK3*N4*10*2010*8~IK4*3*116*I12*17111~IK3*N4*16*2010*8~IK4*3*116*I12*171111234~IK3*N4*20*2010*8~IK4*3*116*I12*171111234~IK3*N4*28*2310*8~CTX*CLM01:A37YH556~IK4*3*116*I12*17111~IK3*N4*37*2010*8~IK4*3*116*I12*171111234~IK3*N4*43*2010*8~IK4*3*116*I12*171111234~IK3*N4*47*2010*8~IK4*3*116*I12*171111234~IK3*N4*55*2310*8~CTX*CLM01:A37YH556~IK4*3*116*I12*171111234~IK3*AMT*56*2320*8~CTX*CLM01:A37YH556~IK4*2*782*I12*0~IK3*N4*61*2330*8~CTX*CLM01:A37YH556~IK4*3*116*I12*171111234~IK3*N4*71*2010*8~IK4*3*116*I12*171111234~IK3*N4*75*2010*8~IK4*3*116*I12*171111234~IK3*N4*83*2310*8~CTX*CLM01:A37YH556~IK4*3*116*I12*171111234~IK3*AMT*84*2320*8~CTX*CLM01:A37YH556~IK4*2*782*I12*0~IK3*N4*89*2330*8~CTX*CLM01:A37YH556~IK4*3*116*I12*171111234~IK5*R*I5~AK9*R*1*1*0~SE*43*0001~", iaSegments);
        HipaaConfigMock.setValue(HIPAAConstants.ROUNDOFF_PATTERN_KEY, null);
    }
    
    
    String itracWMH554_1 = "./com/softwareag/estd/hipaa/itrac/20200811_163536914_837_111111198.DEID.X12";
    public void test_itracWMH554_1() throws Exception {
        HipaaConfigMock.setValue(HIPAAConstants.ROUNDOFF_PATTERN_KEY, null);
        IData validateOutput = IDataFactory.create();
        HipaaService.getInstance().validate(getMessage(itracWMH554_1),null,validateOutput);
        String xmlReport = ValuesEmulator.getString(validateOutput, "XML_Report");
        System.out.println(xmlReport);
        HIPAAMessageValidationInfo validationInfo = HIPAAReportProcessor.getValidationInfo(xmlReport);
        assertEquals(6, validationInfo.getTotalNumberOfErrors());

        HIPAAInterchangeValidationInfo interchangeValidationInfo = validationInfo.getInterchangeInfoList().iterator().next();
        HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
        Iterator<HIPAATransactionValidationInfo> transactionValidationInfoItr = groupValidationInfo.getTransactionInfoList().iterator();
        HIPAATransactionValidationInfo transactionValidationInfo = transactionValidationInfoItr.next();
        Iterator<HIPAASegmentValidationInfo> segmentValidationInfoItr = transactionValidationInfo.getSegmentInfoList().iterator();
        segmentValidationInfoItr.next();segmentValidationInfoItr.next();
        HIPAASegmentValidationInfo segmentValidationInfo = segmentValidationInfoItr.next();
        HIPAADataElementValidationInfo dataElementInfo = segmentValidationInfo.getDataElementInfoList().iterator().next();
        Set<HipaaError> errors = dataElementInfo.getErrors();
        assertEquals(1, errors.size());
        HipaaError error = errors.iterator().next();
        assertEquals("ERROR_INVALID_US_ZIP_CODE", error.getErrorCode());
        assertEquals("The data 999505 is not in valid format. The expected format for zip code consists of either 5 digit or 9 digits.", error.getErrorMsg());
        assertEquals("N4*Centerville*MO*999505~", error.getHipaaData());
        assertEquals("999505", error.getErrorFieldData());
        assertEquals("N4_SubscriberCityStateZIPCode_2010BA%%N403__SubscriberPostalZoneOrZIPCode", error.getSegmentName());
        assertEquals("2", error.getSnipLevel());
        assertEquals("03", error.getPosition());
        
        segmentValidationInfoItr.next();
        segmentValidationInfo = segmentValidationInfoItr.next();
        dataElementInfo = segmentValidationInfo.getDataElementInfoList().iterator().next();
        errors = dataElementInfo.getErrors();
        assertEquals(1, errors.size());
        error = errors.iterator().next();
        assertEquals("ERROR_INVALID_US_ZIPPLUS4_CODE", error.getErrorCode());
        assertEquals("The data 99950 is not in valid format. The expected format for US zip code consists of 9 digit.", error.getErrorMsg());
        assertEquals("N4*Centerville*MO*99950~", error.getHipaaData());
        assertEquals("99950", error.getErrorFieldData());
        assertEquals("N4_ServiceFacilityLocationCityStateZIPCode_2420C%%N403__LaboratoryOrFacilityPostalZoneOrZIPCode", error.getSegmentName());
        assertEquals("2", error.getSnipLevel());
        assertEquals("03", error.getPosition());

        // Verifying 999
        String[]  ia = (String[])ValuesEmulator.get(validateOutput, "999");
        String iaSegments = ia[0].substring(ia[0].indexOf("ST*"),ia[0].indexOf("GE*"));
        assertEquals("ST*999*0001*005010X231A1~AK1*HC*201*005010X222A1~AK2*837*000002124*005010X222A1~IK3*N4*10*2010*8~IK4*3*116*I12*171111234~IK3*N4*14*2010*8~IK4*3*116*I12*171111234~IK3*N4*19*2010*8~IK4*3*116*I12*999505~IK4*3*116*I12*999505~IK3*N4*33*2310*8~CTX*CLM01:A37YH556~IK4*3*116*I12*171111234~IK3*N4*40*2420*8~CTX*CLM01:A37YH556~IK4*3*116*I12*99950~IK5*R*I5~AK9*R*1*1*0~SE*19*0001~", iaSegments);
        HipaaConfigMock.setValue(HIPAAConstants.ROUNDOFF_PATTERN_KEY, null);
    }
    
    String itracWMH554_2 = "./com/softwareag/estd/hipaa/itrac/itracWMH554_2.txt";
    public void test_itracWMH554_2() throws Exception {
        HipaaConfigMock.setValue(HIPAAConstants.ROUNDOFF_PATTERN_KEY, null);
        IData validateOutput = IDataFactory.create();
        HipaaService.getInstance().validate(getMessage(itracWMH554_2),null,validateOutput);
        String xmlReport = ValuesEmulator.getString(validateOutput, "XML_Report");
        System.out.println(xmlReport);
        HIPAAMessageValidationInfo validationInfo = HIPAAReportProcessor.getValidationInfo(xmlReport);
        assertEquals(7, validationInfo.getTotalNumberOfErrors());

        HIPAAInterchangeValidationInfo interchangeValidationInfo = validationInfo.getInterchangeInfoList().iterator().next();
        HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
        Iterator<HIPAATransactionValidationInfo> transactionValidationInfoItr = groupValidationInfo.getTransactionInfoList().iterator();
        HIPAATransactionValidationInfo transactionValidationInfo = transactionValidationInfoItr.next();
        Iterator<HIPAASegmentValidationInfo> segmentValidationInfoItr = transactionValidationInfo.getSegmentInfoList().iterator();
        
        HIPAASegmentValidationInfo segmentValidationInfo = segmentValidationInfoItr.next();
        HIPAADataElementValidationInfo dataElementInfo = segmentValidationInfo.getDataElementInfoList().iterator().next();
        Set<HipaaError> errors = dataElementInfo.getErrors();
        assertEquals(1, errors.size());
        HipaaError error = errors.iterator().next();
        assertEquals("ERROR_INVALID_CA_ZIP_CODE", error.getErrorCode());
        assertEquals("The data 171111234 is not in valid format. The expected format for Canada zip code consists of 6 characters excluding puntuations and blanks.", error.getErrorMsg());
        assertEquals("N4*Centerville*MO*171111234*CA~", error.getHipaaData());
        assertEquals("171111234", error.getErrorFieldData());
        assertEquals("N4_BillingProviderCityStateZIPCode_2010AA%%N403__BillingProviderPostalZoneOrZIPCode", error.getSegmentName());
        assertEquals("2", error.getSnipLevel());
        assertEquals("03", error.getPosition());
        
        segmentValidationInfoItr.next();
        segmentValidationInfo = segmentValidationInfoItr.next();
        dataElementInfo = segmentValidationInfo.getDataElementInfoList().iterator().next();
        errors = dataElementInfo.getErrors();
        assertEquals(1, errors.size());
        error = errors.iterator().next();
        assertEquals("ERROR_INVALID_US_ZIP_CODE", error.getErrorCode());
        assertEquals("The data 999505 is not in valid format. The expected format for zip code consists of either 5 digit or 9 digits.", error.getErrorMsg());
        assertEquals("N4*Centerville*MO*999505~", error.getHipaaData());
        assertEquals("999505", error.getErrorFieldData());
        assertEquals("N4_SubscriberCityStateZIPCode_2010BA%%N403__SubscriberPostalZoneOrZIPCode", error.getSegmentName());
        assertEquals("2", error.getSnipLevel());
        assertEquals("03", error.getPosition());
        
        segmentValidationInfoItr.next();
        segmentValidationInfo = segmentValidationInfoItr.next();
        dataElementInfo = segmentValidationInfo.getDataElementInfoList().iterator().next();
        errors = dataElementInfo.getErrors();
        assertEquals(1, errors.size());
        error = errors.iterator().next();
        assertEquals("ERROR_INVALID_US_ZIPPLUS4_CODE", error.getErrorCode());
        assertEquals("The data 99950 is not in valid format. The expected format for US zip code consists of 9 digit.", error.getErrorMsg());
        assertEquals("N4*Centerville*MO*99950~", error.getHipaaData());
        assertEquals("99950", error.getErrorFieldData());
        assertEquals("N4_ServiceFacilityLocationCityStateZIPCode_2420C%%N403__LaboratoryOrFacilityPostalZoneOrZIPCode", error.getSegmentName());
        assertEquals("2", error.getSnipLevel());
        assertEquals("03", error.getPosition());

        // Verifying 999
        String[]  ia = (String[])ValuesEmulator.get(validateOutput, "999");
        String iaSegments = ia[0].substring(ia[0].indexOf("ST*"),ia[0].indexOf("GE*"));
        assertEquals("ST*999*0001*005010X231A1~AK1*HC*201*005010X222A1~AK2*837*000002124*005010X222A1~IK3*N4*10*2010*8~IK4*3*116*I12*171111234~IK4*3*116*I12*171111234~IK3*N4*14*2010*8~IK4*3*116*I12*ABC123~IK3*N4*19*2010*8~IK4*3*116*I12*999505~IK4*3*116*I12*999505~IK3*N4*33*2310*8~CTX*CLM01:A37YH556~IK4*3*116*I12*171111234~IK3*N4*40*2420*8~CTX*CLM01:A37YH556~IK4*3*116*I12*99950~IK5*R*I5~AK9*R*1*1*0~SE*20*0001~", iaSegments);
        HipaaConfigMock.setValue(HIPAAConstants.ROUNDOFF_PATTERN_KEY, null);
    }
}
