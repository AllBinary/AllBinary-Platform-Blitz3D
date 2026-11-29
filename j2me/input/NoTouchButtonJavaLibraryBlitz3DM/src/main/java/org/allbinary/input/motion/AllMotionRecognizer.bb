; jpackage org.allbinary.input.motion
; jclass AllMotionRecognizer extends Object
; jfield AllMotionRecognizer id
Global AllMotionRecognizer__sinit% = 0
Global AllMotionRecognizer__sv_index% = 0
Function AllMotionRecognizer__sget_index%()
    AllMotionRecognizer__clinit()
    Return AllMotionRecognizer__sv_index
    Return 0
End Function
Function AllMotionRecognizer__sset_index%(v%)
    AllMotionRecognizer__clinit()
    AllMotionRecognizer__sv_index = v
    Return v
    Return 0
End Function
Function AllMotionRecognizer__clinit%()
    If (AllMotionRecognizer__sinit <> 0) Then
        Return 0
    EndIf
    AllMotionRecognizer__sinit = 1
    Object__clinit()
    AllMotionRecognizer__sv_index = 0
    Return 0
    Return 0
End Function
Function AllMotionRecognizer__initFields%(this%)
    Return 0
    Return 0
End Function
Function AllMotionRecognizer__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    AllMotionRecognizer__initFields(this)
    AllMotionRecognizer__uset_id(this, (AllMotionRecognizer__sset_index((AllMotionRecognizer__sget_index() + 1)) - 1))
    Return 0
    Return 0
End Function
Function AllMotionRecognizer__new_0%()
    Local this%
    AllMotionRecognizer__clinit()
    this = jnew(jcid_AllMotionRecognizer, jsize_AllMotionRecognizer)
    AllMotionRecognizer__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function AllMotionRecognizer__m_processStartMotionEvent_4__pIIII%(this%, p_x%, p_y%, p_deviceId%, p_modifiers%)
    Local l_x%, l_y%, l_deviceId%, l_modifiers%
    l_x = p_x
    l_y = p_y
    l_deviceId = p_deviceId
    l_modifiers = p_modifiers
    Return 0
    Return 0
End Function
Function AllMotionRecognizer__m_processEndMotionEvent_4__pIIII%(this%, p_x%, p_y%, p_deviceId%, p_modifiers%)
    Local l_x%, l_y%, l_deviceId%, l_modifiers%
    l_x = p_x
    l_y = p_y
    l_deviceId = p_deviceId
    l_modifiers = p_modifiers
    Return 0
    Return 0
End Function
Function AllMotionRecognizer__m_processDraggedMotionEvent_4__pIIII%(this%, p_x%, p_y%, p_deviceId%, p_modifiers%)
    Local l_x%, l_y%, l_deviceId%, l_modifiers%
    l_x = p_x
    l_y = p_y
    l_deviceId = p_deviceId
    l_modifiers = p_modifiers
    Return 0
    Return 0
End Function
Function AllMotionRecognizer__m_processMovedMotionEvent_4__pIIII%(this%, p_x%, p_y%, p_deviceId%, p_modifiers%)
    Local l_x%, l_y%, l_deviceId%, l_modifiers%
    l_x = p_x
    l_y = p_y
    l_deviceId = p_deviceId
    l_modifiers = p_modifiers
    Return 0
    Return 0
End Function
Function AllMotionRecognizer__m_processScrolledMotionEvent_4__pIIII%(this%, p_x%, p_y%, p_deviceId%, p_modifiers%)
    Local l_x%, l_y%, l_deviceId%, l_modifiers%
    l_x = p_x
    l_y = p_y
    l_deviceId = p_deviceId
    l_modifiers = p_modifiers
    Return 0
    Return 0
End Function
Function AllMotionRecognizer__m_getId_0%(this%)
    Return AllMotionRecognizer__uget_id(this)
    Return 0
    Return 0
End Function

