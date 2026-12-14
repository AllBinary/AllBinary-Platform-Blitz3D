; jpackage org.allbinary.input.motion.gesture.observer
; jclass ReleaseControlledMotionGestureListener extends Object implements MotionGestureEventListener
; jfield ReleaseControlledMotionGestureListener logUtil commonStrings currentMotionGesture isMouseGestureOccurring motionGestureCollection signed
Global ReleaseControlledMotionGestureListener__sinit% = 0
Function ReleaseControlledMotionGestureListener__clinit%()
    If (ReleaseControlledMotionGestureListener__sinit <> 0) Then
        Return 0
    EndIf
    ReleaseControlledMotionGestureListener__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function ReleaseControlledMotionGestureListener__initFields%(this%)
    ReleaseControlledMotionGestureListener__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ReleaseControlledMotionGestureListener__uset_commonStrings(this, CommonStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ReleaseControlledMotionGestureListener__uset_currentMotionGesture(this, jgetf_NO_MOTION(TouchMotionGestureFactory__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    ReleaseControlledMotionGestureListener__uset_isMouseGestureOccurring(this, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ReleaseControlledMotionGestureListener__uset_motionGestureCollection(this, BasicArrayListD__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ReleaseControlledMotionGestureListener__init_1%(this%, p_signed%)
    Local l_signed%
    l_signed = p_signed
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ReleaseControlledMotionGestureListener__initFields(this)
    jm_putF_3__hSOS(ReleaseControlledMotionGestureListener__uget_logUtil(this), jgetf_START(ReleaseControlledMotionGestureListener__uget_commonStrings(this)), this, jgetf_CONSTRUCTOR(ReleaseControlledMotionGestureListener__uget_commonStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    ReleaseControlledMotionGestureListener__uset_signed(this, l_signed)
    Return 0
    Return 0
End Function
Function ReleaseControlledMotionGestureListener__new_1%(p_signed%)
    Local this%
    ReleaseControlledMotionGestureListener__clinit()
    this = jnew(jcid_ReleaseControlledMotionGestureListener, jsize_ReleaseControlledMotionGestureListener)
    ReleaseControlledMotionGestureListener__init_1(this, p_signed)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ReleaseControlledMotionGestureListener__m_onEvent_1__pO%(this%, p_eventObject%)
    Local l_eventObject%
    l_eventObject = p_eventObject
    ForcedLogUtil__s_log_2__hSO(jgetf_NOT_IMPLEMENTED(ReleaseControlledMotionGestureListener__uget_commonStrings(this)), this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ReleaseControlledMotionGestureListener__m_onUpMotionGestureEvent_1__pO%(this%, p_ev%)
    Local l_ev%
    l_ev = p_ev
    jm_onMotionGestureEvent_1__hO__xMotionGestureEvent(this, l_ev)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ReleaseControlledMotionGestureListener__m_onDownMotionGestureEvent_1__pO%(this%, p_ev%)
    Local l_ev%
    l_ev = p_ev
    jm_onMotionGestureEvent_1__hO__xMotionGestureEvent(this, l_ev)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ReleaseControlledMotionGestureListener__m_onLeftMotionGestureEvent_1__pO%(this%, p_ev%)
    Local l_ev%
    l_ev = p_ev
    jm_onMotionGestureEvent_1__hO__xMotionGestureEvent(this, l_ev)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ReleaseControlledMotionGestureListener__m_onRightMotionGestureEvent_1__pO%(this%, p_ev%)
    Local l_ev%
    l_ev = p_ev
    jm_onMotionGestureEvent_1__hO__xMotionGestureEvent(this, l_ev)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ReleaseControlledMotionGestureListener__m_onDiagonalDownRightMotionGestureEvent_1__pO%(this%, p_ev%)
    Local l_ev%
    l_ev = p_ev
    jm_onMotionGestureEvent_1__hO__xMotionGestureEvent(this, l_ev)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ReleaseControlledMotionGestureListener__m_onDiagonalDownLeftMotionGestureEvent_1__pO%(this%, p_ev%)
    Local l_ev%
    l_ev = p_ev
    jm_onMotionGestureEvent_1__hO__xMotionGestureEvent(this, l_ev)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ReleaseControlledMotionGestureListener__m_onDiagonalUpRightMotionGestureEvent_1__pO%(this%, p_ev%)
    Local l_ev%
    l_ev = p_ev
    jm_onMotionGestureEvent_1__hO__xMotionGestureEvent(this, l_ev)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ReleaseControlledMotionGestureListener__m_onDiagonalUpLeftMotionGestureEvent_1__pO%(this%, p_ev%)
    Local l_ev%
    l_ev = p_ev
    jm_onMotionGestureEvent_1__hO__xMotionGestureEvent(this, l_ev)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ReleaseControlledMotionGestureListener__m_onPressedMotionGestureEvent_1__pO%(this%, p_ev%)
    Local l_ev%
    l_ev = p_ev
    ReleaseControlledMotionGestureListener__uset_isMouseGestureOccurring(this, 1)
    ReleaseControlledMotionGestureListener__uset_currentMotionGesture(this, jgetf_NO_MOTION(TouchMotionGestureFactory__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_onMotionGestureEvent_1__hO__xMotionGestureEvent(this, l_ev)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ReleaseControlledMotionGestureListener__m_onScrolledMotionGestureEvent_1__pO%(this%, p_motionGestureEvent%)
    Local l_motionGestureEvent%
    l_motionGestureEvent = p_motionGestureEvent
    Return 0
    Return 0
End Function
Function ReleaseControlledMotionGestureListener__m_released_1__pO%(this%, p_ev%)
    Local l_ev%, jt_0%, l_e%
    l_ev = p_ev
    Repeat
        If (ReleaseControlledMotionGestureListener__uget_isMouseGestureOccurring(this) = 0) Then
            Return 0
        EndIf
        ReleaseControlledMotionGestureListener__uset_isMouseGestureOccurring(this, 0)
        jm_onMotionGestureCompleted_1__hO(ReleaseControlledMotionGestureListener__uget_signed(this), ReleaseControlledMotionGestureListener__uget_motionGestureCollection(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_clear_0(ReleaseControlledMotionGestureListener__uget_motionGestureCollection(this))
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
        jm_put_4__hSOSU(ReleaseControlledMotionGestureListener__uget_logUtil(this), jm_toString_0(jm_append_1__hS(jm_append_1__hS(StringMaker__new_0(), jgetf_EXCEPTION_LABEL(ReleaseControlledMotionGestureListener__uget_commonStrings(this))), jm_toString_1__hU(StringUtil__s_getInstance_0(), jm_getMotionGesture_0(l_ev)))), this, jr_str(jls_123fead502463879), l_e)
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
Function ReleaseControlledMotionGestureListener__m_onMotionGestureEvent_1__pO%(this%, p_ev%)
    Local l_ev%, l_motionGestureInput%
    l_ev = p_ev
    If (ReleaseControlledMotionGestureListener__uget_isMouseGestureOccurring(this) = 0) Then
        Return 0
    EndIf
    l_motionGestureInput = jm_getMotionGesture_0(l_ev)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_motionGestureInput = jgetf_PRESSED(TouchMotionGestureFactory__s_getInstance_0())) Then
        jm_onPressedMotionGestureEvent_1__hO__xMotionGestureEvent(this, l_ev)
        If (jexc <> 0) Then
            Return 0
        EndIf
    ElseIf (l_motionGestureInput = jgetf_RELEASED(TouchMotionGestureFactory__s_getInstance_0())) Then
        jm_released_1__hO__xMotionGestureEvent(this, l_ev)
        If (jexc <> 0) Then
            Return 0
        EndIf
    Else
        If (ReleaseControlledMotionGestureListener__uget_currentMotionGesture(this) <> l_motionGestureInput) Then
            ReleaseControlledMotionGestureListener__uset_currentMotionGesture(this, l_motionGestureInput)
            jm_add_1__hU(ReleaseControlledMotionGestureListener__uget_motionGestureCollection(this), jm_getMotionGesture_0(l_ev))
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_123fead502463879 "release"

