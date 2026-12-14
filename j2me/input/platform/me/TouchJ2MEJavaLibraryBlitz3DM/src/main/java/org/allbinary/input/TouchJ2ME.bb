; jpackage org.allbinary.input
; jclass TouchJ2ME extends Object
; jfield TouchJ2ME logUtil DEVICE_ID motionRecognizer
Global TouchJ2ME__sinit% = 0
Function TouchJ2ME__clinit%()
    If (TouchJ2ME__sinit <> 0) Then
        Return 0
    EndIf
    TouchJ2ME__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function TouchJ2ME__initFields%(this%)
    TouchJ2ME__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    TouchJ2ME__uset_DEVICE_ID(this, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    TouchJ2ME__uset_motionRecognizer(this, AllMotionRecognizer__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function TouchJ2ME__init_0%(this%)
    Local l_motionGesturesHandler%
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    TouchJ2ME__initFields(this)
    l_motionGesturesHandler = jm_getMotionGesturesHandler_0(jm_getMotionGestureRecognizer_0(TouchJ2ME__uget_motionRecognizer(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_addListenerInterface_1__hO__xGameMotionGestureListener(l_motionGesturesHandler, GameMotionGestureListener__new_1(MotionGestureReceiveInterfaceFactory__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function TouchJ2ME__new_0%()
    Local this%
    TouchJ2ME__clinit()
    this = jnew(jcid_TouchJ2ME, jsize_TouchJ2ME)
    TouchJ2ME__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function TouchJ2ME__m_pointerDragged_2__pII%(this%, p_x%, p_y%)
    Local l_x%, l_y%, jt_0%, l_e%, l_commonStrings%
    l_x = p_x
    l_y = p_y
    Repeat
        jm_processDraggedMotionEvent_4__hIIII(TouchJ2ME__uget_motionRecognizer(this), l_x, l_y, TouchJ2ME__uget_DEVICE_ID(this), 0)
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
        jm_put_4__hSOSU(TouchJ2ME__uget_logUtil(this), jgetf_EXCEPTION(l_commonStrings), this, jr_str(jls_06ed983671f116d3), l_e)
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
Function TouchJ2ME__m_pointerPressed_2__pII%(this%, p_x%, p_y%)
    Local l_x%, l_y%, jt_0%, l_e%, l_commonStrings%
    l_x = p_x
    l_y = p_y
    Repeat
        jm_processStartMotionEvent_4__hIIII(TouchJ2ME__uget_motionRecognizer(this), l_x, l_y, TouchJ2ME__uget_DEVICE_ID(this), 0)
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
        jm_put_4__hSOSU(TouchJ2ME__uget_logUtil(this), jgetf_EXCEPTION(l_commonStrings), this, jr_str(jls_61b93f1348994016), l_e)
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
Function TouchJ2ME__m_pointerReleased_2__pII%(this%, p_x%, p_y%)
    Local l_x%, l_y%, jt_0%, l_e%, l_commonStrings%
    l_x = p_x
    l_y = p_y
    Repeat
        jm_processEndMotionEvent_4__hIIII(TouchJ2ME__uget_motionRecognizer(this), l_x, l_y, TouchJ2ME__uget_DEVICE_ID(this), 0)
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
        jm_put_4__hSOSU(TouchJ2ME__uget_logUtil(this), jgetf_EXCEPTION(l_commonStrings), this, jr_str(jls_17fcdf3615bbb322), l_e)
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
; jstr jls_06ed983671f116d3 "pointerDragged"
; jstr jls_17fcdf3615bbb322 "pointerReleased"
; jstr jls_61b93f1348994016 "pointerPressed"

