; jpackage org.allbinary.logic.visual.transform.info.objectConfig
; jclass GenericStoreTransformInfoObjectConfig extends TransformInfoObjectConfig
; jfield GenericStoreTransformInfoObjectConfig logUtil abeClientInformation
Global GenericStoreTransformInfoObjectConfig__sinit% = 0
Function GenericStoreTransformInfoObjectConfig__clinit%()
    If (GenericStoreTransformInfoObjectConfig__sinit <> 0) Then
        Return 0
    EndIf
    GenericStoreTransformInfoObjectConfig__sinit = 1
    TransformInfoObjectConfig__clinit()
    Return 0
    Return 0
End Function
Function GenericStoreTransformInfoObjectConfig__initFields%(this%)
    GenericStoreTransformInfoObjectConfig__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GenericStoreTransformInfoObjectConfig__init_2%(this%, p_abeClientInformation%, p_transformInfoInterface%)
    Local l_abeClientInformation%, l_transformInfoInterface%
    l_abeClientInformation = p_abeClientInformation
    l_transformInfoInterface = p_transformInfoInterface
    TransformInfoObjectConfig__init_1(this, l_transformInfoInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    GenericStoreTransformInfoObjectConfig__initFields(this)
    GenericStoreTransformInfoObjectConfig__uset_abeClientInformation(this, l_abeClientInformation)
    Return 0
    Return 0
End Function
Function GenericStoreTransformInfoObjectConfig__new_2%(p_abeClientInformation%, p_transformInfoInterface%)
    Local this%
    GenericStoreTransformInfoObjectConfig__clinit()
    this = jnew(jcid_GenericStoreTransformInfoObjectConfig, jsize_GenericStoreTransformInfoObjectConfig)
    GenericStoreTransformInfoObjectConfig__init_2(this, p_abeClientInformation, p_transformInfoInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function GenericStoreTransformInfoObjectConfig__init_3%(this%, p_abeClientInformation%, p_transformInfoInterface%, p_document%)
    Local l_abeClientInformation%, l_transformInfoInterface%, l_document%
    l_abeClientInformation = p_abeClientInformation
    l_transformInfoInterface = p_transformInfoInterface
    l_document = p_document
    TransformInfoObjectConfig__init_2(this, l_transformInfoInterface, l_document)
    If (jexc <> 0) Then
        Return 0
    EndIf
    GenericStoreTransformInfoObjectConfig__initFields(this)
    GenericStoreTransformInfoObjectConfig__uset_abeClientInformation(this, l_abeClientInformation)
    jm_setDocument_1__hO(this, jm_generate_1__hU(this, jm_toXmlDoc_0(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GenericStoreTransformInfoObjectConfig__new_3%(p_abeClientInformation%, p_transformInfoInterface%, p_document%)
    Local this%
    GenericStoreTransformInfoObjectConfig__clinit()
    this = jnew(jcid_GenericStoreTransformInfoObjectConfig, jsize_GenericStoreTransformInfoObjectConfig)
    GenericStoreTransformInfoObjectConfig__init_3(this, p_abeClientInformation, p_transformInfoInterface, p_document)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function GenericStoreTransformInfoObjectConfig__init_4%(this%, p_abeClientInformation%, p_transformInfoInterface%, p_name%, p_type%)
    Local l_abeClientInformation%, l_transformInfoInterface%, l_name%, l_type%
    l_abeClientInformation = p_abeClientInformation
    l_transformInfoInterface = p_transformInfoInterface
    l_name = p_name
    l_type = p_type
    TransformInfoObjectConfig__init_3(this, l_transformInfoInterface, l_name, l_type)
    If (jexc <> 0) Then
        Return 0
    EndIf
    GenericStoreTransformInfoObjectConfig__initFields(this)
    GenericStoreTransformInfoObjectConfig__uset_abeClientInformation(this, l_abeClientInformation)
    jm_setDocument_1__hO(this, jm_generate_1__hU(this, jm_toXmlDoc_0(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GenericStoreTransformInfoObjectConfig__new_4%(p_abeClientInformation%, p_transformInfoInterface%, p_name%, p_type%)
    Local this%
    GenericStoreTransformInfoObjectConfig__clinit()
    this = jnew(jcid_GenericStoreTransformInfoObjectConfig, jsize_GenericStoreTransformInfoObjectConfig)
    GenericStoreTransformInfoObjectConfig__init_4(this, p_abeClientInformation, p_transformInfoInterface, p_name, p_type)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function GenericStoreTransformInfoObjectConfig__m_generate_1__pO%(this%, p_objectConfigDocument%)
    Local l_objectConfigDocument%, l_stringBuffer%, l_transformInfoHttpStoreInterface%, l_objectConfigDocumentString%
    Local l_replaceHashMap%
    l_objectConfigDocument = p_objectConfigDocument
    If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_VIEW(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
        l_stringBuffer = StringMaker__new_0()
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_append_1__hS(l_stringBuffer, jr_str(jls_1862064e80d6a812))
        If (jexc <> 0) Then
            Return 0
        EndIf
        If (jm_getTransformInfoInterface_0(this) <> 0) Then
            jm_append_1__hS(l_stringBuffer, jm_getName_0(jm_getTransformInfoInterface_0(this)))
            If (jexc <> 0) Then
                Return 0
            EndIf
        Else
            jm_append_1__hS(l_stringBuffer, jr_str(jls_c2bd9307895d819d))
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        jm_putF_3__hSOS(GenericStoreTransformInfoObjectConfig__uget_logUtil(this), jm_toString_0(l_stringBuffer), this, jr_str(jls_5af88faf08a9099a))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    l_transformInfoHttpStoreInterface = jm_getTransformInfoInterface_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_objectConfigDocumentString = XmlDocumentHelper__s_toString_1__hO(l_objectConfigDocument)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_replaceHashMap = jm_createReplaceHashMap_2__hOS(this, l_transformInfoHttpStoreInterface, l_objectConfigDocumentString)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return jm_generate_2__hSO(this, l_objectConfigDocumentString, l_replaceHashMap)
    Return 0
    Return 0
End Function
Function GenericStoreTransformInfoObjectConfig__m_createReplaceHashMap_2__pOS%(this%, p_transformInfoHttpStoreInterface%, p_objectConfigDocumentString%)
    Local l_transformInfoHttpStoreInterface%, l_objectConfigDocumentString%, l_storeName%, l_hashMap%
    Local l_transformInfoObjectConfigData%, l_pageName%
    l_transformInfoHttpStoreInterface = p_transformInfoHttpStoreInterface
    l_objectConfigDocumentString = p_objectConfigDocumentString
    l_storeName = jm_getStoreName_0(l_transformInfoHttpStoreInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_hashMap = jm_createHashMap_2__hOS(this, l_transformInfoHttpStoreInterface, l_objectConfigDocumentString)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_transformInfoObjectConfigData = TransformInfoObjectConfigData__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_hashMap, jr_concat(jgetf_VARKEY(l_transformInfoObjectConfigData), jgetf_NAME(StoreFrontData__s_getInstance_0())), l_storeName)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_pageName = jm_getPageNameHack_2__hSS(TransformTemplateCustomizerUtil__s_getInstance_0(), jm_getName_0(jm_getTransformInfoInterface_0(this)), l_storeName)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_hashMap, jr_concat(jgetf_VARKEY(l_transformInfoObjectConfigData), jgetf_PARTIAL(TransformInfoData__s_getInstance_0())), l_pageName)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_hashMap
    Return 0
    Return 0
End Function
Function GenericStoreTransformInfoObjectConfig__m_createHashMap_2__pOS%(this%, p_transformInfoHttpStoreInterface%, p_objectConfigDocumentString%)
    Local l_transformInfoHttpStoreInterface%, l_objectConfigDocumentString%, l_hashMap%, l_storeName%
    Local l_propertiesHashMap%, l_templateNameOverride%, l_templateNameStringBuffer%, l_templateNameKey%
    Local l_templateInterface%, l_selectedTemplate%
    l_transformInfoHttpStoreInterface = p_transformInfoHttpStoreInterface
    l_objectConfigDocumentString = p_objectConfigDocumentString
    l_hashMap = jm_createHashMap_0(StdUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_storeName = jm_getStoreName_0(l_transformInfoHttpStoreInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_propertiesHashMap = jm_getPropertiesHashMap_0(l_transformInfoHttpStoreInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_templateNameOverride = jm_getNonNull_1__hO(StringUtil__s_getInstance_0(), jm_get_1__hS(l_propertiesHashMap, jgetf_PARTIAL(TransformInfoData__s_getInstance_0())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_VIEW(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
        jm_putF_3__hSOS(GenericStoreTransformInfoObjectConfig__uget_logUtil(this), jr_concat(jr_str(jls_d0c2733d8e3adc2c), l_templateNameOverride), this, jr_str(jls_5af88faf08a9099a))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    l_templateNameStringBuffer = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_templateNameStringBuffer, l_storeName)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_templateNameStringBuffer, l_templateNameOverride)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_templateNameStringBuffer, jgetf_SPACE(CommonSeps__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_templateNameStringBuffer, RootTransformInfoData__sget_NAME())
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_templateNameKey = jr_concat(jgetf_VARKEY(TransformInfoObjectConfigData__s_getInstance_0()), jgetf_OWNER(TransformInfoData__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_indexOf_1__hS(l_objectConfigDocumentString, l_templateNameKey) <> ($FFFFFFFF)) Then
        l_templateInterface = jm_getInstance_4__hOSUU(TransformTemplateFactory__s_getInstance_0(), GenericStoreTransformInfoObjectConfig__uget_abeClientInformation(this), jm_toString_0(l_templateNameStringBuffer), jm_getPropertiesHashMap_0(l_transformInfoHttpStoreInterface), jm_getPageContext_0(l_transformInfoHttpStoreInterface))
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_selectedTemplate = jm_getName_0(l_templateInterface)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_put_2__hSS(l_hashMap, l_templateNameKey, l_selectedTemplate)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return l_hashMap
    Return 0
    Return 0
End Function
Function GenericStoreTransformInfoObjectConfig__m_generate_2__pSO%(this%, p_objectConfigDocumentString%, p_hashMap%)
    Local l_objectConfigDocumentString%, l_hashMap%, l_replace%, l_newObjectConfigDocument%
    l_objectConfigDocumentString = p_objectConfigDocumentString
    l_hashMap = p_hashMap
    l_replace = Replace__new_1(l_hashMap)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_newObjectConfigDocument = DomDocumentHelper__s_create_1__hS(jm_all_1__hS(l_replace, l_objectConfigDocumentString))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_VIEW(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
        jm_putF_3__hSOS(GenericStoreTransformInfoObjectConfig__uget_logUtil(this), jr_concat(jr_str(jls_29b3d12a3ed7ae73), XmlDocumentHelper__s_toString_1__hO(l_newObjectConfigDocument)), this, jr_str(jls_5af88faf08a9099a))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return l_newObjectConfigDocument
    Return 0
    Return 0
End Function
; jstr jls_1862064e80d6a812 "TransformInfo: "
; jstr jls_29b3d12a3ed7ae73 "Final ObjectConfig: "
; jstr jls_5af88faf08a9099a "generate()"
; jstr jls_c2bd9307895d819d "No Owner!?#@"
; jstr jls_d0c2733d8e3adc2c "TemplateNameOverride: "

