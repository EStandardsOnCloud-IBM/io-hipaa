package com.webmethods.estd.hipaa.core.doctype;

import java.io.File;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Vector;

import com.webmethods.estd.hipaa.exception.HipaaException;
import com.webmethods.estd.hipaa.logging.LoggerFactory;
import com.wm.app.b2b.server.Package;
import com.wm.app.b2b.server.ns.Namespace;
import com.wm.data.IData;
import com.wm.lang.ns.NSField;
import com.wm.lang.ns.NSInterface;
import com.wm.lang.ns.NSName;
import com.wm.lang.ns.NSNode;
import com.wm.lang.ns.NSRecord;
import com.wm.lang.ns.NSSchema;
import com.wm.util.Name;

public class DocTypeUtils {

	private static final String ISA = "ISA";

	private static final String GS = "GS";

	private static final String ST = "ST";

	private static final char SPACE = ' ';

	private static final char HYPHEN = '-';

	private static final char COLON = ':';

	private static final String NS = "ns";

	private static final String NS_SEPERATOR = ".";

	private static final String HIPAA_SCHEMA = "HIPAASchema";

	private static final String WM_HIPAA_CLOUD = "WmHipaaCloud";

	private static final String schema = "schema_";

	private static final String DT = "DT";

	private static final String DT_ENVELOPE = "DT_Envelope";

	private static Vector<DocType> docTypes = new Vector<>(15);

	private static Map<String, String> docTypeNameMap = new HashMap<String, String>(15);

	// Created this list from the hipaa doc
	static {
		docTypeNameMap.put("HIPAASchema.X12.V5010.HS.X279:T270DT_Envelope", "X12_5010_270_B1A1");
		docTypeNameMap.put("HIPAASchema.X12.V5010.HB.X279:T271DT_Envelope", "X12_5010_271_A1");
		docTypeNameMap.put("HIPAASchema.X12.V5010.HR.X212:T276DT_Envelope", "X12_5010_276_A1");
		docTypeNameMap.put("HIPAASchema.X12.V5010.HN.X212:T277DT_Envelope", "X12_5010_277_A1");
		docTypeNameMap.put("HIPAASchema.X12.V5010.CA.X214:T277B3DT_Envelope", "X12_5010_277_B3");
		docTypeNameMap.put("HIPAASchema.X12.V5010.HI.X217.Req:T278ReqDT_Envelope", "X12_5010_278_A1");
		docTypeNameMap.put("HIPAASchema.X12.V5010.HI.X217.Res:T278ResDT_Envelope", "X12_5010_278_A3");
		docTypeNameMap.put("HIPAASchema.X12.V5010.RA.X218:T820DT_Envelope", "X12_5010_820_A1");
		docTypeNameMap.put("HIPAASchema.X12.V5010.BE.X220:T834DT_Envelope", "X12_5010_834_A1A1");
		docTypeNameMap.put("HIPAASchema.X12.V5010.HP.X221:T835DT_Envelope", "X12_5010_835_W1A1");
		docTypeNameMap.put("HIPAASchema.X12.V5010.HC.X222:T837DT_Envelope_X222", "X12_5010_837_Q1A1");
		docTypeNameMap.put("HIPAASchema.X12.V5010.HC.X223:T837DT_Envelope_X223", "X12_5010_837_Q3A2");
		docTypeNameMap.put("HIPAASchema.X12.V5010.HC.X224:T837DT_Envelope_X224", "X12_5010_837_Q2A2");
		docTypeNameMap.put("HIPAASchema.X12.V5010.IA.X231:T999DT_Envelope", "X12_5010_999_A1");
	}

	public static void loadDocTypes() {

		if (docTypes.size() > 0)
			return;

		String hipaaSchemaPath = getSchemaDirPath();
		File hipaaSchemaDir = new File(hipaaSchemaPath);
		if (hipaaSchemaDir.exists() && hipaaSchemaDir.isDirectory()) {
			String interfaceString = "";
			readDocTypesInDir(hipaaSchemaDir, interfaceString);
		}
		sortDocTypes(docTypes);

		LoggerFactory.getGeneralLogger().logInfo(2018);
	}

	private static void sortDocTypes(Vector<DocType> docTypes) {
		if (docTypes.size() > 0) {
			Collections.sort(docTypes);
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

		if (nodes == null || nodes.length == 0)
			return;

		NSRecord docTypeNode = null;
		NSRecord docTypeEnvelopeNode = null;
		NSSchema schemaNode = null;
		boolean addDocType = false;

		for (NSNode nsNode : nodes) {

			if (nsNode == null)
				continue;

			if (nsNode instanceof NSRecord) {

				String nsName = nsNode.getNSName().getNodeName().toString();

				if (!nsName.startsWith("T"))
					continue;

				if (nsName.endsWith(DT)) {
					docTypeNode = (NSRecord) nsNode;
				} else if (nsName.contains(DT_ENVELOPE)) {
					docTypeEnvelopeNode = (NSRecord) nsNode;
				}

			} else if (nsNode instanceof NSSchema) {
				String nsName = nsNode.getNSName().getNodeName().toString();
				if (nsName.startsWith(schema) && nsName.endsWith(DT)) {
					schemaNode = (NSSchema) nsNode;
				}
			}

			if (schemaNode != null && docTypeNode != null && docTypeEnvelopeNode != null) {
				addDocType = true;
				break;
			}
		}

		if (addDocType) {
			addDocType(docTypeNode, docTypeEnvelopeNode);
		}
	}

	private static void addDocType(NSRecord docTypeNode, NSRecord docTypeEnvelopeNode) {

		if (docTypeNode.getActualFieldCount() == 0)
			return;

		NSName envelopeNodeNSName = docTypeEnvelopeNode.getNSName();
		String namespace = envelopeNodeNSName.getFullName();
		String envDocType = envelopeNodeNSName.getNodeName().toString();
		String docType = docTypeNode.getNSName().getFullName();
		String name = docTypeNameMap.get(namespace);
		String description = readDescFromDocType(docTypeEnvelopeNode);

		DocType doc = new DocType(name, description, envDocType, docType, namespace);

		docTypes.add(doc);
	}

	private static String readDescFromDocType(NSRecord docTypeNode) {

		String desc = null;

		NSField node = getNodeWithDocNs(docTypeNode);

		if (node == null) {
			return desc;
		}

		Name xmlNs = node.getXmlNamespace();

		if (xmlNs == null) {
			return desc;
		}

		String xmlNamespace = xmlNs.toString(); // urn:x12:schemas:005:010:837Q2A2:HealthCareClaim-Professional

		int colonIndex = xmlNamespace.lastIndexOf(DocTypeUtils.COLON);
		if (colonIndex == -1) {
			return desc;
		}

		desc = xmlNamespace.substring(colonIndex + 1);

		// Convert HealthCareClaim-Professional to Health Care Claim - Professional
		char[] chars = desc.toCharArray();
		StringBuilder descTemp = new StringBuilder();
		for (int i = 0; i < chars.length; i++) {
			char ch = chars[i];
			if (i != 0 && i != chars.length && (ch == DocTypeUtils.HYPHEN || Character.isUpperCase(ch))) {
				descTemp.append(DocTypeUtils.SPACE);
			}
			descTemp.append(ch);
		}

		return descTemp.toString();
	}

	private static NSField getNodeWithDocNs(NSRecord docTypeNode) {
		NSField ISANode = docTypeNode.getFieldByName(DocTypeUtils.ISA);
		if (ISANode instanceof NSRecord && ISANode != null) {
			NSField GSNode = ((NSRecord) ISANode).getFieldByName(DocTypeUtils.GS);
			if (GSNode instanceof NSRecord && GSNode != null) {
				return ((NSRecord) GSNode).getFieldByName(DocTypeUtils.ST);
			}
		}
		return null;
	}

	private static String getSchemaDirPath() {
		String pkgDir = new Package(DocTypeUtils.WM_HIPAA_CLOUD).getPackageDir().getAbsolutePath();
		String schemaPathInPkg = File.separator + DocTypeUtils.NS + File.separator + DocTypeUtils.HIPAA_SCHEMA;
		return pkgDir + schemaPathInPkg;
	}

	/**
	 * Convert cloud doctype name to hipaa doc namespace
	 * 
	 * i.e <tenantPath>:T837DT_Envelope_X222 --> HIPAASchema.X12.V5010.HS.X222:T837DT
	 * 
	 * @param envDocTypeName
	 * @return Schema namespace
	 * @throws HipaaException
	 */
	public static String getSchemaNSFromEnvDocTypeName(String envDocTypeName) throws HipaaException {

		if (envDocTypeName == null || envDocTypeName.trim().isEmpty()) {
			throw new HipaaException(LoggerFactory.getGeneralLogger().getMessage(2005));
		}
		
		// No need to convert
		if (envDocTypeName.startsWith(HIPAA_SCHEMA) && envDocTypeName.endsWith(DT)) {
			return envDocTypeName;
		}

		// Fetch doc type name from cloud doc type name space
		int colonIndex = envDocTypeName.lastIndexOf(DocTypeUtils.COLON);
		if (colonIndex != -1) {
			envDocTypeName = envDocTypeName.substring(colonIndex + 1);
		}

		DocTypeUtils.loadDocTypes();

		for (DocType docType : docTypes) {
			if (envDocTypeName.equals(docType.getEnvDocType())) {
				return docType.getDocType();
			}
		}

		throw new HipaaException(LoggerFactory.getGeneralLogger().getMessage(2005));
	}

}
