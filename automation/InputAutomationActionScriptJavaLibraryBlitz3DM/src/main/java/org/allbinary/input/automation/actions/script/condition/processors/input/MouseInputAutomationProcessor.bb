; jpackage org.allbinary.input.automation.actions.script.condition.processors.input
; jclass MouseInputAutomationProcessor extends Object
Global MouseInputAutomationProcessor__sinit% = 0
Function MouseInputAutomationProcessor__clinit%()
    If (MouseInputAutomationProcessor__sinit <> 0) Then
        Return 0
    EndIf
    MouseInputAutomationProcessor__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function MouseInputAutomationProcessor__initFields%(this%)
    Return 0
    Return 0
End Function
Function MouseInputAutomationProcessor__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    MouseInputAutomationProcessor__initFields(this)
    Return 0
    Return 0
End Function
Function MouseInputAutomationProcessor__new_0%()
    Local this%
    MouseInputAutomationProcessor__clinit()
    this = jnew(jcid_MouseInputAutomationProcessor, jsize_MouseInputAutomationProcessor)
    MouseInputAutomationProcessor__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function MouseInputAutomationProcessor__s_process_1__pO%(p_mouseActionScriptInputInterface%)
    Local l_mouseActionScriptInputInterface%, l_logUtil%, l_commonStrings%, l_inputRobotInterface%
    Local jt_0%
    MouseInputAutomationProcessor__clinit()
    l_mouseActionScriptInputInterface = p_mouseActionScriptInputInterface
    l_logUtil = LogUtil__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_commonStrings = CommonStrings__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_putF_3__hSSS(l_logUtil, jm_toString_0(jm_appendint_1__hI(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(StringMaker__new_0(), jr_str(jls_12a8c2fec8bd8f4c)), jm_toString_0(jm_getPoint_0(l_mouseActionScriptInputInterface))), jr_str(jls_d4775c7dc099e760)), jm_getButtonClicks_0(l_mouseActionScriptInputInterface))), jr_str(jls_66850357b3f0a5e0), jgetf_PROCESS(l_commonStrings))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_inputRobotInterface = jm_getInputRobotInterface_0(l_mouseActionScriptInputInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jt_0 = (jgetf_x(jm_getPoint_0(l_mouseActionScriptInputInterface)) <> ($FFFFFFFF))
    If jt_0 Then
        jt_0 = (jgetf_y(jm_getPoint_0(l_mouseActionScriptInputInterface)) <> ($FFFFFFFF))
    EndIf
    If jt_0 Then
        jm_mouseMove_1__hU(l_inputRobotInterface, jm_getPoint_0(l_mouseActionScriptInputInterface))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Thread__s_sleep_1__hU(jm_getTime_0(l_mouseActionScriptInputInterface))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_getButtonClicks_0(l_mouseActionScriptInputInterface) <> 0) Then
        jm_mousePress_1__hI(l_inputRobotInterface, jm_getButtonClicks_0(l_mouseActionScriptInputInterface))
        If (jexc <> 0) Then
            Return 0
        EndIf
        Thread__s_sleep_1__hU(jm_getTime_0(l_mouseActionScriptInputInterface))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_mouseRelease_1__hI(l_inputRobotInterface, jm_getButtonClicks_0(l_mouseActionScriptInputInterface))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Thread__s_sleep_1__hU(jm_getTime_0(l_mouseActionScriptInputInterface))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_12a8c2fec8bd8f4c "Start - Processing Mouse Input at: "
; jstr jls_66850357b3f0a5e0 "MouseInputAutomationProcessor"
; jstr jls_d4775c7dc099e760 " clicks: "

