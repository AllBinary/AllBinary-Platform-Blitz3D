; jpackage views.business.context.modules.storefront.customizer.template.objectConfig
; jclass NoTemplateTransformInfoObjectConfig extends TransformInfoObjectConfig
; jfield NoTemplateTransformInfoObjectConfig logUtil
Global NoTemplateTransformInfoObjectConfig__sinit% = 0
Function NoTemplateTransformInfoObjectConfig__clinit%()
    If (NoTemplateTransformInfoObjectConfig__sinit <> 0) Then
        Return 0
    EndIf
    NoTemplateTransformInfoObjectConfig__sinit = 1
    TransformInfoObjectConfig__clinit()
    Return 0
    Return 0
End Function
Function NoTemplateTransformInfoObjectConfig__initFields%(this%)
    NoTemplateTransformInfoObjectConfig__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function NoTemplateTransformInfoObjectConfig__init_1%(this%, p_transformInfoInterface%)
    Local l_transformInfoInterface%
    l_transformInfoInterface = p_transformInfoInterface
    TransformInfoObjectConfig__init_1(this, l_transformInfoInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    NoTemplateTransformInfoObjectConfig__initFields(this)
    Return 0
    Return 0
End Function
Function NoTemplateTransformInfoObjectConfig__new_1%(p_transformInfoInterface%)
    Local this%
    NoTemplateTransformInfoObjectConfig__clinit()
    this = jnew(jcid_NoTemplateTransformInfoObjectConfig, jsize_NoTemplateTransformInfoObjectConfig)
    NoTemplateTransformInfoObjectConfig__init_1(this, p_transformInfoInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function NoTemplateTransformInfoObjectConfig__init_2%(this%, p_transformInfoInterface%, p_document%)
    Local l_transformInfoInterface%, l_document%
    l_transformInfoInterface = p_transformInfoInterface
    l_document = p_document
    TransformInfoObjectConfig__init_2(this, l_transformInfoInterface, l_document)
    If (jexc <> 0) Then
        Return 0
    EndIf
    NoTemplateTransformInfoObjectConfig__initFields(this)
    jm_setDocument_1__hO(this, jm_generate_1__hU(this, jm_toXmlDoc_0(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function NoTemplateTransformInfoObjectConfig__new_2%(p_transformInfoInterface%, p_document%)
    Local this%
    NoTemplateTransformInfoObjectConfig__clinit()
    this = jnew(jcid_NoTemplateTransformInfoObjectConfig, jsize_NoTemplateTransformInfoObjectConfig)
    NoTemplateTransformInfoObjectConfig__init_2(this, p_transformInfoInterface, p_document)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function NoTemplateTransformInfoObjectConfig__init_3%(this%, p_transformInfoInterface%, p_name%, p_type%)
    Local l_transformInfoInterface%, l_name%, l_type%
    l_transformInfoInterface = p_transformInfoInterface
    l_name = p_name
    l_type = p_type
    TransformInfoObjectConfig__init_3(this, l_transformInfoInterface, l_name, l_type)
    If (jexc <> 0) Then
        Return 0
    EndIf
    NoTemplateTransformInfoObjectConfig__initFields(this)
    jm_setDocument_1__hO(this, jm_generate_1__hU(this, jm_toXmlDoc_0(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function NoTemplateTransformInfoObjectConfig__new_3%(p_transformInfoInterface%, p_name%, p_type%)
    Local this%
    NoTemplateTransformInfoObjectConfig__clinit()
    this = jnew(jcid_NoTemplateTransformInfoObjectConfig, jsize_NoTemplateTransformInfoObjectConfig)
    NoTemplateTransformInfoObjectConfig__init_3(this, p_transformInfoInterface, p_name, p_type)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function NoTemplateTransformInfoObjectConfig__m_generate_1__pO%(this%, p_objectConfigDocument%)
    Local l_objectConfigDocument%, l_docString%, l_storeName%, l_viewName%, l_hashMap%, l_VARKEY%
    Local l_pageName%, l_replace%, l_newObjectConfigDocument%
    l_objectConfigDocument = p_objectConfigDocument
    l_docString = XmlDocumentHelper__s_toString_1__hO(l_objectConfigDocument)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_VIEW(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
        jm_putF_3__hSOS(NoTemplateTransformInfoObjectConfig__uget_logUtil(this), jr_concat(jr_str(jls_ad5606e5c7c907f0), l_docString), this, jr_str(jls_5af88faf08a9099a))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    l_storeName = jm_getStoreName_0(jm_getTransformInfoInterface_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_viewName = jm_getName_0(jm_getTransformInfoInterface_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_hashMap = jm_createHashMap_0(StdUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_VARKEY = jgetf_VARKEY(TransformInfoObjectConfigData__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_hashMap, jr_concat(l_VARKEY, jgetf_NAME(StoreFrontData__s_getInstance_0())), l_storeName)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_hashMap, jr_concat(l_VARKEY, jgetf_OWNER(TransformInfoData__s_getInstance_0())), l_viewName)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_pageName = jm_getPageNameHack_2__hSS(TransformTemplateCustomizerUtil__s_getInstance_0(), jm_getName_0(jm_getTransformInfoInterface_0(this)), jm_getStoreName_0(jm_getTransformInfoInterface_0(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_hashMap, jr_concat(l_VARKEY, jgetf_PARTIAL(TransformInfoData__s_getInstance_0())), l_pageName)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_replace = Replace__new_1(l_hashMap)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_newObjectConfigDocument = DomDocumentHelper__s_create_1__hS(jm_all_1__hS(l_replace, l_docString))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_VIEW(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
        jm_putF_3__hSOS(NoTemplateTransformInfoObjectConfig__uget_logUtil(this), jr_concat(jr_str(jls_29b3d12a3ed7ae73), XmlDocumentHelper__s_toString_1__hO(l_newObjectConfigDocument)), this, jr_str(jls_5af88faf08a9099a))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return l_newObjectConfigDocument
    Return 0
    Return 0
End Function
; jstr jls_29b3d12a3ed7ae73 "Final ObjectConfig: "
; jstr jls_5af88faf08a9099a "generate()"
; jstr jls_ad5606e5c7c907f0 "Initial ObjectConfig: "

