; jpackage org.allbinary.input.automation.robot.osgi
; jclass InputAutomationRobotOSGIServiceVisitor extends Object implements OSGIServiceVisitorInterface
; jfield InputAutomationRobotOSGIServiceVisitor logUtil commonStrings
Global InputAutomationRobotOSGIServiceVisitor__sinit% = 0
Function InputAutomationRobotOSGIServiceVisitor__clinit%()
    If (InputAutomationRobotOSGIServiceVisitor__sinit <> 0) Then
        Return 0
    EndIf
    InputAutomationRobotOSGIServiceVisitor__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function InputAutomationRobotOSGIServiceVisitor__initFields%(this%)
    InputAutomationRobotOSGIServiceVisitor__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    InputAutomationRobotOSGIServiceVisitor__uset_commonStrings(this, CommonStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function InputAutomationRobotOSGIServiceVisitor__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    InputAutomationRobotOSGIServiceVisitor__initFields(this)
    Return 0
    Return 0
End Function
Function InputAutomationRobotOSGIServiceVisitor__new_0%()
    Local this%
    InputAutomationRobotOSGIServiceVisitor__clinit()
    this = jnew(jcid_InputAutomationRobotOSGIServiceVisitor, jsize_InputAutomationRobotOSGIServiceVisitor)
    InputAutomationRobotOSGIServiceVisitor__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function InputAutomationRobotOSGIServiceVisitor__m_visit_1__pO%(this%, p_anyType%)
    Local l_anyType%
    l_anyType = p_anyType
    Return jm_visit_1__hO(this, l_anyType)
    Return 0
    Return 0
End Function
Function InputAutomationRobotOSGIServiceVisitor__m_visit_1__pO%(this%, p_osgiServiceInterface%)
    Local l_osgiServiceInterface%, l_inputAutomationRobotServiceInterface%, l_inputRobotInterfaceArray%
    Local l_index%, jfirst_N68955%, jt_0%, l_e%
    l_osgiServiceInterface = p_osgiServiceInterface
    Repeat
        jm_putF_3__hSOS(InputAutomationRobotOSGIServiceVisitor__uget_logUtil(this), jgetf_START(InputAutomationRobotOSGIServiceVisitor__uget_commonStrings(this)), this, jr_str(jls_9de70f6546b2452f))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_inputAutomationRobotServiceInterface = l_osgiServiceInterface
        l_inputRobotInterfaceArray = jm_getInputRobotInterfaceArray_0(l_inputAutomationRobotServiceInterface)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_index = 0
        jfirst_N68955 = 1
        Repeat
            If (Not jfirst_N68955) Then
                l_index = (l_index + 1)
            EndIf
            jfirst_N68955 = 0
            If (Not (l_index < jr_alen(l_inputRobotInterfaceArray))) Then
                Exit
            EndIf
            jm_putF_3__hSOS(InputAutomationRobotOSGIServiceVisitor__uget_logUtil(this), jr_concat(jr_str(jls_a9792fd5820b12f0), jm_getName_0(jr_aget(l_inputRobotInterfaceArray, l_index))), this, jr_str(jls_9de70f6546b2452f))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_add_1__hO(InputRobotFactory__s_getInstance_0(), jr_aget(l_inputRobotInterfaceArray, l_index))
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
        jm_put_4__hSOSU(InputAutomationRobotOSGIServiceVisitor__uget_logUtil(this), jgetf_EXCEPTION(InputAutomationRobotOSGIServiceVisitor__uget_commonStrings(this)), this, jr_str(jls_9de70f6546b2452f), l_e)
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
; jstr jls_a9792fd5820b12f0 "Adding: "

