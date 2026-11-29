; jpackage org.allbinary.view
; jclass ViewPositionFactory extends Object implements ViewPositionFactoryInterface
Global ViewPositionFactory__sinit% = 0
Function ViewPositionFactory__clinit%()
    If (ViewPositionFactory__sinit <> 0) Then
        Return 0
    EndIf
    ViewPositionFactory__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function ViewPositionFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function ViewPositionFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return ViewPositionFactory__initFields(this)
    Return 0
End Function
Function ViewPositionFactory__new_0%()
    Local this%
    ViewPositionFactory__clinit()
    this = jnew(jcid_ViewPositionFactory, jsize_ViewPositionFactory)
    ViewPositionFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ViewPositionFactory__m_getInstance_0%(this%)
    Return ViewPosition__s_getInstanceD_0()
    Return 0
    Return 0
End Function

