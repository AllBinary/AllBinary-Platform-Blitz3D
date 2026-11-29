; jpackage org.allbinary.logic.visual.dhtml.style.css.property
; jclass CssPropertyData extends Object
; jfield CssPropertyData NAME VALUES
Global CssPropertyData__sinit% = 0
Global CssPropertyData__sv_instance% = 0
Function CssPropertyData__sget_instance%()
    CssPropertyData__clinit()
    Return CssPropertyData__sv_instance
    Return 0
End Function
Function CssPropertyData__sset_instance%(v%)
    CssPropertyData__clinit()
    CssPropertyData__sv_instance = v
    Return v
    Return 0
End Function
Function CssPropertyData__clinit%()
    If (CssPropertyData__sinit <> 0) Then
        Return 0
    EndIf
    CssPropertyData__sinit = 1
    Object__clinit()
    CssPropertyData__sv_instance = CssPropertyData__new_0()
    Return 0
    Return 0
End Function
Function CssPropertyData__initFields%(this%)
    CssPropertyData__uset_NAME(this, jr_str(jls_556797c807466ede))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CssPropertyData__uset_VALUES(this, jr_str(jls_5c81c79dab3decfc))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CssPropertyData__s_getInstance_0%()
    CssPropertyData__clinit()
    Return CssPropertyData__sget_instance()
    Return 0
    Return 0
End Function
Function CssPropertyData__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    CssPropertyData__initFields(this)
    Return 0
    Return 0
End Function
Function CssPropertyData__new_0%()
    Local this%
    CssPropertyData__clinit()
    this = jnew(jcid_CssPropertyData, jsize_CssPropertyData)
    CssPropertyData__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
; jstr jls_556797c807466ede "CSS_PROPERTY_NAME"
; jstr jls_5c81c79dab3decfc "CSS_PROPERTY_VALUES"

