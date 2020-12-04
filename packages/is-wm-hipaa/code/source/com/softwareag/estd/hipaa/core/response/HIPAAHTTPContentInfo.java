/**
 * EbContentInfo.java
 * 
 * Copyright 2008 webMethods, Inc.
 * ALL RIGHTS RESERVED
 *
 * UNPUBLISHED -- Rights reserved under the copyright laws of the United States.
 * Use of a copyright notice is precautionary only and does not imply
 * publication or disclosure.
 *
 * THIS SOURCE CODE IS THE CONFIDENTIAL AND PROPRIETARY INFORMATION OF
 * WEBMETHODS, INC.  ANY REPRODUCTION, MODIFICATION, DISTRIBUTION,
 * OR DISCLOSURE IN ANY FORM, IN WHOLE, OR IN PART, IS STRICTLY PROHIBITED
 * WITHOUT THE PRIOR EXPRESS WRITTEN PERMISSION OF WEBMETHODS, INC.
 * 
 */

package com.softwareag.estd.hipaa.core.response;

import java.util.Hashtable;

/**
 * Embeds the HIPAA MIME message content type information such as e.g. multipart/formdata;
 * boundary=simpleBoundary and content type parameters. This class is copied from B2B File source. It's Beefed
 * up to handle content-type string more robustly.
 */
public final class HIPAAHTTPContentInfo {

	private String contentType; // this is the "xxx/yyy"

	private final Hashtable<String, String> params = new Hashtable<String, String>();

	// ////////////////////////////////

	/**
	 * Creates a new contentInfo object.
	 * 
	 * @param contentTypeString
	 *            'content-type' of the ebXML data.
	 */
	public HIPAAHTTPContentInfo(final String contentTypeString) {
		if (contentTypeString == null) {
			contentType = "application/x-www-form-urlencoded";
			return;
		}

		// otherwise, lets cause some trouble...
		int idx = getSepIndex(contentTypeString, 0);
		if (idx > 0) {
			contentType = contentTypeString.substring(0, idx).trim();
		}
		else {
			contentType = contentTypeString;
			return;
		}

		// Content-type: type/subtype <parameters>
		//
		// <parameters> --> *(';' *LWS <param> '=' <value>)
		// <param> --> token
		// <value> --> token | <quoted-string>
		// <quoted-string> --> '"' *TEXT '"'

		String key = null;
		String val = null;
		for (final int length = contentTypeString.length(); ++idx < length;) {
			// above, '++idx < length' attempts to skip ';'. If
			// there's no more, this would exceed length and fine'

			int newIdx = contentTypeString.indexOf('=', idx);
			if (newIdx < 0) {
				break; // we're done.
			}

			key = contentTypeString.substring(idx, newIdx);
			idx = newIdx + 1; // skip '='

			// skip *LWS
			while (Character.isWhitespace(contentTypeString.charAt(idx))) {
				idx++;
			}

			// if the val is quoted
			final char ch = contentTypeString.charAt(idx);
			if (isQuote(ch)) {
				// find the next quote
				idx++;
				newIdx = getNextQuoteIndex(contentTypeString, ch, idx);
				if (newIdx > -1) {
					val = contentTypeString.substring(idx, newIdx);
					idx = newIdx + 1; // skip the quote
				}
				else {
					// missing the other quote
					val = contentTypeString.substring(idx);
					idx = length; // done
				}
			}
			else {
				// find next ";" or ","
				newIdx = getSepIndex(contentTypeString, idx);
				if (newIdx < 0) {
					val = contentTypeString.substring(idx);
					idx = length; // done
				}
				else {
					val = contentTypeString.substring(idx, newIdx);
					idx = newIdx;
				}
			}
			params.put(key.trim().toLowerCase(), val);

		}

		// if "Content-Type: ...; charset=x", save x
		val = params.get("charset");
		if (val != null) {
		}
	}

	/**
	 * @return Gets contentType.
	 */
	public String getContentType() {
		return contentType;
	}


	/**
	 * Gets index of the next quote character.
	 * 
	 * @param str
	 *            String.
	 * @param quote
	 *            Quote character.
	 * @param start
	 *            Start index.
	 * @return int Index of the quote character.
	 */
	private int getNextQuoteIndex(final String str, final char quote, final int start) {
		return str.indexOf(quote, start);
	}


	// We support sep = ";", ","
	private int getSepIndex(final String str, final int start) {
		final int idx1 = str.indexOf(';', start);
		final int idx2 = str.indexOf(',', start);

		if (idx1 == -1) {
			return idx2;
		}
		if (idx2 == -1) {
			return idx1;
		}
		return Math.min(idx1, idx2);
	}

	/**
	 * Checks for quote character.
	 * 
	 * @param ch
	 *            Character to test.
	 * @return boolean TRUE if found. FALSE otherwise.
	 */
	private boolean isQuote(final char ch) {
		return (ch == '"') || (ch == '\'');
	}

	public void setContentEncoding(final String s) {
	}
}
