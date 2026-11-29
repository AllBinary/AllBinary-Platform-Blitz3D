; jpackage org.allbinary.graphics.form.item
; jclass ABImageStringItem extends Object
Global ABImageStringItem__sinit% = 0
Function ABImageStringItem__clinit%()
    If (ABImageStringItem__sinit <> 0) Then
        Return 0
    EndIf
    ABImageStringItem__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function ABImageStringItem__initFields%(this%)
    Return 0
    Return 0
End Function
Function ABImageStringItem__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return ABImageStringItem__initFields(this)
    Return 0
End Function
Function ABImageStringItem__new_0%()
    Local this%
    ABImageStringItem__clinit()
    this = jnew(jcid_ABImageStringItem, jsize_ABImageStringItem)
    ABImageStringItem__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function

