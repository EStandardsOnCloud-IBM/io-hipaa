<HTML>
<HEAD>
	<meta http-equiv="Pragma" content="no-cache">
	<meta http-equiv='Content-Type' content='text/html; charset=UTF-8'>
	<META HTTP-EQUIV="Expires" CONTENT="-1">
	<TITLE>Import Code Sources</TITLE>
	<LINK REL="stylesheet" TYPE="text/css" HREF="/WmRoot/webMethods.css">
	<SCRIPT SRC="/WmRoot/webMethods.js.txt"></SCRIPT>
</HEAD>
<BODY>
<form name="form"> 
<input type="hidden" name="codeSourceList" value="%value codeSourceList%">
<input type="hidden" name="merge" value="%value merge%">
<TABLE WIDTH="100%">
		
		<TR>
		  <TD class="menusection-Server" colspan="4">HIPAA &gt; Import &gt; Results</TD>
		</TR>
	</TABLE>
	
	<LI><A HREF="import-code-sources.dsp">Return to Import Code Sources</A></LI>
	%ifvar codeSourceList -notempty%
		<TABLE class="tableView" WIDTH=100% id="head" name="head">
		 %invoke wm.estd.hipaa.ui:importCodeSources%
			%onerror%
			 %ifvar error%
				<tr><td colspan="2">&nbsp;</td></tr>
			  <TR><TD class="message" colspan=2>%value  errorMessage%</TD></TR>
			%endif%
		%endinvoke%
		%ifvar result -notempty%
			<TR>
				<TD CLASS="heading" COLSPAN=4>Import Results</TD>
			</TR>
			<TR>
			  <TD CLASS="oddcol-l" width="10%">Code Source</TD>
			  <TD CLASS="oddcol-l">Status</TD>
			  <TD CLASS="oddcol-l">Reason For Error</TD>
			</TR>
				
				%loop result%  
				<script>status = %value status%</script>
				<tr>
					<script>writeTD("rowdata-l");</script>%value codeSourceId%</td>
					<script>writeTD("rowdata-l");</script>%value status% </td>
					<script>writeTD("rowdata-l");</script>%value errorMsg%</td>
				</tr>
			%endloop%
				</table>
				 %endif%
				 %onerror%
				%ifvar errorMessage%
				<table>
				<tr><td colspan="2">&nbsp;</td></tr>
                 <TR><TD class="message" colspan=2>%value  errorMessage% , Try again.</TD></TR>
				</table>
			%endif%
		%endinvoke%
	%endif%
	</form>
	 </BODY>
</HTML>