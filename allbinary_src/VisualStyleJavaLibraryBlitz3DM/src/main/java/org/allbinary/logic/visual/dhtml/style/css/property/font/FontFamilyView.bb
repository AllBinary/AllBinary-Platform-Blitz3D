; jpackage org.allbinary.logic.visual.dhtml.style.css.property.font
; jclass FontFamilyView extends CssPropertyView
Global FontFamilyView__sinit% = 0
Function FontFamilyView__clinit%()
    If (FontFamilyView__sinit <> 0) Then
        Return 0
    EndIf
    FontFamilyView__sinit = 1
    CssPropertyView__clinit()
    Return 0
    Return 0
End Function
Function FontFamilyView__initFields%(this%)
    Return 0
    Return 0
End Function
Function FontFamilyView__init_0%(this%)
    CssPropertyView__init_1(this, CssProperty__new_1(jgetf_VALUE(FontFamilyData__s_getInstance_0())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    FontFamilyView__initFields(this)
    Return 0
    Return 0
End Function
Function FontFamilyView__new_0%()
    Local this%
    FontFamilyView__clinit()
    this = jnew(jcid_FontFamilyView, jsize_FontFamilyView)
    FontFamilyView__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function FontFamilyView__init_1%(this%, p_node%)
    Local l_node%
    l_node = p_node
    CssPropertyView__init_1(this, CssProperty__new_1(l_node))
    If (jexc <> 0) Then
        Return 0
    EndIf
    FontFamilyView__initFields(this)
    Return 0
    Return 0
End Function
Function FontFamilyView__new_1%(p_node%)
    Local this%
    FontFamilyView__clinit()
    this = jnew(jcid_FontFamilyView, jsize_FontFamilyView)
    FontFamilyView__init_1(this, p_node)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function

