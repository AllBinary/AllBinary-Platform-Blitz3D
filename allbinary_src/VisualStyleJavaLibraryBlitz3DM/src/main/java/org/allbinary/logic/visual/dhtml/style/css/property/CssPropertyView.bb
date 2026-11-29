; jpackage org.allbinary.logic.visual.dhtml.style.css.property
; jclass CssPropertyView extends Object implements DomNodeInterface
; jfield CssPropertyView commonStrings cssProperty
Global CssPropertyView__sinit% = 0
Function CssPropertyView__clinit%()
    If (CssPropertyView__sinit <> 0) Then
        Return 0
    EndIf
    CssPropertyView__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function CssPropertyView__initFields%(this%)
    CssPropertyView__uset_commonStrings(this, CommonStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CssPropertyView__init_1%(this%, p_name%)
    Local l_name%
    l_name = p_name
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    CssPropertyView__initFields(this)
    CssPropertyView__uset_cssProperty(this, CssProperty__new_1(l_name))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CssPropertyView__new_1%(p_name%)
    Local this%
    CssPropertyView__clinit()
    this = jnew(jcid_CssPropertyView, jsize_CssPropertyView)
    CssPropertyView__init_1(this, p_name)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function CssPropertyView__init_b_1%(this%, p_node%)
    Local l_node%
    l_node = p_node
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    CssPropertyView__initFields(this)
    CssPropertyView__uset_cssProperty(this, CssProperty__new_1(l_node))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CssPropertyView__new_b_1%(p_node%)
    Local this%
    CssPropertyView__clinit()
    this = jnew(jcid_CssPropertyView, jsize_CssPropertyView)
    CssPropertyView__init_b_1(this, p_node)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function CssPropertyView__init_c_1%(this%, p_cssProperty%)
    Local l_cssProperty%
    l_cssProperty = p_cssProperty
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    CssPropertyView__initFields(this)
    CssPropertyView__uset_cssProperty(this, l_cssProperty)
    Return 0
    Return 0
End Function
Function CssPropertyView__new_c_1%(p_cssProperty%)
    Local this%
    CssPropertyView__clinit()
    this = jnew(jcid_CssPropertyView, jsize_CssPropertyView)
    CssPropertyView__init_c_1(this, p_cssProperty)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function CssPropertyView__m_getProperty_0%(this%)
    Return CssPropertyView__uget_cssProperty(this)
    Return 0
    Return 0
End Function
Function CssPropertyView__m_toXmlNode_1__pO%(this%, p_document%)
    Local l_document%
    l_document = p_document
    Return jm_toXmlNode_1__hO(CssPropertyView__uget_cssProperty(this), l_document)
    Return 0
    Return 0
End Function

