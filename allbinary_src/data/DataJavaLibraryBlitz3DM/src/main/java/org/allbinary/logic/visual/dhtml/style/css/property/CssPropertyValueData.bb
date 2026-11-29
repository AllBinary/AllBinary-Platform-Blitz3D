; jpackage org.allbinary.logic.visual.dhtml.style.css.property
; jclass CssPropertyValueData extends Object
; jfield CssPropertyValueData NAME
Global CssPropertyValueData__sinit% = 0
Global CssPropertyValueData__sv_instance% = 0
Function CssPropertyValueData__sget_instance%()
    CssPropertyValueData__clinit()
    Return CssPropertyValueData__sv_instance
    Return 0
End Function
Function CssPropertyValueData__sset_instance%(v%)
    CssPropertyValueData__clinit()
    CssPropertyValueData__sv_instance = v
    Return v
    Return 0
End Function
Function CssPropertyValueData__clinit%()
    If (CssPropertyValueData__sinit <> 0) Then
        Return 0
    EndIf
    CssPropertyValueData__sinit = 1
    Object__clinit()
    CssPropertyValueData__sv_instance = CssPropertyValueData__new_0()
    Return 0
    Return 0
End Function
Function CssPropertyValueData__initFields%(this%)
    CssPropertyValueData__uset_NAME(this, jr_str(jls_94f6af3de1e4242a))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CssPropertyValueData__s_getInstance_0%()
    CssPropertyValueData__clinit()
    Return CssPropertyValueData__sget_instance()
    Return 0
    Return 0
End Function
Function CssPropertyValueData__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    CssPropertyValueData__initFields(this)
    Return 0
    Return 0
End Function
Function CssPropertyValueData__new_0%()
    Local this%
    CssPropertyValueData__clinit()
    this = jnew(jcid_CssPropertyValueData, jsize_CssPropertyValueData)
    CssPropertyValueData__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
; jstr jls_94f6af3de1e4242a "CSS_PROPERTY_VALUE"

