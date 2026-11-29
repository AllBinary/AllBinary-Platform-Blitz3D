; jpackage org.allbinary
; jclass KotlinUtil extends Object
Global KotlinUtil__sinit% = 0
Function KotlinUtil__clinit%()
    If (KotlinUtil__sinit <> 0) Then
        Return 0
    EndIf
    KotlinUtil__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function KotlinUtil__initFields%(this%)
    Return 0
    Return 0
End Function
Function KotlinUtil__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return KotlinUtil__initFields(this)
    Return 0
End Function
Function KotlinUtil__new_0%()
    Local this%
    KotlinUtil__clinit()
    this = jnew(jcid_KotlinUtil, jsize_KotlinUtil)
    KotlinUtil__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function KotlinUtil__s_isKotlin_0%()
    KotlinUtil__clinit()
    Return 0
    Return 0
    Return 0
End Function
Function KotlinUtil__s_getShortName_0%()
    KotlinUtil__clinit()
    Return jgetf_EMPTY_STRING(StringUtil__s_getInstance_0())
    Return 0
    Return 0
End Function

