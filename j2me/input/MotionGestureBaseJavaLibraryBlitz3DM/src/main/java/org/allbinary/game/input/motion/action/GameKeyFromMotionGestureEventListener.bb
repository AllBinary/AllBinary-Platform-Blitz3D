; jpackage org.allbinary.game.input.motion.action
; jclass GameKeyFromMotionGestureEventListener extends CompleteMotionGestureInputEventListener
; jfield GameKeyFromMotionGestureEventListener logUtil previousGameKeyEvent
Global GameKeyFromMotionGestureEventListener__sinit% = 0
Function GameKeyFromMotionGestureEventListener__clinit%()
    If (GameKeyFromMotionGestureEventListener__sinit <> 0) Then
        Return 0
    EndIf
    GameKeyFromMotionGestureEventListener__sinit = 1
    CompleteMotionGestureInputEventListener__clinit()
    Return 0
    Return 0
End Function
Function GameKeyFromMotionGestureEventListener__initFields%(this%)
    GameKeyFromMotionGestureEventListener__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameKeyFromMotionGestureEventListener__uset_previousGameKeyEvent(this, GameKeyEvent__sget_NONE())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GameKeyFromMotionGestureEventListener__init_0%(this%)
    CompleteMotionGestureInputEventListener__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return GameKeyFromMotionGestureEventListener__initFields(this)
    Return 0
End Function
Function GameKeyFromMotionGestureEventListener__new_0%()
    Local this%
    GameKeyFromMotionGestureEventListener__clinit()
    this = jnew(jcid_GameKeyFromMotionGestureEventListener, jsize_GameKeyFromMotionGestureEventListener)
    GameKeyFromMotionGestureEventListener__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function GameKeyFromMotionGestureEventListener__m_onEvent_1__pO%(this%, p_eventObject%)
    Local l_eventObject%
    l_eventObject = p_eventObject
    ForcedLogUtil__s_log_2__hSO(jgetf_PERFORMANCE_MESSAGE(EventStrings__s_getInstance_0()), this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GameKeyFromMotionGestureEventListener__m_onCompleteMotionGestureInputEvent_1__pO%(this%, p_completeMotionGestureInputEvent%)
    Local l_completeMotionGestureInputEvent%, l_gameKeyCompleteMotionGestureInputEvent%, l_gameKeyEvent%
    Local jt_0%, jt_1%, l_e%, l_commonStrings%
    l_completeMotionGestureInputEvent = p_completeMotionGestureInputEvent
    Repeat
        l_gameKeyCompleteMotionGestureInputEvent = l_completeMotionGestureInputEvent
        l_gameKeyEvent = jm_getGameKeyEvent_0(l_gameKeyCompleteMotionGestureInputEvent)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (l_gameKeyEvent <> GameKeyFromMotionGestureEventListener__uget_previousGameKeyEvent(this)) Then
            If (GameKeyFromMotionGestureEventListener__uget_previousGameKeyEvent(this) <> GameKeyEvent__sget_NONE()) Then
                jm_fireEvent_1__hO(UpGameKeyEventHandler__s_getInstance_0(), GameKeyFromMotionGestureEventListener__uget_previousGameKeyEvent(this))
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
            GameKeyFromMotionGestureEventListener__uset_previousGameKeyEvent(this, l_gameKeyEvent)
            jt_0 = (l_gameKeyEvent <> 0)
            If jt_0 Then
                jt_0 = (l_gameKeyEvent <> GameKeyEvent__sget_NONE())
            EndIf
            If jt_0 Then
                jm_fireEvent_1__hO__xGameKeyEvent(DownGameKeyEventHandler__s_getInstance_0(), l_gameKeyEvent)
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
        EndIf
        Exit
    Forever
    jt_1 = (jexc <> 0)
    If jt_1 Then
        jt_1 = (jr_catch(jcid_Exception))
    EndIf
    If jt_1 Then
        l_e = jexc
        jexc = 0
        l_commonStrings = CommonStrings__s_getInstance_0()
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_put_4__hSOSU(GameKeyFromMotionGestureEventListener__uget_logUtil(this), jgetf_EXCEPTION(l_commonStrings), this, jr_str(jls_ba8e25c73b574916), l_e)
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

