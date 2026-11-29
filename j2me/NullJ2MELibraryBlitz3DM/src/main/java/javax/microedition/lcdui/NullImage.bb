; jpackage javax.microedition.lcdui
; jclass NullImage extends Object
Global NullImage__sinit% = 0
Global NullImage__sv_NULL_IMAGE_ARRAY% = 0
Function NullImage__sget_NULL_IMAGE_ARRAY%()
    NullImage__clinit()
    Return NullImage__sv_NULL_IMAGE_ARRAY
    Return 0
End Function
Function NullImage__sset_NULL_IMAGE_ARRAY%(v%)
    NullImage__clinit()
    NullImage__sv_NULL_IMAGE_ARRAY = v
    Return v
    Return 0
End Function
Global NullImage__sv_NULL_IMAGE% = 0
Function NullImage__sget_NULL_IMAGE%()
    NullImage__clinit()
    Return NullImage__sv_NULL_IMAGE
    Return 0
End Function
Function NullImage__sset_NULL_IMAGE%(v%)
    NullImage__clinit()
    NullImage__sv_NULL_IMAGE = v
    Return v
    Return 0
End Function
Function NullImage__clinit%()
    If (NullImage__sinit <> 0) Then
        Return 0
    EndIf
    NullImage__sinit = 1
    Object__clinit()
    NullImage__sv_NULL_IMAGE_ARRAY = jr_newArray(0)
    NullImage__sv_NULL_IMAGE = Image__new_0()
    Return 0
    Return 0
End Function
Function NullImage__initFields%(this%)
    Return 0
    Return 0
End Function
Function NullImage__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return NullImage__initFields(this)
    Return 0
End Function
Function NullImage__new_0%()
    Local this%
    NullImage__clinit()
    this = jnew(jcid_NullImage, jsize_NullImage)
    NullImage__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function

