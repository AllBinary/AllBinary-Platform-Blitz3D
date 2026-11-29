; jpackage org.allbinary.input.motion
; jclass MotionRecognizer extends Object
Global MotionRecognizer__sinit% = 0
Function MotionRecognizer__clinit%()
    If (MotionRecognizer__sinit <> 0) Then
        Return 0
    EndIf
    MotionRecognizer__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function MotionRecognizer__initFields%(this%)
    Return 0
    Return 0
End Function
Function MotionRecognizer__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return MotionRecognizer__initFields(this)
    Return 0
End Function
Function MotionRecognizer__new_0%()
    Local this%
    MotionRecognizer__clinit()
    this = jnew(jcid_MotionRecognizer, jsize_MotionRecognizer)
    MotionRecognizer__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function MotionRecognizer__m_processStartMotionEvent_4__pIIII%(this%, p_x%, p_y%, p_deviceId%, p_modifiers%)
    Local l_x%, l_y%, l_deviceId%, l_modifiers%
    l_x = p_x
    l_y = p_y
    l_deviceId = p_deviceId
    l_modifiers = p_modifiers
    Return 0
    Return 0
End Function
Function MotionRecognizer__m_processEndMotionEvent_4__pIIII%(this%, p_x%, p_y%, p_deviceId%, p_modifiers%)
    Local l_x%, l_y%, l_deviceId%, l_modifiers%
    l_x = p_x
    l_y = p_y
    l_deviceId = p_deviceId
    l_modifiers = p_modifiers
    Return 0
    Return 0
End Function
Function MotionRecognizer__m_processDraggedMotionEvent_4__pIIII%(this%, p_x%, p_y%, p_deviceId%, p_modifiers%)
    Local l_x%, l_y%, l_deviceId%, l_modifiers%
    l_x = p_x
    l_y = p_y
    l_deviceId = p_deviceId
    l_modifiers = p_modifiers
    Return 0
    Return 0
End Function

