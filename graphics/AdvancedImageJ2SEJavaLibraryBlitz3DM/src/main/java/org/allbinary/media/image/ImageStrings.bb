; jpackage org.allbinary.media.image
; jclass ImageStrings extends Object
; jfield ImageStrings PNG PNG_EXTENSION
Global ImageStrings__sinit% = 0
Global ImageStrings__sv_instance% = 0
Function ImageStrings__sget_instance%()
    ImageStrings__clinit()
    Return ImageStrings__sv_instance
    Return 0
End Function
Function ImageStrings__sset_instance%(v%)
    ImageStrings__clinit()
    ImageStrings__sv_instance = v
    Return v
    Return 0
End Function
Function ImageStrings__clinit%()
    If (ImageStrings__sinit <> 0) Then
        Return 0
    EndIf
    ImageStrings__sinit = 1
    Object__clinit()
    ImageStrings__sv_instance = ImageStrings__new_0()
    Return 0
    Return 0
End Function
Function ImageStrings__initFields%(this%)
    ImageStrings__uset_PNG(this, jr_str(jls_55505ba281b015ec))
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageStrings__uset_PNG_EXTENSION(this, jr_str(jls_6446d860dbbfe540))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ImageStrings__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return ImageStrings__initFields(this)
    Return 0
End Function
Function ImageStrings__new_0%()
    Local this%
    ImageStrings__clinit()
    this = jnew(jcid_ImageStrings, jsize_ImageStrings)
    ImageStrings__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ImageStrings__s_getInstance_0%()
    ImageStrings__clinit()
    Return ImageStrings__sget_instance()
    Return 0
    Return 0
End Function
; jstr jls_55505ba281b015ec "PNG"
; jstr jls_6446d860dbbfe540 ".png"

