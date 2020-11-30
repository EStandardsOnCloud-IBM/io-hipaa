<HTML>
<HEAD>
	<meta http-equiv="Pragma" content="no-cache">
	<meta http-equiv='Content-Type' content='text/html; charset=UTF-8'>
	<META HTTP-EQUIV="Expires" CONTENT="-1">
	<TITLE>View Code Sources</TITLE>
	<LINK REL="stylesheet" TYPE="text/css" HREF="/WmRoot/webMethods.css">
	<SCRIPT SRC="/WmRoot/webMethods.js.txt"></SCRIPT>
</HEAD>

<BODY >
<form name = "form">
<TABLE WIDTH="100%">	
    <TR>
      <TD class="breadcrumb" colspan="4"> HIPAA &gt; Code Sources &gt; View &gt; Codelist</TD>
    </TR>
	<TR>
		<TD>
			&nbsp;
		</TD>
	</TR>
	<script>
			codeSourceID = "%value codeSourceID%" ;
			startIndex = "%value startIndex%" ;
			endIndex = "%value endIndex%" ;
			//description = "%value description%" ;
			pagesToSet = "%value pagesToSet%" ;
			codeSourceIdVar = codeSourceID;
			//descriptionVar = description;
			
			
	</script>
	
	%ifvar pagesToSet -notempty%
		%rename pagesToSet paginationSize  -copy% 
		%invoke wm.estd.hipaa.ui:setCodeSetPaginationSize%
		%endinvoke%
	%endif%
</table>
<table width="100%" class="tableview">
	 <TR class="oddcol-l">
	 
		<TD>
			  Number of entries to display
			   %invoke wm.estd.hipaa.ui:getCodeSetPaginationSize%
				<INPUT name="endRange" id="endRange" value = "%value paginationSize%"/> 
			   %endinvoke%
			   
			 <INPUT name="startIndex" id="startIndex" value="1" type="hidden"/> 
			 <INPUT name="endIndex" id="endIndex" type="hidden"/> 
			 <INPUT name="codeSourceID" id="codeSourceID"  type="hidden"/> 
			  <INPUT name="pagesToSet" id="pagesToSet"  type="hidden"/> 
			 <!-- <INPUT name="description" id="description"  type="hidden"/> -->
			 <INPUT id="refreshlines" type="button" VALUE="Refresh" onclick="return refresh(form);">
			 <INPUT id="searchString" />
			 
			  <INPUT id="searchbutton" type="button" VALUE="Search" onclick="location.href='search_results.dsp?codeSourceID='+codeSourceIdVar+'&searchString='+document.getElementById('searchString').value+'&noOfEntries='+document.getElementById('endRange').value; return false;">
		</TD>
     </TR>  
</TABLE>
	<LI><A HREF="view-code-sources.dsp">Return to View Code Sources</A></LI>
	<TABLE class="tableView" WIDTH=100% id="head" name="head">
		%invoke wm.estd.hipaa.ui:getCodeList%
		%ifvar codeList%
				<TR>
				  %invoke wm.estd.hipaa.ui:getNumberofCodes%
				
					%endinvoke%
					<script>
					numberOfCodes = %value numberOfCodes%;
					endIndexForDisplay = endIndex;
					if(endIndexForDisplay >numberOfCodes)
					{
						endIndexForDisplay = numberOfCodes;
					}
					</script>
					<TD CLASS="heading" COLSPAN=8>Codes of '<script > document.write(codeSourceID)</script>' from <script>document.write(startIndex)</script>-<script>document.write(endIndexForDisplay)</script> of %value numberOfCodes% records </TD>
					
				</TR>
				<TR>
				   <TD CLASS="oddcol-l">Code</TD>
				   <TD CLASS="oddcol">Short Description</TD>
				   <TD CLASS="oddcol">Long Description</TD>
				 </TR>
				
				<!-- <script >noOfCodes = [%loop codeList%'%value%'%loopsep ', '%%endloop%]; </script>-->
				 %loop codeList%                  
					<script > 
						var res =%ifvar codeList -notempty% "%value codeList%" ;
						var codeSrcId =(res.split("^")[0]);
						var codeSrcShortDesc = res.split("^")[1];
						var codeSrcLongDesc = res.split("^")[2];
					</script>
				<tr>
					<script>writeTD("rowdata-l");</script> <script>document.write(codeSrcId);</script></td>
					<script>writeTD("rowdata-l");</script><script>document.write(codeSrcShortDesc);</script></td>
					<script>writeTD("rowdata-l");</script><script>document.write(codeSrcLongDesc);</script></td>
				</tr>
				%endloop%
		 	%endif%
			%endinvoke%
	</TABLE>
	
	<TABLE class="tableView"  >
			<TR class="oddcol-l">
				<TD id = 'prev'><a  href="#" onclick="calculatePrevRange(form)"> &lt;&lt;Prev</a></td>
				<td id = 'separator'>| |</td>
				<td id = 'next'><a  href="#" onclick="calculateNextRange(form,%value numberOfCodes%)" > Next&gt;&gt;</a></TD>
				<script>
				var firstPage;
				var finalPage;
				 if(startIndex ==1)
				{
					document.getElementById('prev').style.display= 'none';
					firstPage = true;
				}
				else
				{
					document.getElementById('prev').style.display= '';
				}
				if(endIndex >= %value numberOfCodes% )
				{
					finalPage = true;
					document.getElementById('next').style.display= 'none';
				}
				else
				{
					document.getElementById('next').style.display= '';
				}
				if(firstPage == true || finalPage == true)
				{
				
					document.getElementById('separator').style.display= 'none';
				}
				else
				{
					document.getElementById('separator').style.display= '';
				}
				</script>
			</TR>
		</TABLE>
	</form>
	
	<script>
	  	noOfEntriesToDisplay = document.getElementById('endRange').value;
		function calculatePrevRange()
		{
			if(startIndex == 1)
			{
				return;
			}
			endIndex = parseInt(startIndex)-1;
			startIndex = parseInt(endIndex)-parseInt(noOfEntriesToDisplay)+1;
			form.action="view-code-list.dsp";
			form.codeSourceID.value = codeSourceID;
			form.startIndex.value = startIndex;
			form.endIndex.value = endIndex;
		//	form.description.value=description;
			form.submit();
		}
		function calculateNextRange(form,noOfCodes)
		{
			if(noOfCodes.length == 0)
				return;
			if(endIndex > noOfCodes)
				return;
			startIndex = parseInt(endIndex)+1;
			endIndex = parseInt(startIndex)+parseInt(noOfEntriesToDisplay)-1;
			form.action="view-code-list.dsp";
			form.codeSourceID.value = codeSourceID;
			form.startIndex.value = startIndex;
			form.endIndex.value = endIndex;
		//	form.description.value=description;
			
			form.submit();
		}
		
		function refresh(form)
		{
			noOfEntriesToDisplay = document.getElementById('endRange').value;
			form.action="view-code-list.dsp";
			form.codeSourceID.value = codeSourceID;
			form.startIndex.value = 1;
			form.endIndex.value = noOfEntriesToDisplay;
			//form.description.value=description;
			form.pagesToSet.value = noOfEntriesToDisplay;
			form.submit();
		}
	</script>

</BODY>
</HTML>