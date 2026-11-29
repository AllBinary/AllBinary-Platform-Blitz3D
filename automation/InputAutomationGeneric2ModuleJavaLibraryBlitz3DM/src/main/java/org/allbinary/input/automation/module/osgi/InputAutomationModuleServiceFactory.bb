; jpackage org.allbinary.input.automation.module.osgi
; jclass InputAutomationModuleServiceFactory extends Object implements ServiceFactory
; jfield InputAutomationModuleServiceFactory logUtil commonStrings inputAutomationModuleInterfaceArray
Global InputAutomationModuleServiceFactory__sinit% = 0
Function InputAutomationModuleServiceFactory__clinit%()
    If (InputAutomationModuleServiceFactory__sinit <> 0) Then
        Return 0
    EndIf
    InputAutomationModuleServiceFactory__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function InputAutomationModuleServiceFactory__initFields%(this%)
    InputAutomationModuleServiceFactory__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    InputAutomationModuleServiceFactory__uset_commonStrings(this, CommonStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function InputAutomationModuleServiceFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    InputAutomationModuleServiceFactory__initFields(this)
    Return 0
    Return 0
End Function
Function InputAutomationModuleServiceFactory__new_0%()
    Local this%
    InputAutomationModuleServiceFactory__clinit()
    this = jnew(jcid_InputAutomationModuleServiceFactory, jsize_InputAutomationModuleServiceFactory)
    InputAutomationModuleServiceFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function InputAutomationModuleServiceFactory__m_getService_2__pOO%(this%, p_bundle%, p_registration%)
    Local l_bundle%, l_registration%
    l_bundle = p_bundle
    l_registration = p_registration
    jm_putF_3__hSOS(InputAutomationModuleServiceFactory__uget_logUtil(this), jgetf_START(InputAutomationModuleServiceFactory__uget_commonStrings(this)), this, jr_str(jls_10ed00386f844b94))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return InputAutomationModuleService__new_1(jm_getInputAutomationModuleInterfaceArray_0(this))
    Return 0
    Return 0
End Function
Function InputAutomationModuleServiceFactory__m_ungetService_3__pOOO%(this%, p_bundle%, p_registration%, p_service%)
    Local l_bundle%, l_registration%, l_service%
    l_bundle = p_bundle
    l_registration = p_registration
    l_service = p_service
    Return 0
    Return 0
End Function
Function InputAutomationModuleServiceFactory__m_getInputAutomationModuleInterfaceArray_0%(this%)
    Return InputAutomationModuleServiceFactory__uget_inputAutomationModuleInterfaceArray(this)
    Return 0
    Return 0
End Function
Function InputAutomationModuleServiceFactory__m_setInputAutomationModuleInterfaceArray_1__pA%(this%, p_inputAutomationModuleInterfaceArray%)
    Local l_inputAutomationModuleInterfaceArray%
    l_inputAutomationModuleInterfaceArray = p_inputAutomationModuleInterfaceArray
    InputAutomationModuleServiceFactory__uset_inputAutomationModuleInterfaceArray(this, l_inputAutomationModuleInterfaceArray)
    Return 0
    Return 0
End Function
; jstr jls_10ed00386f844b94 "getService"

