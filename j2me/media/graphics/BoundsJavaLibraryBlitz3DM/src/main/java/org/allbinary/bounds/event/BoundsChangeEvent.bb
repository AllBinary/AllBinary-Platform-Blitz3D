; jpackage org.allbinary.bounds.event
; jclass BoundsChangeEvent extends AllBinaryEventObject
Global BoundsChangeEvent__sinit% = 0
Function BoundsChangeEvent__clinit%()
    If (BoundsChangeEvent__sinit <> 0) Then
        Return 0
    EndIf
    BoundsChangeEvent__sinit = 1
    AllBinaryEventObject__clinit()
    Return 0
    Return 0
End Function
Function BoundsChangeEvent__initFields%(this%)
    Return 0
    Return 0
End Function
Function BoundsChangeEvent__init_1%(this%, p_rectangle%)
    Local l_rectangle%
    l_rectangle = p_rectangle
    AllBinaryEventObject__init_1(this, l_rectangle)
    If (jexc <> 0) Then
        Return 0
    EndIf
    BoundsChangeEvent__initFields(this)
    Return 0
    Return 0
End Function
Function BoundsChangeEvent__new_1%(p_rectangle%)
    Local this%
    BoundsChangeEvent__clinit()
    this = jnew(jcid_BoundsChangeEvent, jsize_BoundsChangeEvent)
    BoundsChangeEvent__init_1(this, p_rectangle)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function BoundsChangeEvent__m_getRectangle_0%(this%)
    Return jm_getSource_0(this)
    Return 0
    Return 0
End Function

