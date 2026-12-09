; jpackage org.allbinary.logic.visual.dhtml.style.css.property
; jclass CssPropertyValues extends Object implements DomNodeInterface
; jfield CssPropertyValues logUtil propertyValueVector
Global CssPropertyValues__sinit% = 0
Function CssPropertyValues__clinit%()
    If (CssPropertyValues__sinit <> 0) Then
        Return 0
    EndIf
    CssPropertyValues__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function CssPropertyValues__initFields%(this%)
    CssPropertyValues__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CssPropertyValues__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    CssPropertyValues__initFields(this)
    CssPropertyValues__uset_propertyValueVector(this, BasicArrayListD__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CssPropertyValues__new_0%()
    Local this%
    CssPropertyValues__clinit()
    this = jnew(jcid_CssPropertyValues, jsize_CssPropertyValues)
    CssPropertyValues__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function CssPropertyValues__init_1%(this%, p_node%)
    Local l_node%, l_indexPropertyValueHashMap%, l_cssPropertyNodeVector%, l_size%, l_index%
    Local jfirst_N70629%, l_cssPropertyValueNode%, l_valueNode%, l_propertyValue%, l_indexNode%
    Local l_indexValue%, l_size2%, jfirst_N71238%, l_indexInt%
    l_node = p_node
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    CssPropertyValues__initFields(this)
    l_indexPropertyValueHashMap = jm_createHashMap_0(StdUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    CssPropertyValues__uset_propertyValueVector(this, BasicArrayListD__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_cssPropertyNodeVector = DomSearchHelper__s_getAllNodes_2__hSU(jgetf_NAME(CssPropertyValueData__s_getInstance_0()), jm_getChildNodes_0(l_node))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_STYLE(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
        jm_putF_3__hSOS(CssPropertyValues__uget_logUtil(this), jr_concat(jr_str(jls_45cf3702af73d743), jr_strOfLong(jm_size_0(l_cssPropertyNodeVector))), this, jr_str(jls_7a69a9d42aa3e50c))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    l_size = jm_size_0(l_cssPropertyNodeVector)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = 0
    jfirst_N70629 = 1
    Repeat
        If (Not jfirst_N70629) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N70629 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        l_cssPropertyValueNode = jm_get_1__hI(l_cssPropertyNodeVector, l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_valueNode = DomSearchHelper__s_getNode_2__hSU(DomData__sget_VALUE(), jm_getChildNodes_0(l_cssPropertyValueNode))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_propertyValue = DomNodeHelper__s_getTextNodeValue_1__hO(l_valueNode)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_STYLE(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_putF_3__hSOS(CssPropertyValues__uget_logUtil(this), jr_concat(jr_str(jls_c631851f85f93f5f), l_propertyValue), this, jr_str(jls_7a69a9d42aa3e50c))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        l_indexNode = DomSearchHelper__s_getNode_2__hSU(DomData__sget_INDEX(), jm_getChildNodes_0(l_cssPropertyValueNode))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_indexValue = DomNodeHelper__s_getTextNodeValue_1__hO(l_indexNode)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_put_2__hSS(l_indexPropertyValueHashMap, l_indexValue, l_propertyValue)
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_size2 = jm_size_0(jm_keySet_0(l_indexPropertyValueHashMap))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = 0
    jfirst_N71238 = 1
    Repeat
        If (Not jfirst_N71238) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N71238 = 0
        If (Not (l_index < l_size2)) Then
            Exit
        EndIf
        l_indexInt = Integer__new_1(l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_propertyValue = jm_get_1__hS(l_indexPropertyValueHashMap, jm_toString_0(l_indexInt))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_add_1__hS(CssPropertyValues__uget_propertyValueVector(this), l_propertyValue)
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CssPropertyValues__new_1%(p_node%)
    Local this%
    CssPropertyValues__clinit()
    this = jnew(jcid_CssPropertyValues, jsize_CssPropertyValues)
    CssPropertyValues__init_1(this, p_node)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function CssPropertyValues__m_toHashMap_0%(this%)
    Local l_commonSeps%, l_cssPropertyValueData%, l_hashMap%, l_stringBuffer%, l_size%, l_index%
    Local jfirst_N71776%, l_value%
    l_commonSeps = CommonSeps__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_cssPropertyValueData = CssPropertyValueData__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_hashMap = jm_createHashMap_0(StdUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_stringBuffer = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_size = jm_size_0(CssPropertyValues__uget_propertyValueVector(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = 0
    jfirst_N71776 = 1
    Repeat
        If (Not jfirst_N71776) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N71776 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        l_value = jm_get_1__hI(CssPropertyValues__uget_propertyValueVector(this), l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_delete_2__hII(l_stringBuffer, 0, jm_length_0(l_stringBuffer))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_append_1__hS(l_stringBuffer, jgetf_NAME(l_cssPropertyValueData))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_append_1__hS(l_stringBuffer, jgetf_BRACKET_OPEN(l_commonSeps))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_appendint_1__hI(l_stringBuffer, l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_append_1__hS(l_stringBuffer, jgetf_BRACKET_CLOSE(l_commonSeps))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_put_2__hSS(l_hashMap, jm_toString_0(l_stringBuffer), l_value)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_index = (l_index + 1)
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_hashMap
    Return 0
    Return 0
End Function
Function CssPropertyValues__m_toXmlNode_1__pO%(this%, p_document%)
    Local l_document%, l_hashMap%
    l_document = p_document
    If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_VIEW(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
        l_hashMap = jm_toHashMap_0(this)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_putF_3__hSOS(CssPropertyValues__uget_logUtil(this), jr_concat(jr_str(jls_84287f544ad1d789), jm_toString_0(l_hashMap)), this, jr_str(jls_22e5e39834359c16))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return ModDomHelper__s_createNameValueIndexNodes_4__hOSSO(l_document, jgetf_VALUES(CssPropertyData__s_getInstance_0()), jgetf_NAME(CssPropertyValueData__s_getInstance_0()), CssPropertyValues__uget_propertyValueVector(this))
    Return 0
    Return 0
End Function
; jstr jls_22e5e39834359c16 "toXmlNode()"
; jstr jls_45cf3702af73d743 "Number Of Properties: "
; jstr jls_7a69a9d42aa3e50c "CssProperties()"
; jstr jls_84287f544ad1d789 "CssPropertyValues HashMap: "
; jstr jls_c631851f85f93f5f "Property Value: "

