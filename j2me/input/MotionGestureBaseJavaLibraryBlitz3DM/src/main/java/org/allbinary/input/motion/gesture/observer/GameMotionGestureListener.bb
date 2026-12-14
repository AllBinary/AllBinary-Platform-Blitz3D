; jpackage org.allbinary.input.motion.gesture.observer
; jclass GameMotionGestureListener extends Object implements MotionGestureEventListener
; jfield GameMotionGestureListener logUtil commonStrings motionGestureCollection touchGestureCollection signed
Global GameMotionGestureListener__sinit% = 0
Function GameMotionGestureListener__clinit%()
    If (GameMotionGestureListener__sinit <> 0) Then
        Return 0
    EndIf
    GameMotionGestureListener__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function GameMotionGestureListener__initFields%(this%)
    GameMotionGestureListener__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameMotionGestureListener__uset_commonStrings(this, CommonStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameMotionGestureListener__uset_motionGestureCollection(this, BasicArrayListD__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameMotionGestureListener__uset_touchGestureCollection(this, BasicArrayListD__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GameMotionGestureListener__init_1%(this%, p_signed%)
    Local l_signed%
    l_signed = p_signed
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameMotionGestureListener__initFields(this)
    jm_putF_3__hSOS(GameMotionGestureListener__uget_logUtil(this), jgetf_START(GameMotionGestureListener__uget_commonStrings(this)), this, jgetf_CONSTRUCTOR(GameMotionGestureListener__uget_commonStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameMotionGestureListener__uset_signed(this, l_signed)
    Return 0
    Return 0
End Function
Function GameMotionGestureListener__new_1%(p_signed%)
    Local this%
    GameMotionGestureListener__clinit()
    this = jnew(jcid_GameMotionGestureListener, jsize_GameMotionGestureListener)
    GameMotionGestureListener__init_1(this, p_signed)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function GameMotionGestureListener__m_onEvent_1__pO%(this%, p_eventObject%)
    Local l_eventObject%
    l_eventObject = p_eventObject
    ForcedLogUtil__s_log_2__hSO(jgetf_NOT_IMPLEMENTED(GameMotionGestureListener__uget_commonStrings(this)), this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GameMotionGestureListener__m_onUpMotionGestureEvent_1__pO%(this%, p_ev%)
    Local l_ev%
    l_ev = p_ev
    jm_onMotionGestureEvent_1__hO__xMotionGestureEvent(this, l_ev)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GameMotionGestureListener__m_onDownMotionGestureEvent_1__pO%(this%, p_ev%)
    Local l_ev%
    l_ev = p_ev
    jm_onMotionGestureEvent_1__hO__xMotionGestureEvent(this, l_ev)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GameMotionGestureListener__m_onLeftMotionGestureEvent_1__pO%(this%, p_ev%)
    Local l_ev%
    l_ev = p_ev
    jm_onMotionGestureEvent_1__hO__xMotionGestureEvent(this, l_ev)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GameMotionGestureListener__m_onRightMotionGestureEvent_1__pO%(this%, p_ev%)
    Local l_ev%
    l_ev = p_ev
    jm_onMotionGestureEvent_1__hO__xMotionGestureEvent(this, l_ev)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GameMotionGestureListener__m_onDiagonalDownRightMotionGestureEvent_1__pO%(this%, p_ev%)
    Local l_ev%
    l_ev = p_ev
    jm_onMotionGestureEvent_1__hO__xMotionGestureEvent(this, l_ev)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GameMotionGestureListener__m_onDiagonalDownLeftMotionGestureEvent_1__pO%(this%, p_ev%)
    Local l_ev%
    l_ev = p_ev
    jm_onMotionGestureEvent_1__hO__xMotionGestureEvent(this, l_ev)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GameMotionGestureListener__m_onDiagonalUpRightMotionGestureEvent_1__pO%(this%, p_ev%)
    Local l_ev%
    l_ev = p_ev
    jm_onMotionGestureEvent_1__hO__xMotionGestureEvent(this, l_ev)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GameMotionGestureListener__m_onDiagonalUpLeftMotionGestureEvent_1__pO%(this%, p_ev%)
    Local l_ev%
    l_ev = p_ev
    jm_onMotionGestureEvent_1__hO__xMotionGestureEvent(this, l_ev)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GameMotionGestureListener__m_onPressedMotionGestureEvent_1__pO%(this%, p_ev%)
    Local l_ev%
    l_ev = p_ev
    jm_add_1__hU(GameMotionGestureListener__uget_touchGestureCollection(this), jm_getMotionGesture_0(l_ev))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GameMotionGestureListener__m_released_1__pO%(this%, p_ev%)
    Local l_ev%, jt_0%, l_e%, l_stringBuffer%
    l_ev = p_ev
    Repeat
        jm_add_1__hU(GameMotionGestureListener__uget_touchGestureCollection(this), jm_getMotionGesture_0(l_ev))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_onMotionGestureCompleted_1__hO(GameMotionGestureListener__uget_signed(this), GameMotionGestureListener__uget_touchGestureCollection(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_clear_0(GameMotionGestureListener__uget_touchGestureCollection(this))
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
        l_stringBuffer = StringMaker__new_0()
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_append_1__hS(l_stringBuffer, jgetf_EXCEPTION_LABEL(GameMotionGestureListener__uget_commonStrings(this)))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_append_1__hS(l_stringBuffer, jm_toString_1__hU(StringUtil__s_getInstance_0(), jm_getMotionGesture_0(l_ev)))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_put_4__hSOSU(GameMotionGestureListener__uget_logUtil(this), jm_toString_0(l_stringBuffer), this, jr_str(jls_123fead502463879), l_e)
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
Function GameMotionGestureListener__m_onScrolledMotionGestureEvent_1__pO%(this%, p_motionGestureEvent%)
    Local l_motionGestureEvent%
    l_motionGestureEvent = p_motionGestureEvent
    Return 0
    Return 0
End Function
Function GameMotionGestureListener__m_onMotionGestureEvent_1__pO%(this%, p_ev%)
    Local l_ev%, l_motionGestureInput%, jt_0%, l_e%, l_stringBuffer%
    l_ev = p_ev
    Repeat
        l_motionGestureInput = jm_getMotionGesture_0(l_ev)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (l_motionGestureInput = jgetf_PRESSED(TouchMotionGestureFactory__s_getInstance_0())) Then
            jm_onPressedMotionGestureEvent_1__hO__xMotionGestureEvent(this, l_ev)
            If (jexc <> 0) Then
                Exit
            EndIf
        ElseIf (l_motionGestureInput = jgetf_RELEASED(TouchMotionGestureFactory__s_getInstance_0())) Then
            jm_released_1__hO__xMotionGestureEvent(this, l_ev)
            If (jexc <> 0) Then
                Exit
            EndIf
        Else
            jm_add_1__hO__xMotionGestureInput(GameMotionGestureListener__uget_motionGestureCollection(this), l_motionGestureInput)
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_onMotionGestureCompleted_1__hO(GameMotionGestureListener__uget_signed(this), GameMotionGestureListener__uget_motionGestureCollection(this))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_clear_0(GameMotionGestureListener__uget_motionGestureCollection(this))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_clear_0(GameMotionGestureListener__uget_touchGestureCollection(this))
            If (jexc <> 0) Then
                Exit
            EndIf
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
        l_stringBuffer = StringMaker__new_0()
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_append_1__hS(l_stringBuffer, jgetf_EXCEPTION_LABEL(GameMotionGestureListener__uget_commonStrings(this)))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_append_1__hS(l_stringBuffer, jm_toString_1__hU(StringUtil__s_getInstance_0(), jm_getMotionGesture_0(l_ev)))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_put_4__hSOSU(GameMotionGestureListener__uget_logUtil(this), jm_toString_0(l_stringBuffer), this, jr_str(jls_570fff28a163312d), l_e)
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
; jstr jls_123fead502463879 "release"
; jstr jls_570fff28a163312d "onMotionGestureEvent"

