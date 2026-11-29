; jpackage org.allbinary.view.event
; jclass ViewPositionEvent extends AllBinaryEventObject
Global ViewPositionEvent__sinit% = 0
Function ViewPositionEvent__clinit%()
    If (ViewPositionEvent__sinit <> 0) Then
        Return 0
    EndIf
    ViewPositionEvent__sinit = 1
    AllBinaryEventObject__clinit()
    Return 0
    Return 0
End Function
Function ViewPositionEvent__initFields%(this%)
    Return 0
    Return 0
End Function
Function ViewPositionEvent__init_1%(this%, p_anyType%)
    Local l_anyType%
    l_anyType = p_anyType
    AllBinaryEventObject__init_1(this, l_anyType)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ViewPositionEvent__initFields(this)
    Return 0
    Return 0
End Function
Function ViewPositionEvent__new_1%(p_anyType%)
    Local this%
    ViewPositionEvent__clinit()
    this = jnew(jcid_ViewPositionEvent, jsize_ViewPositionEvent)
    ViewPositionEvent__init_1(this, p_anyType)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function

