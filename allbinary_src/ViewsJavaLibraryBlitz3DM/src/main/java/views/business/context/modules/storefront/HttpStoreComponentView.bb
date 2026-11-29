; jpackage views.business.context.modules.storefront
; jclass HttpStoreComponentView extends HttpComponentView
; jfield HttpStoreComponentView logUtil commonStrings
Global HttpStoreComponentView__sinit% = 0
Function HttpStoreComponentView__clinit%()
    If (HttpStoreComponentView__sinit <> 0) Then
        Return 0
    EndIf
    HttpStoreComponentView__sinit = 1
    HttpComponentView__clinit()
    Return 0
    Return 0
End Function
Function HttpStoreComponentView__initFields%(this%)
    HttpStoreComponentView__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    HttpStoreComponentView__uset_commonStrings(this, CommonStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function HttpStoreComponentView__init_1%(this%, p_transformInfoInterface%)
    Local l_transformInfoInterface%
    l_transformInfoInterface = p_transformInfoInterface
    HttpComponentView__init_1(this, l_transformInfoInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    HttpStoreComponentView__initFields(this)
    If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_VIEW(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
        jm_putF_3__hSOS(HttpStoreComponentView__uget_logUtil(this), jr_concat(jr_str(jls_a3719120b49eb653), jm_getName_0(l_transformInfoInterface)), this, jgetf_CONSTRUCTOR(HttpStoreComponentView__uget_commonStrings(this)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    jm_setTransformDocumentInterface_1__hU(this, TransformStoreDocumentFactory__s_getInstance_2__hUU(jm_getPageContext_0(this), jm_getWeblisketSession_0(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function HttpStoreComponentView__new_1%(p_transformInfoInterface%)
    Local this%
    HttpStoreComponentView__clinit()
    this = jnew(jcid_HttpStoreComponentView, jsize_HttpStoreComponentView)
    HttpStoreComponentView__init_1(this, p_transformInfoInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function HttpStoreComponentView__m_view_0%(this%)
    Local l_success%, l_result%, jt_0%, l_e%
    Repeat
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_VIEW(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_putF_3__hSOS(HttpStoreComponentView__uget_logUtil(this), jgetf_START(HttpStoreComponentView__uget_commonStrings(this)), this, jr_str(jls_1bda80f2be4d3658))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        jm_toXmlDoc_0(this)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_success = XmlDocumentHelper__s_toString_1__hU(jm_getDoc_0(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_result = jm_translate_1__hS(StoreTransformer__new_2(HttpStoreComponentView__uget_abeClientInformation(this), jm_getTransformInfoInterface_0(this)), l_success)
        If (jexc <> 0) Then
            Exit
        EndIf
        Return l_result
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_VIEWERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_put_4__hSOSU(HttpStoreComponentView__uget_logUtil(this), jgetf_EXCEPTION(HttpStoreComponentView__uget_commonStrings(this)), this, jr_str(jls_1bda80f2be4d3658), l_e)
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
; jstr jls_1bda80f2be4d3658 "view"
; jstr jls_a3719120b49eb653 "View Name: "

