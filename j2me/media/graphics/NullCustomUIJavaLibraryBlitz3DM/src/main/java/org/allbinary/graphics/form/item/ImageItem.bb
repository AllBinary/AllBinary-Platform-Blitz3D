; jpackage org.allbinary.graphics.form.item
; jclass ImageItem extends Object
Global ImageItem__sinit% = 0
Function ImageItem__clinit%()
    If (ImageItem__sinit <> 0) Then
        Return 0
    EndIf
    ImageItem__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function ImageItem__initFields%(this%)
    Return 0
    Return 0
End Function
Function ImageItem__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return ImageItem__initFields(this)
    Return 0
End Function
Function ImageItem__new_0%()
    Local this%
    ImageItem__clinit()
    this = jnew(jcid_ImageItem, jsize_ImageItem)
    ImageItem__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function

