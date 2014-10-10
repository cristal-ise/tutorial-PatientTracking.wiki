Sequence of actions using the Cristalise GUI
--------------------------------------------

![Cristalise GUI](ElementaryActivityDefFactory.png)

1. Open /dev/ElementaryActivityDefFactory Item
   - Excecute CreateNewElementaryActivityDef ObjectName:ECG SubFolder:tutorial
   - Excecute CreateNewElementaryActivityDef ObjectName:'Blood Biochemical Analysis' SubFolder:tutorial
   - Excecute CreateNewElementaryActivityDef ObjectName:'Urinalysis' SubFolder:tutorial
   - Excecute CreateNewElementaryActivityDef ObjectName:'Comprehensive Eye Examination' SubFolder:tutorial
   - Check that there are 4 Activity Decription Items created in /desc/ActivityDesc/tutorial

2. Open /dev/SchemaFactory Item
   1. Excecute CreateNewSchema ObjectName:Synopsys SubFolder:tutorial
   2. Open /desc/OutcomeDesc/tutorial/Synopsis Item
       - Execute EditDefinition - copy the Synopsys.xsd content atteched the the wiki
       - Execute AssignNewSchemaVersionFromLast - this creates the version o of the Schema

3. Open /dev/CompositeActivityDefFactory Item
   - Excecute CreateNewCompositeActivityDef ObjectName:Protocol SubFolder:tutorial
   - Check that there is a 5th Activity Decription Items created in /desc/ActivityDesc/tutorial

4. Open /desc/ActivityDesc/tutorial/Protocol Item (which was just created before)
   - Start EditDefinition


