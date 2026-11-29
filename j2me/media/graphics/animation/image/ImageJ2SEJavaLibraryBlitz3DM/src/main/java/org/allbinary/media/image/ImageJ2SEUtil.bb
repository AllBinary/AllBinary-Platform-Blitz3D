; jpackage org.allbinary.media.image
; jclass ImageJ2SEUtil extends Object
; jfield ImageJ2SEUtil TRANSPARENT_COLOR
Global ImageJ2SEUtil__sinit% = 0
Global ImageJ2SEUtil__sv_instance% = 0
Function ImageJ2SEUtil__sget_instance%()
    ImageJ2SEUtil__clinit()
    Return ImageJ2SEUtil__sv_instance
    Return 0
End Function
Function ImageJ2SEUtil__sset_instance%(v%)
    ImageJ2SEUtil__clinit()
    ImageJ2SEUtil__sv_instance = v
    Return v
    Return 0
End Function
Function ImageJ2SEUtil__clinit%()
    If (ImageJ2SEUtil__sinit <> 0) Then
        Return 0
    EndIf
    ImageJ2SEUtil__sinit = 1
    Object__clinit()
    ImageJ2SEUtil__sv_instance = ImageJ2SEUtil__new_0()
    Return 0
    Return 0
End Function
Function ImageJ2SEUtil__initFields%(this%)
    ImageJ2SEUtil__uset_TRANSPARENT_COLOR(this, Color__new_4(0, 0, 0, 0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ImageJ2SEUtil__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return ImageJ2SEUtil__initFields(this)
    Return 0
End Function
Function ImageJ2SEUtil__new_0%()
    Local this%
    ImageJ2SEUtil__clinit()
    this = jnew(jcid_ImageJ2SEUtil, jsize_ImageJ2SEUtil)
    ImageJ2SEUtil__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ImageJ2SEUtil__s_getInstance_0%()
    ImageJ2SEUtil__clinit()
    Return ImageJ2SEUtil__sget_instance()
    Return 0
    Return 0
End Function

