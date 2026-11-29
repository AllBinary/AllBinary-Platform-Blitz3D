; jpackage org.allbinary.logic.visual.dhtml.style
; jclass StylesValidationFactory extends Object
; jfield StylesValidationFactory logUtil
Global StylesValidationFactory__sinit% = 0
Global StylesValidationFactory__sv_instance% = 0
Function StylesValidationFactory__sget_instance%()
    StylesValidationFactory__clinit()
    Return StylesValidationFactory__sv_instance
    Return 0
End Function
Function StylesValidationFactory__sset_instance%(v%)
    StylesValidationFactory__clinit()
    StylesValidationFactory__sv_instance = v
    Return v
    Return 0
End Function
Function StylesValidationFactory__clinit%()
    If (StylesValidationFactory__sinit <> 0) Then
        Return 0
    EndIf
    StylesValidationFactory__sinit = 1
    Object__clinit()
    StylesValidationFactory__sv_instance = StylesValidationFactory__new_0()
    Return 0
    Return 0
End Function
Function StylesValidationFactory__initFields%(this%)
    StylesValidationFactory__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function StylesValidationFactory__s_getInstance_0%()
    StylesValidationFactory__clinit()
    Return StylesValidationFactory__sget_instance()
    Return 0
    Return 0
End Function
Function StylesValidationFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    StylesValidationFactory__initFields(this)
    Return 0
    Return 0
End Function
Function StylesValidationFactory__new_0%()
    Local this%
    StylesValidationFactory__clinit()
    this = jnew(jcid_StylesValidationFactory, jsize_StylesValidationFactory)
    StylesValidationFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function StylesValidationFactory__m_getInstance_1__pO%(this%, p_document%)
    Local l_document%, l_commonStrings%, l_nodeList%, l_index%, jfirst_N70095%, l_stylesNode%
    Local l_styleNodeList%, l_styleNodesIndex%, jfirst_N70379%, l_styleNode%, l_cssElementStyleNodeList%
    l_document = p_document
    l_commonStrings = CommonStrings__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_nodeList = jm_getElementsByTagName_1__hS(l_document, jgetf_NAME(StylesData__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_VIEW(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
        jm_putF_3__hSOS(StylesValidationFactory__uget_logUtil(this), jr_concat(jr_str(jls_3253fa90c85c5453), XmlDocumentHelper__s_toString_1__hO(l_document)), this, jgetf_GET_INSTANCE(l_commonStrings))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_VIEW(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
        jm_putF_3__hSOS(StylesValidationFactory__uget_logUtil(this), jr_concat(jr_str(jls_ebd1b3f09968df45), jr_strOf(jm_getLength_0(l_nodeList))), this, jgetf_GET_INSTANCE(l_commonStrings))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    l_index = 0
    jfirst_N70095 = 1
    Repeat
        If (Not jfirst_N70095) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N70095 = 0
        If (Not (l_index < jm_getLength_0(l_nodeList))) Then
            Exit
        EndIf
        l_stylesNode = jm_item_1__hI(l_nodeList, l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_styleNodeList = DomSearchHelper__s_getAllNodes_2__hSU(jgetf_NAME(StyleData__s_getInstance_0()), jm_getChildNodes_0(l_stylesNode))
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_VIEW(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_putF_3__hSOS(StylesValidationFactory__uget_logUtil(this), jr_concat(jr_str(jls_395bc2fadcec702c), jr_strOfLong(jm_size_0(l_styleNodeList))), this, jgetf_GET_INSTANCE(l_commonStrings))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        l_styleNodesIndex = 0
        jfirst_N70379 = 1
        Repeat
            If (Not jfirst_N70379) Then
                l_styleNodesIndex = (l_styleNodesIndex + 1)
            EndIf
            jfirst_N70379 = 0
            If (Not (l_styleNodesIndex < jm_size_0(l_styleNodeList))) Then
                Exit
            EndIf
            l_styleNode = jm_get_1__hI(l_styleNodeList, l_styleNodesIndex)
            If (jexc <> 0) Then
                Exit
            EndIf
            l_cssElementStyleNodeList = DomSearchHelper__s_getAllNodes_2__hSU(jgetf_NAME(CssElementData__s_getInstance_0()), jm_getChildNodes_0(l_styleNode))
            If (jexc <> 0) Then
                Exit
            EndIf
            If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_VIEW(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
                jm_putF_3__hSOS(StylesValidationFactory__uget_logUtil(this), jr_concat(jr_str(jls_5a46f0484c139a1f), jr_strOfLong(jm_size_0(l_cssElementStyleNodeList))), this, jgetf_GET_INSTANCE(l_commonStrings))
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
            Return CssElementsValidationFactory__s_getInstance_1__hO(l_cssElementStyleNodeList)
        Forever
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_VIEW(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
        jm_putF_3__hSOS(StylesValidationFactory__uget_logUtil(this), jr_str(jls_1a495aca937253eb), this, jgetf_GET_INSTANCE(l_commonStrings))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return BasicArrayListD__new_0()
    Return 0
    Return 0
End Function
Function StylesValidationFactory__s_getInstance_1__pO%(p_hashMap%)
    Local l_hashMap%, l_stylesDocument%
    StylesValidationFactory__clinit()
    l_hashMap = p_hashMap
    l_stylesDocument = jm_get_1__hS(l_hashMap, NameSpaceRequestParamData__sget_DOCUMENT())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return jm_getInstance_1__hO(StylesValidationFactory__s_getInstance_0(), l_stylesDocument)
    Return 0
    Return 0
End Function
; jstr jls_1a495aca937253eb "No Style Present"
; jstr jls_3253fa90c85c5453 "Style Present: "
; jstr jls_395bc2fadcec702c "Number Of Style Nodes Present: "
; jstr jls_5a46f0484c139a1f "Number Of Element Nodes Present: "
; jstr jls_ebd1b3f09968df45 "Styles Present: "

