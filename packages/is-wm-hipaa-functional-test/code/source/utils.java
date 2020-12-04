

// -----( IS Java Code Template v1.2
// -----( CREATED: 2014-09-18 14:20:23 IST
// -----( ON-HOST: VMMVADIVEL14.eur.ad.sag

import com.wm.data.*;
import com.wm.util.Values;
import com.wm.app.b2b.server.Service;
import com.wm.app.b2b.server.ServiceException;
// --- <<IS-START-IMPORTS>> ---
import java.io.*;
import java.util.*;
import java.text.*;
import com.wm.lang.ns.NSName;
import com.softwareag.estd.hipaa.common.utils.HIPAAXMLUtils;
import util.*;
// --- <<IS-END-IMPORTS>> ---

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



	public static final void compareXMLReportContents (IData pipeline)
        throws ServiceException
	{
		// --- <<IS-START(compareXMLReportContents)>> ---
		// @sigtype java 3.5
		// [i] field:0:required XEngineReportXML
		// [i] field:0:required HIPAA90ReportXML
		// [o] field:0:required result
		String XEngineReport = ValuesEmulator.getString(pipeline, "XEngineReportXML");
		String hipaa90Report = ValuesEmulator.getString(pipeline, "HIPAA90ReportXML");
		try {
			boolean result = ReportAnalyzer.compareReports(XEngineReport, hipaa90Report);
			ValuesEmulator.put(pipeline, "result", result);
		} catch (Exception e) {
			throw new ServiceException(e);
		}
		// --- <<IS-END>> ---

                
	}



	public static final void compareXMLReportFiles (IData pipeline)
        throws ServiceException
	{
		// --- <<IS-START(compareXMLReportFiles)>> ---
		// @sigtype java 3.5
		// [i] field:0:required XEngineReportFilePath
		// [i] field:0:required Hipaa90ReportPath
		// [o] field:0:required result
		String xEngineReportFile = ValuesEmulator.getString(pipeline, "XEngineReportFilePath");
		String hipaa90ReportPath = ValuesEmulator.getString(pipeline, "Hipaa90ReportPath");
		try {
		
		String xEngineReport = HIPAAXMLUtils.readFromFile(xEngineReportFile);
		String hipaaReport = HIPAAXMLUtils.readFromFile(hipaa90ReportPath);
		boolean result = ReportAnalyzer.compareReports(xEngineReport, hipaaReport);
		ValuesEmulator.put(pipeline, "result", result); 
		}catch(Exception ex) {  
			throw new ServiceException(ex); 
		}
			
		// --- <<IS-END>> ---

                
	}



	public static final void createFolder (IData pipeline)
        throws ServiceException
	{
		// --- <<IS-START(createFolder)>> ---
		// @sigtype java 3.5
		// [i] field:0:required filePath
		// [i] field:0:required folderName
		// [o] field:0:required newFilePath
		String filePath = (String)ValuesEmulator.get(pipeline, "filePath");
		String folderName = (String)ValuesEmulator.get(pipeline, "folderName");
		
		String folderAdded = filePath+"\\"+folderName;
		
		System.out.println(folderName);
		
		File folder = new File(folderAdded);
		
		//File folder = new File(folderName);
		folder.mkdirs();
		
		ValuesEmulator.put(pipeline, "newFilePath", folderAdded);
			
		// --- <<IS-END>> ---

                
	}



	public static final void getFileName (IData pipeline)
        throws ServiceException
	{
		// --- <<IS-START(getFileName)>> ---
		// @sigtype java 3.5
		// [i] field:0:required fullFilePath
		// [i] field:0:required delim
		// [o] field:0:required fileNameValue
		// [o] field:0:required path
		  /*** This service takes input of a string and a delimiter and returns the tokens **/
		String inString = (String)ValuesEmulator.get(pipeline, "fullFilePath");
		String delim = (String)ValuesEmulator.get(pipeline, "delim");
		
		int startIndex = inString.lastIndexOf(delim);
		int endIndex = inString.lastIndexOf(".");
		
		String substring = inString.substring(startIndex+1, endIndex);
		
		String filePath = inString.substring(0, startIndex);
		ValuesEmulator.put(pipeline, "fileNameValue", substring);
		
		ValuesEmulator.put(pipeline, "path", filePath);
		
		System.out.println(filePath);
		
		//System.out.println(inString);
		//System.out.println(delim);
		
		//String[] tokensList = inString.split(delim);
		
		//ValuesEmulator.put(pipeline, "tokens", tokensList);
		
		//System.out.println(tokensList);	
		/*for (int i=0; i<tokensList.length; i++){
			System.out.println(tokensList[i]);		
		}*/
		
		/*StringTokenizer st = new StringTokenizer(inString,delim);
		String tokenslst[] = new String[st.countTokens()];
		for (int i=0; i<st.countTokens(); i++){
			tokenslst[i] = st.nextToken();
		}
		ValuesEmulator.put(pipeline, "tokens", tokenslst);	*/
		// --- <<IS-END>> ---

                
	}



	public static final void getNoOfErrorsFromReportFileName (IData pipeline)
        throws ServiceException
	{
		// --- <<IS-START(getNoOfErrorsFromReportFileName)>> ---
		// @sigtype java 3.5
		// [i] field:0:required fileName
		// [o] field:0:required errors
		String fileName = ValuesEmulator.getString(pipeline,"fileName");
		String separator = "_";
		try{
		int lastIndex = fileName.lastIndexOf(separator);	
		String NoE = fileName.substring(lastIndex+1);
		ValuesEmulator.put(pipeline, "errors", NoE);
		} catch (Exception e){
			throw new ServiceException(e);
		}
		// --- <<IS-END>> ---

                
	}



	public static final void listFiles (IData pipeline)
        throws ServiceException
	{
		// --- <<IS-START(listFiles)>> ---
		// @sigtype java 3.5
		// [i] field:0:required fromFolder
		// [i] field:0:optional fileType
		// [o] field:1:required fileNames
		/****** This service takes inputs - fromFolder (folder/dir from where the files are to be listed)
		*   				  - fileType (file type to search for)
		*  and lists all the files of the type queried in the output - fileNames array in the pipeline
		*
		******/
		
		String fromFolder = (String)ValuesEmulator.get(pipeline, "fromFolder");
		String ftype = (String)ValuesEmulator.get(pipeline, "fileType");
		String fileType = null;
		
		//Verify fileType input if present
		if ( ftype.equals(null))
		  { fileType = "all"; }
		else
		  { fileType = ftype; }
		
		IData fl = IDataFactory.create();
		IDataCursor icursor = pipeline.getCursor();
		
		  File folder = new  File (fromFolder);
		  File[] lof = folder.listFiles(new java.io.FileFilter() {
			public boolean 	accept(File pathname) {
				return pathname.isFile();
			}});
		
		  int len = lof.length;
		  String[] allfilenames = new String[len];
		  for (int i = 0; i < len; i++) {
		        allfilenames[i] = lof[i].toString();
			//System.out.println(allfilenames[i]);
		  }
		
		if ( fileType.equals("all")){
			 IDataUtil.put(icursor,"fileNames",allfilenames);
		      }
		else { //Particular file type
		     ArrayList filenames1 = new ArrayList();
		    for (int i=0; i < allfilenames.length; i++)
		    { 
		     if(allfilenames[i].endsWith(fileType))
			{ filenames1.add(allfilenames[i]); }
		    }
		    
		    int size = filenames1.size();
		    String[] filenames = new String[size];
		    for (int i=0; i < size; i++)
		    {filenames[i] = (String)filenames1.get(i);}
		 
		    IDataUtil.put(icursor,"fileNames",filenames);
		   }
		// --- <<IS-END>> ---

                
	}



	public static final void moveFile (IData pipeline)
        throws ServiceException
	{
		// --- <<IS-START(moveFile)>> ---
		// @sigtype java 3.5
		// [i] field:0:required fromFile
		// [i] field:0:required toFolder
		/** This service takes inputs - fromFile [the file to move] & 
		*			      - toFolder [the folder/dir to move to]
		*   and creates the toFolder if not exists and moves the input file there
		*   Give full path of the input fromFile and full path of the toFolder as input
		**/
		final int BUFFER_SIZE = 262144; 
		boolean overwrite = false; 
		
		//Input file name
		String fromFile = (String)ValuesEmulator.get(pipeline, "fromFile");
		String toFolder = (String)ValuesEmulator.get(pipeline, "toFolder");
		
		//Create the new directory - toFolder if not exists already
		try{
		    if(!(new File(toFolder).exists())){ boolean status = new File(toFolder).mkdir();}
		    }catch( Exception e){ e.printStackTrace(); }
		
		//File objects from & to
		File from = new File(fromFile);
		String toFile = toFolder + "/" + from.getName(); 
		File to = new File(toFile);
		
		try{
		if (to.exists()){
		      if (overwrite){
		        if (!to.delete()){
		          throw new IOException(
		            MessageFormat.format(
		              "Cannot delete file : ",
		              (Object[])new String[] {
		                to.toString()
		              }
		            )
		          );
		        }
		      } else {
		        throw new IOException(
		          MessageFormat.format(
		            "Cannot overwrite file : ",
		            (Object[])new String[] {
		              to.toString()
		            }
		          )
		        );
		      }
		    }
		
		    if (from.renameTo(to)) return;
		
		    InputStream in = null;
		    OutputStream out = null;
		    try {
		      in = new FileInputStream(from);
		      out = new FileOutputStream(to);
		    
		      byte[] buffer = new byte[BUFFER_SIZE];
		      int read;
		      while((read = in.read(buffer)) != -1)
		      {
		       out.write(buffer, 0, read);
		      }
		      in.close();
		      in = null;
		      out.flush();
		      out.close();
		      out = null;
		      if (!from.delete()){
		        throw new IOException(
		          MessageFormat.format(
		            "Cannot delete file : ",
		            (Object[])new String[] {
		              from.toString()
		            }
		          )
		        );
		
		      }
		    } finally {
		      if (in != null){
		        in.close();
		        in = null;
		      }
		      if (out != null){
		        out.flush();
		        out.close();
		        out = null;
		      }
		    }
		}catch( Exception e){
			e.printStackTrace();
		     }
		// --- <<IS-END>> ---

                
	}



	public static final void writeToFile (IData pipeline)
        throws ServiceException
	{
		// --- <<IS-START(writeToFile)>> ---
		// @sigtype java 3.5
		// [i] field:0:required fileName
		// [i] field:0:optional usrdata
		// [i] object:0:optional bytesIn
		// [o] field:0:optional errorStatus
		 
		
		String fn = ValuesEmulator.getString(pipeline, "fileName");
		String ud = ValuesEmulator.getString(pipeline, "usrdata");
		byte[] by = (byte[]) ValuesEmulator.get(pipeline, "bytesIn");
		
		if (fn == null || (ud == null && by == null))
			return;
		
		try {
			if (ud != null)
				by = ud.getBytes("UTF8");
		
			// replace / or \ with appropriate file separator
			String realName = fn.replace('\\', File.separatorChar);
			realName = realName.replace('/', File.separatorChar);
		
			FileOutputStream f = new FileOutputStream(realName);
			for (int i = 0; i < by.length; i++) {
				f.write(by[i]);
			}
			f.close();
		
		} catch (IOException ioe) {
		
			IDataCursor pipelineCursor = pipeline.getCursor();
			IDataUtil.put(pipelineCursor, "errorStatus", ioe
					.getLocalizedMessage());
			pipelineCursor.destroy();
		}
		
			
		// --- <<IS-END>> ---

                
	}
}

