; jpackage org.allbinary.input.automation.module.osgi
; jclass InputAutomationModuleOSGIServiceVisitor extends Object implements OSGIServiceVisitorInterface
; jfield InputAutomationModuleOSGIServiceVisitor logUtil commonStrings
Global InputAutomationModuleOSGIServiceVisitor__sinit% = 0
Function InputAutomationModuleOSGIServiceVisitor__clinit%()
    If (InputAutomationModuleOSGIServiceVisitor__sinit <> 0) Then
        Return 0
    EndIf
    InputAutomationModuleOSGIServiceVisitor__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function InputAutomationModuleOSGIServiceVisitor__initFields%(this%)
    InputAutomationModuleOSGIServiceVisitor__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    InputAutomationModuleOSGIServiceVisitor__uset_commonStrings(this, CommonStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function InputAutomationModuleOSGIServiceVisitor__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    InputAutomationModuleOSGIServiceVisitor__initFields(this)
    Return 0
    Return 0
End Function
Function InputAutomationModuleOSGIServiceVisitor__new_0%()
    Local this%
    InputAutomationModuleOSGIServiceVisitor__clinit()
    this = jnew(jcid_InputAutomationModuleOSGIServiceVisitor, jsize_InputAutomationModuleOSGIServiceVisitor)
    InputAutomationModuleOSGIServiceVisitor__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function InputAutomationModuleOSGIServiceVisitor__m_visit_1__pO%(this%, p_anyType%)
    Local l_anyType%
    l_anyType = p_anyType
    Return jm_visit_1__hO(this, l_anyType)
    Return 0
    Return 0
End Function
Function InputAutomationModuleOSGIServiceVisitor__m_visit_1__pO%(this%, p_osgiServiceInterface%)
    Local l_osgiServiceInterface%, l_inputAutomationModuleService%, l_inputAutomationModuleInterfaceArray%
    Local l_index%, jfirst_N68828%, jt_0%, l_e%
    l_osgiServiceInterface = p_osgiServiceInterface
    Repeat
        l_inputAutomationModuleService = l_osgiServiceInterface
        l_inputAutomationModuleInterfaceArray = jm_getInputAutomationModuleInterfaceArray_0(l_inputAutomationModuleService)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_index = 0
        jfirst_N68828 = 1
        Repeat
            If (Not jfirst_N68828) Then
                l_index = (l_index + 1)
            EndIf
            jfirst_N68828 = 0
            If (Not (l_index < jr_alen(l_inputAutomationModuleInterfaceArray))) Then
                Exit
            EndIf
            jm_onAdd_1__hU(InputAutomationJFrame__s_getInstance_0(), InputAutomationConfigurationUtil__s_getChangeEvent_1__hO(jr_aget(l_inputAutomationModuleInterfaceArray, l_index)))
            If (jexc <> 0) Then
                Exit
            EndIf
        Forever
        If (jexc <> 0) Then
            Exit
        EndIf
        Return 1
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        jm_put_4__hSOSU(InputAutomationModuleOSGIServiceVisitor__uget_logUtil(this), jgetf_EXCEPTION(InputAutomationModuleOSGIServiceVisitor__uget_commonStrings(this)), this, jr_str(jls_9de70f6546b2452f), l_e)
        If (jexc <> 0) Then
            Return 0
        EndIf
        Return 0
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_9de70f6546b2452f "visit"

