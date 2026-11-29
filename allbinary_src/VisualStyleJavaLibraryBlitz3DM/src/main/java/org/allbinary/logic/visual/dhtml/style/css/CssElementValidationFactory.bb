; jpackage org.allbinary.logic.visual.dhtml.style.css
; jclass CssElementValidationFactory extends Object
Global CssElementValidationFactory__sinit% = 0
Function CssElementValidationFactory__clinit%()
    If (CssElementValidationFactory__sinit <> 0) Then
        Return 0
    EndIf
    CssElementValidationFactory__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function CssElementValidationFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function CssElementValidationFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    CssElementValidationFactory__initFields(this)
    Return 0
    Return 0
End Function
Function CssElementValidationFactory__new_0%()
    Local this%
    CssElementValidationFactory__clinit()
    this = jnew(jcid_CssElementValidationFactory, jsize_CssElementValidationFactory)
    CssElementValidationFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function CssElementValidationFactory__s_getInstance_1__pO%(p_node%)
    Local l_node%
    CssElementValidationFactory__clinit()
    l_node = p_node
    Return CssElementValidation__new_1(l_node)
    Return 0
    Return 0
End Function

