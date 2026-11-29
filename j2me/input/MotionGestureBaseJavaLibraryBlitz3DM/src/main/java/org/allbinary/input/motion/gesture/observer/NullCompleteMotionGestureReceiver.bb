; jpackage org.allbinary.input.motion.gesture.observer
; jclass NullCompleteMotionGestureReceiver extends Object implements CompleteMotionGestureListenerInterface
; jfield NullCompleteMotionGestureReceiver logUtil
Global NullCompleteMotionGestureReceiver__sinit% = 0
Function NullCompleteMotionGestureReceiver__clinit%()
    If (NullCompleteMotionGestureReceiver__sinit <> 0) Then
        Return 0
    EndIf
    NullCompleteMotionGestureReceiver__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function NullCompleteMotionGestureReceiver__initFields%(this%)
    NullCompleteMotionGestureReceiver__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function NullCompleteMotionGestureReceiver__init_0%(this%)
    Local l_commonStrings%
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    NullCompleteMotionGestureReceiver__initFields(this)
    l_commonStrings = CommonStrings__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_putF_3__hSOS(NullCompleteMotionGestureReceiver__uget_logUtil(this), jr_str(jls_b6ae651c3f1b63c0), this, jgetf_CONSTRUCTOR(l_commonStrings))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function NullCompleteMotionGestureReceiver__new_0%()
    Local this%
    NullCompleteMotionGestureReceiver__clinit()
    this = jnew(jcid_NullCompleteMotionGestureReceiver, jsize_NullCompleteMotionGestureReceiver)
    NullCompleteMotionGestureReceiver__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function NullCompleteMotionGestureReceiver__m_onMotionGestureCompleted_1__pO%(this%, p_list%)
    Local l_list%
    l_list = p_list
    Return 0
    Return 0
End Function
; jstr jls_b6ae651c3f1b63c0 "Null Gesture Reciever"

