; jpackage org.allbinary.view
; jclass CenterViewPositionFactory extends CenterStaticViewPositionFactory
Global CenterViewPositionFactory__sinit% = 0
Function CenterViewPositionFactory__clinit%()
    If (CenterViewPositionFactory__sinit <> 0) Then
        Return 0
    EndIf
    CenterViewPositionFactory__sinit = 1
    CenterStaticViewPositionFactory__clinit()
    Return 0
    Return 0
End Function
Function CenterViewPositionFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function CenterViewPositionFactory__init_0%(this%)
    CenterStaticViewPositionFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return CenterViewPositionFactory__initFields(this)
    Return 0
End Function
Function CenterViewPositionFactory__new_0%()
    Local this%
    CenterViewPositionFactory__clinit()
    this = jnew(jcid_CenterViewPositionFactory, jsize_CenterViewPositionFactory)
    CenterViewPositionFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function

