; jpackage org.allbinary.logic.visual.dhtml.style.css.property
; jclass CssProperty extends Object implements DomNodeInterface
; jfield CssProperty logUtil propertyName cssPropertyValues
Global CssProperty__sinit% = 0
Function CssProperty__clinit%()
    If (CssProperty__sinit <> 0) Then
        Return 0
    EndIf
    CssProperty__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function CssProperty__initFields%(this%)
    CssProperty__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CssProperty__init_1%(this%, p_name%)
    Local l_name%
    l_name = p_name
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    CssProperty__initFields(this)
    CssProperty__uset_propertyName(this, l_name)
    CssProperty__uset_cssPropertyValues(this, CssPropertyValues__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CssProperty__new_1%(p_name%)
    Local this%
    CssProperty__clinit()
    this = jnew(jcid_CssProperty, jsize_CssProperty)
    CssProperty__init_1(this, p_name)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function CssProperty__init_b_1%(this%, p_node%)
    Local l_node%, l_propertyNode%, l_propertyValuesNode%
    l_node = p_node
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    CssProperty__initFields(this)
    l_propertyNode = DomSearchHelper__s_getNode_2__hSU(DomData__sget_VALUE(), jm_getChildNodes_0(l_node))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CssProperty__uset_propertyName(this, DomNodeHelper__s_getTextNodeValue_1__hO(l_propertyNode))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_STYLE(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
        jm_putF_3__hSOS(CssProperty__uget_logUtil(this), jr_concat(jr_str(jls_ade219425cdcce27), jm_getName_0(this)), this, jr_str(jls_244f5f0b93c50f42))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    l_propertyValuesNode = DomSearchHelper__s_getNode_2__hSU(jgetf_VALUES(CssPropertyData__s_getInstance_0()), jm_getChildNodes_0(l_node))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CssProperty__uset_cssPropertyValues(this, CssPropertyValues__new_1(l_propertyValuesNode))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CssProperty__new_b_1%(p_node%)
    Local this%
    CssProperty__clinit()
    this = jnew(jcid_CssProperty, jsize_CssProperty)
    CssProperty__init_b_1(this, p_node)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function CssProperty__m_getName_0%(this%)
    Return CssProperty__uget_propertyName(this)
    Return 0
    Return 0
End Function
Function CssProperty__m_toHashMap_0%(this%)
    Local l_hashMap%
    l_hashMap = jm_createHashMap_0(StdUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_hashMap, jgetf_NAME(CssPropertyData__s_getInstance_0()), CssProperty__uget_propertyName(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_hashMap
    Return 0
    Return 0
End Function
Function CssProperty__m_toXmlNode_1__pO%(this%, p_document%)
    Local l_document%, l_hashMap%, l_node%
    l_document = p_document
    l_hashMap = jm_toHashMap_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_VIEW(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
        jm_putF_3__hSOS(CssProperty__uget_logUtil(this), jr_concat(jr_str(jls_d2c9c368966ef1c9), jm_toString_0(l_hashMap)), this, jr_str(jls_22e5e39834359c16))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    l_node = ModDomHelper__s_createNameValueNodes_3__hOSS(l_document, jgetf_NAME(CssPropertyData__s_getInstance_0()), CssProperty__uget_propertyName(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendChild_1__hU(l_node, jm_toXmlNode_1__hO(CssProperty__uget_cssPropertyValues(this), l_document))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_node
    Return 0
    Return 0
End Function
; jstr jls_22e5e39834359c16 "toXmlNode()"
; jstr jls_244f5f0b93c50f42 "CssProperty()"
; jstr jls_ade219425cdcce27 "Name: "
; jstr jls_d2c9c368966ef1c9 "CssView HashMap: "

