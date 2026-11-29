; jpackage org.allbinary.graphics.displayable.event
; jclass DisplayChangeEvent extends AllBinaryEventObject
Global DisplayChangeEvent__sinit% = 0
Function DisplayChangeEvent__clinit%()
    If (DisplayChangeEvent__sinit <> 0) Then
        Return 0
    EndIf
    DisplayChangeEvent__sinit = 1
    AllBinaryEventObject__clinit()
    Return 0
    Return 0
End Function
Function DisplayChangeEvent__initFields%(this%)
    Return 0
    Return 0
End Function
Function DisplayChangeEvent__init_1%(this%, p_anyType%)
    Local l_anyType%
    l_anyType = p_anyType
    AllBinaryEventObject__init_1(this, l_anyType)
    If (jexc <> 0) Then
        Return 0
    EndIf
    DisplayChangeEvent__initFields(this)
    Return 0
    Return 0
End Function
Function DisplayChangeEvent__new_1%(p_anyType%)
    Local this%
    DisplayChangeEvent__clinit()
    this = jnew(jcid_DisplayChangeEvent, jsize_DisplayChangeEvent)
    DisplayChangeEvent__init_1(this, p_anyType)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function

