; jpackage org.allbinary.media.audio
; jclass NullControl extends Object implements Control
Global NullControl__sinit% = 0
Function NullControl__clinit%()
    If (NullControl__sinit <> 0) Then
        Return 0
    EndIf
    NullControl__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function NullControl__initFields%(this%)
    Return 0
    Return 0
End Function
Function NullControl__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return NullControl__initFields(this)
    Return 0
End Function
Function NullControl__new_0%()
    Local this%
    NullControl__clinit()
    this = jnew(jcid_NullControl, jsize_NullControl)
    NullControl__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function

