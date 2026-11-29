; jpackage views.business.context.modules.storefront.customizer.bodies.generic
; jclass GenericBodyCustomizerView extends HttpStoreComponentView implements DomNodeInterface
; jfield GenericBodyCustomizerView logUtil body
Global GenericBodyCustomizerView__sinit% = 0
Global GenericBodyCustomizerView__sv_NAME% = 0
Function GenericBodyCustomizerView__sget_NAME%()
    GenericBodyCustomizerView__clinit()
    Return GenericBodyCustomizerView__sv_NAME
    Return 0
End Function
Function GenericBodyCustomizerView__sset_NAME%(v%)
    GenericBodyCustomizerView__clinit()
    GenericBodyCustomizerView__sv_NAME = v
    Return v
    Return 0
End Function
Function GenericBodyCustomizerView__clinit%()
    If (GenericBodyCustomizerView__sinit <> 0) Then
        Return 0
    EndIf
    GenericBodyCustomizerView__sinit = 1
    HttpStoreComponentView__clinit()
    GenericBodyCustomizerView__sv_NAME = jr_str(jls_6adf97f83acf6453)
    Return 0
    Return 0
End Function
Function GenericBodyCustomizerView__initFields%(this%)
    GenericBodyCustomizerView__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GenericBodyCustomizerView__init_1%(this%, p_transformInfoInterface%)
    Local l_transformInfoInterface%
    l_transformInfoInterface = p_transformInfoInterface
    HttpStoreComponentView__init_1(this, l_transformInfoInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    GenericBodyCustomizerView__initFields(this)
    Return 0
    Return 0
End Function
Function GenericBodyCustomizerView__new_1%(p_transformInfoInterface%)
    Local this%
    GenericBodyCustomizerView__clinit()
    this = jnew(jcid_GenericBodyCustomizerView, jsize_GenericBodyCustomizerView)
    GenericBodyCustomizerView__init_1(this, p_transformInfoInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function GenericBodyCustomizerView__m_addDomNodeInterfaces_0%(this%)
    jm_addDomNodeInterface_1__hO(this, GenericBodyCustomizerView__uget_body(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_addDomNodeInterface_1__hO(this, this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GenericBodyCustomizerView__m_toXmlNode_1__pO%(this%, p_document%)
    Local l_document%, l_pageName%
    l_document = p_document
    l_pageName = jm_getPageNameHack_2__hSS(TransformTemplateCustomizerUtil__s_getInstance_0(), jm_getName_0(jm_getTransformInfoInterface_0(this)), jm_getStoreName_0(jm_getWeblisketSession_0(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_isEmpty_1__hS(StringValidationUtil__s_getInstance_0(), l_pageName) <> 0) Then
        l_pageName = GenericBodyCustomizerView__sget_NAME()
    EndIf
    Return ModDomHelper__s_createNameValueNodes_3__hOSS(l_document, jgetf_NAME(PageData__s_getInstance_0()), l_pageName)
    Return 0
    Return 0
End Function
Function GenericBodyCustomizerView__m_view_0%(this%)
    Local l_success%, l_result%, jt_0%, l_e%
    Repeat
        jm_addDomNodeInterfaces_0(this)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_success = XmlDocumentHelper__s_toString_1__hU(jm_getDoc_0(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_result = jm_translate_1__hS(StoreTransformer__new_2(GenericBodyCustomizerView__uget_abeClientInformation(this), jm_getTransformInfoInterface_0(this)), l_success)
        If (jexc <> 0) Then
            Exit
        EndIf
        Return StringEscapeUtils__s_unescapeHtml3_1__hS(l_result)
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_TAGHELPERERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_put_4__hSOSU(GenericBodyCustomizerView__uget_logUtil(this), jgetf_EXCEPTION(GenericBodyCustomizerView__uget_commonStrings(this)), this, jr_str(jls_e7d89f033c027be4), l_e)
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        jthrow(l_e)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_6adf97f83acf6453 "None"
; jstr jls_e7d89f033c027be4 "view()"

