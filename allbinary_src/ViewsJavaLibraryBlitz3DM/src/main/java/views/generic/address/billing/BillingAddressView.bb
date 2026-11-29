; jpackage views.generic.address.billing
; jclass BillingAddressView extends HttpStoreComponentView implements DomNodeInterface
; jfield BillingAddressView logUtil request streetAddress
Global BillingAddressView__sinit% = 0
Function BillingAddressView__clinit%()
    If (BillingAddressView__sinit <> 0) Then
        Return 0
    EndIf
    BillingAddressView__sinit = 1
    HttpStoreComponentView__clinit()
    Return 0
    Return 0
End Function
Function BillingAddressView__initFields%(this%)
    BillingAddressView__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BillingAddressView__init_1%(this%, p_transformInfoInterface%)
    Local l_transformInfoInterface%
    l_transformInfoInterface = p_transformInfoInterface
    HttpStoreComponentView__init_1(this, l_transformInfoInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    BillingAddressView__initFields(this)
    BillingAddressView__uset_request(this, jm_getRequest_0(jm_getPageContext_0(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BillingAddressView__new_1%(p_transformInfoInterface%)
    Local this%
    BillingAddressView__clinit()
    this = jnew(jcid_BillingAddressView, jsize_BillingAddressView)
    BillingAddressView__init_1(this, p_transformInfoInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function BillingAddressView__m_getRequest_0%(this%)
    Return BillingAddressView__uget_request(this)
    Return 0
    Return 0
End Function
Function BillingAddressView__m_toXmlNode_1__pO%(this%, p_document%)
    Local l_document%, l_formNode%, jt_0%, l_e%
    l_document = p_document
    Repeat
        l_formNode = jm_createElement_1__hS(l_document, StreetAddressData__sget_FORM())
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_appendChild_1__hU(l_formNode, jm_toXmlNode_1__hO(BillingAddressView__uget_streetAddress(this), l_document))
        If (jexc <> 0) Then
            Exit
        EndIf
        Return l_formNode
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_XSLLOGGINGERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_put_4__hSOSU(BillingAddressView__uget_logUtil(this), jgetf_FAILURE(BillingAddressView__uget_commonStrings(this)), this, jr_str(jls_9bed7bde36131d90), l_e)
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
Function BillingAddressView__m_addDomNodeInterfaces_0%(this%)
    jm_addDomNodeInterface_1__hO(this, this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_addDomNodeInterface_1__hO(this, StatesView__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BillingAddressView__m_view_0%(this%)
    Local jt_0%, l_e%
    Repeat
        jm_addDomNodeInterfaces_0(this)
        If (jexc <> 0) Then
            Exit
        EndIf
        Return HttpStoreComponentView__m_view_0(this)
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
            jm_put_4__hSOSU(BillingAddressView__uget_logUtil(this), jgetf_EXCEPTION(BillingAddressView__uget_commonStrings(this)), this, jr_str(jls_e7d89f033c027be4), l_e)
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
; jstr jls_9bed7bde36131d90 "toXmlNode"
; jstr jls_e7d89f033c027be4 "view()"

