; jpackage views.generic.basket
; jclass BasketView extends HttpStoreComponentView implements DomNodeInterface
; jfield BasketView logUtil request
Global BasketView__sinit% = 0
Function BasketView__clinit%()
    If (BasketView__sinit <> 0) Then
        Return 0
    EndIf
    BasketView__sinit = 1
    HttpStoreComponentView__clinit()
    Return 0
    Return 0
End Function
Function BasketView__initFields%(this%)
    BasketView__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BasketView__init_1%(this%, p_transformInfoInterface%)
    Local l_transformInfoInterface%
    l_transformInfoInterface = p_transformInfoInterface
    HttpStoreComponentView__init_1(this, l_transformInfoInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasketView__initFields(this)
    BasketView__uset_request(this, jm_getRequest_0(jm_getPageContext_0(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BasketView__new_1%(p_transformInfoInterface%)
    Local this%
    BasketView__clinit()
    this = jnew(jcid_BasketView, jsize_BasketView)
    BasketView__init_1(this, p_transformInfoInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function BasketView__m_toXmlNode_1__pO%(this%, p_document%)
    Local l_document%, l_inventoryEntity%, l_basketInterface%, l_basketNode%, l_itemsAndNumberInBasket%
    Local l_numberOfResults%, l_items%, l_productArray%, l_size%, l_index%, jfirst_N75319%, l_product%
    Local l_itemInterface%, l_basicItemView%, l_node%, l_numberInBasket%, l_itemPrice%, l_itemTotal%
    Local l_totalNumberNode%, l_totalNumberTextNode%, l_totalWeightNode%, l_totalWeightTextNode%
    Local l_subTotalNode%, l_subTotalTextNode%, jt_0%, l_e%
    l_document = p_document
    Repeat
        l_inventoryEntity = jm_getInventoryEntityInstance_0(InventoryEntityFactory__s_getInstance_0())
        If (jexc <> 0) Then
            Exit
        EndIf
        l_basketInterface = jm_getBasket_0(jm_getOrder_0(jm_getWeblisketSession_0(this)))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_basketNode = jm_createElement_1__hS(l_document, BasketData__sget_BASKET())
        If (jexc <> 0) Then
            Exit
        EndIf
        l_itemsAndNumberInBasket = jm_getItems_0(l_basketInterface)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_numberOfResults = 1
        l_items = jm_keySet_0(l_itemsAndNumberInBasket)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_productArray = jm_toArray_0(l_items)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_size = jr_alen(l_productArray)
        l_index = 0
        jfirst_N75319 = 1
        Repeat
            If (Not jfirst_N75319) Then
                l_index = (l_index + 1)
            EndIf
            jfirst_N75319 = 0
            If (Not (l_index < l_size)) Then
                Exit
            EndIf
            l_product = jr_newString1(jr_aget(l_productArray, l_index))
            If (jexc <> 0) Then
                Exit
            EndIf
            l_itemInterface = jm_getItem_1__hS(l_inventoryEntity, l_product)
            If (jexc <> 0) Then
                Exit
            EndIf
            If (l_itemInterface <> 0) Then
                l_basicItemView = BasicItemView__new_2(l_itemInterface, BasicArrayListD__new_0())
                If (jexc <> 0) Then
                    Exit
                EndIf
                l_node = jm_toXmlNode_1__hO(l_basicItemView, l_document)
                If (jexc <> 0) Then
                    Exit
                EndIf
                l_numberInBasket = jm_toString_0(jm_getNumberOf_1__hS(l_basketInterface, l_product))
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_appendChild_1__hU(l_node, ModDomHelper__s_createNameValueNodes_3__hOSS(l_document, BasketData__sget_ITEMTOTALINBASKET(), l_numberInBasket))
                If (jexc <> 0) Then
                    Exit
                EndIf
                l_itemPrice = jm_getPrice_0(l_itemInterface)
                If (jexc <> 0) Then
                    Exit
                EndIf
                l_itemTotal = Money__new_1(l_itemPrice)
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_multiply_1__hI(l_itemTotal, jm_intValue_0(jm_getNumberOf_1__hS(l_basketInterface, l_product)))
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_appendChild_1__hU(l_node, ModDomHelper__s_createNameValueNodes_3__hOSS(l_document, BasketData__sget_ITEMTOTAL(), jm_toString_0(l_itemTotal)))
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_appendChild_1__hO(l_basketNode, l_node)
                If (jexc <> 0) Then
                    Exit
                EndIf
            Else
                jm_putF_3__hSOS(BasketView__uget_logUtil(this), jr_concat(jr_str(jls_4b20b1611f0b60d7), l_product), this, jr_str(jls_9bed7bde36131d90))
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
            l_numberOfResults = (l_numberOfResults + 1)
        Forever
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
            jm_put_4__hSOSU(BasketView__uget_logUtil(this), jgetf_FAILURE(BasketView__uget_commonStrings(this)), this, jr_str(jls_9bed7bde36131d90), l_e)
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
Function BasketView__m_addDomNodeInterfaces_0%(this%)
    jm_addDomNodeInterface_1__hO(this, this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BasketView__m_view_0%(this%)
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
            jm_put_4__hSOSU(BasketView__uget_logUtil(this), jgetf_EXCEPTION(BasketView__uget_commonStrings(this)), this, jr_str(jls_e7d89f033c027be4), l_e)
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
; jstr jls_4b20b1611f0b60d7 "Product Failed: "
; jstr jls_9bed7bde36131d90 "toXmlNode"
; jstr jls_e7d89f033c027be4 "view()"

