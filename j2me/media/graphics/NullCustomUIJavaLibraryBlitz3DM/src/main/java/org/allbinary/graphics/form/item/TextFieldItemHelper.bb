; jpackage org.allbinary.graphics.form.item
; jclass TextFieldItemHelper extends Object
Global TextFieldItemHelper__sinit% = 0
Function TextFieldItemHelper__clinit%()
    If (TextFieldItemHelper__sinit <> 0) Then
        Return 0
    EndIf
    TextFieldItemHelper__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function TextFieldItemHelper__initFields%(this%)
    Return 0
    Return 0
End Function
Function TextFieldItemHelper__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return TextFieldItemHelper__initFields(this)
    Return 0
End Function
Function TextFieldItemHelper__new_0%()
    Local this%
    TextFieldItemHelper__clinit()
    this = jnew(jcid_TextFieldItemHelper, jsize_TextFieldItemHelper)
    TextFieldItemHelper__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function

