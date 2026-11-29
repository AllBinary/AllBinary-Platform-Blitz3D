; jpackage org.allbinary.logic.communication.http
; jclass AbFileItemFactory extends DefaultFileItemFactory
Global AbFileItemFactory__sinit% = 0
Function AbFileItemFactory__clinit%()
    If (AbFileItemFactory__sinit <> 0) Then
        Return 0
    EndIf
    AbFileItemFactory__sinit = 1
    DefaultFileItemFactory__clinit()
    Return 0
    Return 0
End Function
Function AbFileItemFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function AbFileItemFactory__init_0%(this%)
    DefaultFileItemFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    AbFileItemFactory__initFields(this)
    Return 0
    Return 0
End Function
Function AbFileItemFactory__new_0%()
    Local this%
    AbFileItemFactory__clinit()
    this = jnew(jcid_AbFileItemFactory, jsize_AbFileItemFactory)
    AbFileItemFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function

