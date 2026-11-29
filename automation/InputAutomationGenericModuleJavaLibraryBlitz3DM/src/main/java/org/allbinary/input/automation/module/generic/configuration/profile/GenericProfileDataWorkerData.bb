; jpackage org.allbinary.input.automation.module.generic.configuration.profile
; jclass GenericProfileDataWorkerData extends Object
Global GenericProfileDataWorkerData__sinit% = 0
Global GenericProfileDataWorkerData__sv_NAME% = 0
Function GenericProfileDataWorkerData__sget_NAME%()
    GenericProfileDataWorkerData__clinit()
    Return GenericProfileDataWorkerData__sv_NAME
    Return 0
End Function
Function GenericProfileDataWorkerData__sset_NAME%(v%)
    GenericProfileDataWorkerData__clinit()
    GenericProfileDataWorkerData__sv_NAME = v
    Return v
    Return 0
End Function
Function GenericProfileDataWorkerData__clinit%()
    If (GenericProfileDataWorkerData__sinit <> 0) Then
        Return 0
    EndIf
    GenericProfileDataWorkerData__sinit = 1
    Object__clinit()
    GenericProfileDataWorkerData__sv_NAME = jr_str(jls_b89832b0fdb2e7aa)
    Return 0
    Return 0
End Function
Function GenericProfileDataWorkerData__initFields%(this%)
    Return 0
    Return 0
End Function
Function GenericProfileDataWorkerData__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    GenericProfileDataWorkerData__initFields(this)
    Return 0
    Return 0
End Function
Function GenericProfileDataWorkerData__new_0%()
    Local this%
    GenericProfileDataWorkerData__clinit()
    this = jnew(jcid_GenericProfileDataWorkerData, jsize_GenericProfileDataWorkerData)
    GenericProfileDataWorkerData__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
; jstr jls_b89832b0fdb2e7aa "GENERIC_PROFILE_DATA_WORKER_NAME"

