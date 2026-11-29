; jpackage org.allbinary.game.input.motion.action
; jclass NoCompleteMotionGestureInputEventListener extends CompleteMotionGestureInputEventListener
Global NoCompleteMotionGestureInputEventListener__sinit% = 0
Global NoCompleteMotionGestureInputEventListener__sv_instance% = 0
Function NoCompleteMotionGestureInputEventListener__sget_instance%()
    NoCompleteMotionGestureInputEventListener__clinit()
    Return NoCompleteMotionGestureInputEventListener__sv_instance
    Return 0
End Function
Function NoCompleteMotionGestureInputEventListener__sset_instance%(v%)
    NoCompleteMotionGestureInputEventListener__clinit()
    NoCompleteMotionGestureInputEventListener__sv_instance = v
    Return v
    Return 0
End Function
Function NoCompleteMotionGestureInputEventListener__clinit%()
    If (NoCompleteMotionGestureInputEventListener__sinit <> 0) Then
        Return 0
    EndIf
    NoCompleteMotionGestureInputEventListener__sinit = 1
    CompleteMotionGestureInputEventListener__clinit()
    NoCompleteMotionGestureInputEventListener__sv_instance = NoCompleteMotionGestureInputEventListener__new_0()
    Return 0
    Return 0
End Function
Function NoCompleteMotionGestureInputEventListener__initFields%(this%)
    Return 0
    Return 0
End Function
Function NoCompleteMotionGestureInputEventListener__init_0%(this%)
    CompleteMotionGestureInputEventListener__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    NoCompleteMotionGestureInputEventListener__initFields(this)
    Return 0
    Return 0
End Function
Function NoCompleteMotionGestureInputEventListener__new_0%()
    Local this%
    NoCompleteMotionGestureInputEventListener__clinit()
    this = jnew(jcid_NoCompleteMotionGestureInputEventListener, jsize_NoCompleteMotionGestureInputEventListener)
    NoCompleteMotionGestureInputEventListener__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function NoCompleteMotionGestureInputEventListener__m_onEvent_1__pO%(this%, p_eventObject%)
    Local l_eventObject%
    l_eventObject = p_eventObject
    ForcedLogUtil__s_log_2__hSO(jgetf_PERFORMANCE_MESSAGE(EventStrings__s_getInstance_0()), this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function NoCompleteMotionGestureInputEventListener__m_onCompleteMotionGestureInputEvent_1__pO%(this%, p_completeMotionGestureInputEvent%)
    Local l_completeMotionGestureInputEvent%
    l_completeMotionGestureInputEvent = p_completeMotionGestureInputEvent
    Return 0
    Return 0
End Function
Function NoCompleteMotionGestureInputEventListener__s_getInstance_0%()
    NoCompleteMotionGestureInputEventListener__clinit()
    Return NoCompleteMotionGestureInputEventListener__sget_instance()
    Return 0
    Return 0
End Function

