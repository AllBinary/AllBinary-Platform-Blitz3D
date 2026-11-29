; jpackage org.allbinary.logic.visual.dhtml.style
; jclass StyleData extends Object
; jfield StyleData NAME NAMEMAXLEN
Global StyleData__sinit% = 0
Global StyleData__sv_instance% = 0
Function StyleData__sget_instance%()
    StyleData__clinit()
    Return StyleData__sv_instance
    Return 0
End Function
Function StyleData__sset_instance%(v%)
    StyleData__clinit()
    StyleData__sv_instance = v
    Return v
    Return 0
End Function
Function StyleData__clinit%()
    If (StyleData__sinit <> 0) Then
        Return 0
    EndIf
    StyleData__sinit = 1
    Object__clinit()
    StyleData__sv_instance = StyleData__new_0()
    Return 0
    Return 0
End Function
Function StyleData__initFields%(this%)
    StyleData__uset_NAME(this, jr_str(jls_28d87161550cbab0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    StyleData__uset_NAMEMAXLEN(this, 255)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function StyleData__s_getInstance_0%()
    StyleData__clinit()
    Return StyleData__sget_instance()
    Return 0
    Return 0
End Function
Function StyleData__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    StyleData__initFields(this)
    Return 0
    Return 0
End Function
Function StyleData__new_0%()
    Local this%
    StyleData__clinit()
    this = jnew(jcid_StyleData, jsize_StyleData)
    StyleData__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
; jstr jls_28d87161550cbab0 "STYLE_NAME"

