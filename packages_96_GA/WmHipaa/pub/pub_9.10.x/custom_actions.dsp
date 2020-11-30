<HTML>
<HEAD>
	<meta http-equiv="Pragma" content="no-cache">
	<meta http-equiv='Content-Type' content='text/html; charset=UTF-8'>
	<META HTTP-EQUIV="Expires" CONTENT="-1">
	<TITLE>Custom Code Sources</TITLE>
	<LINK REL="stylesheet" TYPE="text/css" HREF="/WmRoot/webMethods.css">
	<SCRIPT SRC="/WmRoot/webMethods.js.txt"></SCRIPT>
</HEAD>

<BODY >


	
<form name = "form">
 <INPUT name="codeSourceID" id="codeSourceID" value="1" type="hidden"/> 
 <INPUT name="customAction" id="customAction" type="hidden"/> 
 <INPUT name="customCodes" id="customCodes" type="hidden"/> 
 <INPUT name="codesToDelete" id="codesToDelete" type="hidden"/> 
 
 <script>
	codeSourceID = "%value codeSourceID%" ;
	selectedAction = "%value customAction%" ;
	customCodes = "%value customCodes%" ;
	codesToDelete = "%value codesToDelete%";
 </script>
	
<TABLE WIDTH="100%">
	
    <TR>
      <TD class="menusection-Server" colspan="4">HIPAA &gt; Code Sources &gt; View &gt; Codelist &gt; Custom</TD>
    </TR>
	<TR>
		<TD>
			&nbsp;
		</TD>
	</TR>
</TABLE>
<LI><A HREF="view-code-sources.dsp">Return to View Code Sources</A></LI>
<TABLE WIDTH="100%" class="tableview">	
	 <TR class="oddcol-l">
	 <TD CLASS="heading" COLSPAN=8>Codes of '<script > document.write(codeSourceID)</script>' </TD>
	 </TR>
	 <TR class="oddcol-l">
		<TD>
		<div id = "addDiv">
			
			 <input type="file" id="myFile_ForAdd" style="display: none"/>
				<input type="button" id="AddButton" style="display: none" value="Add" onclick="return addCodeSources();"/>
				
				</div>
		
				<div id = "deleteDiv">
				 
				<input type="file" id="myFile_ForDelete" style="display: none"/>
				<input type="button" id="DeleteButton" style="display: none" value="Delete" onclick="return deleteCodes();"/>
				</div>
				<p id = "info" class="message"  style="display: none">Please choose a plain text file only. For usage, please refer to Documentation.</p>
		<script>
		if(selectedAction == 'Add')
		{
				document.getElementById('myFile_ForAdd').style.display="";
				document.getElementById('AddButton').style.display="";
		}
		if(selectedAction == 'Delete')
		{
				document.getElementById('myFile_ForDelete').style.display="";
				document.getElementById('DeleteButton').style.display="";
		}
		</script>
		</TD>
		</TR>
		%ifvar customCodes -notempty%
		%invoke wm.estd.hipaa.ui:addCustomCodes%
			<tr><td colspan="2">&nbsp;</td></tr>
				 <TR id="results"><TD class="message" colspan=2>Code Sources are added successfully</TD></TR>
			%onerror%
			 %ifvar error%
					<tr ><td colspan="2">&nbsp;</td></tr>
					  <TR ><TD class="message" colspan=2>%value  errorMessage%</TD></TR>
			%endif%
		%endinvoke%
	%endif%
	
	%ifvar codesToDelete -notempty%
		%invoke wm.estd.hipaa.ui:deleteCodes%
			<tr><td colspan="2">&nbsp;</td></tr>
				 <TR id="results"><TD class="message" colspan=2>Code Sources are deleted successfully</TD></TR>
			%onerror%
			 %ifvar error%
					<tr ><td colspan="2">&nbsp;</td></tr>
					  <TR ><TD class="message" colspan=2>%value  errorMessage%</TD></TR>
			%endif%
		%endinvoke%
	%endif%
	</TABLE>
	</form>
	
	<script>
	function addCodeSources()
	{
		
		document.getElementById('info').style.display="none";
				 
		var filesInput = document.getElementById("myFile_ForAdd");
        var files = filesInput.files; //FileList object
       
        var file = files[0]; //For now handling only one file
		var pattern = /^[ A-Za-z0-9_-]*.txt$/; 
		var fileName = file.name;
		if (!file.type.match('plain') || pattern.exec(fileName) == null) 
		{
			document.getElementById('info').style.display="";
			return;
		}
		var customCodeReader = new FileReader();
		customCodeReader.addEventListener("load", function(event) {
			var textFile = event.target;
			customCodes = textFile.result;
			form.action="custom_actions.dsp";
			form.codeSourceID.value = codeSourceID;
			form.customAction.value = selectedAction;
			form.customCodes.value=customCodes;
			form.submit();
        });
		customCodeReader.readAsDataURL(file);
     }
	 
	function deleteCodes()
	{
		document.getElementById('info').style.display="none";
		var filesInput = document.getElementById("myFile_ForDelete");
        var files = filesInput.files; //FileList object
       
        var file = files[0]; //For now handling only one file
		if (!file.type.match('plain')) 
		{
			document.getElementById('info').style.display="";
			return;
		}
		var customCodeReader = new FileReader();
		customCodeReader.addEventListener("load", function(event) {
			var textFile = event.target;
			customCodes = textFile.result;
			form.action="custom_actions.dsp";
			form.codeSourceID.value = codeSourceID;
			form.customAction.value = selectedAction;
			form.codesToDelete.value=customCodes;
			form.submit();
        });
		customCodeReader.readAsDataURL(file);
     }
	</script>

</BODY>
</HTML>