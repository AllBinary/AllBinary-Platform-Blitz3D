; jpackage org.allbinary.game.input
; jclass CompleteMotionGestureInputEvent extends AllBinaryEventObject implements CompleteMotionGestureInputInterface
; jfield CompleteMotionGestureInputEvent logUtil name motionGestureInput
Global CompleteMotionGestureInputEvent__sinit% = 0
Function CompleteMotionGestureInputEvent__clinit%()
    If (CompleteMotionGestureInputEvent__sinit <> 0) Then
        Return 0
    EndIf
    CompleteMotionGestureInputEvent__sinit = 1
    AllBinaryEventObject__clinit()
    Return 0
    Return 0
End Function
Function CompleteMotionGestureInputEvent__initFields%(this%)
    CompleteMotionGestureInputEvent__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    CompleteMotionGestureInputEvent__uset_name(this, jgetf_EMPTY_STRING(StringUtil__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CompleteMotionGestureInputEvent__uset_motionGestureInput(this, jgetf_NO_MOTION(TouchMotionGestureFactory__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CompleteMotionGestureInputEvent__init_2%(this%, p_name%, p_motionGestureInput%)
    Local l_name%, l_motionGestureInput%, jt_0%, l_e%, l_commonStrings%
    l_name = p_name
    l_motionGestureInput = p_motionGestureInput
    AllBinaryEventObject__init_1(this, l_motionGestureInput)
    If (jexc <> 0) Then
        Return 0
    EndIf
    CompleteMotionGestureInputEvent__initFields(this)
    jm_setName_1__hS(this, l_name)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Repeat
        jm_setMotionGestureInput_1__hO__xMotionGestureInput(this, l_motionGestureInput)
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
        jm_put_4__hSOSU(CompleteMotionGestureInputEvent__uget_logUtil(this), jgetf_EXCEPTION(l_commonStrings), this, jr_str(jls_5764aff2938e8799), l_e)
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
Function CompleteMotionGestureInputEvent__new_2%(p_name%, p_motionGestureInput%)
    Local this%
    CompleteMotionGestureInputEvent__clinit()
    this = jnew(jcid_CompleteMotionGestureInputEvent, jsize_CompleteMotionGestureInputEvent)
    CompleteMotionGestureInputEvent__init_2(this, p_name, p_motionGestureInput)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function CompleteMotionGestureInputEvent__m_setName_1__pS%(this%, p_name%)
    Local l_name%
    l_name = p_name
    CompleteMotionGestureInputEvent__uset_name(this, l_name)
    Return 0
    Return 0
End Function
Function CompleteMotionGestureInputEvent__m_getName_0%(this%)
    Return CompleteMotionGestureInputEvent__uget_name(this)
    Return 0
    Return 0
End Function
Function CompleteMotionGestureInputEvent__m_setMotionGestureInput_1__pO%(this%, p_motionGestureInput%)
    Local l_motionGestureInput%
    l_motionGestureInput = p_motionGestureInput
    CompleteMotionGestureInputEvent__uset_motionGestureInput(this, l_motionGestureInput)
    Return 0
    Return 0
End Function
Function CompleteMotionGestureInputEvent__m_getMotionGestureInput_0%(this%)
    Return CompleteMotionGestureInputEvent__uget_motionGestureInput(this)
    Return 0
    Return 0
End Function
; jstr jls_5764aff2938e8799 "InputToGameKeyEventAction"

