; jpackage org.allbinary.input.event
; jclass VirtualKeyboardEvent extends AllBinaryEventObject
Global VirtualKeyboardEvent__sinit% = 0
Function VirtualKeyboardEvent__clinit%()
    If (VirtualKeyboardEvent__sinit <> 0) Then
        Return 0
    EndIf
    VirtualKeyboardEvent__sinit = 1
    AllBinaryEventObject__clinit()
    Return 0
    Return 0
End Function
Function VirtualKeyboardEvent__initFields%(this%)
    Return 0
    Return 0
End Function
Function VirtualKeyboardEvent__init_1%(this%, p_anyType%)
    Local l_anyType%
    l_anyType = p_anyType
    AllBinaryEventObject__init_1(this, l_anyType)
    If (jexc <> 0) Then
        Return 0
    EndIf
    VirtualKeyboardEvent__initFields(this)
    Return 0
    Return 0
End Function
Function VirtualKeyboardEvent__new_1%(p_anyType%)
    Local this%
    VirtualKeyboardEvent__clinit()
    this = jnew(jcid_VirtualKeyboardEvent, jsize_VirtualKeyboardEvent)
    VirtualKeyboardEvent__init_1(this, p_anyType)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function

