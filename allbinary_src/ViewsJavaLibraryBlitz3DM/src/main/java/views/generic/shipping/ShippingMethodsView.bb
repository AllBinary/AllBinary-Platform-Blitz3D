; jpackage views.generic.shipping
; jclass ShippingMethodsView extends HttpStoreComponentView implements DomNodeInterface
; jfield ShippingMethodsView logUtil shippingMethods storeFrontInterface
Global ShippingMethodsView__sinit% = 0
Function ShippingMethodsView__clinit%()
    If (ShippingMethodsView__sinit <> 0) Then
        Return 0
    EndIf
    ShippingMethodsView__sinit = 1
    HttpStoreComponentView__clinit()
    Return 0
    Return 0
End Function
Function ShippingMethodsView__initFields%(this%)
    ShippingMethodsView__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ShippingMethodsView__init_1%(this%, p_transformInfoInterface%)
    Local l_transformInfoInterface%
    l_transformInfoInterface = p_transformInfoInterface
    HttpStoreComponentView__init_1(this, l_transformInfoInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ShippingMethodsView__initFields(this)
    ShippingMethodsView__uset_storeFrontInterface(this, StoreFrontFactory__s_getInstance_1__hS(jm_getStoreName_0(jm_getTransformInfoInterface_0(this))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    ShippingMethodsView__uset_shippingMethods(this, ShippingMethods__new_2(ShippingMethodsView__uget_abeClientInformation(this), ShippingMethodsView__uget_storeFrontInterface(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ShippingMethodsView__new_1%(p_transformInfoInterface%)
    Local this%
    ShippingMethodsView__clinit()
    this = jnew(jcid_ShippingMethodsView, jsize_ShippingMethodsView)
    ShippingMethodsView__init_1(this, p_transformInfoInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ShippingMethodsView__m_toXmlNode_1__pO%(this%, p_document%)
    Local l_document%, l_shippingMethodsNode%, l_order%, l_basket%, l_shippingAddressesEntityInterface%
    Local l_streetAddress%, l_shippingVector%, l_size%, l_index%, jfirst_N73750%, l_shippingMethodNode%
    Local l_shipping%, l_shippingView%, l_shippingCost%, l_subTotal%, l_taxRate%, l_tax%, l_total%
    Local jt_0%, l_e%
    l_document = p_document
    Repeat
        l_shippingMethodsNode = jm_createElement_1__hS(l_document, ShippingMethodsData__sget_SHIPPINGMETHODSORDERSUMMARIES())
        If (jexc <> 0) Then
            Exit
        EndIf
        l_order = jm_getOrder_0(jm_getWeblisketSession_0(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_basket = jm_getBasket_0(jm_getOrder_0(jm_getWeblisketSession_0(this)))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_shippingAddressesEntityInterface = jm_getInstance_1__hS(ShippingAddressesEntityFactory__s_getInstance_0(), jm_getUserName_0(jm_getWeblisketSession_0(this)))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_streetAddress = jm_getDefault_0(l_shippingAddressesEntityInterface)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_shippingVector = jm_get_0(ShippingMethodsView__uget_shippingMethods(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_size = jm_size_0(l_shippingVector)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_index = 0
        jfirst_N73750 = 1
        Repeat
            If (Not jfirst_N73750) Then
                l_index = (l_index + 1)
            EndIf
            jfirst_N73750 = 0
            If (Not (l_index < l_size)) Then
                Exit
            EndIf
            l_shippingMethodNode = jm_createElement_1__hS(l_document, ShippingMethodsData__sget_SHIPPINGMETHODORDERSUMMARY())
            If (jexc <> 0) Then
                Exit
            EndIf
            l_shipping = jm_get_1__hI(l_shippingVector, l_index)
            If (jexc <> 0) Then
                Exit
            EndIf
            l_shippingView = l_shipping
            jm_appendChild_1__hU(l_shippingMethodNode, jm_toXmlNode_1__hO(l_shippingView, l_document))
            If (jexc <> 0) Then
                Exit
            EndIf
            l_shippingCost = jm_getCost_1__hO(l_shipping, l_order)
            If (jexc <> 0) Then
                Exit
            EndIf
            l_subTotal = jm_getSubTotal_0(l_basket)
            If (jexc <> 0) Then
                Exit
            EndIf
            l_taxRate = jm_getTaxRate_2__hOO(jm_getInstance_2__hUO(TaxFactory__s_getInstance_0(), ShippingMethodsView__uget_abeClientInformation(this), ShippingMethodsView__uget_storeFrontInterface(this)), l_streetAddress, ShippingMethodsView__uget_storeFrontInterface(this))
            If (jexc <> 0) Then
                Exit
            EndIf
            l_tax = Money__new_0()
            If (jexc <> 0) Then
                Exit
            EndIf
            l_total = Money__new_0()
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_add_1__hS(l_total, jm_toString_0(l_shippingCost))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_add_1__hS(l_total, jm_toString_0(l_subTotal))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_add_1__hS(l_tax, jm_toString_0(l_total))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_multiply_1__hO(l_tax, l_taxRate)
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_add_1__hS(l_total, jm_toString_0(l_tax))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_appendChild_1__hU(l_shippingMethodNode, ModDomHelper__s_createNameValueNodes_3__hOSS(l_document, ShippingMethodsData__sget_SHIPPINGCOST(), jm_toString_0(l_shippingCost)))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_appendChild_1__hU(l_shippingMethodNode, ModDomHelper__s_createNameValueNodes_3__hOSS(l_document, ShippingMethodsData__sget_TAXRATE(), jm_toString_0(l_taxRate)))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_appendChild_1__hU(l_shippingMethodNode, ModDomHelper__s_createNameValueNodes_3__hOSS(l_document, ShippingMethodsData__sget_SUBTOTAL(), jm_toString_0(l_subTotal)))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_appendChild_1__hU(l_shippingMethodNode, ModDomHelper__s_createNameValueNodes_3__hOUS(l_document, ShippingMethodsData__sget_TAX(), jm_toString_0(l_tax)))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_appendChild_1__hU(l_shippingMethodNode, ModDomHelper__s_createNameValueNodes_3__hOSS(l_document, ShippingMethodsData__sget_TOTAL(), jm_toString_0(l_total)))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_appendChild_1__hU(l_shippingMethodNode, ModDomHelper__s_createNameValueNodes_3__hOSS(l_document, jgetf_DEFAULT(EntryData__s_getInstance_0()), jm_getName_0(jm_getDefault_0(ShippingMethodsView__uget_shippingMethods(this)))))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_appendChild_1__hO(l_shippingMethodsNode, l_shippingMethodNode)
            If (jexc <> 0) Then
                Exit
            EndIf
        Forever
        If (jexc <> 0) Then
            Exit
        EndIf
        Return l_shippingMethodsNode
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
            jm_put_4__hSOSU(ShippingMethodsView__uget_logUtil(this), jgetf_FAILURE(ShippingMethodsView__uget_commonStrings(this)), this, jr_str(jls_9bed7bde36131d90), l_e)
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
Function ShippingMethodsView__m_addDomNodeInterfaces_0%(this%)
    jm_addDomNodeInterface_1__hO(this, this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ShippingMethodsView__m_view_0%(this%)
    Local jt_0%, l_e%, l_error%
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
        l_error = jr_str(jls_83a4110cf026915b)
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_TAGHELPERERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_put_4__hSOSU(ShippingMethodsView__uget_logUtil(this), jgetf_EXCEPTION(ShippingMethodsView__uget_commonStrings(this)), this, jr_str(jls_e7d89f033c027be4), l_e)
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        Return l_error
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_83a4110cf026915b "Failed to view ShippingMethods"
; jstr jls_9bed7bde36131d90 "toXmlNode"
; jstr jls_e7d89f033c027be4 "view()"

