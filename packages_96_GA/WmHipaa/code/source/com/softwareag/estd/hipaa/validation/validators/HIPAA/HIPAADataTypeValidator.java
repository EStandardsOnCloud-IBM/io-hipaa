package com.softwareag.estd.hipaa.validation.validators.HIPAA;

import com.softwareag.estd.hipaa.exception.HipaaException;
import com.softwareag.estd.hipaa.validation.data.HIPAASTDInfo;
import com.softwareag.estd.hipaa.validation.data.HIPAAXSDValidationInfo;
import com.softwareag.estd.hipaa.validation.error.HipaaError;
import com.softwareag.estd.hipaa.validation.validators.HIPAA.utils.DataTypeValidationHelper;
import com.wm.data.IData;

public class HIPAADataTypeValidator implements HIPAAFieldValidator
{

	@Override
	public HipaaError validate(String data,
			HIPAAXSDValidationInfo validationInfo)
	{
		String dataType = getDataType(validationInfo);
		return validateDataType(data, dataType, validationInfo);

	}

	private String getDataType(HIPAAXSDValidationInfo validationInfo)
	{
		HIPAASTDInfo stdInfo = validationInfo.getStdInfo();
		if (stdInfo == null || stdInfo.getDataType() == null)
		{
			throw new HipaaException(
					"Something went wrong with our understanding of the schema node. "
							+ "Modify the code to handle null values for DataType for validation info "
							+ validationInfo.getSchemaNode());
		}

		return stdInfo.getDataType();
	}

	private HipaaError validateDataType(String data, String dataType,
			HIPAAXSDValidationInfo validationInfo)
	{
		//TODO Check how to implement Binary data.
		DataTypeValidationHelper helper = new DataTypeValidationHelper();
		HipaaError error = helper.validate(dataType, data, validationInfo);
		if (error != null)
		{
			error.setErrorFieldData(data);
		}
		return error;
	}

	@Override
	public HipaaError validate(String data, IData[] datas,
			HIPAAXSDValidationInfo validationInfo) {
		// TODO Auto-generated method stub
		return null;
	}
}
