; jpackage org.allbinary.input.motion.gesture
; jclass MotionGestureInput extends Input
Global MotionGestureInput__sinit% = 0
Function MotionGestureInput__clinit%()
    If (MotionGestureInput__sinit <> 0) Then
        Return 0
    EndIf
    MotionGestureInput__sinit = 1
    Input__clinit()
    Return 0
    Return 0
End Function
Function MotionGestureInput__initFields%(this%)
    Return 0
    Return 0
End Function
Function MotionGestureInput__init_2%(this%, p_id%, p_name%)
    Local l_id%, l_name%, l_inputFactory%
    l_id = p_id
    l_name = p_name
    Input__init_2(this, l_id, l_name)
    If (jexc <> 0) Then
        Return 0
    EndIf
    MotionGestureInput__initFields(this)
    l_inputFactory = InputFactory__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_2__hIO(l_inputFactory, jm_getId_0(this), this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function MotionGestureInput__new_2%(p_id%, p_name%)
    Local this%
    MotionGestureInput__clinit()
    this = jnew(jcid_MotionGestureInput, jsize_MotionGestureInput)
    MotionGestureInput__init_2(this, p_id, p_name)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function

