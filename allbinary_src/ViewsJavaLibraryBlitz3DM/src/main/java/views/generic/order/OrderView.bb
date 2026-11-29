; jpackage views.generic.order
; jclass OrderView extends HttpStoreComponentView implements DomNodeInterface
; jfield OrderView logUtil request order orderHistory basketReview
Global OrderView__sinit% = 0
Function OrderView__clinit%()
    If (OrderView__sinit <> 0) Then
        Return 0
    EndIf
    OrderView__sinit = 1
    HttpStoreComponentView__clinit()
    Return 0
    Return 0
End Function
Function OrderView__initFields%(this%)
    OrderView__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function OrderView__init_1%(this%, p_transformInfoInterface%)
    Local l_transformInfoInterface%
    l_transformInfoInterface = p_transformInfoInterface
    HttpStoreComponentView__init_1(this, l_transformInfoInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    OrderView__initFields(this)
    OrderView__uset_request(this, jm_getRequest_0(jm_getPageContext_0(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_getFormData_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function OrderView__new_1%(p_transformInfoInterface%)
    Local this%
    OrderView__clinit()
    this = jnew(jcid_OrderView, jsize_OrderView)
    OrderView__init_1(this, p_transformInfoInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function OrderView__m_getFormData_0%(this%)
    Local l_id%
    l_id = jm_getParameter_1__hS(OrderView__uget_request(this), OrderData__sget_ID())
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_id = 0) Then
        l_id = jm_getId_0(jm_getOrder_0(jm_getWeblisketSession_0(this)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    OrderView__uset_order(this, Order__new_1(Basket__new_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setId_1__hS(OrderView__uget_order(this), l_id)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function OrderView__m_toXmlNode_1__pO%(this%, p_document%)
    Local l_document%, l_orderHistoryNode%, l_node%, jt_0%, l_e%
    l_document = p_document
    Repeat
        l_orderHistoryNode = jm_toXmlNode_1__hO(OrderView__uget_orderHistory(this), l_document)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_node = jm_createElement_1__hS(l_document, jm_getPaymentMethod_0(OrderView__uget_orderHistory(this)))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_appendChild_1__hU(l_orderHistoryNode, jm_toXmlNode_1__hO(OrderView__uget_basketReview(this), l_document))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_appendChild_1__hO(l_node, l_orderHistoryNode)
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
            jm_put_4__hSOSU(OrderView__uget_logUtil(this), jgetf_FAILURE(OrderView__uget_commonStrings(this)), this, jr_str(jls_9bed7bde36131d90), l_e)
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        Return 0
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function OrderView__m_addDomNodeInterfaces_0%(this%)
    jm_addDomNodeInterface_1__hO(this, this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function OrderView__m_view_0%(this%)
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
            jm_put_4__hSOSU(OrderView__uget_logUtil(this), jgetf_EXCEPTION(OrderView__uget_commonStrings(this)), this, jr_str(jls_e7d89f033c027be4), l_e)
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

