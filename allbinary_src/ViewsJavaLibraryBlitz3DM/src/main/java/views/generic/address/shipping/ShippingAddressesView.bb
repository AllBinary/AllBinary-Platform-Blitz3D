; jpackage views.generic.address.shipping
; jclass ShippingAddressesView extends HttpStoreComponentView implements DomNodeInterface
; jfield ShippingAddressesView logUtil request streetAddressList
Global ShippingAddressesView__sinit% = 0
Function ShippingAddressesView__clinit%()
    If (ShippingAddressesView__sinit <> 0) Then
        Return 0
    EndIf
    ShippingAddressesView__sinit = 1
    HttpStoreComponentView__clinit()
    Return 0
    Return 0
End Function
Function ShippingAddressesView__initFields%(this%)
    ShippingAddressesView__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ShippingAddressesView__init_1%(this%, p_transformInfoInterface%)
    Local l_transformInfoInterface%, l_httpTransformInfoInterface%
    l_transformInfoInterface = p_transformInfoInterface
    HttpStoreComponentView__init_1(this, l_transformInfoInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ShippingAddressesView__initFields(this)
    l_httpTransformInfoInterface = jm_getTransformInfoInterface_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ShippingAddressesView__uset_request(this, jm_getRequest_0(jm_getPageContext_0(l_httpTransformInfoInterface)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ShippingAddressesView__new_1%(p_transformInfoInterface%)
    Local this%
    ShippingAddressesView__clinit()
    this = jnew(jcid_ShippingAddressesView, jsize_ShippingAddressesView)
    ShippingAddressesView__init_1(this, p_transformInfoInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ShippingAddressesView__m_getRequest_0%(this%)
    Return ShippingAddressesView__uget_request(this)
    Return 0
    Return 0
End Function
Function ShippingAddressesView__m_toXmlNode_1__pO%(this%, p_document%)
    Local l_document%, l_billingAddressesNode%, l_size%, l_index%, jfirst_N71362%, l_streetAddress%
    Local jt_0%, l_e%
    l_document = p_document
    Repeat
        l_billingAddressesNode = jm_createElement_1__hS(l_document, ShippingAddressData__sget_MULTIPLE())
        If (jexc <> 0) Then
            Exit
        EndIf
        l_size = jm_size_0(ShippingAddressesView__uget_streetAddressList(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_index = 0
        jfirst_N71362 = 1
        Repeat
            If (Not jfirst_N71362) Then
                l_index = (l_index + 1)
            EndIf
            jfirst_N71362 = 0
            If (Not (l_index < l_size)) Then
                Exit
            EndIf
            l_streetAddress = jm_get_1__hI(ShippingAddressesView__uget_streetAddressList(this), l_index)
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_appendChild_1__hU(l_billingAddressesNode, jm_toXmlNode_1__hO(l_streetAddress, l_document))
            If (jexc <> 0) Then
                Exit
            EndIf
        Forever
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_appendChild_1__hU(l_billingAddressesNode, ModDomHelper__s_createNameValueNodes_3__hOSS(l_document, StreetAddressData__sget_NUMBEROFADDRESSES(), jm_toString_0(Integer__new_1(jm_size_0(ShippingAddressesView__uget_streetAddressList(this))))))
        If (jexc <> 0) Then
            Exit
        EndIf
        Return l_billingAddressesNode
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
            jm_put_4__hSOSU(ShippingAddressesView__uget_logUtil(this), jgetf_FAILURE(ShippingAddressesView__uget_commonStrings(this)), this, jr_str(jls_9bed7bde36131d90), l_e)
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
Function ShippingAddressesView__m_addDomNodeInterfaces_0%(this%)
    jm_addDomNodeInterface_1__hO(this, this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ShippingAddressesView__m_view_0%(this%)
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
            jm_put_4__hSOSU(ShippingAddressesView__uget_logUtil(this), jgetf_EXCEPTION(ShippingAddressesView__uget_commonStrings(this)), this, jr_str(jls_e7d89f033c027be4), l_e)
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

