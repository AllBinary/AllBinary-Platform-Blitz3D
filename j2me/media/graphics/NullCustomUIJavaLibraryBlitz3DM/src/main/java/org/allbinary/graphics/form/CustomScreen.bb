; jpackage org.allbinary.graphics.form
; jclass CustomScreen extends CustomDisplayable
Global CustomScreen__sinit% = 0
Function CustomScreen__clinit%()
    If (CustomScreen__sinit <> 0) Then
        Return 0
    EndIf
    CustomScreen__sinit = 1
    CustomDisplayable__clinit()
    Return 0
    Return 0
End Function
Function CustomScreen__initFields%(this%)
    Return 0
    Return 0
End Function
Function CustomScreen__init_0%(this%)
    CustomDisplayable__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return CustomScreen__initFields(this)
    Return 0
End Function
Function CustomScreen__new_0%()
    Local this%
    CustomScreen__clinit()
    this = jnew(jcid_CustomScreen, jsize_CustomScreen)
    CustomScreen__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function

