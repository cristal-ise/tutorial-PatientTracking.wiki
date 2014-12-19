Schema(name: 'Synopsys', folder: 'tutorial', version: -1) {
    String Synopsys
}

//This could be defined in a CSV/Excel/Google document as well
def actNameRoleMap = ['Blood Biochemical Analysis':    'Hematologist',
                      'Urinalysis':                    'Internist',
                      'ECG':                           'Cardiologist',
                      'Comprehensive Eye Examination': 'Opthometrist']

actNameRoleMap.each { name, role ->
    ElementaryActivityDefinition(name: name, folder: 'tutorial', version: -1) {
        schema        = 'Synopsys'
        schemaVersion = -1
        role          = role
    }
}

CompositeActivityDefinition(name: 'Protocol', folder: 'tutorial', version: -1) {
    Layout() {
        Split() {
            Loop(true) {
                Activity('Blood Biochemical Analysis')
            }
            Loop(true) {
                Activity('Urinalysis')
            }
            Loop(true) {
                Activity('ECG')
            }
            Loop(true) {
                Activity('Comprehensive Eye Examination')
            }
        }
    }
}

//This could be defined in a CSV/Excel/Google document as well
def roleAgentMap = [Hematologist: HemaLabor,
                    Internist:    UrinLabor,
                    Cardiologist: Sam,
                    Optometrist:  Steve]

roleAgentMap.each { role, agent ->
    Role(name: role, folder: 'tutorial')
    Agent(name: agent, pwd: 'test', folder: 'tutorial')
}


Definition(name: 'Patient', folder: 'tutorial') {
    String name
    final String type = 'Patient'
    String NationalInsurenaceNumber

    Workflow = 'Protocol:0' //name:version
}
