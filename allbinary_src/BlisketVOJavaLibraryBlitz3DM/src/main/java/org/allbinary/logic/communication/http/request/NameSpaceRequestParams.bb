; jpackage org.allbinary.logic.communication.http.request
; jclass NameSpaceRequestParams extends RequestParams
; jfield NameSpaceRequestParams logUtil
Global NameSpaceRequestParams__sinit% = 0
Function NameSpaceRequestParams__clinit%()
    If (NameSpaceRequestParams__sinit <> 0) Then
        Return 0
    EndIf
    NameSpaceRequestParams__sinit = 1
    RequestParams__clinit()
    Return 0
    Return 0
End Function
Function NameSpaceRequestParams__initFields%(this%)
    NameSpaceRequestParams__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function NameSpaceRequestParams__init_0%(this%)
    RequestParams__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    NameSpaceRequestParams__initFields(this)
    If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_HTTPREQUEST(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
        jm_putF_3__hSOS(NameSpaceRequestParams__uget_logUtil(this), jr_str(jls_5417b052b95d0a2b), this, jgetf_CONSTRUCTOR(NameSpaceRequestParams__uget_commonStrings(this)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function NameSpaceRequestParams__new_0%()
    Local this%
    NameSpaceRequestParams__clinit()
    this = jnew(jcid_NameSpaceRequestParams, jsize_NameSpaceRequestParams)
    NameSpaceRequestParams__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function NameSpaceRequestParams__init_1%(this%, p_httpServletRequest%)
    Local l_httpServletRequest%
    l_httpServletRequest = p_httpServletRequest
    RequestParams__init_1(this, l_httpServletRequest)
    If (jexc <> 0) Then
        Return 0
    EndIf
    NameSpaceRequestParams__initFields(this)
    If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_HTTPREQUEST(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
        jm_putF_3__hSOS(NameSpaceRequestParams__uget_logUtil(this), jr_str(jls_2af444f76fce40ef), this, jgetf_CONSTRUCTOR(NameSpaceRequestParams__uget_commonStrings(this)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function NameSpaceRequestParams__new_1%(p_httpServletRequest%)
    Local this%
    NameSpaceRequestParams__clinit()
    this = jnew(jcid_NameSpaceRequestParams, jsize_NameSpaceRequestParams)
    NameSpaceRequestParams__init_1(this, p_httpServletRequest)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function NameSpaceRequestParams__init_b_1%(this%, p_pageContext%)
    Local l_pageContext%
    l_pageContext = p_pageContext
    RequestParams__init_1(this, l_pageContext)
    If (jexc <> 0) Then
        Return 0
    EndIf
    NameSpaceRequestParams__initFields(this)
    If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_HTTPREQUEST(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
        jm_putF_3__hSOS(NameSpaceRequestParams__uget_logUtil(this), jr_str(jls_d529b160b1357337), this, jgetf_CONSTRUCTOR(NameSpaceRequestParams__uget_commonStrings(this)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function NameSpaceRequestParams__new_b_1%(p_pageContext%)
    Local this%
    NameSpaceRequestParams__clinit()
    this = jnew(jcid_NameSpaceRequestParams, jsize_NameSpaceRequestParams)
    NameSpaceRequestParams__init_b_1(this, p_pageContext)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function NameSpaceRequestParams__m_createPackageNode_3__pOSO%(this%, p_document%, p_packageName%, p_packagePropertiesHashMap%)
    Local l_document%, l_packageName%, l_packagePropertiesHashMap%, l_node%, l_propertyKeySet%
    Local l_propertyKeySetArray%, l_size%, l_index%, jfirst_N71676%, l_propertyName%, l_propertyValue%
    Local l_propertyNode%
    l_document = p_document
    l_packageName = p_packageName
    l_packagePropertiesHashMap = p_packagePropertiesHashMap
    l_node = jm_createElement_1__hS(l_document, l_packageName)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_propertyKeySet = jm_keySet_0(l_packagePropertiesHashMap)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_propertyKeySetArray = jm_toArray_0(l_propertyKeySet)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_size = jr_alen(l_propertyKeySetArray)
    l_index = 0
    jfirst_N71676 = 1
    Repeat
        If (Not jfirst_N71676) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N71676 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        l_propertyName = jr_aget(l_propertyKeySetArray, l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_propertyValue = jm_get_1__hS(l_packagePropertiesHashMap, l_propertyName)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_propertyNode = ModDomHelper__s_createTextNode_3__hOSS(l_document, l_propertyName, l_propertyValue)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_appendChild_1__hO(l_node, l_propertyNode)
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
Function NameSpaceRequestParams__m_createPackageMultiNode_4__pOOSO%(this%, p_document%, p_nameSpaceRequestParam%, p_packageName%, p_packagePropertiesHashMap%)
    Local l_document%, l_nameSpaceRequestParam%, l_packageName%, l_packagePropertiesHashMap%
    Local l_beginIndex%, l_indexValue%, l_multiElementPackage%, l_selectedValue%, l_propertyValue%
    Local l_nextNode%, l_indexNode%
    l_document = p_document
    l_nameSpaceRequestParam = p_nameSpaceRequestParam
    l_packageName = p_packageName
    l_packagePropertiesHashMap = p_packagePropertiesHashMap
    l_beginIndex = String__m_indexOfChar_1(l_packageName, 91)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_indexValue = jm_substring_2__hII(l_packageName, (l_beginIndex + 1), (jm_length_0(l_packageName) - 1))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_multiElementPackage = jm_substring_2__hII(l_packageName, 0, l_beginIndex)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_selectedValue = jm_getValue_0(l_nameSpaceRequestParam)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_propertyValue = jm_get_1__hS(l_packagePropertiesHashMap, DomData__sget_VALUE())
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_compareTo_1__hS(l_propertyValue, NameSpaceRequestParamData__sget_VALUE()) <> 0) Then
        l_selectedValue = l_propertyValue
    EndIf
    If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_HTTPREQUEST(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
        jm_putF_3__hSOS(NameSpaceRequestParams__uget_logUtil(this), jr_concat(jr_concat(jr_concat(jr_concat(jr_concat(jr_str(jls_793b3886069864b9), l_multiElementPackage), jr_str(jls_815417267f76f6f4)), l_indexValue), jr_str(jls_5396fb039c731669)), l_selectedValue), this, jr_str(jls_7f735f931de2e813))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    l_nextNode = ModDomHelper__s_createNameValueNodes_3__hOSS(l_document, l_multiElementPackage, l_selectedValue)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_indexNode = ModDomHelper__s_createTextNode_3__hOSS(l_document, DomData__sget_INDEX(), l_indexValue)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendChild_1__hO(l_nextNode, l_indexNode)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_nextNode
    Return 0
    Return 0
End Function
Function NameSpaceRequestParams__m_getRootNode_3__pSOO%(this%, p_rootElementPackage%, p_packagePropertiesHashMap%, p_document%)
    Local l_rootElementPackage%, l_packagePropertiesHashMap%, l_document%, l_rootNode%, l_node%
    l_rootElementPackage = p_rootElementPackage
    l_packagePropertiesHashMap = p_packagePropertiesHashMap
    l_document = p_document
    l_rootNode = DomSearchHelper__s_getNodeNoThrow_2__hSU(l_rootElementPackage, jm_getChildNodes_0(l_document))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_rootNode = 0) Then
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_HTTPREQUEST(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_putF_3__hSOS(NameSpaceRequestParams__uget_logUtil(this), jr_concat(jr_concat(jr_concat(jr_concat(jr_str(jls_39aa0015d23e59e8), jr_str(jls_51af6fa3cbb7dc25)), l_rootElementPackage), jr_str(jls_ec95ddc64146b370)), jm_toString_0(l_packagePropertiesHashMap)), this, jr_str(jls_78c75d0b2bd13f9a))
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        l_node = jm_createPackageNode_3__hOSO(this, l_document, l_rootElementPackage, l_packagePropertiesHashMap)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_appendChild_1__hO(l_document, l_node)
        If (jexc <> 0) Then
            Return 0
        EndIf
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_HTTPREQUEST(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_putF_3__hSOS(NameSpaceRequestParams__uget_logUtil(this), jr_concat(jr_str(jls_3dd137a820ec9fbb), XmlDocumentHelper__s_toString_1__hO(l_document)), this, jr_str(jls_78c75d0b2bd13f9a))
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        Return l_node
    Else
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_HTTPREQUEST(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_putF_3__hSOS(NameSpaceRequestParams__uget_logUtil(this), jr_str(jls_7239fd22bbef58a3), this, jr_str(jls_78c75d0b2bd13f9a))
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        Return l_rootNode
    EndIf
    Return 0
    Return 0
End Function
Function NameSpaceRequestParams__m_addNewProperties_3__pOOO%(this%, p_document%, p_node%, p_nextPackagePropertiesHashMap%)
    Local l_document%, l_node%, l_nextPackagePropertiesHashMap%, l_propertyNameSet%, l_propertyNameSetArray%
    Local l_size%, l_index%, jfirst_N73997%, l_nextPropertyName%, l_propertyValue%, l_valueNode%
    Local l_existingElementNodeTextNodeValue%, l_newPropertyNode%
    l_document = p_document
    l_node = p_node
    l_nextPackagePropertiesHashMap = p_nextPackagePropertiesHashMap
    If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_HTTPREQUEST(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
        jm_putF_3__hSOS(NameSpaceRequestParams__uget_logUtil(this), jm_toString_0(jm_append_1__hU(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(StringMaker__new_0(), jr_str(jls_7dfd52c69021fb8d)), jm_toString_0(l_nextPackagePropertiesHashMap)), jr_str(jls_4e26d065e43a6409)), jm_getNodeName_0(l_node))), this, jr_str(jls_69e5bd10315f7125))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    l_propertyNameSet = jm_keySet_0(l_nextPackagePropertiesHashMap)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_propertyNameSetArray = jm_toArray_0(l_propertyNameSet)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_size = jr_alen(l_propertyNameSetArray)
    l_index = 0
    jfirst_N73997 = 1
    Repeat
        If (Not jfirst_N73997) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N73997 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        l_nextPropertyName = jr_aget(l_propertyNameSetArray, l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_propertyValue = jm_getNonNull_1__hO(StringUtil__s_getInstance_0(), jm_get_1__hS(l_nextPackagePropertiesHashMap, l_nextPropertyName))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_valueNode = DomSearchHelper__s_getNodeNoThrow_2__hSU(l_nextPropertyName, jm_getChildNodes_0(l_node))
        If (jexc <> 0) Then
            Exit
        EndIf
        If (l_valueNode <> 0) Then
            l_existingElementNodeTextNodeValue = DomNodeHelper__s_getTextNodeValue_1__hO(l_valueNode)
            If (jexc <> 0) Then
                Exit
            EndIf
            If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_HTTPREQUEST(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
                jm_putF_3__hSOS(NameSpaceRequestParams__uget_logUtil(this), jr_concat(jr_concat(jr_concat(jr_concat(jr_concat(jr_concat(jr_concat(jr_concat(jr_str(jls_badfa8277b753fa6), l_nextPropertyName), jr_str(jls_dacf5671d553650f)), jr_str(jls_bc5d187b3fcc94dc)), jr_strOf(jm_getNodeName_0(l_node))), jr_str(jls_f0127fb4c68d6995)), l_propertyValue), jr_str(jls_2063849717d32dd1)), l_existingElementNodeTextNodeValue), this, jr_str(jls_69e5bd10315f7125))
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
            If (jm_compareTo_1__hS(l_propertyValue, l_existingElementNodeTextNodeValue) <> 0) Then
                If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_HTTPREQUEST(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
                    jm_putF_3__hSOS(NameSpaceRequestParams__uget_logUtil(this), jr_str(jls_8450837455482625), this, jr_str(jls_69e5bd10315f7125))
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                EndIf
                jthrow(Exception__new_1(jr_str(jls_ce30655661147184)))
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
        Else
            If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_HTTPREQUEST(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
                jm_putF_3__hSOS(NameSpaceRequestParams__uget_logUtil(this), jr_concat(jr_concat(jr_concat(jr_str(jls_08b8e49e5e76eeb5), l_nextPropertyName), jr_str(jls_43ec3e5dee6e706a)), l_propertyValue), this, jr_str(jls_69e5bd10315f7125))
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
            l_newPropertyNode = ModDomHelper__s_createTextNode_3__hOSS(l_document, l_nextPropertyName, l_propertyValue)
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_appendChild_1__hO(l_node, l_newPropertyNode)
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_node
    Return 0
    Return 0
End Function
Function NameSpaceRequestParams__m_isElementValueTextNodeEqual_2__pOO%(this%, p_nextPackagePropertiesHashMap%, p_node%)
    Local l_nextPackagePropertiesHashMap%, l_node%, l_propertyValue%, l_valueNode%, l_existingElementNodeTextNodeValue%
    l_nextPackagePropertiesHashMap = p_nextPackagePropertiesHashMap
    l_node = p_node
    If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_HTTPREQUEST(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
        jm_putF_3__hSOS(NameSpaceRequestParams__uget_logUtil(this), jr_concat(jr_concat(jr_concat(jr_str(jls_a24333442f09f6be), jm_toString_0(l_nextPackagePropertiesHashMap)), jr_str(jls_4c8caf2b3e7ae9af)), jr_strOf(jm_getNodeName_0(l_node))), this, jr_str(jls_445911218bb2316a))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    l_propertyValue = jm_get_1__hS(l_nextPackagePropertiesHashMap, DomData__sget_VALUE())
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_valueNode = DomSearchHelper__s_getNodeNoThrow_2__hSU(DomData__sget_VALUE(), jm_getChildNodes_0(l_node))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_valueNode <> 0) Then
        l_existingElementNodeTextNodeValue = DomNodeHelper__s_getTextNodeValue_1__hO(l_valueNode)
        If (jexc <> 0) Then
            Return 0
        EndIf
        If (jm_compareTo_1__hS(l_propertyValue, l_existingElementNodeTextNodeValue) = 0) Then
            If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_HTTPREQUEST(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
                jm_putF_3__hSOS(NameSpaceRequestParams__uget_logUtil(this), jr_str(jls_aad34a69775e2f0e), this, jr_str(jls_445911218bb2316a))
                If (jexc <> 0) Then
                    Return 0
                EndIf
            EndIf
            Return 1
        EndIf
    Else
        Return 1
    EndIf
    Return 0
    Return 0
    Return 0
End Function
Function NameSpaceRequestParams__m_isElementValueTextNodeUnique_2__pOO%(this%, p_nextPackagePropertiesHashMap%, p_elementNodeVector%)
    Local l_nextPackagePropertiesHashMap%, l_elementNodeVector%, l_size%, l_index%, jfirst_N75924%
    Local l_existingElementNode%
    l_nextPackagePropertiesHashMap = p_nextPackagePropertiesHashMap
    l_elementNodeVector = p_elementNodeVector
    If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_HTTPREQUEST(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
        jm_putF_3__hSOS(NameSpaceRequestParams__uget_logUtil(this), jr_concat(jr_concat(jr_str(jls_b123cc9bfc3adf58), jr_strOfLong(jm_size_0(l_elementNodeVector))), jr_str(jls_ce36b359cc9bfd8f)), this, jr_str(jls_a43f58abc254680c))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    l_size = jm_size_0(l_elementNodeVector)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = 0
    jfirst_N75924 = 1
    Repeat
        If (Not jfirst_N75924) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N75924 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        l_existingElementNode = jm_get_1__hI(l_elementNodeVector, l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_isElementValueTextNodeEqual_2__hOO(this, l_nextPackagePropertiesHashMap, l_existingElementNode) <> 0) Then
            Return l_index
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return ($FFFFFFFF)
    Return 0
    Return 0
End Function
Function NameSpaceRequestParams__m_addChildren_3__pOOO%(this%, p_document%, p_rootNode%, p_nameSpaceRequestParam%)
    Local l_document%, l_rootNode%, l_nameSpaceRequestParam%, l_node%, l_packageVector%, l_size%
    Local l_index%, jfirst_N76343%, l_nextPackageName%, l_nextPackagePropertiesHashMap%, l_elementNodeVector%
    Local l_isElementValueTextNodeUniqueIndex%, jt_0%, l_nextNode%, l_nodeNameDuplicateNode%
    l_document = p_document
    l_rootNode = p_rootNode
    l_nameSpaceRequestParam = p_nameSpaceRequestParam
    l_node = l_rootNode
    l_packageVector = jm_getPackages_0(l_nameSpaceRequestParam)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_size = jm_size_0(l_packageVector)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = 1
    jfirst_N76343 = 1
    Repeat
        If (Not jfirst_N76343) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N76343 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        l_nextPackageName = jm_get_1__hI(l_packageVector, l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_HTTPREQUEST(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_putF_3__hSOS(NameSpaceRequestParams__uget_logUtil(this), jm_toString_0(jm_append_1__hS(jm_append_1__hS(jm_append_1__hU(jm_append_1__hS(StringMaker__new_0(), jr_str(jls_0bcaa8894660ffc5)), jm_getNodeName_0(l_node)), jr_str(jls_d40539672bff4436)), l_nextPackageName)), this, jr_str(jls_3ff04cd5cabff150))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        l_nextPackagePropertiesHashMap = jm_getPackageProperties_1__hI(l_nameSpaceRequestParam, l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_elementNodeVector = DomSearchHelper__s_getAllNodesNoThrow_2__hSU(l_nextPackageName, jm_getChildNodes_0(l_node))
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_HTTPREQUEST(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_putF_3__hSOS(NameSpaceRequestParams__uget_logUtil(this), jr_concat(jr_concat(jr_str(jls_5e4eff317f7b6e71), jr_strOfLong(jm_size_0(l_elementNodeVector))), jr_str(jls_e5a060aac9ae9dd1)), this, jr_str(jls_3ff04cd5cabff150))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        l_isElementValueTextNodeUniqueIndex = jm_isElementValueTextNodeUnique_2__hOO(this, l_nextPackagePropertiesHashMap, l_elementNodeVector)
        If (jexc <> 0) Then
            Exit
        EndIf
        jt_0 = (((jm_size_0(l_elementNodeVector) = 0) Or (l_isElementValueTextNodeUniqueIndex = ($FFFFFFFF))))
        If jt_0 Then
            jt_0 = (jm_endsWith_1__hS(l_nextPackageName, jgetf_BRACKET_CLOSE(CommonSeps__s_getInstance_0())) = 0)
        EndIf
        If jt_0 Then
            l_nextNode = jm_createPackageNode_3__hOSO(this, l_document, l_nextPackageName, l_nextPackagePropertiesHashMap)
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_appendChild_1__hO(l_node, l_nextNode)
            If (jexc <> 0) Then
                Exit
            EndIf
            l_node = l_nextNode
            If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_HTTPREQUEST(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
                jm_putF_3__hSOS(NameSpaceRequestParams__uget_logUtil(this), jr_concat(jr_str(jls_b7b830eee7bfe738), jr_strOf(jm_getNodeName_0(l_node))), this, jr_str(jls_3ff04cd5cabff150))
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_putF_3__hSOS(NameSpaceRequestParams__uget_logUtil(this), jr_concat(jr_str(jls_3dd137a820ec9fbb), XmlDocumentHelper__s_toString_1__hO(l_document)), this, jr_str(jls_3ff04cd5cabff150))
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
        ElseIf (jm_endsWith_1__hS(l_nextPackageName, jgetf_BRACKET_CLOSE(CommonSeps__s_getInstance_0())) <> 0) Then
            If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_HTTPREQUEST(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
                jm_putF_3__hSOS(NameSpaceRequestParams__uget_logUtil(this), jr_str(jls_0609eb9f2f56ff25), this, jr_str(jls_3ff04cd5cabff150))
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
            l_nextNode = jm_createPackageMultiNode_4__hOOSO(this, l_document, l_nameSpaceRequestParam, l_nextPackageName, l_nextPackagePropertiesHashMap)
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_appendChild_1__hO(l_node, l_nextNode)
            If (jexc <> 0) Then
                Exit
            EndIf
            l_node = l_nextNode
            If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_HTTPREQUEST(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
                jm_putF_3__hSOS(NameSpaceRequestParams__uget_logUtil(this), jr_concat(jr_str(jls_959c3b1ed32df4af), XmlDocumentHelper__s_toString_1__hO(l_document)), this, jr_str(jls_3ff04cd5cabff150))
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
        Else
            If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_HTTPREQUEST(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
                jm_putF_3__hSOS(NameSpaceRequestParams__uget_logUtil(this), jr_str(jls_e25a230f9aaa448e), this, jr_str(jls_3ff04cd5cabff150))
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
            l_nodeNameDuplicateNode = jm_get_1__hI(l_elementNodeVector, l_isElementValueTextNodeUniqueIndex)
            If (jexc <> 0) Then
                Exit
            EndIf
            l_node = jm_addNewProperties_3__hOOO(this, l_document, l_nodeNameDuplicateNode, l_nextPackagePropertiesHashMap)
            If (jexc <> 0) Then
                Exit
            EndIf
            If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_HTTPREQUEST(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
                jm_putF_3__hSOS(NameSpaceRequestParams__uget_logUtil(this), jr_str(jls_cd8059c4790a2083), this, jr_str(jls_4478eedd050b81ce))
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_document
    Return 0
    Return 0
End Function
Function NameSpaceRequestParams__m_addNameSpace_3__pSSO%(this%, p_key%, p_value%, p_document%)
    Local l_key%, l_value%, l_document%, l_nameSpaceRequestParam%, l_packageVector%, l_size%
    Local l_index%, jfirst_N78624%, l_packageName%, l_packagePropertiesHashMap%, l_rootNode%
    l_key = p_key
    l_value = p_value
    l_document = p_document
    If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_HTTPREQUEST(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
        jm_putF_3__hSOS(NameSpaceRequestParams__uget_logUtil(this), jm_toString_0(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(StringMaker__new_0(), jr_str(jls_d24b080761a57526)), l_key), jr_str(jls_fd76f8f0567c8829)), l_value)), this, jr_str(jls_4504e2a0932aa663))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    l_nameSpaceRequestParam = NameSpaceRequestParam__new_2(l_key, l_value)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_packageVector = jm_getPackages_0(l_nameSpaceRequestParam)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_size = jm_size_0(l_packageVector)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = 0
    jfirst_N78624 = 1
    Repeat
        If (Not jfirst_N78624) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N78624 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        l_packageName = jm_get_1__hI(l_packageVector, l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_packagePropertiesHashMap = jm_getPackageProperties_1__hI(l_nameSpaceRequestParam, jm_indexOf_1__hS(l_packageVector, l_packageName))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_rootNode = jm_getRootNode_3__hSOO(this, l_packageName, l_packagePropertiesHashMap, l_document)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (l_index < (l_size - 1)) Then
            Return jm_addChildren_3__hOOO(this, l_document, l_rootNode, l_nameSpaceRequestParam)
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_document
    Return 0
    Return 0
End Function
Function NameSpaceRequestParams__m_toHashMap_0%(this%)
    Local l_document%, l_hashMap%, l_keys%, l_keyArray%, l_keySize%, l_i%, jfirst_N79483%, l_key%
    Local l_anyType%, l_className%, l_value%, l_values%
    l_document = DomDocumentHelper__s_create_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_hashMap = jm_createHashMap_0(StdUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_keys = jm_keySet_0(jm_getMap_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_keyArray = jm_toArray_0(l_keys)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_keySize = jr_alen(l_keyArray)
    If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_HTTPREQUEST(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
        jm_putF_3__hSOS(NameSpaceRequestParams__uget_logUtil(this), jr_concat(jr_str(jls_8508ebaf6bfb80ae), jr_strOfLong(jm_size_0(l_keys))), this, jr_str(jls_c7816c79eefce077))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    l_i = 0
    jfirst_N79483 = 1
    Repeat
        If (Not jfirst_N79483) Then
            l_i = (l_i + 1)
        EndIf
        jfirst_N79483 = 0
        If (Not (l_i < l_keySize)) Then
            Exit
        EndIf
        l_key = jr_aget(l_keyArray, l_i)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_anyType = jm_get_1__hS(jm_getMap_0(this), l_key)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_className = jr_classNameOf(l_anyType)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_HTTPREQUEST(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_putF_3__hSOS(NameSpaceRequestParams__uget_logUtil(this), jr_concat(jr_str(jls_cc6a6da67492e1de), l_className), this, jr_str(jls_c7816c79eefce077))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        If jisa(jclass(jm_get_1__hS(jm_getMap_0(this), l_key)), jcid_String) Then
            l_value = jm_get_1__hS(jm_getMap_0(this), l_key)
            If (jexc <> 0) Then
                Exit
            EndIf
            If (jm_indexOf_1__hS(l_key, NameSpaceRequestParamData__sget_NAME()) < 0) Then
                If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_HTTPREQUEST(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
                    jm_putF_3__hSOS(NameSpaceRequestParams__uget_logUtil(this), jr_concat(jr_concat(jr_concat(jr_str(jls_adec9db08a5de9bb), l_key), jr_str(jls_fd76f8f0567c8829)), l_value), this, jr_str(jls_dbbcf098f17cc70c))
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                EndIf
                jm_put_2__hOO(l_hashMap, jr_newString1(l_key), jr_newString1(l_value))
                If (jexc <> 0) Then
                    Exit
                EndIf
            Else
                l_document = jm_addNameSpace_3__hOOO(this, jr_newString1(l_key), jr_newString1(l_value), l_document)
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
        ElseIf jisa(jclass(jm_get_1__hS(jm_getMap_0(this), l_key)), jcid_) Then
            l_values = jm_get_1__hS(jm_getMap_0(this), l_key)
            If (jexc <> 0) Then
                Exit
            EndIf
            If (jm_indexOf_1__hS(l_key, NameSpaceRequestParamData__sget_NAME()) < 0) Then
                If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_HTTPREQUEST(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
                    jm_putF_3__hSOS(NameSpaceRequestParams__uget_logUtil(this), jr_concat(jr_concat(jr_concat(jr_str(jls_adec9db08a5de9bb), l_key), jr_str(jls_fd76f8f0567c8829)), jr_aget(l_values, 0)), this, jr_str(jls_dbbcf098f17cc70c))
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                EndIf
                jm_put_2__hOO(l_hashMap, jr_newString1(l_key), jr_newString1(jr_aget(l_values, 0)))
                If (jexc <> 0) Then
                    Exit
                EndIf
            Else
                l_document = jm_addNameSpace_3__hOOO(this, jr_newString1(l_key), jr_newString1(jr_aget(l_values, 0)), l_document)
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_HTTPREQUEST(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
        jm_putF_3__hSOS(NameSpaceRequestParams__uget_logUtil(this), jr_concat(jr_concat(jr_concat(jr_concat(jr_concat(jr_str(jls_9508342e0e30c200), jm_toString_0(jm_getMap_0(this))), jr_str(jls_4f09a4e86138f39b)), jm_toString_0(l_hashMap)), jr_str(jls_a639e8f634ec6c27)), XmlDocumentHelper__s_toString_1__hO(l_document)), this, jr_str(jls_dbbcf098f17cc70c))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    jm_put_2__hSO(l_hashMap, NameSpaceRequestParamData__sget_DOCUMENT(), l_document)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_hashMap
    Return 0
    Return 0
End Function
; jstr jls_0609eb9f2f56ff25 "Package is MultiNode: just append"
; jstr jls_08b8e49e5e76eeb5 "Adding a new Property: "
; jstr jls_0bcaa8894660ffc5 "~000ATrying to Add Child to Node: "
; jstr jls_2063849717d32dd1 "=="
; jstr jls_2af444f76fce40ef "Constructing from HttpServletRequest"
; jstr jls_39aa0015d23e59e8 "~000AAppending Document Root: "
; jstr jls_3dd137a820ec9fbb "~000AAppended Document Created: "
; jstr jls_3ff04cd5cabff150 "addChildren"
; jstr jls_43ec3e5dee6e706a "="
; jstr jls_445911218bb2316a "isElementValueTextNodeEqual"
; jstr jls_4478eedd050b81ce "addChildre"
; jstr jls_4504e2a0932aa663 "addNameSpace"
; jstr jls_4c8caf2b3e7ae9af "~000Ato node child leaves of node: "
; jstr jls_4e26d065e43a6409 "~000Ato node: "
; jstr jls_4f09a4e86138f39b "~000AtoHashMap(): "
; jstr jls_51af6fa3cbb7dc25 "~000AElementName: "
; jstr jls_5396fb039c731669 "] "
; jstr jls_5417b052b95d0a2b "Constructing empty"
; jstr jls_5e4eff317f7b6e71 "~000ADocument Contains "
; jstr jls_69e5bd10315f7125 "addNewProperties"
; jstr jls_7239fd22bbef58a3 "~000AUsing Existing Root Node"
; jstr jls_78c75d0b2bd13f9a "getRootNode"
; jstr jls_793b3886069864b9 "~000AAppending Multinode Element: "
; jstr jls_7dfd52c69021fb8d "~000AAdding Any New Properties: "
; jstr jls_7f735f931de2e813 "createPackageMultiNode"
; jstr jls_815417267f76f6f4 "["
; jstr jls_8450837455482625 "At least one Property from NameSpaceRequest Package was different from Node"
; jstr jls_8508ebaf6bfb80ae "NameSpace Request Size: "
; jstr jls_9508342e0e30c200 "NameSpaceRequestParams: "
; jstr jls_959c3b1ed32df4af "~000AAppended Multinode Element: "
; jstr jls_a24333442f09f6be "~000AComparing the value property in: "
; jstr jls_a43f58abc254680c "isElementValueTextNodeUnique"
; jstr jls_a639e8f634ec6c27 "~000ADocument Created: "
; jstr jls_aad34a69775e2f0e "Value Node is the same"
; jstr jls_adec9db08a5de9bb "Not NameSpace key: "
; jstr jls_b123cc9bfc3adf58 "~000AComparing Properties of: "
; jstr jls_b7b830eee7bfe738 "~000AAppended Package: "
; jstr jls_badfa8277b753fa6 "~000AIf property: ~0022"
; jstr jls_bc5d187b3fcc94dc "Node: "
; jstr jls_c7816c79eefce077 "toHashMap"
; jstr jls_cc6a6da67492e1de "Request Param Class: "
; jstr jls_cd8059c4790a2083 "~000ADuplicate Node Found: Moving to next child ^"
; jstr jls_ce30655661147184 "Property Modifications Should Not Occur"
; jstr jls_ce36b359cc9bfd8f " Nodes"
; jstr jls_d24b080761a57526 "NameSpace key: "
; jstr jls_d40539672bff4436 "~000Awith new PackageName: "
; jstr jls_d529b160b1357337 "Constructing from PageContext"
; jstr jls_dacf5671d553650f " is the same as:~000A"
; jstr jls_dbbcf098f17cc70c "toHashMap()"
; jstr jls_e25a230f9aaa448e "Value Node already exists: Now compare (properties to leaf nodes)"
; jstr jls_e5a060aac9ae9dd1 " Node(s) With Same Name"
; jstr jls_ec95ddc64146b370 "~000AProperties: "
; jstr jls_f0127fb4c68d6995 " then: "
; jstr jls_fd76f8f0567c8829 " Value: "

