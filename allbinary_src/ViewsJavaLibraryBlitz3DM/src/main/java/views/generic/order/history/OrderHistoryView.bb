; jpackage views.generic.order.history
; jclass OrderHistoryView extends HttpStoreComponentView implements DomNodeInterface
; jfield OrderHistoryView logUtil request shipped partiallyShipped processing preprocessing cancelled
Global OrderHistoryView__sinit% = 0
Function OrderHistoryView__clinit%()
    If (OrderHistoryView__sinit <> 0) Then
        Return 0
    EndIf
    OrderHistoryView__sinit = 1
    HttpStoreComponentView__clinit()
    Return 0
    Return 0
End Function
Function OrderHistoryView__initFields%(this%)
    OrderHistoryView__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function OrderHistoryView__init_1%(this%, p_transformInfoInterface%)
    Local l_transformInfoInterface%
    l_transformInfoInterface = p_transformInfoInterface
    HttpStoreComponentView__init_1(this, l_transformInfoInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    OrderHistoryView__initFields(this)
    OrderHistoryView__uset_request(this, jm_getRequest_0(jm_getPageContext_0(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    OrderHistoryView__uset_preprocessing(this, jm_getParameter_1__hS(OrderHistoryView__uget_request(this), OrderHistoryData__sget_PREPROCESSINGNAME()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    OrderHistoryView__uset_shipped(this, jm_getParameter_1__hS(OrderHistoryView__uget_request(this), OrderHistoryData__sget_SHIPPEDNAME()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    OrderHistoryView__uset_partiallyShipped(this, jm_getParameter_1__hS(OrderHistoryView__uget_request(this), OrderHistoryData__sget_PARTIALLYSHIPPEDNAME()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    OrderHistoryView__uset_processing(this, jm_getParameter_1__hS(OrderHistoryView__uget_request(this), OrderHistoryData__sget_PROCESSINGNAME()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    OrderHistoryView__uset_cancelled(this, jm_getParameter_1__hS(OrderHistoryView__uget_request(this), OrderHistoryData__sget_CANCELLEDNAME()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function OrderHistoryView__new_1%(p_transformInfoInterface%)
    Local this%
    OrderHistoryView__clinit()
    this = jnew(jcid_OrderHistoryView, jsize_OrderHistoryView)
    OrderHistoryView__init_1(this, p_transformInfoInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function OrderHistoryView__m_toXmlNode_1__pO%(this%, p_document%)
    Local l_document%, l_node%, l_orderHistoryEntity%, l_orderReviewVector%, l_size%, l_index%
    Local jfirst_N76422%, l_orderHistory%, l_orderHistoryNode%, l_orderNode%, jt_0%, l_e%
    l_document = p_document
    Repeat
        l_node = jm_createElement_1__hS(l_document, OrderData__sget_ORDERS())
        If (jexc <> 0) Then
            Exit
        EndIf
        l_orderHistoryEntity = OrderHistoryEntity__new_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        l_orderReviewVector = jm_getOrders_1__hS(l_orderHistoryEntity, jm_getUserName_0(jm_getWeblisketSession_0(this)))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_size = jm_size_0(l_orderReviewVector)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_index = 0
        jfirst_N76422 = 1
        Repeat
            If (Not jfirst_N76422) Then
                l_index = (l_index + 1)
            EndIf
            jfirst_N76422 = 0
            If (Not (l_index < l_size)) Then
                Exit
            EndIf
            l_orderHistory = jm_get_1__hI(l_orderReviewVector, l_index)
            If (jexc <> 0) Then
                Exit
            EndIf
            l_orderHistoryNode = jm_toXmlNode_1__hO(l_orderHistory, l_document)
            If (jexc <> 0) Then
                Exit
            EndIf
            l_orderNode = jm_createElement_1__hS(l_document, jm_getPaymentMethod_0(l_orderHistory))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_appendChild_1__hU(l_node, jm_toXmlNode_1__hO(l_orderHistory, l_document))
            If (jexc <> 0) Then
                Exit
            EndIf
        Forever
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_VIEW(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_putF_3__hSOS(OrderHistoryView__uget_logUtil(this), jr_str(jls_a7e0188dd1a724af), this, jr_str(jls_1bda80f2be4d3658))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        jm_appendChild_1__hU(l_node, ModDomHelper__s_createNameValueNodes_3__hOSS(l_document, OrderHistoryData__sget_PREPROCESSINGNAME(), OrderHistoryData__sget_PREPROCESSING()))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_appendChild_1__hU(l_node, ModDomHelper__s_createNameValueNodes_3__hOSS(l_document, OrderHistoryData__sget_PROCESSINGNAME(), OrderHistoryData__sget_PROCESSING()))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_appendChild_1__hU(l_node, ModDomHelper__s_createNameValueNodes_3__hOSS(l_document, OrderHistoryData__sget_CANCELLEDNAME(), OrderHistoryData__sget_CANCELLED()))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_appendChild_1__hU(l_node, ModDomHelper__s_createNameValueNodes_3__hOSS(l_document, OrderHistoryData__sget_PARTIALLYSHIPPEDNAME(), OrderHistoryData__sget_PARTIALLYSHIPPED()))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_appendChild_1__hU(l_node, ModDomHelper__s_createNameValueNodes_3__hOSS(l_document, OrderHistoryData__sget_SHIPPEDNAME(), OrderHistoryData__sget_SHIPPED()))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_appendChild_1__hU(l_node, ModDomHelper__s_createNameValueNodes_3__hOSU(l_document, GLOBALS2__sget_VIEWNAME(), GLOBALS2__sget_VIEW()))
        If (jexc <> 0) Then
            Exit
        EndIf
        Return l_node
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
            jm_put_4__hSOSU(OrderHistoryView__uget_logUtil(this), jgetf_FAILURE(OrderHistoryView__uget_commonStrings(this)), this, jr_str(jls_9bed7bde36131d90), l_e)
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
Function OrderHistoryView__m_addDomNodeInterfaces_0%(this%)
    jm_addDomNodeInterface_1__hO(this, this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function OrderHistoryView__m_view_0%(this%)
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
            jm_put_4__hSOSU(OrderHistoryView__uget_logUtil(this), jgetf_EXCEPTION(OrderHistoryView__uget_commonStrings(this)), this, jr_str(jls_e7d89f033c027be4), l_e)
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
; jstr jls_9bed7bde36131d90 "toXmlNode"
; jstr jls_a7e0188dd1a724af "Attempt to View a users order history"
; jstr jls_e7d89f033c027be4 "view()"

