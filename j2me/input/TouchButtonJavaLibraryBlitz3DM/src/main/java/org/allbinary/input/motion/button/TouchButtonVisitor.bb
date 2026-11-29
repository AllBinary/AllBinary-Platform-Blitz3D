; jpackage org.allbinary.input.motion.button
; jclass TouchButtonVisitor extends Object
Global TouchButtonVisitor__sinit% = 0
Function TouchButtonVisitor__clinit%()
    If (TouchButtonVisitor__sinit <> 0) Then
        Return 0
    EndIf
    TouchButtonVisitor__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function TouchButtonVisitor__initFields%(this%)
    Return 0
    Return 0
End Function
Function TouchButtonVisitor__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return TouchButtonVisitor__initFields(this)
    Return 0
End Function
Function TouchButtonVisitor__new_0%()
    Local this%
    TouchButtonVisitor__clinit()
    this = jnew(jcid_TouchButtonVisitor, jsize_TouchButtonVisitor)
    TouchButtonVisitor__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function TouchButtonVisitor__m_process_2__pOS%(this%, p_touchButtonInput%, p_string%)
    Local l_touchButtonInput%, l_string%
    l_touchButtonInput = p_touchButtonInput
    l_string = p_string
    Return 0
    Return 0
End Function

