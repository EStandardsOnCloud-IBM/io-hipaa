<HTML>
<HEAD>
	<meta http-equiv="Pragma" content="no-cache">
	<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
	<meta http-equiv="Expires" content="-1">
	
	<link rel="stylesheet" type="text/css" href="/WmRoot/webMethods.css">
	<script src="/WmRoot/webMethods.js.txt"></script>
</HEAD>
<BODY>
<TABLE width="100%">
      <TR>
        <TD class="breadcrumb" colspan=2>HIPAA &gt; About  </TD>
      </TR>
      <TR>
        <TD>
          <TABLE class="tableView" width="100%">

						<TR>
						  <TD class="heading" colspan=2>Copyright</TD>
						</TR>

						<TR>
						  <TD class="evenrow-l" colspan=2>

						  <table class="tableInline" width="100%" cellspacing="0px" cellpadding="0px">
							<tr>
							  <td width="100%">
								<table class="tableInline" width="100%"  cellspacing="0px" cellpadding="0px">
								  <tr>
									<td valign="top" ><IMG SRC="images/blank.gif" height=0 width=5><img src="/WmRoot/images/is_logo_stacked.png" border="0">&nbsp;&nbsp;&nbsp;&nbsp;</td>
									<td>
										<b>webMethods HIPAA Module</b>
										<br>
										<font style="font-family: trebuchet ms;">Copyright &copy; 1996 - 2016 Software AG, Darmstadt, Germany and/or Software AG USA Inc., Reston, VA, USA, and/or its subsidiaries and or/its affiliates and/or their licensors.
											<br><br>
										The name Software AG and all Software AG product names are either trademarks or registered trademarks of Software AG and/or Software AG USA Inc. and/or its subsidiaries and/or its affiliates and/or their licensors. Other company and product names mentioned herein may be trademarks of their respective owners.   
										<br><br>
										Detailed information on trademarks and patents owned by Software AG and/or its subsidiaries is located at <a href="http://softwareag.com/licenses">http://softwareag.com/licenses</a>.
										<br><br>
										This software may include portions of third-party products. For third-party copyright notices, license terms additional rights or restrictions please refer to "License Texts, Copyright Notices and Disclaimers of Third Party Products", for certain specific third party licenses restrictions please refer to section E of the Legal Notices available under "License Terms and Conditions for Use of Software AG Products / Copyright and Trademark Notices of Software AG Products". These documents are part of the product documentation, located at <a href="http://softwareag.com/licenses">http://softwareag.com/licenses</a> and/or in the root installation directory of the licensed product(s).
										<br><br>
										Use, reproduction, transfer, publication or disclosure is prohibited except as specifically provided for in your License Agreement with Software AG.
										<br>
										</font>       
									</td>
								  </tr>
												  
												</table>
											  </td>
											</tr>
										  </table>


							</td>
						</TR>
	</TABLE> 
	%invoke wm.server.packages.adminui:packageInfo%
	<TABLE class="tableView" width="100%">
		
                <TR>
                  <TD class="heading" colspan=2>Version</TD>
                </TR>
                <TR>
                  <TD class="oddrow">Product</TD>
                  <TD class="oddrowdata-l" width=100%>webMethods HIPAA  Module</TD>
                </TR>
                <TR>
                 %scope param(package='WmHipaa')%
			   %invoke wm.server.packages.adminui:packageInfo%
                  <TD class="evenrow">Version</TD>
                  <TD class="evenrowdata-l" >%value version% </TD>
                </TR>
               
                <TR>
                  <TD class="evenrow" nowrap>Build Number</TD>
                 <td class="oddrowdata-l">%value build%</td>
									
                </TR>
                
              </TABLE>
</TABLE>
</BODY>
%endinvoke%
</HTML>
                   
