; jpackage org.allbinary.business.init
; jclass InitInfoDocument extends Object
; jfield InitInfoDocument initInfoDocument
Global InitInfoDocument__sinit% = 0
Function InitInfoDocument__clinit%()
    If (InitInfoDocument__sinit <> 0) Then
        Return 0
    EndIf
    InitInfoDocument__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function InitInfoDocument__initFields%(this%)
    Return 0
    Return 0
End Function
Function InitInfoDocument__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    InitInfoDocument__initFields(this)
    Return 0
    Return 0
End Function
Function InitInfoDocument__new_0%()
    Local this%
    InitInfoDocument__clinit()
    this = jnew(jcid_InitInfoDocument, jsize_InitInfoDocument)
    InitInfoDocument__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function

