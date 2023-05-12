package com.softwareag.estd.hipaa.core.doctype;

import java.util.Objects;

import com.wm.data.IData;
import com.wm.data.IDataFactory;
import com.wm.data.ValuesEmulator;

public class DocType implements Comparable<DocType> {

	private String name;

	private String type;

	private String description;

	private String envDocType;
	
	private String docType;

	private String namespace;

	public DocType(String name, String description, String envDocType, String docType, String namespace) {
		super();
		this.name = name;
		this.type = name;
		this.description = description;
		if (this.description == null)
			this.description = this.name;
		this.envDocType = envDocType;
		this.docType = docType;
		this.namespace = namespace;
	}

	public String getName() {
		return name;
	}

	public String getType() {
		return type;
	}

	public String getDescription() {
		return description;
	}

	public String getEnvDocType() {
		return envDocType;
	}

	public String getDocType() {
		return docType;
	}

	public String getNamespace() {
		return namespace;
	}

	public IData toIData() {
		IData data = IDataFactory.create();
		ValuesEmulator.put(data, "name", name);
		ValuesEmulator.put(data, "type", type);
		ValuesEmulator.put(data, "docType", envDocType);
		ValuesEmulator.put(data, "namespace", namespace);
		ValuesEmulator.put(data, "description", description);
		return data;
	}
	
	@Override
	public String toString() {
		return "DocType [name=" + name + ", type=" + type + ", description=" + description + ", envDocType="
				+ envDocType + ", docType=" + docType + ", namespace=" + namespace + "]";
	}

	@Override
	public int hashCode() {
		return Objects.hash(description, docType, envDocType, name, namespace, type);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		DocType other = (DocType) obj;
		return Objects.equals(description, other.description) 
				&& Objects.equals(docType, other.docType)
				&& Objects.equals(envDocType, other.envDocType) 
				&& Objects.equals(name, other.name)
				&& Objects.equals(namespace, other.namespace) 
				&& Objects.equals(type, other.type);
	}

	@Override
	public int compareTo(DocType o) {
		return this.getName().compareTo(o.getName());
	}

}
