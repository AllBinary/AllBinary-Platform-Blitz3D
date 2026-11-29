; jpackage org.allbinary.media.image
; jclass ImageCompleteUtil extends Object
Global ImageCompleteUtil__sinit% = 0
Global ImageCompleteUtil__sv_instance% = 0
Function ImageCompleteUtil__sget_instance%()
    ImageCompleteUtil__clinit()
    Return ImageCompleteUtil__sv_instance
    Return 0
End Function
Function ImageCompleteUtil__sset_instance%(v%)
    ImageCompleteUtil__clinit()
    ImageCompleteUtil__sv_instance = v
    Return v
    Return 0
End Function
Function ImageCompleteUtil__clinit%()
    If (ImageCompleteUtil__sinit <> 0) Then
        Return 0
    EndIf
    ImageCompleteUtil__sinit = 1
    Object__clinit()
    ImageCompleteUtil__sv_instance = ImageCompleteUtil__new_0()
    Return 0
    Return 0
End Function
Function ImageCompleteUtil__initFields%(this%)
    Return 0
    Return 0
End Function
Function ImageCompleteUtil__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return ImageCompleteUtil__initFields(this)
    Return 0
End Function
Function ImageCompleteUtil__new_0%()
    Local this%
    ImageCompleteUtil__clinit()
    this = jnew(jcid_ImageCompleteUtil, jsize_ImageCompleteUtil)
    ImageCompleteUtil__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ImageCompleteUtil__s_getInstance_0%()
    ImageCompleteUtil__clinit()
    Return ImageCompleteUtil__sget_instance()
    Return 0
    Return 0
End Function
Function ImageCompleteUtil__m_waitForImage_2__pOS%(this%, p_image%, p_name%)
    Local l_image%, l_name%
    l_image = p_image
    l_name = p_name
    Return 0
    Return 0
End Function

