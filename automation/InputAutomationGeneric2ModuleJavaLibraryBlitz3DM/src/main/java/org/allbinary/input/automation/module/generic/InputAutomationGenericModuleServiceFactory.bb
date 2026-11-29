; jpackage org.allbinary.input.automation.module.generic
; jclass InputAutomationGenericModuleServiceFactory extends InputAutomationModuleServiceFactory
; jfield InputAutomationGenericModuleServiceFactory logUtil
Global InputAutomationGenericModuleServiceFactory__sinit% = 0
Global InputAutomationGenericModuleServiceFactory__sv_inputAutomationGenericModuleServiceFactory% = 0
Function InputAutomationGenericModuleServiceFactory__sget_inputAutomationGenericModuleServiceFactory%()
    InputAutomationGenericModuleServiceFactory__clinit()
    Return InputAutomationGenericModuleServiceFactory__sv_inputAutomationGenericModuleServiceFactory
    Return 0
End Function
Function InputAutomationGenericModuleServiceFactory__sset_inputAutomationGenericModuleServiceFactory%(v%)
    InputAutomationGenericModuleServiceFactory__clinit()
    InputAutomationGenericModuleServiceFactory__sv_inputAutomationGenericModuleServiceFactory = v
    Return v
    Return 0
End Function
Function InputAutomationGenericModuleServiceFactory__clinit%()
    If (InputAutomationGenericModuleServiceFactory__sinit <> 0) Then
        Return 0
    EndIf
    InputAutomationGenericModuleServiceFactory__sinit = 1
    InputAutomationModuleServiceFactory__clinit()
    InputAutomationGenericModuleServiceFactory__sv_inputAutomationGenericModuleServiceFactory = InputAutomationGenericModuleServiceFactory__new_0()
    Return 0
    Return 0
End Function
Function InputAutomationGenericModuleServiceFactory__initFields%(this%)
    InputAutomationGenericModuleServiceFactory__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function InputAutomationGenericModuleServiceFactory__init_0%(this%)
    Local l_inputAutomationModuleInterfaceArray%, jt_0%, l_e%
    InputAutomationModuleServiceFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    InputAutomationGenericModuleServiceFactory__initFields(this)
    Repeat
        l_inputAutomationModuleInterfaceArray = jr_newArray(1)
        If (jexc <> 0) Then
            Exit
        EndIf
        jr_aset(l_inputAutomationModuleInterfaceArray, 0, GenericModuleFactory__new_0())
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_setInputAutomationModuleInterfaceArray_1__hA(this, l_inputAutomationModuleInterfaceArray)
        If (jexc <> 0) Then
            Exit
        EndIf
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        jm_put_4__hSOSU(InputAutomationGenericModuleServiceFactory__uget_logUtil(this), jgetf_EXCEPTION(InputAutomationGenericModuleServiceFactory__uget_commonStrings(this)), this, jgetf_CONSTRUCTOR(InputAutomationGenericModuleServiceFactory__uget_commonStrings(this)), l_e)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function InputAutomationGenericModuleServiceFactory__new_0%()
    Local this%
    InputAutomationGenericModuleServiceFactory__clinit()
    this = jnew(jcid_InputAutomationGenericModuleServiceFactory, jsize_InputAutomationGenericModuleServiceFactory)
    InputAutomationGenericModuleServiceFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function InputAutomationGenericModuleServiceFactory__s_getInstance_0%()
    InputAutomationGenericModuleServiceFactory__clinit()
    Return InputAutomationGenericModuleServiceFactory__sget_inputAutomationGenericModuleServiceFactory()
    Return 0
    Return 0
End Function

