==================Readme Text of WmHIPAAFunctionalTests Package=============
****************************************************************************

Installation Instructions:
==========================
1. Install the test package WmHIPAAFunctionalTests by copying to $HIPAA_90_InstallDir\IntegrationServer\instances\default\packages and activating it from IS Admin page on an IS installation containing WmHIPAA 9.0 module

To create Test messages:
========================
1. Ensure the message is created with the extension ".dat" and with a meaningful name for the test case. 
For e.g., 
5010_270x279-ex1_Valid.dat for valid/positive cases
5010_271x279-ex1a_BHT_Missing_Error.dat for error or negative cases (with a suffix - error to the name)

2. Copy the test data messages to the messages folder in the respective transaction. For e.g., the test messages for the Transaction # 270 go to the folder - $HIPAA_90_InstallDir\IntegrationServer\instances\default\packages\WmHIPAAFunctionalTests\pub\5010\270\messages

3. The reports from the XEngine for the same test message after validating against it has to be copied to the folder - XEngineReports in the test case folder. For e.g., 
$HIPAA_90_InstallDir\IntegrationServer\instances\default\packages\WmHIPAAFunctionalTests\pub\5010\270\XEngineReports\5010_270x279-ex1_Valid

4. Run the service - ValidationTests:test_validate_all to validate and create the reports and acknowledgements.

5. The reports and acknowledgements are created in the respective transaction folder. For e.g., - $HIPAA_90_InstallDir\IntegrationServer\instances\default\packages\WmHIPAAFunctionalTests\pub\5010\270\HIPAAReports

6. The XML report and TA1 acknowledgement are created within the folder with the same name as the test message - 5010_270x279-ex1_Valid as in the above example. For e.g., $HIPAA_90_InstallDir\IntegrationServer\instances\default\packages\WmHIPAAFunctionalTests\pub\5010\270\HIPAAReports\5010_270x279-ex1_Valid

7. Verify the XML report and TA1 acknowledgement for their validity/correctness

8. The reports from the XEngine and Hipaa 9.0 module for the same test message after validating are compared for the <NumberOfErrors> and any mismatch is thrown as exception with the file names

9. Check in the WmHIPAAFunctionalTests package to svn to capture the test message and their corresponding reports & acknowledgements




