; jpackage org.allbinary.input.motion
; jclass OnlyTouchButtonRecognizer extends MotionRecognizer
; jfield OnlyTouchButtonRecognizer touchButtonRecognizer touchButtonProcessing
Global OnlyTouchButtonRecognizer__sinit% = 0
Function OnlyTouchButtonRecognizer__clinit%()
    If (OnlyTouchButtonRecognizer__sinit <> 0) Then
        Return 0
    EndIf
    OnlyTouchButtonRecognizer__sinit = 1
    MotionRecognizer__clinit()
    Return 0
    Return 0
End Function
Function OnlyTouchButtonRecognizer__initFields%(this%)
    OnlyTouchButtonRecognizer__uset_touchButtonProcessing(this, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function OnlyTouchButtonRecognizer__init_0%(this%)
    MotionRecognizer__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    OnlyTouchButtonRecognizer__initFields(this)
    OnlyTouchButtonRecognizer__uset_touchButtonRecognizer(this, TouchButtonRecognizer__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function OnlyTouchButtonRecognizer__new_0%()
    Local this%
    OnlyTouchButtonRecognizer__clinit()
    this = jnew(jcid_OnlyTouchButtonRecognizer, jsize_OnlyTouchButtonRecognizer)
    OnlyTouchButtonRecognizer__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function OnlyTouchButtonRecognizer__m_processStartMotionEvent_4__pIIII%(this%, p_x%, p_y%, p_deviceId%, p_modifiers%)
    Local l_x%, l_y%, l_deviceId%, l_modifiers%
    l_x = p_x
    l_y = p_y
    l_deviceId = p_deviceId
    l_modifiers = p_modifiers
    If (jm_pressTouchButtonInput_3__hIII(OnlyTouchButtonRecognizer__uget_touchButtonRecognizer(this), l_x, l_y, l_deviceId) <> 0) Then
        OnlyTouchButtonRecognizer__uset_touchButtonProcessing(this, 1)
    EndIf
    Return 0
    Return 0
End Function
Function OnlyTouchButtonRecognizer__m_processEndMotionEvent_4__pIIII%(this%, p_x%, p_y%, p_deviceId%, p_modifiers%)
    Local l_x%, l_y%, l_deviceId%, l_modifiers%
    l_x = p_x
    l_y = p_y
    l_deviceId = p_deviceId
    l_modifiers = p_modifiers
    If (OnlyTouchButtonRecognizer__uget_touchButtonProcessing(this) <> 0) Then
        OnlyTouchButtonRecognizer__uset_touchButtonProcessing(this, 0)
    EndIf
    If (jm_releaseTouchButtonInput_3__hIII(OnlyTouchButtonRecognizer__uget_touchButtonRecognizer(this), l_x, l_y, l_deviceId) <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function OnlyTouchButtonRecognizer__m_processDraggedMotionEvent_4__pIIII%(this%, p_x%, p_y%, p_deviceId%, p_modifiers%)
    Local l_x%, l_y%, l_deviceId%, l_modifiers%
    l_x = p_x
    l_y = p_y
    l_deviceId = p_deviceId
    l_modifiers = p_modifiers
    If (OnlyTouchButtonRecognizer__uget_touchButtonProcessing(this) <> 0) Then
        jm_pressTouchButtonInput_3__hIII(OnlyTouchButtonRecognizer__uget_touchButtonRecognizer(this), l_x, l_y, l_deviceId)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function

