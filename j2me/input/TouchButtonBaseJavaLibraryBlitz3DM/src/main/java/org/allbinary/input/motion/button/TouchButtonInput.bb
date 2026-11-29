; jpackage org.allbinary.input.motion.button
; jclass TouchButtonInput extends Input implements GameKeyEventSourceInterface
; jfield TouchButtonInput logUtil gameKeyEventFactory TOUCH_BUTTON_SOURCE_ID gameKeyEvent
Global TouchButtonInput__sinit% = 0
Function TouchButtonInput__clinit%()
    If (TouchButtonInput__sinit <> 0) Then
        Return 0
    EndIf
    TouchButtonInput__sinit = 1
    Input__clinit()
    Return 0
    Return 0
End Function
Function TouchButtonInput__initFields%(this%)
    TouchButtonInput__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    TouchButtonInput__uset_gameKeyEventFactory(this, GameKeyEventFactory__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    TouchButtonInput__uset_TOUCH_BUTTON_SOURCE_ID(this, jgetf_TOUCH_BUTTON_SOURCE_ID(TouchButtonInput__uget_gameKeyEventFactory(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    TouchButtonInput__uset_gameKeyEvent(this, GameKeyEvent__sget_NONE())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function TouchButtonInput__init_2%(this%, p_id%, p_name%)
    Local l_id%, l_name%, l_inputFactory%
    l_id = p_id
    l_name = p_name
    Input__init_2(this, l_id, l_name)
    If (jexc <> 0) Then
        Return 0
    EndIf
    TouchButtonInput__initFields(this)
    l_inputFactory = InputFactory__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_2__hIO(l_inputFactory, jm_getId_0(this), this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function TouchButtonInput__new_2%(p_id%, p_name%)
    Local this%
    TouchButtonInput__clinit()
    this = jnew(jcid_TouchButtonInput, jsize_TouchButtonInput)
    TouchButtonInput__init_2(this, p_id, p_name)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function TouchButtonInput__m_update_1__pO%(this%, p_inputToGameKeyMapping%)
    Local l_inputToGameKeyMapping%, l_gameKey%, jt_0%, l_e%, l_commonStrings%
    l_inputToGameKeyMapping = p_inputToGameKeyMapping
    Repeat
        l_gameKey = jm_getInstance_1__hI(l_inputToGameKeyMapping, jm_getId_0(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        TouchButtonInput__uset_gameKeyEvent(this, jm_getInstanceForInput_2__hOO(TouchButtonInput__uget_gameKeyEventFactory(this), this, l_gameKey))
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
        l_commonStrings = CommonStrings__s_getInstance_0()
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_put_4__hSOSU(TouchButtonInput__uget_logUtil(this), jgetf_EXCEPTION(l_commonStrings), this, jgetf_UPDATE(l_commonStrings), l_e)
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
Function TouchButtonInput__m_getSourceId_0%(this%)
    Return TouchButtonInput__uget_TOUCH_BUTTON_SOURCE_ID(this)
    Return 0
    Return 0
End Function
Function TouchButtonInput__m_getGameKeyEvent_0%(this%)
    Return TouchButtonInput__uget_gameKeyEvent(this)
    Return 0
    Return 0
End Function

