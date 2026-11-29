; jpackage org.allbinary.logic.visual.dhtml.style.css.property.color.background
; jclass BackgroundColorData extends Object
; jfield BackgroundColorData VALUE
Global BackgroundColorData__sinit% = 0
Global BackgroundColorData__sv_instance% = 0
Function BackgroundColorData__sget_instance%()
    BackgroundColorData__clinit()
    Return BackgroundColorData__sv_instance
    Return 0
End Function
Function BackgroundColorData__sset_instance%(v%)
    BackgroundColorData__clinit()
    BackgroundColorData__sv_instance = v
    Return v
    Return 0
End Function
Function BackgroundColorData__clinit%()
    If (BackgroundColorData__sinit <> 0) Then
        Return 0
    EndIf
    BackgroundColorData__sinit = 1
    Object__clinit()
    BackgroundColorData__sv_instance = BackgroundColorData__new_0()
    Return 0
    Return 0
End Function
Function BackgroundColorData__initFields%(this%)
    BackgroundColorData__uset_VALUE(this, jr_str(jls_162f40ec38a6db41))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BackgroundColorData__s_getInstance_0%()
    BackgroundColorData__clinit()
    Return BackgroundColorData__sget_instance()
    Return 0
    Return 0
End Function
Function BackgroundColorData__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    BackgroundColorData__initFields(this)
    Return 0
    Return 0
End Function
Function BackgroundColorData__new_0%()
    Local this%
    BackgroundColorData__clinit()
    this = jnew(jcid_BackgroundColorData, jsize_BackgroundColorData)
    BackgroundColorData__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
; jstr jls_162f40ec38a6db41 "background-color"

