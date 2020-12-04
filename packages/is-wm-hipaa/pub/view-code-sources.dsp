<HTML>
<HEAD>
	<meta http-equiv="Pragma" content="no-cache">
	<meta http-equiv='Content-Type' content='text/html; charset=UTF-8'>
	<META HTTP-EQUIV="Expires" CONTENT="-1">
	<TITLE>View Code Sources</TITLE>
	<LINK REL="stylesheet" TYPE="text/css" HREF="/WmRoot/webMethods.css">
	<SCRIPT SRC="/WmRoot/webMethods.js.txt"></SCRIPT>
</HEAD>
<script>
	 function customAction(form,cid,cAction)
	 {
		form.action="custom_actions.dsp";
		form.codeSourceID.value = cid;
		form.customAction.value = cAction;
		form.submit();
	 }
	</script>
<BODY>
  <form name="form">
  <TABLE WIDTH="100%">
    <TR>
      <TD class="menusection-Server" colspan="4">HIPAA &gt; Code Sources &gt; View</TD>
    </TR>
  </TABLE>
		
	<TABLE class="tableView" WIDTH=100% id="head" name="head">
		%invoke wm.estd.hipaa.ui:getCodeSetPaginationSize%
			%onerror%
			 %ifvar error%
					<tr><td colspan="2">&nbsp;</td></tr>
					  <TR><TD class="message" colspan=2>%value  errorMessage%</TD></TR>
			%endif%
		%endinvoke%
		%ifvar paginationSize%
			<script> paginationsize = "%value paginationSize%" ;</script>
			%invoke wm.estd.hipaa.ui:getViewCodeSourceList%
				%onerror%
					%ifvar error%
						<tr><td colspan="2">&nbsp;</td></tr>
			            <TR><TD class="message" colspan=2>%value  errorMessage%</TD></TR>
					%endif%
					%endinvoke%
					%ifvar codeList -notempty%
						<TR>
							<TD CLASS="heading" COLSPAN=8>Imported Code Sources</TD>
						</TR>
						<TR>
						   <TD CLASS="oddcol-l">Code source</TD>
						   <TD CLASS="oddcol">Description</TD>
						   <TD CLASS="oddcol">Installed version</TD>
						   <TD CLASS="oddcol">Action</TD>
						 </TR>
						<tr>
						 %loop codeList%                  
							<script> 	
								var res =%ifvar codeList -notempty% "%value codeList%" ;
								var codeSrcId =(res.split(",")[0]);
								var codeSrcDesc = res.split(",")[1];
								var codeSrcVersion = res.split(",")[2];
							</script>
							<script>writeTD("rowdata-l");</script> <script type="text/javascript">document.write(codeSrcId);</script></td>
							<script>writeTD("rowdata-l");</script><script type="text/javascript">document.write(codeSrcDesc);</script></td>
							<script>writeTD("rowdata-l");</script><script type="text/javascript">document.write(codeSrcVersion);</script></td>
							<TD class = "evenrowdata-l" id="codeSrcId">
							<script>document.getElementById("codeSrcId").id=codeSrcId</script>
								<A  HREF="view-code-list.dsp" title="View Codes" onclick="location.href=this.href+'?codeSourceID='+this.parentNode.id+'&startIndex=1&endIndex='+paginationsize;return false;" />
								<IMG SRC="images/Icon_ViewDetail.gif" height=15 width=15 border=0/></A>
								<A  HREF="custom_actions.dsp" title="Add Custom Codes" onclick="location.href=this.href+'?codeSourceID='+this.parentNode.id+'&customAction=Add';return false;"><IMG SRC="images/Icon_AddRow.gif"  height=15 width=15 border=0/></A>
								<A  HREF="custom_actions.dsp" title="Delete Codes" onclick="location.href=this.href+'?codeSourceID='+this.parentNode.id+'&customAction=Delete';return false;"><IMG SRC="images/Icon_DeleteRow.gif" height=15 width=15 border=0/></A>
								</td>
						</tr>
						%endinvoke%
						%endif%
						%else%
						<TABLE class="tableView">
							<tr><td colspan="2">&nbsp;</td></tr>
							<TR><TD class="message" colspan=1>Currently none of the code sources are imported. Go to Import page to start importing the code sources</TD></TR>
						</TABLE>
						%endif%
					%endinvoke%
			%endinvoke%
	</TABLE>
	
	
	</form>
</BODY>
