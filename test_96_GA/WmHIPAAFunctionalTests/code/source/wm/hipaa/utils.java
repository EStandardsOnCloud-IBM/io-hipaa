package wm.hipaa;


// -----( IS Java Code Template v1.2
// -----( CREATED: 2014-09-18 14:20:23 IST
// -----( ON-HOST: VMMVADIVEL14.eur.ad.sag

import com.wm.app.b2b.client.Context;
import com.wm.app.b2b.server.ServiceException;
import com.wm.app.tn.doc.BizDocEnvelope;
import com.wm.data.IData;
import com.wm.data.ValuesEmulator;

public final class utils

{
	// ---( internal utility methods )---

	final static utils _instance = new utils();

	static utils _newInstance() { return new utils(); }

	static utils _cast(Object o) { return (utils)o; }

	// ---( server methods )---




	public static final void compareString (IData pipeline)
        throws ServiceException
	{
		// --- <<IS-START(compareString)>> ---
		// @sigtype java 3.5
		// [i] field:0:required string1
		// [i] field:0:required string2
		// [o] field:0:required result
		String str1 = ValuesEmulator.getString(pipeline,"string1");
		String str2 = ValuesEmulator.getString(pipeline,"string2");
		try{
		int result = str1.compareTo(str2);
		ValuesEmulator.put(pipeline, "result", result);
		} catch (Exception e){
			throw new ServiceException(e);
		}
		// --- <<IS-END>> ---        
	}

	public static final void compareString1 (IData pipeline)
	        throws ServiceException
		{
			// --- <<IS-START(compareString)>> ---
			// @sigtype java 3.5
			// [i] field:0:required string1
			// [i] field:0:required string2
			// [o] field:0:required result
			String str1 = ValuesEmulator.getString(pipeline,"string1");
			String str2 = ValuesEmulator.getString(pipeline,"string2");
			try{
			int result = str1.compareTo(str2);
			ValuesEmulator.put(pipeline, "result", result);
			} catch (Exception e){
				throw new ServiceException(e);
			}
			// --- <<IS-END>> ---        
		}
	
	public static final void queryTransaction (IData pipeline)
	        throws ServiceException
		{
		// --- <<IS-START(queryTransactions)>> ---
		// @subtype unknown
		// @sigtype java 3.5
		// [i] field:0:required server
		// [i] field:0:required query
		// [o] record:1:required results
		// [o] field:0:required resultCount

		String server = ValuesEmulator.getString(pipeline, "server");
		ValuesEmulator.put(pipeline, "disablePaging", "true");
		try {
			
			Context context = new Context();
			context.connect(server, "Administrator", "manage");
			System.out.println("Executing service wm.tn.query:documentQuery on server " + server);
			IData out = context.invoke("wm.tn.query", "documentQuery", pipeline);
			ValuesEmulator.put(pipeline, "resultCount", ValuesEmulator.getString(out, "resultCount"));
			ValuesEmulator.put(pipeline, "results", ValuesEmulator.get(out, "results"));
			ValuesEmulator.remove(pipeline, "disablePaging");

			context.disconnect();
		} catch (com.wm.app.b2b.client.ServiceException e) {

			throw new ServiceException(e);

		}

		// --- <<IS-END>> ---
  
		}

}

