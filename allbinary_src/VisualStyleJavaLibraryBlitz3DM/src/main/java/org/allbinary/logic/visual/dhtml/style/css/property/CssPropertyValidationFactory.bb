; jpackage org.allbinary.logic.visual.dhtml.style.css.property
; jclass CssPropertyValidationFactory extends Object
Global CssPropertyValidationFactory__sinit% = 0
Function CssPropertyValidationFactory__clinit%()
    If (CssPropertyValidationFactory__sinit <> 0) Then
        Return 0
    EndIf
    CssPropertyValidationFactory__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function CssPropertyValidationFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function CssPropertyValidationFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    CssPropertyValidationFactory__initFields(this)
    Return 0
    Return 0
End Function
Function CssPropertyValidationFactory__new_0%()
    Local this%
    CssPropertyValidationFactory__clinit()
    this = jnew(jcid_CssPropertyValidationFactory, jsize_CssPropertyValidationFactory)
    CssPropertyValidationFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function CssPropertyValidationFactory__s_getInstance_1__pO%(p_node%)
    Local l_node%
    CssPropertyValidationFactory__clinit()
    l_node = p_node
    Return FontFamilyValidation__new_1(l_node)
    Return 0
    Return 0
End Function

