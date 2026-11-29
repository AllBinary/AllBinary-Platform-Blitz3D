; jpackage org.allbinary.logic.visual.transform.template.customizer.includes.style.css.template.retail
; jclass EditCssStyleValidation extends CssStyleValidation implements ValidationInterface DomNodeInterface
Global EditCssStyleValidation__sinit% = 0
Function EditCssStyleValidation__clinit%()
    If (EditCssStyleValidation__sinit <> 0) Then
        Return 0
    EndIf
    EditCssStyleValidation__sinit = 1
    CssStyleValidation__clinit()
    Return 0
    Return 0
End Function
Function EditCssStyleValidation__initFields%(this%)
    Return 0
    Return 0
End Function
Function EditCssStyleValidation__init_0%(this%)
    CssStyleValidation__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    EditCssStyleValidation__initFields(this)
    Return 0
    Return 0
End Function
Function EditCssStyleValidation__new_0%()
    Local this%
    EditCssStyleValidation__clinit()
    this = jnew(jcid_EditCssStyleValidation, jsize_EditCssStyleValidation)
    EditCssStyleValidation__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function EditCssStyleValidation__init_1%(this%, p_document%)
    Local l_document%
    l_document = p_document
    CssStyleValidation__init_1(this, l_document)
    If (jexc <> 0) Then
        Return 0
    EndIf
    EditCssStyleValidation__initFields(this)
    Return 0
    Return 0
End Function
Function EditCssStyleValidation__new_1%(p_document%)
    Local this%
    EditCssStyleValidation__clinit()
    this = jnew(jcid_EditCssStyleValidation, jsize_EditCssStyleValidation)
    EditCssStyleValidation__init_1(this, p_document)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function EditCssStyleValidation__init_b_1%(this%, p_hashMap%)
    Local l_hashMap%
    l_hashMap = p_hashMap
    CssStyleValidation__init_1(this, l_hashMap)
    If (jexc <> 0) Then
        Return 0
    EndIf
    EditCssStyleValidation__initFields(this)
    Return 0
    Return 0
End Function
Function EditCssStyleValidation__new_b_1%(p_hashMap%)
    Local this%
    EditCssStyleValidation__clinit()
    this = jnew(jcid_EditCssStyleValidation, jsize_EditCssStyleValidation)
    EditCssStyleValidation__init_b_1(this, p_hashMap)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function EditCssStyleValidation__m_isValid_0%(this%)
    Return CssStyleValidation__m_isValid_0(this)
    Return 0
    Return 0
End Function
Function EditCssStyleValidation__m_validationInfo_0%(this%)
    Return CssStyleValidation__m_validationInfo_0(this)
    Return 0
    Return 0
End Function
Function EditCssStyleValidation__m_toValidationInfoDoc_0%(this%)
    Return 0
    Return 0
    Return 0
End Function
Function EditCssStyleValidation__m_toValidationInfoNode_1__pO%(this%, p_document%)
    Local l_document%
    l_document = p_document
    Return 0
    Return 0
    Return 0
End Function
Function EditCssStyleValidation__m_toXmlNode_1__pO%(this%, p_document%)
    Local l_document%, l_node%, l_styleNode%, l_size%, l_i%, jfirst_N68596%, l_styleDomNodeInterface%
    l_document = p_document
    l_node = jm_createElement_1__hS(l_document, jgetf_NAME(StylesData__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_styleNode = jm_createElement_1__hS(l_document, jgetf_NAME(StyleData__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendChild_1__hO(l_node, l_styleNode)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendChild_1__hU(l_styleNode, jm_toXmlNode_1__hO(ColorsView__new_0(), l_document))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_size = jm_size_0(EditCssStyleValidation__uget_cssStyleElementVector(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_i = 0
    jfirst_N68596 = 1
    Repeat
        If (Not jfirst_N68596) Then
            l_i = (l_i + 1)
        EndIf
        jfirst_N68596 = 0
        If (Not (l_i < l_size)) Then
            Exit
        EndIf
        l_styleDomNodeInterface = jm_get_1__hI(EditCssStyleValidation__uget_cssStyleElementVector(this), l_i)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_appendChild_1__hU(l_styleNode, jm_toXmlNode_1__hO(l_styleDomNodeInterface, l_document))
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_node
    Return 0
    Return 0
End Function

