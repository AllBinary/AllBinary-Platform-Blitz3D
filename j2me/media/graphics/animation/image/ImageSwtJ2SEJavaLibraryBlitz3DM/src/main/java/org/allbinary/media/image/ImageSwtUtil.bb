; jpackage org.allbinary.media.image
; jclass ImageSwtUtil extends Object
Global ImageSwtUtil__sinit% = 0
Global ImageSwtUtil__sv_instance% = 0
Function ImageSwtUtil__sget_instance%()
    ImageSwtUtil__clinit()
    Return ImageSwtUtil__sv_instance
    Return 0
End Function
Function ImageSwtUtil__sset_instance%(v%)
    ImageSwtUtil__clinit()
    ImageSwtUtil__sv_instance = v
    Return v
    Return 0
End Function
Function ImageSwtUtil__clinit%()
    If (ImageSwtUtil__sinit <> 0) Then
        Return 0
    EndIf
    ImageSwtUtil__sinit = 1
    Object__clinit()
    ImageSwtUtil__sv_instance = ImageSwtUtil__new_0()
    Return 0
    Return 0
End Function
Function ImageSwtUtil__initFields%(this%)
    Return 0
    Return 0
End Function
Function ImageSwtUtil__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return ImageSwtUtil__initFields(this)
    Return 0
End Function
Function ImageSwtUtil__new_0%()
    Local this%
    ImageSwtUtil__clinit()
    this = jnew(jcid_ImageSwtUtil, jsize_ImageSwtUtil)
    ImageSwtUtil__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ImageSwtUtil__s_getInstance_0%()
    ImageSwtUtil__clinit()
    Return ImageSwtUtil__sget_instance()
    Return 0
    Return 0
End Function

