package com.softwareag.estd.hipaa.parser;

import java.text.MessageFormat;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import com.softwareag.estd.hipaa.common.HIPAAConstants;
import com.softwareag.estd.hipaa.common.HipaaStringUtils;
import com.softwareag.estd.hipaa.exception.HipaaException;
import com.wm.app.b2b.server.ns.Namespace;
import com.wm.data.IData;
import com.wm.data.IDataCursor;
import com.wm.data.IDataFactory;
import com.wm.lang.ns.NSField;
import com.wm.lang.ns.NSNode;
import com.wm.lang.ns.NSRecord;
import com.wm.lang.schema.ContentType;
import com.wm.lang.schema.Keys;
import com.wm.lang.schema.SimpleType;
import com.wm.lang.schema.W3CKeys;
import com.wm.lang.schema.datatypev2.Constraint;
import com.wm.lang.schema.datatypev2.Datatype;
import com.wm.lang.schema.datatypev2.Datatype2Keys;
import com.wm.lang.schema.datatypev2.DatatypeRef;
import com.wm.lang.schema.datatypev2.WmString;
import com.wm.lang.schema.datatypev2.WmUnion;
import com.wm.util.QName;

/**
 * @author inssin <br>
 *
 * A wrapper on the NSRecord, for easy derivation and use of document
 * definition, w.r.t to HIPAA document node representation.
 * <p>
 * The class is implemented as an Idempotence and does not allow modification
 * to the node it represents. 
 */
public final class HipaaNode {

	public static final int TYPE_UNKNOWN = 0;
	public static final int TYPE_LOOP = 1;
	// +1 of TYPE_GROUP
	public static final int TYPE_LOOP_LIST = 2; 
	public static final int TYPE_SEGMENT = 3;
	// +1 of TYPE_SEGMENT
	public static final int TYPE_SEGMENT_LIST = 4; 
	public static final int TYPE_DATAELEMENT = 5;
	// +1 of TYPE_FIELD
	public static final int TYPE_DATAELEMENT_LIST = 6; 
	public static final int TYPE_COMPONENT = 7;
	public static final int TYPE_COMPONENT_LIST = 8;

	public static final String NAME_URI_SEP = " {";
	public static final String NAME_URI_END_SEP = "}";
	public static final String KEY_PRIMITIVETYPE = com.wm.lang.schema.datatypev2.Datatype2Keys.PRIMITIVE_TYPE;
	// not sure about the component type

	private NSNode node;
	private HipaaNode parent;

	// represents a simple identifiable name of the node, 
	// cache for avoid derivation/processing for every getSimpleName() call
	private String simpleNodeName;

	private String fullName;


	/**
	 * Private constructor. The entry point for accessing the nodes is via {@link #getRootRecord(String)} only.
	 * @param node document type represented by this node.
	 */
	private HipaaNode(NSRecord node) {
		this.node = node;
		this.simpleNodeName = HipaaNode.derivedName(node);
		this.fullName = HipaaNode.deriveFullName(node);
	}

	private HipaaNode(NSField node) {
		this.node = node;
		this.simpleNodeName = HipaaNode.derivedName(node);
		this.fullName = HipaaNode.deriveFullName(node);
	}


	private static String deriveFullName(NSField nsRecord) {
		return nsRecord.getName();
	}



	/**
	 * @param nsRecord
	 * @return
	 */
	private static String derivedName(NSField nsRecord) {
		Pattern pattern = Pattern.compile(":(.*?)_");
		Matcher matcher = pattern.matcher(nsRecord.getName());
		if (matcher.find())
		{
			String tempName = matcher.group(1);
			if ("Loop".equals(tempName)){
				Pattern pattern1 = Pattern.compile(":(.*?)$");
				Matcher matcher1 = pattern1.matcher(nsRecord.getName());
				if (matcher1.find()){
					return matcher1.group(1);
				}
			} else {
				return matcher.group(1);
			}
		} 
		return "unknown";
	}


	/**
	 * Gets the handle to the record, represented by the specified fully-qualified <code>nsRecordName</code>.
	 * <p>
	 * The method returns null, if the record does not represent a IS document type or it
	 * could not be constructed from the specified record name.
	 * 
	 * @param nsRecordName	a fully-qualified name of the record
	 * @return a handle to the record, represented by the record name
	 * @throws IllegalArgumentName if the record name is empty
	 */
	public static HipaaNode getRootRecord(String nsRecordName) {
		if (HipaaStringUtils.isEmpty(nsRecordName)) {
			throw new IllegalArgumentException("Invalid record name");
		}
		NSNode nsNode = Namespace.current().getNode(nsRecordName);

		if (nsNode instanceof NSRecord) {
			NSRecord nsRecord = (NSRecord) nsNode;

			if (nsRecord.getFieldCount() > 0 && 
					(nsRecord.getField(0) instanceof NSRecord)) {
				NSRecord rootRecord = (NSRecord) nsRecord.getField(0);
				return new HipaaNode(rootRecord);
			}
		}

		return null;
	}


	/**
	 * Returns a handle to the parent node, if any; null otherwise
	 * 
	 * @return a handle to the parent node
	 */
	public HipaaNode getParent() {
		return this.parent;
	}

	/**
	 * Gets the child records for the specific parent record. It returns
	 * an empty list, if there are no more child nodes.
	 * 
	 * @return the child nodes (if any), for this node
	 */
	public List<HipaaNode> getChildNodes() {

		if (node instanceof NSRecord){
			List<HipaaNode> list = new ArrayList<HipaaNode>();

			for (NSField field : ((NSRecord) node).getFields()) {
				if (field instanceof NSRecord) {
					HipaaNode childNode = new HipaaNode((NSRecord) field);
					childNode.parent = this;
					list.add(childNode);
				} else if (field instanceof NSField){
					HipaaNode leafNode = new HipaaNode(field);
					leafNode.parent = this;
					list.add(leafNode);
				}
			}
			return list;
		}
		return new ArrayList<HipaaNode>();
	}

	/**
	 * Returns true, if the record contains one or more child records.
	 * 
	 * @return true, if the record contains one or more child records
	 */
	public boolean hasChildren() {
		return ((NSRecord) node).getFieldCount() > 0;
	}

	/**
	 * Returns the local simple name for the specified field name, 
	 * removing the prefix "ns:" and description if any.
	 * 
	 * @return the simple representation of the field name.
	 */
	public String getSimpleName() {
		return this.simpleNodeName;
	}


	/**
	 * Returns the full name as specified in the XSD for the specified field name.
	 * 
	 * @return the full representation of the field name.
	 */
	public String getfullName() {
		return this.fullName;
	}

	/**
	 * Gets the record name.
	 * @return record full name
	 */
	public String getName() {
		return ((NSField) node).getName();
	}



	/**
	 * Returns a trace path of the current node, up to it's root node. Used for
	 * logging the node path, for easy tracing.
	 * 
	 * @return a string representation of the current node path, up to it's root node
	 */
	public String getPath() {
		StringBuilder buffer = new StringBuilder();

		HipaaNode iteratorNode = this;
		while (iteratorNode != null) {
			String name = iteratorNode.getSimpleName();
			if (buffer.length() > 0)  {
				buffer.insert(0, "->");
			}
			buffer.insert(0, name);

			iteratorNode = iteratorNode.parent;
		}

		return buffer.toString();
	}

	/**
	 * Returns true, if this is a required node.
	 * @return true, if this is a required node; false otherwise
	 */
	public boolean isRequired() {
		NSField node2 = (NSField) node;
		return !node2.isOptional();
	}

	/**
	 * Returns true, if this record represents a collection.
	 * @return true, if this record represents a collection; false otherwise
	 */
	public boolean isList() {
		//	return ((NSRecord) node).getDimensions() > 0;
		if (node instanceof NSField){
			return ((NSField) node).getDimensions() > 0;
		} else if(node instanceof NSRecord) {
			return ((NSRecord) node).getDimensions() > 0;
		} else {
			throw new HipaaException("Node: " + this.fullName + " should either be a instance of NSNode or NSRecord."); 
		}

	}

	public boolean isLoop(){
		return this.simpleNodeName.contains(HIPAAConstants.LOOP)? true : false;
	}

	//	public int getMaxRepeat() {
	//		return ((NSRecord) node).getMax();
	//	}

	/**
	 * Return the node type as a simple string representation.
	 * @return a simple node type representation as a string. eg: segment or Data element etc.
	 */
	//	public String getTypeAsString() {
	//		int type = getType();
	//		
	//		switch (type) {
	//		case TYPE_SEGMENT: return "segment";
	//		case TYPE_SEGMENT_LIST: return "segmentList";
	//		case TYPE_DATAELEMENT: return "dataElement";
	//		case TYPE_DATAELEMENT_LIST: return "dataElementList";
	//		case TYPE_LOOP: return "loop";
	//		case TYPE_LOOP_LIST: return "loopList";
	//		default:
	//			return "unknown";
	//		}
	//	}


	//	private int getType() {
	//		System.out.println("ok... in getTypes now");
	//		
	//		// identify loop or loop list
	//		if (simpleNodeName.contains("Loop")){
	//			if (node.getDimensions() > 0){
	//				return TYPE_LOOP_LIST;
	//			} else {
	//				return TYPE_LOOP;
	//			}
	//		}
	//		
	//		// identify Segment
	//		
	//		return 0;
	//	}

	/**
	 * Returns true, if the segmentID is found in the specified list of records.
	 * 
	 * @param records	a list of records
	 * @param segmentID	segment identifier
	 * @return true, if the segmentID is found in the list; false otherwise
	 */
	public static HipaaNode extractSegment(List<HipaaNode> records, String segmentID) {
		Iterator<HipaaNode> ite = records.iterator();
		while (ite.hasNext()) {
			HipaaNode record = ite.next();
			String recordName = record.getSimpleName();

			if (recordName.equals(segmentID)) {
				return record;
			}
		}
		return null;
	}

	/**
	 * Returns true, if the node is of type string.
	 * 
	 * @return true, if the node is of type string; false otherwise
	 */
	public boolean isLeafNode() {
		if (!(this.node instanceof NSRecord)){
			return true;
		}
		return false;
	}


	/**
	 * Returns true, if the node represents a segment or segment list.
	 * 
	 * @return true, if the node represents a segment or segment list; false otherwise
	 */
	//	public boolean isSegmentNode() {
	//		int type = getType();
	//		
	//		return type == TYPE_SEGMENT || type == TYPE_SEGMENT_LIST;
	//	}
	//
	//	/**
	//	 * Returns true, if the node represents a group or group list.
	//	 * 
	//	 * @return true, if the node represents a group or group list; false otherwise
	//	 */
	//	public boolean isGroupNode() {
	//		int type = getType();
	//		
	//		return type == TYPE_LOOP || type == TYPE_LOOP_LIST;
	//	}
	//
	//	/**
	//	 * Returns true, if the node represents a field or field list.
	//	 * 
	//	 * @return true, if the node represents a field or field list; false otherwise
	//	 */
	//	public boolean isFieldNode() {
	//		int type = getType();
	//		
	//		return type == TYPE_DATAELEMENT || type == TYPE_DATAELEMENT_LIST;
	//	}



	/**
	 * @return the node
	 */
	public NSRecord getRawNSRecord() {
		return (NSRecord) node;
	}


	/**
	 * @return : Enumerated values for field node, null if Node is not NSField
	 */
	public String[] getEnumerations() {
		String[] options = null;
		if (node instanceof NSField){

			options = ((NSField) node).getStringOptions();

			if (options == null || options.length==0) {
				IData facets = null;
				ContentType contentType = ((NSField) node).getContentType();

				if (contentType instanceof SimpleType) {
					facets = HipaaNode.toIDataFacets((SimpleType)contentType);
				}
				options = checkFacets(options, facets);
			}
			return options;

		}
		return options;
	}

	private String[] checkFacets(String[] options, IData facets) {
		if (facets != null) {
			IDataCursor c = facets.getCursor();
			if (c.first(W3CKeys.W3C_KEY_ENUMERATION)) {
				options = (String[]) c.getValue();
			}
		}
		return options;
	}

	/**
	 * Method returns the segment Qualifier for the Hipaa Segment, will return null if this is not a segment or there are no enumeration defined 
	 * <br> in the schema.
	 * @return segmentQualifier
	 */
	public String getSegmentQualifierValue() {
		String segmentQualifier = null;
		if (hasChildren()) {
			List<HipaaNode> segmentFields = getChildNodes();

			if (segmentFields != null && !segmentFields.isEmpty()) {
				// first element is the qualifier. Prove me wrong!!
				HipaaNode qualifierField = segmentFields.get(0); 
				if (qualifierField.isLeafNode()) {
					// means it has no components
					String[] enumerations = qualifierField.getEnumerations();

					if (enumerations != null && enumerations.length > 0) {
						// qualifier will have only one value.
						segmentQualifier = enumerations[0]; 
					}

				}
			}
		}
		return segmentQualifier;
	}


	/**
	 * Method returns the segment Qualifier list for the Hipaa Segment, will return null if this is not a segment or there are no enumeration defined <br>
	 * If the the Qualifier segment has sub fields then the qualifier list will be picked from first sub component. 
	 * <br> in the schema.
	 * @return segmentQualifier
	 */
	public String[] getSegmentQualifierValueList() {
		String[] segmentQualifier = null;
		if (hasChildren()) {
			List<HipaaNode> segmentFields = getChildNodes();

			if (segmentFields != null && !segmentFields.isEmpty()) {
				// first element is the qualifier. Prove me wrong!!
				HipaaNode qualifierField = segmentFields.get(0); 

				// check if the field has sub fields, if yes then Qualifier needs to be picked from first sub field
				if (!qualifierField.isLeafNode()){
					qualifierField = qualifierField.getChildNodes().get(0);
				}
				//qualifierField.isLeafNode();
				String[] enumerations = qualifierField.getEnumerations();
				segmentQualifier = enumerations;

			}
		}
		return segmentQualifier;
	}
	
	public String[] getSegmentQualifierValueList(int position) {
		String[] segmentQualifier = null;
		if (hasChildren()) {
			List<HipaaNode> segmentFields = getChildNodes();

			if (segmentFields != null && !segmentFields.isEmpty()) {
				HipaaNode qualifierField = segmentFields.get(position); 

				// check if the field has sub fields, if yes then Qualifier needs to be picked from first sub field
				if (!qualifierField.isLeafNode()){
					qualifierField = qualifierField.getChildNodes().get(position);
				}
				//qualifierField.isLeafNode();
				String[] enumerations = qualifierField.getEnumerations();
				segmentQualifier = enumerations;

			}
		}
		return segmentQualifier;
	}

	// If aSimpleType is version 1 then simply invoke getFacet(); otherwise,
	//  convert the Constraint[] to IData ignoring the fixed info (in Congo).
	private static IData toIDataFacets( SimpleType aSimpleType ) {
		IData facets = IDataFactory.create();

		// <BugFix id="1-5GI00" release="Danube" date="05/08/2002" author="nchen">
		if (!usesConstraints( aSimpleType )) {
			facets = aSimpleType.getFacets();
		} else {
			Constraint[] someConstraints = aSimpleType.getConstraints();
			if (someConstraints != null&& someConstraints.length>0) {
				IDataCursor cursor = facets.getCursor();
				for (int i = 0; i < someConstraints.length; i++) {
					Constraint each = someConstraints[i];
					if ((each.getFacetType() == Datatype2Keys.FACET_ENUMERATION) ||
							(each.getFacetType() == Datatype2Keys.FACET_PATTERN)) {
						cursor.insertAfter( each.getName(), each.getValue() );
					} else {
						assignValue(cursor, each);
					}
				}
				cursor.destroy();
			}else if(aSimpleType instanceof DatatypeRef){
				DatatypeRef datatypeRef =(DatatypeRef)aSimpleType;
				SimpleType targetType = datatypeRef.getDataTypeRef();
				if(targetType instanceof WmUnion){
					handleUnion(targetType, facets);
				}
			}else if(aSimpleType instanceof WmUnion){
				handleUnion(aSimpleType, facets);
			}
		}

		// <BugFix id="1-5YSHI" release="Congo/SP1" date="03/19/2002" author="jlin">
		if (facets != null) {
			// <BugFix id="1-3JG23" release="Congo" date="07/3/2001" author="rpandit">
			IDataCursor fCursor = facets.getCursor();
			fCursor.first();
			String[] primTypes = getPrimitiveTypeQNameStrings( aSimpleType );
			if (primTypes != null) {
				checkPrims(fCursor, primTypes);
			}
			fCursor.destroy();
			// <BugFix id="1-3JG23" release="Congo" date="07/3/2001" author="rpandit">
		}
		// </BugFix id="1-5YSHI" release="Congo/SP1" date="03/19/2002" author="jlin">

		return facets;
	}

	private static void checkPrims(IDataCursor fCursor, String[] primTypes) {
		if (primTypes.length == 1) 
		{ 
			fCursor.insertBefore( KEY_PRIMITIVETYPE, primTypes[0] );
		}
		else
		{
			fCursor.insertBefore( KEY_PRIMITIVETYPE, primTypes );
		}
	}

	private static void assignValue(IDataCursor cursor, Constraint each) {
		String[] newValue = each.getValue();
		if ((newValue != null) && (newValue.length > 0)) {
			// <BugFix id="1-34C7P" release="Congo" date="06/26/2001" author="rpandit">
			// convert number string  into string value
			if (each.getName().equals( W3CKeys.W3C_KEY_WHITE_SPACE )) {
				newValue[0] = getWhiteSpaceValue( newValue[0] );
			}
			// <BugFix id="1-34C7P" release="Congo" date="06/26/2001" author="rpandit">
			cursor.insertAfter( each.getName(), newValue[0] );
		}
	}

	private static boolean usesConstraints( SimpleType aSimpleType ) {
		// <BugFix id="1-5GI00" release="Danube" date="05/08/2002" author="nchen">
		if (aSimpleType.getVersion().equals( Keys.DT_VER_2 )) {
			if (aSimpleType.isProxy()) {
				// <BugFix id="1-6OX8M" release="Danube" date="05/23/2002" author="nchen/rpandit">
				if (aSimpleType.getFacets() != null) {
					return false;
				} else if (aSimpleType.getConstraints() != null) {
					return true;
				}
				// </BugFix id="1-6OX8M" release="Danube" date="05/23/2002" author="nchen/rpandit">
			} else {
				return true;
			}
		}

		return false;
	}

	private static String getWhiteSpaceValue( String value ) {
		if (value == null || "".equals(value)) {
			return "";
		}
		return getValue(value);
	}

	private static String getValue(String value) {
		try {
			// internal programmatic value, not a user-entered one.
			int intValue = Integer.parseInt( value );
			if (intValue == Datatype2Keys.WS_PRESERVE) {
				return W3CKeys.W3C_KEY_WS_PRESERVE;
			}
			else if  (intValue == Datatype2Keys.WS_REPLACE) {
				return W3CKeys.W3C_KEY_WS_REPLACE;
			}
			else {
				return W3CKeys.W3C_KEY_WS_COLLAPSE;
			}
		} catch (NumberFormatException e) {
			return "";
		}
	}

	private static void handleUnion(SimpleType aSimpleType, IData facets) {
		Constraint[] someConstraints;
		WmUnion union = (WmUnion)aSimpleType;
		Datatype[] memberTypes = union.getMemberTypes();
		IDataCursor cursor = facets.getCursor();
		List<String> enumlist = new ArrayList<String>();
		for (int i = 0; i < memberTypes.length; i++) {
			Datatype datatype = memberTypes[i];
			if(datatype instanceof WmString){
				someConstraints = datatype.getConstraints();
				if (someConstraints != null) {
					for (int j = 0; j < someConstraints.length; j++) {
						Constraint each = someConstraints[j];
						if (Datatype2Keys.FACET_ENUMERATION == each.getFacetType()) {
							String[] value = each.getValue();
							for (String eValue : value) {
								enumlist.add(eValue);
							}
						} 
					}
				}
			}
		}
		if(!enumlist.isEmpty()){
			String[] values = (String[]) enumlist.toArray(new String[enumlist.size()]);
			cursor.insertAfter( Constraint.W3C_KEY_ENUMERATION, values );
		}
		cursor.destroy();
	}

	/** Returns an array of name appended with {targetNamespace} */
	private static String[] getPrimitiveTypeQNameStrings( SimpleType simpletype ) {
		QName[] qNames = getPrimitiveTypeQNames( simpletype );
		return getDisplayNames( qNames );
	}

	private static QName[] getPrimitiveTypeQNames( SimpleType simpletype ) {
		QName[] qNames = null;

		qNames = simpletype.getPrimitiveQNames();

		return qNames;
	}

	private static String[] getDisplayNames( QName[] qNames ) {
		String[] displayNames = null;
		if (qNames == null || qNames.length == 0) {
			return displayNames;
		}
		displayNames = new String[qNames.length];
		for (int i = 0; i < qNames.length; i++) {
			displayNames[i] = displayName( qNames[i] );
		}
		return displayNames;
	}

	/** Returns contenttype name appended with {targetNamespace} */
	private static String displayName( QName qName ) {
		if (qName == null) {
			return null;
		}
		else {
			return displayName( qName.getNCName(), qName.getNamespace() );
		}
	}

	/** Returns contenttype name appended with {targetNamespace} */
	private static String displayName( String name, String targetNameSpace ) {
		if (name == null) {
			return null;
		}
		if (targetNameSpace == null) {
			return name;
		} else {
			MessageFormat formatter = new MessageFormat( "" );
			Object[] messageArguments = {name, NAME_URI_SEP, targetNameSpace, NAME_URI_END_SEP};
			formatter.applyPattern( "{0}{1}{2}{3}" );
			return formatter.format( messageArguments );
		}
	}
}
