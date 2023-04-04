package com.softwareag.estd.hipaa.core.doctype;

import java.io.File;
import java.util.Vector;

import com.wm.app.b2b.server.Package;
import com.wm.app.b2b.server.ns.Namespace;
import com.wm.data.IData;
import com.wm.lang.ns.NSField;
import com.wm.lang.ns.NSInterface;
import com.wm.lang.ns.NSNode;
import com.wm.lang.ns.NSRecord;
import com.wm.lang.ns.NSSchema;
import com.wm.util.Name;

public class DocTypeUtils {
	
	private static final char SPACE = ' ';

	private static final char COLON = ':';

	private static final String NS = "ns";
	
	private static final String NS_SEPERATOR = ".";

	private static final String HIPAA_SCHEMA = "HIPAASchema";

	private static final String WM_HIPAA_CLOUD = "WmHipaaCloud";

	private static final String schema = "schema_";
	
	private static final String DT = "DT";
	
	private static Vector<DocType> docTypes = new Vector<>(15);
	
	public static void loadDocTypes() {
		
		if (docTypes.size() > 0)
			return;
		
		String hipaaSchemaPath = getSchemaDirPath();
		File hipaaSchemaDir = new File(hipaaSchemaPath);
		if (hipaaSchemaDir.exists() && hipaaSchemaDir.isDirectory()) {
			String interfaceString = "";
			readDocTypesInDir(hipaaSchemaDir, interfaceString);
		}
	}
	
	public static IData[] getDocTypesAsIData() {
		DocTypeUtils.loadDocTypes();
		IData[] docTypeIDataArray = new IData[docTypes.size()];
		for (int i = 0; i < docTypes.size(); i++) {
			docTypeIDataArray[i] = docTypes.get(i).toIData();
		}
		return docTypeIDataArray;
	}
	
	private static void readDocTypesInDir(File hipaaSchemaDir, String interfaceString) {

		if (hipaaSchemaDir.isDirectory()) {
			
			if (!interfaceString.isEmpty()) {
				interfaceString += NS_SEPERATOR;
			}
			
			interfaceString += hipaaSchemaDir.getName();

			File[] files = hipaaSchemaDir.listFiles();

			for (File file : files) {
				readDocTypesInDir(file, interfaceString);
			}

			NSNode node = Namespace.current().getNode(interfaceString);

			if (node == null || !(node instanceof NSInterface))
				return;

			readSchemaInterface((NSInterface) node);
		}
	}


	private static void readSchemaInterface(NSInterface node) {
		
		NSNode[] nodes = node.getNodes();
		
		if (nodes == null || nodes.length < 2)
			return;

		NSNode docTypeNode = null;
		NSNode schemaNode = null;
		
		for (NSNode nsNode : nodes) {

			if (nsNode == null)
				continue;

			if (schemaNode != null && docTypeNode != null)
				break;

			if (nsNode instanceof NSRecord) {
				String nsName = nsNode.getNSName().getNodeName().toString();
				if (nsName.startsWith("T") && nsName.endsWith(DT)) {
					docTypeNode = nsNode;
				}
			} else if (nsNode instanceof NSSchema) {
				String nsName = nsNode.getNSName().getNodeName().toString();
				if (nsName.startsWith(schema) && nsName.endsWith(DT)) {
					schemaNode = nsNode;
				}
			}
		}

		if (schemaNode != null && docTypeNode != null)
			addDocType((NSRecord) docTypeNode);
	}

	private static void addDocType(NSRecord docTypeNode) {
		
		if (docTypeNode.getActualFieldCount() == 0)
			return;
		
		String namespace = docTypeNode.getNSName().getFullName();
		String docTypeName = docTypeNode.getNSName().getNodeName().toString();
		String description = readDescFromXmlNs(docTypeNode);
		
		DocType docType = new DocType(docTypeName, description, namespace);
		
		docTypes.add(docType);
	}

	private static String readDescFromXmlNs(NSRecord docTypeNode) {
		String desc = docTypeNode.getName();
		NSField rootField = docTypeNode.getField(0);
		Name xmlNs = rootField.getXmlNamespace();
		if (xmlNs != null) {
			String xmlNamespace = xmlNs.toString(); // urn:x12:schemas:005:010:837Q2A2:HealthCareClaim
			int colonIndex = xmlNamespace.lastIndexOf(DocTypeUtils.COLON);
			if (colonIndex > -1) {
				desc = xmlNamespace.substring(colonIndex + 1);
				
				// Convert HealthCareClaim to Health Care Claim
				char[] chars = desc.toCharArray();
				StringBuilder descTemp = new StringBuilder(desc);
				for (int i = 0; i < chars.length; i++) {
					if ( i != 0 && i != chars.length && Character.isUpperCase(chars[i])) {
						descTemp.insert(i, DocTypeUtils.SPACE);
					}
				}
				desc = descTemp.toString(); 
			}
		}
		return desc;
	}

	private static String getSchemaDirPath() {
		String pkgDir = new Package(DocTypeUtils.WM_HIPAA_CLOUD).getPackageDir().getAbsolutePath();
		String schemaPathInPkg = File.separator + DocTypeUtils.NS + File.separator + DocTypeUtils.HIPAA_SCHEMA;
		return pkgDir + schemaPathInPkg;
	}

}
