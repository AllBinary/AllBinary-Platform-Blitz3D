; jpackage org.allbinary.logic.visual.dhtml.style.css
; jclass CssElementData extends Object
; jfield CssElementData NAME
Global CssElementData__sinit% = 0
Global CssElementData__sv_instance% = 0
Function CssElementData__sget_instance%()
    CssElementData__clinit()
    Return CssElementData__sv_instance
    Return 0
End Function
Function CssElementData__sset_instance%(v%)
    CssElementData__clinit()
    CssElementData__sv_instance = v
    Return v
    Return 0
End Function
Function CssElementData__clinit%()
    If (CssElementData__sinit <> 0) Then
        Return 0
    EndIf
    CssElementData__sinit = 1
    Object__clinit()
    CssElementData__sv_instance = CssElementData__new_0()
    Return 0
    Return 0
End Function
Function CssElementData__initFields%(this%)
    CssElementData__uset_NAME(this, jr_str(jls_65abefc51b8cf020))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CssElementData__s_getInstance_0%()
    CssElementData__clinit()
    Return CssElementData__sget_instance()
    Return 0
    Return 0
End Function
Function CssElementData__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    CssElementData__initFields(this)
    Return 0
    Return 0
End Function
Function CssElementData__new_0%()
    Local this%
    CssElementData__clinit()
    this = jnew(jcid_CssElementData, jsize_CssElementData)
    CssElementData__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
; jstr jls_65abefc51b8cf020 "CSS_ELEMENT_NAME"

