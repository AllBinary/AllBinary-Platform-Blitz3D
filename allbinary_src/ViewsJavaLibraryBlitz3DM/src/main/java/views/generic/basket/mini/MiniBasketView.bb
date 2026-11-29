; jpackage views.generic.basket.mini
; jclass MiniBasketView extends HttpStoreComponentView implements DomNodeInterface
; jfield MiniBasketView logUtil
Global MiniBasketView__sinit% = 0
Function MiniBasketView__clinit%()
    If (MiniBasketView__sinit <> 0) Then
        Return 0
    EndIf
    MiniBasketView__sinit = 1
    HttpStoreComponentView__clinit()
    Return 0
    Return 0
End Function
Function MiniBasketView__initFields%(this%)
    MiniBasketView__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function MiniBasketView__init_1%(this%, p_transformInfoInterface%)
    Local l_transformInfoInterface%
    l_transformInfoInterface = p_transformInfoInterface
    HttpStoreComponentView__init_1(this, l_transformInfoInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    MiniBasketView__initFields(this)
    Return 0
    Return 0
End Function
Function MiniBasketView__new_1%(p_transformInfoInterface%)
    Local this%
    MiniBasketView__clinit()
    this = jnew(jcid_MiniBasketView, jsize_MiniBasketView)
    MiniBasketView__init_1(this, p_transformInfoInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function MiniBasketView__m_toXmlNode_1__pO%(this%, p_document%)
    Local l_document%, l_basketInterface%, l_basketNode%, l_totalNumberNode%, l_totalNumberTextNode%
    Local l_totalWeightNode%, l_totalWeightTextNode%, l_subTotalNode%, l_subTotalTextNode%, jt_0%
    Local l_e%
    l_document = p_document
    Repeat
        l_basketInterface = jm_getBasket_0(jm_getOrder_0(jm_getWeblisketSession_0(this)))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_basketNode = jm_createElement_1__hS(l_document, BasketData__sget_BASKET())
        If (jexc <> 0) Then
            Exit
        EndIf
        l_totalNumberNode = jm_createElement_1__hS(l_document, SearchData__sget_TOTAL_NUMBER_ITEMS())
        If (jexc <> 0) Then
            Exit
        EndIf
        l_totalNumberTextNode = jm_createTextNode_1__hS(l_document, jm_toString_0(jm_getNumberOfItems_0(l_basketInterface)))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_appendChild_1__hO(l_totalNumberNode, l_totalNumberTextNode)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_totalWeightNode = jm_createElement_1__hS(l_document, BasketData__sget_TOTALWEIGHT())
        If (jexc <> 0) Then
            Exit
        EndIf
        l_totalWeightTextNode = jm_createTextNode_1__hS(l_document, jm_toString_0(jm_getTotalWeight_0(l_basketInterface)))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_appendChild_1__hO(l_totalWeightNode, l_totalWeightTextNode)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_subTotalNode = jm_createElement_1__hS(l_document, BasketData__sget_SUBTOTAL())
        If (jexc <> 0) Then
            Exit
        EndIf
        l_subTotalTextNode = jm_createTextNode_1__hS(l_document, jm_toString_0(jm_getSubTotal_0(l_basketInterface)))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_appendChild_1__hO(l_subTotalNode, l_subTotalTextNode)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_appendChild_1__hO(l_basketNode, l_totalNumberNode)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_appendChild_1__hO(l_basketNode, l_totalWeightNode)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_appendChild_1__hO(l_basketNode, l_subTotalNode)
        If (jexc <> 0) Then
            Exit
        EndIf
        Return l_basketNode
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
            jm_put_4__hSOSU(MiniBasketView__uget_logUtil(this), jgetf_FAILURE(MiniBasketView__uget_commonStrings(this)), this, jr_str(jls_9bed7bde36131d90), l_e)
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
Function MiniBasketView__m_addDomNodeInterfaces_0%(this%)
    jm_addDomNodeInterface_1__hO(this, this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function MiniBasketView__m_view_0%(this%)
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
            jm_put_4__hSOSU(MiniBasketView__uget_logUtil(this), jgetf_EXCEPTION(MiniBasketView__uget_commonStrings(this)), this, jr_str(jls_e7d89f033c027be4), l_e)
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

