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
	<script>
		codeSourceID = "%value codeSourceID%" ;
		searchString = "%value searchString%" ;
		noOfEntries = "%value noOfEntries%" ;
		//description =  "%value description%" ;
		startIndex = 1;
		endIndex = noOfEntries;
	</script>
	<LI><A HREF="view-code-list.dsp"  onclick="location.href=this.href+'?codeSourceID='+codeSourceID+'&startIndex=1&endIndex='+noOfEntries;return false;">Return to View Code list</A></LI>
    <TR>
      <TD class="menusection-Server" colspan="4">HIPAA &gt; Code Sources &gt; View &gt; Codelist &gt; Search</TD>
	</TR>
	%invoke wm.estd.hipaa.ui:searchCodeList%
		 %ifvar codeList -notempty%
		 <script >
		 totalCodes = [%loop codeList% '%value%'%loopsep ', '%%endloop%]; 
		 
		 noOfCodes = totalCodes.length;
		
		 </script>
		 <TR>
		  
			<TD CLASS="heading" COLSPAN=8 id ="rangedisplay"></TD>
		</TR>
	<TABLE class="tableView" WIDTH=100% id="head" name="head">
			
			 
		 <TR>
		   <TD CLASS="oddcol-l">Code</TD>
		   <TD CLASS="oddcol">Short Description</TD>
		   <TD CLASS="oddcol">Long Description</TD>
		</TR>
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
		%endinvoke%
		<TABLE class="tableView"  >
			<TR class="oddcol-l">
				<TD id = 'prev'><a  href="#" onclick="calculatePrevRange(form)"> &lt;&lt;Prev</a></td>
				<td id = 'separator'>| |</td>
				<td id = 'next'><a  href="#" onclick="calculateNextRange(form,noOfCodes)" > Next&gt;&gt;</a></TD>
			</TR>
		</TABLE>
		%else%
			<TABLE class="tableView">
				<tr><td colspan="2">&nbsp;</td></tr>
				<TR><TD class="message" colspan=1>There are no code sources matching the search string : <script>document.write(searchString)</script></TD></TR>
			</TABLE>	
		%endif%
		%onerror%
		   %ifvar errorMessage%
				<tr><td colspan="2">&nbsp;</td></tr>
				<TR><TD class="message" colspan=2>%value  errorMessage%</TD></TR>
			%endif%
		</table>
		%endinvoke%
	
	</TABLE>
	
	<script type="text/javascript">
    	
		showRecords('head',startIndex,endIndex);
	
		function showRecords(tableId,from,to)
		{
			 var rows = document.getElementById(tableId).rows;
			
			 var firstPage;
			 var lastPage;
			
			 if(from ==1)
			{
				document.getElementById('prev').style.display= 'none';
				firstPage = true;
			}
			else
			{
				document.getElementById('prev').style.display= '';
			}
			if(to >= rows.length )
			{
			 	document.getElementById('next').style.display= 'none';
				lastPage = true
			}
			else
			{
				document.getElementById('next').style.display= '';
			}
			if(firstPage == true || lastPage == true)
			{
				document.getElementById('separator').style.display= 'none';
			}
			else
			{
				document.getElementById('separator').style.display= '';
			}
			
			var noOfRows = rows.length;
			for (var i = 1; i < noOfRows; i++) {
				if (i < from || i > to)  
					rows[i].style.display = 'none';
				else
					rows[i].style.display = '';
				
				var endIndexDisplay = endIndex;
				if(endIndex > noOfRows-1)
				{
					endIndexDisplay = noOfRows-1;
				}
				
			}
			noOfRows--;
			document.getElementById('rangedisplay').innerHTML  = startIndex+"-"+endIndexDisplay+" of "+ noOfRows  +" results for '"+searchString +"' in the code set '"+codeSourceID +"'";
		}
		function calculatePrevRange()
		{
			if(startIndex == 1)
			{
				return;
			}
			endIndex = parseInt(startIndex)-1;
			startIndex = parseInt(endIndex)-parseInt(noOfEntries)+1;
			showRecords('head',startIndex,endIndex);
		}
		function calculateNextRange(form)
		{
			var rows = document.getElementById('head').rows;
			if(endIndex > rows.length)
				return;
			startIndex = parseInt(endIndex)+1;
			endIndex = parseInt(startIndex)+parseInt(noOfEntries)-1;
			showRecords('head',startIndex,endIndex);
		}
    </script>
    
	</body>
	</html>