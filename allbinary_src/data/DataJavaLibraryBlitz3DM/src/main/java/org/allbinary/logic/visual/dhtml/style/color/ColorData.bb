; jpackage org.allbinary.logic.visual.dhtml.style.color
; jclass ColorData extends Object
; jfield ColorData NAME
Global ColorData__sinit% = 0
Global ColorData__sv_instance% = 0
Function ColorData__sget_instance%()
    ColorData__clinit()
    Return ColorData__sv_instance
    Return 0
End Function
Function ColorData__sset_instance%(v%)
    ColorData__clinit()
    ColorData__sv_instance = v
    Return v
    Return 0
End Function
Function ColorData__clinit%()
    If (ColorData__sinit <> 0) Then
        Return 0
    EndIf
    ColorData__sinit = 1
    Object__clinit()
    ColorData__sv_instance = ColorData__new_0()
    Return 0
    Return 0
End Function
Function ColorData__initFields%(this%)
    ColorData__uset_NAME(this, jr_str(jls_d2408f4a2426501d))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ColorData__s_getInstance_0%()
    ColorData__clinit()
    Return ColorData__sget_instance()
    Return 0
    Return 0
End Function
Function ColorData__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ColorData__initFields(this)
    Return 0
    Return 0
End Function
Function ColorData__new_0%()
    Local this%
    ColorData__clinit()
    this = jnew(jcid_ColorData, jsize_ColorData)
    ColorData__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
; jstr jls_d2408f4a2426501d "COLOR_NAME"

