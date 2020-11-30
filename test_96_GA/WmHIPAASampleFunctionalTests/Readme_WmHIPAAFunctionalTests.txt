==================Readme Text of WmHIPAASampleFunctionalTests Package=============
*************************************************************************************

Installation Instructions:
==========================
1. Install the webMethods module for HIPAA, Hipaa Code source and webMethods module for EDI. Configure the TN profiles accordingly
2. Install the test package WmHIPAASampleFunctionalTests by copying to <IS_InstallDir>\IntegrationServer\instances\<default>\packages and activating it from IS Admin page on an IS installation containing WmHIPAA 9.x module

To create Test messages:
========================
1. Ensure a sample hipaa message is created with the extension ".dat" and with a meaningful name for the test case.

2. At the sender side run the service - 'testHIPAA:test_getBizDoc_And_Validate' by giving the hipaa Sample message's complete FilePath as fileName and receiver Url as destinationURL (say http://localhost:5555/invoke/wm.tn/receive )

3. To validate the received hipaa message run the service 'testHIPAA:test_getBizDoc_And_Validate' by giving the rceived X12 message's internalID as input

4. You can also validate the HIPAA sample message and generate the report directly by running the service 'utils:validateCreateReports' 




