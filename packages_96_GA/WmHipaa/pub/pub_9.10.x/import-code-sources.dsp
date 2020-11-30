<HTML>
<HEAD>
	<meta http-equiv="Pragma" content="no-cache">
	<meta http-equiv='Content-Type' content='text/html; charset=UTF-8'>
	<META HTTP-EQUIV="Expires" CONTENT="-1">
	<TITLE>Import Code Sources</TITLE>
	<LINK REL="stylesheet" TYPE="text/css" HREF="/WmRoot/webMethods.css">
	<SCRIPT SRC="/WmRoot/webMethods.js.txt"></SCRIPT>
</HEAD>

<SCRIPT Language="JavaScript">

		var codeSourceList = new Array();
      		
		function importCodeSource(form, checkboxArray1)
		{
			for (index in checkboxArray1)
			{
				if(document.getElementById(checkboxArray1[index]).checked == true)
				{
					codeSourceList.push(checkboxArray1[index]);
				}
			}
			form.action="import_results.dsp";
			if(document.getElementById('mergeInput').checked == true)
			{
				form.merge.value = true;
			}
			else
			{
				form.merge.value= false;
			}
			
			form.codeSourceList.value=codeSourceList;
			form.submit();
		}
		
		function selAll(checkboxArray1)
		{
			var checked = false;
			if(document.getElementById("selectAll").checked == true)
				checked = true;
				
			for (index in checkboxArray1)
			{
				document.getElementById(checkboxArray1[index]).checked = checked;
			}
		}
</SCRIPT>
		 
<BODY>
	
<form name = "form">
   <TABLE WIDTH="100%">
		<input type="hidden" name="operation" value="%value operation%">
		<input type="hidden" name="codeSourceList" value="%value codeSourceList%">
		<input type="hidden" name="merge" >
		<TR>
		  <TD class="menusection-Server" colspan="4">HIPAA &gt; Code Sources &gt; Import</TD>
		</TR>
		<TR>
		  <TD> &nbsp; </TD>
		</TR>
	</TABLE>

	
	<TABLE class="tableView" WIDTH=100% id="head" name="head">
		%invoke wm.estd.hipaa.ui:getTobeImportedCodeSourceList%
			%ifvar codeList -notempty%
			<TR>
				<TD CLASS="heading" COLSPAN=4>Code Sources Available For Import</TD>
			</TR>
			<tr>
			<script>checkboxArray1 = [%loop codeList%'%value%'%loopsep ', '%%endloop%];
				for(index in checkboxArray1)
				{
					checkboxArray1[index] = checkboxArray1[index].split(",")[0];
				}
			</script>
			<TR>
			  <TD CLASS="oddcol-l" width="10%"><input type="checkbox" name="Select ALL" id="selectAll"  onclick="selAll(checkboxArray1) ;"/>Select</TD>
			  <TD CLASS="oddcol-l">Code source</TD>
			  <TD CLASS="oddcol-l">Description</TD>
			  <TD CLASS="oddcol-l">Available version</TD>
			</TR>
			%loop codeList%  
				<script> 
					var res =%ifvar codeList -notempty% "%value codeList%" ;
					var codeSrcId =(res.split(",")[0]);
					var codeSrcDesc = res.split(",")[1];
					var codeSrcVersion = res.split(",")[2];
				</script>

				<tr>
					<script>writeTD("rowdata-l");</script><input type="checkbox" id="codesrcId1" valign="middle" />
					<script>document.getElementById("codesrcId1").id=codeSrcId</script></td>
					<script>writeTD("rowdata-l");</script> <script type="text/javascript">document.write(codeSrcId);</script></td>
					<script>writeTD("rowdata-l");</script><script type="text/javascript">document.write(codeSrcDesc);</script></td>
					<script>writeTD("rowdata-l");</script><script type="text/javascript">document.write(codeSrcVersion);</script></td>
				</tr>
			%endloop%
			
			%endinvoke%
			<TR >
			<TABLE>
			<TABLE class="tableView">
			<TR>
			
			<TD class="action" >
				
               <INPUT type="button" value="Import" id="importcode" onclick="importCodeSource(form,checkboxArray1)  ;">
			</TD>
			<TD><input type="checkbox" id="mergeInput" valign="middle" />Merge with existing codes</TD>
			</TR>
			</TABLE>
			%else%
			<TABLE class="tableView">
				<tr><td colspan="2">&nbsp;</td></tr>
				<TR><TD class="message" colspan=1>There are no code sources available to import</TD></TR>
			</TABLE>	
			%endif%
			%onerror%
			   %ifvar errorMessage%
					
					  <TR><TD class="message" colspan=2>%value  errorMessage%</TD></TR>
				%endif%
			%endinvoke%
			
		</TABLE>
	
	</form>
 </BODY>
</HTML>