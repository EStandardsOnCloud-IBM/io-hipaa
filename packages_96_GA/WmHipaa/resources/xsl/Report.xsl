<?xml version="1.0" encoding="UTF-8"?>
<xsl:stylesheet version="1.0" xmlns:xsl="http://www.w3.org/1999/XSL/Transform" xmlns:java="http://xml.apache.org/xslt/java"
exclude-result-prefixes="java" xmlns:fn="http://www.w3.org/2005/xpath-functions">
  
  <xsl:param name="ignore" select="'yes'" />
  <xsl:param name="warning" select="'yes'" />
  <xsl:param name="information" select="'yes'" />
  <xsl:param name="error" select="'yes'" />
  
<xsl:output method="html" indent="yes" version="4.0"/>
  <xsl:template match="/">
    <html>
      <body>
        <h1 style="text-align:center; font-family:calibri; color:#008B8B; font-size:40px">Validation Report</h1>
        <hr style="color:#33CCFF; width:100%"></hr>
	<h2 style="font-family:calibri; color:#008B8B; font-size:25px; text-decoration:underline">Report Summary</h2>
	<text style="color:#008B8B; font-size:19px">Report Generated Time:-</text>
	<xsl:value-of select="java:format(java:java.text.SimpleDateFormat.new('yyyy-MM-dd HH:mm:ss.SSSZ'), java:java.util.Date.new())"/><br/><br/>
        <table style="background-color:#B7E8FF">
          <tr>
            <td>
              <table style="border:1px solid #008B8B; font-family:Calibri" bgcolor="transparent" cellspacing="1" cellpadding="10px">
                <tr bgcolor="#008B8B" style="border:2px solid #008B8B" >
                  <th>Validation Result</th>
                  <th>Total Number of Errors</th>
		  <th>Total Number of Normal Errors</th>
		  <th>Total Number of Ignored Errors</th>
		  <th>Total Number of Warning Errors</th>
		  <th>Total Number of Info Errors</th>
                </tr>
                <!--For Value-->
                <xsl:for-each select="//HIPAAMessageValidationInfo/ValidationResult">
                  <tr  align="Justify" style="border:1px solid #008B8B">
                      <td align="center" style="background-color:white">
			<xsl:choose>
				<xsl:when test="/HIPAAMessageValidationInfo/ValidationResult='Failed'">
					<FONT color = "Red">
					 <xsl:value-of select="/HIPAAMessageValidationInfo/ValidationResult"/></FONT>
				</xsl:when>
				<xsl:otherwise>
					<FONT color = "Green">
					<xsl:value-of select="/HIPAAMessageValidationInfo/ValidationResult"/></FONT>
				</xsl:otherwise>
			</xsl:choose>
                      </td>
                     <td align="center" style="background-color:white">
                      <xsl:value-of select="//HIPAAMessageValidationInfo/@NumberOfAllErrors"/>
                    </td>
		     <td align="center" style="background-color:white">
		     	<xsl:choose>
				<xsl:when test="//HIPAAMessageValidationInfo/@NumberOfNormalErrors &gt; '0'">
					<FONT color = "Red">
					 <xsl:value-of select="//HIPAAMessageValidationInfo/@NumberOfNormalErrors"/></FONT>
				</xsl:when>
				<xsl:otherwise>
					<FONT color = "Green">
					<xsl:value-of select="//HIPAAMessageValidationInfo/@NumberOfNormalErrors"/></FONT>
				</xsl:otherwise>
			</xsl:choose>
                    </td>                  
		    <td align="center" style="background-color:white">
		       <FONT color = "Green">
                      <xsl:value-of select="//HIPAAMessageValidationInfo/@NumberOfIgnoredErrors"/></FONT>
                    </td>    
		    <td align="center" style="background-color:white">
		      <FONT color = "Green">
                      <xsl:value-of select="//HIPAAMessageValidationInfo/@NumberOfWarningErrors"/></FONT>
                    </td>    
		    <td align="center" style="background-color:white">
		      <FONT color = "Green">
                      <xsl:value-of select="//HIPAAMessageValidationInfo/@NumberOfInfoErrors"/></FONT>
                    </td>   
                  </tr>
                </xsl:for-each>
              </table>
            </td>
          </tr>
        </table>

	<xsl:if test="//HIPAAMessageValidationInfo/@NumberOfAllErrors &gt; '0'"><br/>
	<h2 style="font-family:calibri; color:#008B8B; font-size:25px; text-decoration:underline">All Errors</h2>
	<xsl:if test="//HIPAAMessageValidationInfo/Error">
	<strong>
	<text style="color:#008B8B; font-size:20px">Message Validation Errors:-</text>
	</strong>
        <table style="background-color:#B7E8FF">
          <tr>
            <td>
              <table style="border:1px solid #33CCFF; font-family:Calibri" bgcolor="transparent" cellspacing="1" cellpadding="2px">
                <tr bgcolor="#B7E8FF" style="border:1px solid #B7E8FF" >
                  <th>ErrorCode</th>
                  <th>ErrorMessage</th>
                  <th>SNIPLevel</th>
		  <th>ErrorFieldData</th>
		  <th>SegmentName</th>
                  <th>SegmentData</th>
		  <th>Position</th>
                  <th>Severity</th>
		  <th>CustomMessage</th>
                </tr>
                <!--For Value-->
                <xsl:for-each select="//HIPAAMessageValidationInfo/Error">
				<xsl:if test="(Severity='Ignore' and $ignore='yes') or (Severity='Error' and $error='yes') or (Severity='Warning' and $warning='yes') or (Severity='Information' and $information='yes')">
                  <tr  align="Justify" style="border:1px solid #B7E8FF">			  
                    <td align="center" style="background-color:white">
                      <xsl:value-of select="ErrorCode"/>
                    </td>
                    <td style="background-color:white">
                      <xsl:value-of select="ErrorMessage"/>
                    </td>
                    <td align="center" style="background-color:white">
                      <xsl:value-of select="SNIPLevel"/>
                    </td>
                    <td style="background-color:white">
                      <xsl:value-of select="FieldData"/>
                    </td>
		    <td align="center" style="background-color:white">
                      <xsl:value-of select="SegmentName"/>
                    </td>
                    <td style="background-color:white">
                      <xsl:value-of select="Data"/>
                    </td>
                    <td align="center" style="background-color:white">
                      <xsl:value-of select="Position"/>
                    </td>
		    <td align="center" style="background-color:white">
		    <xsl:choose>
			<xsl:when test="Severity='Error'">
			<FONT color = "Red">
				 <xsl:value-of select="Severity"/></FONT>
			</xsl:when>
			<xsl:otherwise>
			<FONT color = "Green">
				<xsl:value-of select="Severity"/></FONT>
			</xsl:otherwise>
		    </xsl:choose>
                    </td>
		    <td style="background-color:white">
                      <xsl:value-of select="CustomMessage"/>
                    </td>
                  </tr>
                </xsl:if>
				</xsl:for-each>
              </table>
            </td>
          </tr>
        </table>
	</xsl:if>

	<xsl:if test="//HIPAAMessageValidationInfo/Interchange/Error"><br/><br/>
	<strong>
	<text style="color:#008B8B; font-size:20px">Interchange Errors:-</text>
	</strong>
        <table style="background-color:#B7E8FF">
          <tr>
            <td>
              <table style="border:1px solid #33CCFF; font-family:Calibri" bgcolor="transparent" cellspacing="1" cellpadding="2px">
                <tr bgcolor="#B7E8FF" style="border:1px solid #B7E8FF" >
                  <th>ErrorCode</th>
                  <th>ErrorMessage</th>
                  <th>SNIPLevel</th>
		  <th>ErrorFieldData</th>
		  <th>SegmentName</th>
                  <th>SegmentData</th>
		  <th>Position</th>
                  <th>Severity</th>
		  <th>CustomMessage</th>
                </tr>
                <!--For Value-->
                <xsl:for-each select="//HIPAAMessageValidationInfo/Interchange/Error">
				<xsl:if test="(Severity='Ignore' and $ignore='yes') or (Severity='Error' and $error='yes') or (Severity='Warning' and $warning='yes') or (Severity='Information' and $information='yes')">
                  <tr  align="Justify" style="border:1px solid #B7E8FF">
                    <td align="center" style="background-color:white">
                      <xsl:value-of select="ErrorCode"/>
                    </td>
                    <td style="background-color:white">
                      <xsl:value-of select="ErrorMessage"/>
                    </td>
                    <td align="center" style="background-color:white">
                      <xsl:value-of select="SNIPLevel"/>
                    </td>
                    <td style="background-color:white">
                      <xsl:value-of select="FieldData"/>
                    </td>
		    <td align="center" style="background-color:white">
                      <xsl:value-of select="SegmentName"/>
                    </td>
                    <td style="background-color:white">
                      <xsl:value-of select="Data"/>
                    </td>
                    <td align="center" style="background-color:white">
                      <xsl:value-of select="Position"/>
                    </td>
		    <td align="center" style="background-color:white">
                    <xsl:choose>
			<xsl:when test="Severity='Error'">
			<FONT color = "Red">
				 <xsl:value-of select="Severity"/></FONT>
			</xsl:when>
			<xsl:otherwise>
			<FONT color = "Green">
				<xsl:value-of select="Severity"/></FONT>
			</xsl:otherwise>
		    </xsl:choose>
                    </td>
		    <td style="background-color:white">
                      <xsl:value-of select="CustomMessage"/>
                    </td>
                  </tr>
                </xsl:if>
				</xsl:for-each>
              </table>
            </td>
          </tr>
        </table>
	</xsl:if>

	<xsl:if test="//HIPAAMessageValidationInfo/Interchange/Group/Error"><br/><br/>
	<strong>
	<text style="color:#008B8B; font-size:20px">Group Errors:-</text>
	</strong>
        <table style="background-color:#B7E8FF">
          <tr>
            <td>
              <table style="border:1px solid #33CCFF; font-family:Calibri" bgcolor="transparent" cellspacing="1" cellpadding="2px">
                <tr bgcolor="#B7E8FF" style="border:1px solid #B7E8FF" >
		  <th>GroupControlNumber</th>
                  <th>ErrorCode</th>
                  <th>ErrorMessage</th>
                  <th>SNIPLevel</th>
		  <th>ErrorFieldData</th>
		  <th>SegmentName</th>
                  <th>SegmentData</th>
		  <th>Position</th>
                  <th>Severity</th>
		  <th>CustomMessage</th>
                </tr>
                <!--For Value-->
                <xsl:for-each select="//HIPAAMessageValidationInfo/Interchange/Group/Error">
				<xsl:if test="(Severity='Ignore' and $ignore='yes') or (Severity='Error' and $error='yes') or (Severity='Warning' and $warning='yes') or (Severity='Information' and $information='yes')">
                  <tr  align="Justify" style="border:1px solid #B7E8FF">
		  <td align="center" style="background-color:white">
                      <xsl:value-of select="../@ControlNumber"/>
                    </td>
                    <td align="center" style="background-color:white">
                      <xsl:value-of select="ErrorCode"/>
                    </td>
                    <td style="background-color:white">
                      <xsl:value-of select="ErrorMessage"/>
                    </td>
                    <td align="center" style="background-color:white">
                      <xsl:value-of select="SNIPLevel"/>
                    </td>
                    <td style="background-color:white">
                      <xsl:value-of select="FieldData"/>
                    </td>
		    <td align="center" style="background-color:white">
                      <xsl:value-of select="SegmentName"/>
                    </td>
                    <td style="background-color:white">
                      <xsl:value-of select="Data"/>
                    </td>
                    <td align="center" style="background-color:white">
                      <xsl:value-of select="Position"/>
                    </td>
		    <td align="center" style="background-color:white">
                    <xsl:choose>
			<xsl:when test="Severity='Error'">
			<FONT color = "Red">
				 <xsl:value-of select="Severity"/></FONT>
			</xsl:when>
			<xsl:otherwise>
			<FONT color = "Green">
				<xsl:value-of select="Severity"/></FONT>
			</xsl:otherwise>
		    </xsl:choose>
                    </td>
		    <td style="background-color:white">
                      <xsl:value-of select="CustomMessage"/>
                    </td>
                  </tr>
                </xsl:if>
				</xsl:for-each>
              </table>
            </td>
          </tr>
        </table>
	</xsl:if>

	<xsl:if test="//HIPAAMessageValidationInfo/Interchange/Group/Transaction/Error"><br/><br/>
	<strong>
	<text style="color:#008B8B; font-size:20px">Transaction Errors:-</text>
	</strong>
        <table style="background-color:#B7E8FF">
          <tr>
            <td>
              <table style="border:1px solid #33CCFF; font-family:Calibri" bgcolor="transparent" cellspacing="1" cellpadding="2px">
                <tr bgcolor="#B7E8FF" style="border:1px solid #B7E8FF" >
		  <th>GroupControlNumber</th>
		  <th>TransControlNumber</th>
                  <th>ErrorCode</th>
                  <th>ErrorMessage</th>
                  <th>SNIPLevel</th>
		  <th>ErrorFieldData</th>
		  <th>SegmentName</th>
                  <th>SegmentData</th>
		  <th>Position</th>
                  <th>Severity</th>
		  <th>CustomMessage</th>
                </tr>
                <!--For Value-->
                <xsl:for-each select="//HIPAAMessageValidationInfo/Interchange/Group/Transaction/Error">
				<xsl:if test="(Severity='Ignore' and $ignore='yes') or (Severity='Error' and $error='yes') or (Severity='Warning' and $warning='yes') or (Severity='Information' and $information='yes')">
                  <tr  align="Justify" style="border:1px solid #B7E8FF">
		    <td align="center" style="background-color:white">
                      <xsl:value-of select="../../@ControlNumber"/>
                    </td>
		    <td align="center" style="background-color:white">
                      <xsl:value-of select="../@ControlNumber"/>
                    </td>
                    <td align="center" style="background-color:white">
                      <xsl:value-of select="ErrorCode"/>
                    </td>
                    <td style="background-color:white">
                      <xsl:value-of select="ErrorMessage"/>
                    </td>
                    <td align="center" style="background-color:white">
                      <xsl:value-of select="SNIPLevel"/>
                    </td>
                    <td style="background-color:white">
                      <xsl:value-of select="FieldData"/>
                    </td>
		    <td align="center" style="background-color:white">
                      <xsl:value-of select="SegmentName"/>
                    </td>
                    <td style="background-color:white">
                      <xsl:value-of select="Data"/>
                    </td>
                    <td align="center" style="background-color:white">
                      <xsl:value-of select="Position"/>
                    </td>
		    <td align="center" style="background-color:white">
                     <xsl:choose>
			<xsl:when test="Severity='Error'">
			<FONT color = "Red">
				 <xsl:value-of select="Severity"/></FONT>
			</xsl:when>
			<xsl:otherwise>
			<FONT color = "Green">
				<xsl:value-of select="Severity"/></FONT>
			</xsl:otherwise>
		    </xsl:choose>
                    </td>
		    <td style="background-color:white">
                      <xsl:value-of select="CustomMessage"/>
                    </td>
                  </tr>
                </xsl:if>
				</xsl:for-each>
              </table>
            </td>
          </tr>
        </table>
	</xsl:if>

	<xsl:if test="//HIPAAMessageValidationInfo/Interchange/Group/Transaction/Segment/Error"><br/><br/>
	<strong>
	<text style="color:#008B8B; font-size:20px">Segment Errors:-</text>
	</strong>
        <table style="background-color:#B7E8FF">
          <tr>
            <td>
              <table style="border:1px solid #33CCFF; font-family:Calibri" bgcolor="transparent" cellspacing="1" cellpadding="2px">
                <tr bgcolor="#B7E8FF" style="border:1px solid #B7E8FF" >
		  <th>GroupControlNumber</th>
		  <th>TransControlNumber</th>
                  <th>ErrorCode</th>
                  <th>ErrorMessage</th>
                  <th>SNIPLevel</th>
		  <th>ErrorFieldData</th>
		  <th>SegmentName</th>
                  <th>SegmentData</th>
		  <th>Position</th>
                  <th>Severity</th>
		  <th>CustomMessage</th>
                </tr>
                <!--For Value-->
                <xsl:for-each select="//HIPAAMessageValidationInfo/Interchange/Group/Transaction/Segment/Error">
				<xsl:if test="(Severity='Ignore' and $ignore='yes') or (Severity='Error' and $error='yes') or (Severity='Warning' and $warning='yes') or (Severity='Information' and $information='yes')">
                  <tr  align="Justify" style="border:1px solid #B7E8FF">
		    <td align="center" style="background-color:white">
                      <xsl:value-of select="../../../@ControlNumber"/>
                    </td>
		    <td align="center" style="background-color:white">
                      <xsl:value-of select="../../@ControlNumber"/>
                    </td>
                    <td align="center" style="background-color:white">
                      <xsl:value-of select="ErrorCode"/>
                    </td>
                    <td style="background-color:white">
                      <xsl:value-of select="ErrorMessage"/>
                    </td>
                    <td align="center" style="background-color:white">
                      <xsl:value-of select="SNIPLevel"/>
                    </td>
                    <td style="background-color:white">
                      <xsl:value-of select="FieldData"/>
                    </td>
		    <td align="center" style="background-color:white">
                      <xsl:value-of select="SegmentName"/>
                    </td>
                    <td style="background-color:white">
                      <xsl:value-of select="Data"/>
                    </td>
                    <td align="center" style="background-color:white">
                      <xsl:value-of select="Position"/>
                    </td>
		    <td align="center" style="background-color:white">
                    <xsl:choose>
			<xsl:when test="Severity='Error'">
			<FONT color = "Red">
				 <xsl:value-of select="Severity"/></FONT>
			</xsl:when>
			<xsl:otherwise>
			<FONT color = "Green">
				<xsl:value-of select="Severity"/></FONT>
			</xsl:otherwise>
		    </xsl:choose>
                    </td>
		    <td style="background-color:white">
                      <xsl:value-of select="CustomMessage"/>
                    </td>
                  </tr>
                </xsl:if>
				</xsl:for-each>
              </table>
            </td>
          </tr>
        </table>
	</xsl:if>

	<xsl:if test="//HIPAAMessageValidationInfo/Interchange/Group/Transaction/Segment/DataElement/Error"><br/><br/>
	<strong>
	<text style="color:#008B8B; font-size:20px">DataElement Errors:-</text>
	</strong>
        <table style="background-color:#B7E8FF">
          <tr>
            <td>
              <table style="border:1px solid #33CCFF; font-family:Calibri" bgcolor="transparent" cellspacing="1" cellpadding="2px">
                <tr bgcolor="#B7E8FF" style="border:1px solid #B7E8FF" >
		  <th>GroupControlNumber</th>
		  <th>TransControlNumber</th>
                  <th>ErrorCode</th>
                  <th>ErrorMessage</th>
                  <th>SNIPLevel</th>
		  <th>ErrorFieldData</th>
		  <th>SegmentName</th>
                  <th>SegmentData</th>
		  <th>Position</th>
                  <th>Severity</th>
		  <th>CustomMessage</th>
                </tr>
                <!--For Value-->
                <xsl:for-each select="//HIPAAMessageValidationInfo/Interchange/Group/Transaction/Segment/DataElement/Error">
				<xsl:if test="(Severity='Ignore' and $ignore='yes') or (Severity='Error' and $error='yes') or (Severity='Warning' and $warning='yes') or (Severity='Information' and $information='yes')">
                  <tr  align="Justify" style="border:1px solid #B7E8FF">
		   <td align="center" style="background-color:white">
                      <xsl:value-of select="../../../../@ControlNumber"/>
                    </td>
		    <td align="center" style="background-color:white">
                      <xsl:value-of select="../../../@ControlNumber"/>
                    </td>
                    <td align="center" style="background-color:white">
                      <xsl:value-of select="ErrorCode"/>
                    </td>
                    <td style="background-color:white">
                      <xsl:value-of select="ErrorMessage"/>
                    </td>
                    <td align="center" style="background-color:white">
                      <xsl:value-of select="SNIPLevel"/>
                    </td>
                    <td style="background-color:white">
                      <xsl:value-of select="FieldData"/>
                    </td>
		    <td align="center" style="background-color:white">
                      <xsl:value-of select="SegmentName"/>
                    </td>
                    <td style="background-color:white">
                      <xsl:value-of select="Data"/>
                    </td>
                    <td align="center" style="background-color:white">
                      <xsl:value-of select="Position"/>
                    </td>
		    <td align="center" style="background-color:white">
                    <xsl:choose>
			<xsl:when test="Severity='Error'">
			<FONT color = "Red">
				 <xsl:value-of select="Severity"/></FONT>
			</xsl:when>
			<xsl:otherwise>
			<FONT color = "Green">
				<xsl:value-of select="Severity"/></FONT>
			</xsl:otherwise>
		    </xsl:choose>
                    </td>
		    <td style="background-color:white">
                      <xsl:value-of select="CustomMessage"/>
                    </td>
                  </tr>
                </xsl:if>
				</xsl:for-each>
              </table>
            </td>
          </tr>
        </table>
	</xsl:if>

	<xsl:if test="//HIPAAMessageValidationInfo/Interchange/Group/Transaction/Segment/DataElement/Component/Error"><br/><br/>
	<strong>
	<text style="color:#008B8B; font-size:20px">Component Errors:-</text>
	</strong>
        <table style="background-color:#B7E8FF">
          <tr>
            <td>
              <table style="border:1px solid #33CCFF; font-family:Calibri" bgcolor="transparent" cellspacing="1" cellpadding="2px">
                <tr bgcolor="#B7E8FF" style="border:1px solid #B7E8FF" >
		 <th>GroupControlNumber</th>
		  <th>TransControlNumber</th>
                  <th>ErrorCode</th>
                  <th>ErrorMessage</th>
                  <th>SNIPLevel</th>
		  <th>ErrorFieldData</th>
		  <th>SegmentName</th>
                  <th>SegmentData</th>
		  <th>Position</th>
                  <th>Severity</th>
		  <th>CustomMessage</th>
                </tr>
                <!--For Value-->
                <xsl:for-each select="//HIPAAMessageValidationInfo/Interchange/Group/Transaction/Segment/DataElement/Component/Error">
				<xsl:if test="(Severity='Ignore' and $ignore='yes') or (Severity='Error' and $error='yes') or (Severity='Warning' and $warning='yes') or (Severity='Information' and $information='yes')">
                  <tr  align="Justify" style="border:1px solid #B7E8FF">
		    <td align="center" style="background-color:white">
                      <xsl:value-of select="../../../../../@ControlNumber"/>
                    </td>
		    <td align="center" style="background-color:white">
                      <xsl:value-of select="../../../../@ControlNumber"/>
                    </td>
                    <td align="center" style="background-color:white">
                      <xsl:value-of select="ErrorCode"/>
                    </td>
                    <td style="background-color:white">
                      <xsl:value-of select="ErrorMessage"/>
                    </td>
                    <td align="center" style="background-color:white">
                      <xsl:value-of select="SNIPLevel"/>
                    </td>
                    <td style="background-color:white">
                      <xsl:value-of select="FieldData"/>
                    </td>
		    <td align="center" style="background-color:white">
                      <xsl:value-of select="SegmentName"/>
                    </td>
                    <td style="background-color:white">
                      <xsl:value-of select="Data"/>
                    </td>
                    <td align="center" style="background-color:white">
                      <xsl:value-of select="Position"/>
                    </td>
		    <td align="center" style="background-color:white">
                    <xsl:choose>
			<xsl:when test="Severity='Error'">
			<FONT color = "Red">
				 <xsl:value-of select="Severity"/></FONT>
			</xsl:when>
			<xsl:otherwise>
			<FONT color = "Green">
				<xsl:value-of select="Severity"/></FONT>
			</xsl:otherwise>
		    </xsl:choose>
                    </td>
		    <td style="background-color:white">
                      <xsl:value-of select="CustomMessage"/>
                    </td>
                  </tr>
                </xsl:if>
				</xsl:for-each>
              </table>
            </td>
          </tr>
        </table>
	</xsl:if>

	</xsl:if><br/><br/>
	<hr style="color:#33CCFF; width:100%"></hr>
	<text style="color:#008B8B; font-size:15px">Copyright © 2016 Software AG, Darmstadt, Germany and/or Software AG USA Inc., Reston, VA, USA, and/or its subsidiaries and/or its affiliates and/or their licensors.</text>
	<text style="color:#008B8B; font-size:15px">Use of this report is subject to adherence to Software AG's licensing conditions and terms. These terms are part of the product documentation, located at http://softwareag.com/licenses/ and/or in the root installation directory of the licensed product(s)</text>
	<text style="color:#008B8B; font-size:15px">This software may include portions of third-party products. For third-party copyright notices and license terms, please refer to "License Texts, Copyright Notices and Disclaimers of Third Party Products”. This document is part of the product documentation, located at http://documentation.softwareag.com/legal/ and/or in the root installation directory of the licensed product(s).</text>
	</body>
    </html>
  </xsl:template>
</xsl:stylesheet>