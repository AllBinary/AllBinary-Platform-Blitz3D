; jpackage org.allbinary.media.audio
; jclass NullJ2SEControl extends SoundControl
Global NullJ2SEControl__sinit% = 0
Function NullJ2SEControl__clinit%()
    If (NullJ2SEControl__sinit <> 0) Then
        Return 0
    EndIf
    NullJ2SEControl__sinit = 1
    SoundControl__clinit()
    Return 0
    Return 0
End Function
Function NullJ2SEControl__initFields%(this%)
    Return 0
    Return 0
End Function
Function NullJ2SEControl__init_1%(this%, p_type%)
    Local l_type%
    l_type = p_type
    SoundControl__init_1(this, l_type)
    If (jexc <> 0) Then
        Return 0
    EndIf
    NullJ2SEControl__initFields(this)
    Return 0
    Return 0
End Function
Function NullJ2SEControl__new_1%(p_type%)
    Local this%
    NullJ2SEControl__clinit()
    this = jnew(jcid_NullJ2SEControl, jsize_NullJ2SEControl)
    NullJ2SEControl__init_1(this, p_type)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function

