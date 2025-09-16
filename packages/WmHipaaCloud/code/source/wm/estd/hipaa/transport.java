package wm.estd.hipaa;

import com.webmethods.estd.hipaa.caching.HIPAAXSDCacheManager;
import com.webmethods.estd.hipaa.common.HIPAAConstants;
import com.webmethods.estd.hipaa.common.utils.HIPAAUtils;
import com.webmethods.estd.hipaa.config.HipaaConfig;
import com.webmethods.estd.hipaa.core.doctype.HipaaDocType;
import com.webmethods.estd.hipaa.core.services.CoreServicesFactory;
import com.webmethods.estd.hipaa.logging.LoggerFactory;
import com.webmethods.estd.hipaa.validation.tpa.TPAHandler;
import com.webmethods.estd.hipaa.validation.tpa.TPAInterchangeInfo;
import com.webmethods.estd.hipaa.validation.tpa.TPATransactionInfo;
import com.wm.app.b2b.client.Context;
import com.wm.app.b2b.server.Service;
import com.wm.app.b2b.server.ServiceException;
import com.wm.app.tn.db.BizDocAttributeStore;
import com.wm.app.tn.doc.BizDocAttribute;
import com.wm.app.tn.doc.FFDocType;
import com.wm.app.tn.route.RoutingRule;
import com.wm.data.IData;
import com.wm.data.IDataFactory;
import com.wm.data.ISMemDataImpl;
//-----( IS Java Code Template v1.2
import com.wm.data.ValuesEmulator;
import com.wm.lang.ns.NSName;
import com.wm.util.Values;

//--- <<IS-START-IMPORTS>> ---
//--- <<IS-END-IMPORTS>> ---
public class transport
{
	
	public static void init(IData pipeline) throws ServiceException
	{
		// --- <<IS-START(init)>> ---
		// @subtype unknown
		// @sigtype java 3.5
		IData categories = IDataFactory.create();
		try {
			Service.doInvoke("wm.tn.doctype","getCategories",categories);
			IData category = (IData) ValuesEmulator.get(categories, "categories");
			String HIPPAType = ValuesEmulator.getString(category, "HIPAA");
			if (HIPPAType == null) {
				IData HipaaCategory = IDataFactory.create(new Object[][] {
			        { "displayName", "HIPAA" }, 
			        { "className", HipaaDocType.class.getName() } });
				Service.doInvoke("wm.tn.doctype", "registerCategory", HipaaCategory);
			}
			HIPAAUtils.addTA1DocType();
			HIPAAUtils.loadXsdSchemaInMemory();
			CoreServicesFactory.getTnServices().installDocTypes();
			HipaaConfig.reloadProperties(HIPAAConstants.CONFIGURATION_FILE_PATH);
		} catch (Exception e) {
			LoggerFactory.getGeneralLogger().logError(1000, HIPAAUtils.getStackTraceMessage(e));
			
		}
	}
}
