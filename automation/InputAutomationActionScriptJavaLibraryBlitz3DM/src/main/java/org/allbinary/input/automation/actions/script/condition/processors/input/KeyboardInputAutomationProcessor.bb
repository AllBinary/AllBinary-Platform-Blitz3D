; jpackage org.allbinary.input.automation.actions.script.condition.processors.input
; jclass KeyboardInputAutomationProcessor extends Object
Global KeyboardInputAutomationProcessor__sinit% = 0
Function KeyboardInputAutomationProcessor__clinit%()
    If (KeyboardInputAutomationProcessor__sinit <> 0) Then
        Return 0
    EndIf
    KeyboardInputAutomationProcessor__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function KeyboardInputAutomationProcessor__initFields%(this%)
    Return 0
    Return 0
End Function
Function KeyboardInputAutomationProcessor__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    KeyboardInputAutomationProcessor__initFields(this)
    Return 0
    Return 0
End Function
Function KeyboardInputAutomationProcessor__new_0%()
    Local this%
    KeyboardInputAutomationProcessor__clinit()
    this = jnew(jcid_KeyboardInputAutomationProcessor, jsize_KeyboardInputAutomationProcessor)
    KeyboardInputAutomationProcessor__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function KeyboardInputAutomationProcessor__s_process_1__pO%(p_keyActionScriptInputInterface%)
    Local l_keyActionScriptInputInterface%, l_logUtil%, l_commonStrings%, l_inputRobotInterface%
    Local l_integer%, l_index%, jfirst_N70549%, jfirst_N70748%, jfirst_N70090%, l_timeHelper%
    Local l_toLong%
    KeyboardInputAutomationProcessor__clinit()
    l_keyActionScriptInputInterface = p_keyActionScriptInputInterface
    l_logUtil = LogUtil__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_commonStrings = CommonStrings__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_putF_3__hSSS(l_logUtil, jr_concat(jgetf_START(CommonLabels__s_getInstance_0()), jm_toString_0(l_keyActionScriptInputInterface)), jr_str(jls_13374754436108f6), jgetf_PROCESS(l_commonStrings))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_inputRobotInterface = jm_getInputRobotInterface_0(l_keyActionScriptInputInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_integer = jm_getKeyArray_0(l_keyActionScriptInputInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_getDelayBetweenKeys_0(l_keyActionScriptInputInterface) = 0) Then
        l_index = 0
        jfirst_N70549 = 1
        Repeat
            If (Not jfirst_N70549) Then
                l_index = (l_index + 1)
            EndIf
            jfirst_N70549 = 0
            If (Not (l_index < jr_alen(jm_getKeyArray_0(l_keyActionScriptInputInterface)))) Then
                Exit
            EndIf
            If (jm_isPress_0(l_keyActionScriptInputInterface) <> 0) Then
                jm_keyPress_1__hO(l_inputRobotInterface, jr_aget(l_integer, l_index))
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
        Forever
        If (jexc <> 0) Then
            Return 0
        EndIf
        Thread__s_sleep_1__hU(jm_getTime_0(l_keyActionScriptInputInterface))
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_index = (jr_alen(jm_getKeyArray_0(l_keyActionScriptInputInterface)) - 1)
        jfirst_N70748 = 1
        Repeat
            If (Not jfirst_N70748) Then
                l_index = (l_index - 1)
            EndIf
            jfirst_N70748 = 0
            If (Not (l_index >= 0)) Then
                Exit
            EndIf
            If (jm_isRelease_0(l_keyActionScriptInputInterface) <> 0) Then
                jm_keyRelease_1__hO(l_inputRobotInterface, jr_aget(l_integer, l_index))
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
        Forever
        If (jexc <> 0) Then
            Return 0
        EndIf
    Else
        l_index = 0
        jfirst_N70090 = 1
        Repeat
            If (Not jfirst_N70090) Then
                l_index = (l_index + 1)
            EndIf
            jfirst_N70090 = 0
            If (Not (l_index < jr_alen(jm_getKeyArray_0(l_keyActionScriptInputInterface)))) Then
                Exit
            EndIf
            If (jm_isPress_0(l_keyActionScriptInputInterface) <> 0) Then
                jm_keyPress_1__hO(l_inputRobotInterface, jr_aget(l_integer, l_index))
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
            Thread__s_sleep_1__hU(jm_getTime_0(l_keyActionScriptInputInterface))
            If (jexc <> 0) Then
                Exit
            EndIf
            If (jm_isRelease_0(l_keyActionScriptInputInterface) <> 0) Then
                jm_keyRelease_1__hO(l_inputRobotInterface, jr_aget(l_integer, l_index))
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
            l_timeHelper = TimeDelayHelper__new_1(jm_getDelayBetweenKeys_0(l_keyActionScriptInputInterface))
            If (jexc <> 0) Then
                Exit
            EndIf
            l_toLong = 0
            While ((jm_isTimeTNT_0(l_timeHelper) = 0) Or (l_toLong > 6000))
                l_toLong = (l_toLong + 1)
                Thread__s_sleep_1__hI(50)
                If (jexc <> 0) Then
                    Exit
                EndIf
            Wend
            If (jexc <> 0) Then
                Exit
            EndIf
        Forever
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_13374754436108f6 "KeyInputAutomationProcessor"

