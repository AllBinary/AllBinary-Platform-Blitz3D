; jpackage org.allbinary.game.input.motion.action
; jclass SingleKeyPressGameKeyFromMotionGestureEventListener extends CompleteMotionGestureInputEventListener
; jfield SingleKeyPressGameKeyFromMotionGestureEventListener logUtil
Global SingleKeyPressGameKeyFromMotionGestureEventListener__sinit% = 0
Function SingleKeyPressGameKeyFromMotionGestureEventListener__clinit%()
    If (SingleKeyPressGameKeyFromMotionGestureEventListener__sinit <> 0) Then
        Return 0
    EndIf
    SingleKeyPressGameKeyFromMotionGestureEventListener__sinit = 1
    CompleteMotionGestureInputEventListener__clinit()
    Return 0
    Return 0
End Function
Function SingleKeyPressGameKeyFromMotionGestureEventListener__initFields%(this%)
    SingleKeyPressGameKeyFromMotionGestureEventListener__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function SingleKeyPressGameKeyFromMotionGestureEventListener__init_0%(this%)
    CompleteMotionGestureInputEventListener__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return SingleKeyPressGameKeyFromMotionGestureEventListener__initFields(this)
    Return 0
End Function
Function SingleKeyPressGameKeyFromMotionGestureEventListener__new_0%()
    Local this%
    SingleKeyPressGameKeyFromMotionGestureEventListener__clinit()
    this = jnew(jcid_SingleKeyPressGameKeyFromMotionGestureEventListener, jsize_SingleKeyPressGameKeyFromMotionGestureEventListener)
    SingleKeyPressGameKeyFromMotionGestureEventListener__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function SingleKeyPressGameKeyFromMotionGestureEventListener__m_onEvent_1__pO%(this%, p_eventObject%)
    Local l_eventObject%
    l_eventObject = p_eventObject
    ForcedLogUtil__s_log_2__hSO(jgetf_PERFORMANCE_MESSAGE(EventStrings__s_getInstance_0()), this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function SingleKeyPressGameKeyFromMotionGestureEventListener__m_onCompleteMotionGestureInputEvent_1__pO%(this%, p_completeMotionGestureInputEvent%)
    Local l_completeMotionGestureInputEvent%, l_gameKeyCompleteMotionGestureInputEvent%, l_gameKeyEvent%
    Local jt_0%, l_e%, l_commonStrings%
    l_completeMotionGestureInputEvent = p_completeMotionGestureInputEvent
    Repeat
        l_gameKeyCompleteMotionGestureInputEvent = l_completeMotionGestureInputEvent
        l_gameKeyEvent = jm_getGameKeyEvent_0(l_gameKeyCompleteMotionGestureInputEvent)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_fireEvent_1__hO__xGameKeyEvent(PressGameKeyEventHandler__s_getInstance_0(), l_gameKeyEvent)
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
        jm_put_4__hSOSU(SingleKeyPressGameKeyFromMotionGestureEventListener__uget_logUtil(this), jgetf_EXCEPTION(l_commonStrings), this, jr_str(jls_ba8e25c73b574916), l_e)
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
; jstr jls_ba8e25c73b574916 "onCompleteMotionGestureInputEvent"

