; jpackage org.allbinary.graphics.form.item
; jclass ChoiceGroupItem extends Object
Global ChoiceGroupItem__sinit% = 0
Function ChoiceGroupItem__clinit%()
    If (ChoiceGroupItem__sinit <> 0) Then
        Return 0
    EndIf
    ChoiceGroupItem__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function ChoiceGroupItem__initFields%(this%)
    Return 0
    Return 0
End Function
Function ChoiceGroupItem__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return ChoiceGroupItem__initFields(this)
    Return 0
End Function
Function ChoiceGroupItem__new_0%()
    Local this%
    ChoiceGroupItem__clinit()
    this = jnew(jcid_ChoiceGroupItem, jsize_ChoiceGroupItem)
    ChoiceGroupItem__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function

