Sequence of actions using the Cristalise GUI
--------------------------------------------

![Cristalise GUI](ElementaryActivityDefFactory.png)

### Create Outcome Definition (Schema) with Elementary Activity

For the sake of simplicity the same Schema is assigned to all Activities and all Activities will be executed manually by a User.

1. Open /dev/SchemaFactory Item
   1. `Excecute CreateNewSchema ObjectName:Synopsis SubFolder:tutorial`
   1. Open /desc/OutcomeDesc/tutorial/Synopsis Item
       1. `Execute EditDefinition` and copy the content of Synopsis.xsd attached to the text
       1. `Execute AssignNewSchemaVersionFromLast` - this creates the version 0 of the Schema
       1. Check (last, 0) properites of Event 1 for Outcome Type Schema in Data Viewer ([screenshot](SchemaDefSynopsisV0.png))

1. Open /dev/ElementaryActivityDefFactory Item
   - `Excecute CreateNewElementaryActivityDef ObjectName:ECG SubFolder:tutorial`
   - `Excecute CreateNewElementaryActivityDef ObjectName:'Blood Biochemical Analysis' SubFolder:tutorial`
   - `Excecute CreateNewElementaryActivityDef ObjectName:'Urinalysis' SubFolder:tutorial`
   - `Excecute CreateNewElementaryActivityDef ObjectName:'Comprehensive Eye Examination' SubFolder:tutorial`
   - Check that there are 4 Activity Decription Items created in /desc/ActivityDesc/tutorial

1. Open Elementary Activites listed bellow in /desc/ActivityDesc/tutorial and perform these steps for each of them
   - activity - role pairs 
       - Blood Biochemical Analysis - Hematologist
       - Urinalysis - Internist
       - ECG - Cardiologist
       - Comprehensive Eye Examination - Optometrist

   1. `Execute EditDefinition AgentRole:ROLENAME SchemaType:Synopsis SchemaVersion:0`
   1. `Execute AssignNewSchemaVersionFromLast`


### Create Compostie Activity

1. Open /dev/CompositeActivityDefFactory Item
   - `Excecute CreateNewCompositeActivityDef ObjectName:Protocol SubFolder:tutorial`
   - Check that there is a 5th Activity Decription Items (type=Composite) created in /desc/ActivityDesc/tutorial

1. Open /desc/ActivityDesc/tutorial/Protocol Item
   1. `Start EditDefinition`
   1. Edit the workflow schema shown bellow. This is not a trivial 
   1. `Finish EditDefinition`
   1. `Execute AssignNewSchemaVersionFromLast`

![Cristalise GUI](ElementaryActivityDefFactory.png)


### Create All Roles and Agents


### Create Description Item called Patient


### Create Patient Item called Joe

### Instanciate Joe from Patient
