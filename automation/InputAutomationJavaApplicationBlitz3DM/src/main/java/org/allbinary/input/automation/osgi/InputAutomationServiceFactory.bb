; jpackage org.allbinary.input.automation.osgi
; jclass InputAutomationServiceFactory extends Object implements ServiceFactory
; jfield InputAutomationServiceFactory logUtil commonStrings
Global InputAutomationServiceFactory__sinit% = 0
Global InputAutomationServiceFactory__sv_inputAutomationServiceFactory% = 0
Function InputAutomationServiceFactory__sget_inputAutomationServiceFactory%()
    InputAutomationServiceFactory__clinit()
    Return InputAutomationServiceFactory__sv_inputAutomationServiceFactory
    Return 0
End Function
Function InputAutomationServiceFactory__sset_inputAutomationServiceFactory%(v%)
    InputAutomationServiceFactory__clinit()
    InputAutomationServiceFactory__sv_inputAutomationServiceFactory = v
    Return v
    Return 0
End Function
Function InputAutomationServiceFactory__clinit%()
    If (InputAutomationServiceFactory__sinit <> 0) Then
        Return 0
    EndIf
    InputAutomationServiceFactory__sinit = 1
    Object__clinit()
    InputAutomationServiceFactory__sv_inputAutomationServiceFactory = InputAutomationServiceFactory__new_0()
    Return 0
    Return 0
End Function
Function InputAutomationServiceFactory__initFields%(this%)
    InputAutomationServiceFactory__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    InputAutomationServiceFactory__uset_commonStrings(this, CommonStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function InputAutomationServiceFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    InputAutomationServiceFactory__initFields(this)
    Return 0
    Return 0
End Function
Function InputAutomationServiceFactory__new_0%()
    Local this%
    InputAutomationServiceFactory__clinit()
    this = jnew(jcid_InputAutomationServiceFactory, jsize_InputAutomationServiceFactory)
    InputAutomationServiceFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function InputAutomationServiceFactory__s_getInstance_0%()
    InputAutomationServiceFactory__clinit()
    Return InputAutomationServiceFactory__sget_inputAutomationServiceFactory()
    Return 0
    Return 0
End Function
Function InputAutomationServiceFactory__m_getService_2__pOO%(this%, p_bundle%, p_registration%)
    Local l_bundle%, l_registration%
    l_bundle = p_bundle
    l_registration = p_registration
    jm_putF_3__hSOS(InputAutomationServiceFactory__uget_logUtil(this), jgetf_START(InputAutomationServiceFactory__uget_commonStrings(this)), this, jr_str(jls_10ed00386f844b94))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return InputAutomationJFrame__s_getInstance_0()
    Return 0
    Return 0
End Function
Function InputAutomationServiceFactory__m_ungetService_3__pOOO%(this%, p_bundle%, p_registration%, p_service%)
    Local l_bundle%, l_registration%, l_service%
    l_bundle = p_bundle
    l_registration = p_registration
    l_service = p_service
    Return 0
    Return 0
End Function
; jstr jls_10ed00386f844b94 "getService"

