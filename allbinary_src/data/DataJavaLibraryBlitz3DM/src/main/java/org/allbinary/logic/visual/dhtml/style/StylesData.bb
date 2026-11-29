; jpackage org.allbinary.logic.visual.dhtml.style
; jclass StylesData extends Object
; jfield StylesData NAME
Global StylesData__sinit% = 0
Global StylesData__sv_instance% = 0
Function StylesData__sget_instance%()
    StylesData__clinit()
    Return StylesData__sv_instance
    Return 0
End Function
Function StylesData__sset_instance%(v%)
    StylesData__clinit()
    StylesData__sv_instance = v
    Return v
    Return 0
End Function
Function StylesData__clinit%()
    If (StylesData__sinit <> 0) Then
        Return 0
    EndIf
    StylesData__sinit = 1
    Object__clinit()
    StylesData__sv_instance = StylesData__new_0()
    Return 0
    Return 0
End Function
Function StylesData__initFields%(this%)
    StylesData__uset_NAME(this, jr_str(jls_b5ef3ce7a804accc))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function StylesData__s_getInstance_0%()
    StylesData__clinit()
    Return StylesData__sget_instance()
    Return 0
    Return 0
End Function
Function StylesData__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    StylesData__initFields(this)
    Return 0
    Return 0
End Function
Function StylesData__new_0%()
    Local this%
    StylesData__clinit()
    this = jnew(jcid_StylesData, jsize_StylesData)
    StylesData__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
; jstr jls_b5ef3ce7a804accc "STYLES_NAME"

