; jpackage admin.taghelpers
; jclass BasketRequestHelper extends TagHelper
; jfield BasketRequestHelper logUtil basicItemData weblisketSession storeFrontInterface propertiesHashMap pageContext request id num MAX
Global BasketRequestHelper__sinit% = 0
Function BasketRequestHelper__clinit%()
    If (BasketRequestHelper__sinit <> 0) Then
        Return 0
    EndIf
    BasketRequestHelper__sinit = 1
    TagHelper__clinit()
    Return 0
    Return 0
End Function
Function BasketRequestHelper__initFields%(this%)
    BasketRequestHelper__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasketRequestHelper__uset_basicItemData(this, BasicItemData__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasketRequestHelper__uset_MAX(this, 200)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BasketRequestHelper__init_2%(this%, p_propertiesHashMap%, p_pageContext%)
    Local l_propertiesHashMap%, l_pageContext%, l_storeName%
    l_propertiesHashMap = p_propertiesHashMap
    l_pageContext = p_pageContext
    TagHelper__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasketRequestHelper__initFields(this)
    BasketRequestHelper__uset_propertiesHashMap(this, l_propertiesHashMap)
    BasketRequestHelper__uset_pageContext(this, l_pageContext)
    BasketRequestHelper__uset_request(this, jm_getRequest_0(l_pageContext))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_storeName = jm_get_1__hS(l_propertiesHashMap, jgetf_NAME(StoreFrontData__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_storeName <> 0) Then
        BasketRequestHelper__uset_storeFrontInterface(this, StoreFrontFactory__s_getInstance_1__hS(l_storeName))
        If (jexc <> 0) Then
            Return 0
        EndIf
    Else
        BasketRequestHelper__uset_storeFrontInterface(this, StoreFront__new_0())
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    BasketRequestHelper__uset_weblisketSession(this, WeblisketSession__new_2(l_propertiesHashMap, l_pageContext))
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
Function BasketRequestHelper__new_2%(p_propertiesHashMap%, p_pageContext%)
    Local this%
    BasketRequestHelper__clinit()
    this = jnew(jcid_BasketRequestHelper, jsize_BasketRequestHelper)
    BasketRequestHelper__init_2(this, p_propertiesHashMap, p_pageContext)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function BasketRequestHelper__m_getFormData_0%(this%)
    BasketRequestHelper__uset_id(this, jm_getParameter_1__hS(BasketRequestHelper__uget_request(this), jgetf_ID(BasketRequestHelper__uget_basicItemData(this))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasketRequestHelper__uset_num(this, jm_getParameter_1__hS(BasketRequestHelper__uget_request(this), BasketData__sget_ITEMTOTALINBASKET()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BasketRequestHelper__m_addItemToBasket_0%(this%)
    Local jt_0%, l_basket%, jt_1%, l_e%
    Repeat
        jt_0 = (BasketRequestHelper__uget_id(this) <> 0)
        If jt_0 Then
            jt_0 = (BasketRequestHelper__uget_num(this) <> 0)
        EndIf
        If jt_0 Then
            l_basket = jm_getBasket_0(jm_getOrder_0(BasketRequestHelper__uget_weblisketSession(this)))
            If (jexc <> 0) Then
                Exit
            EndIf
            If (jm_getItem_1__hS(jm_getInventoryEntityInstance_0(InventoryEntityFactory__s_getInstance_0()), BasketRequestHelper__uget_id(this)) = 0) Then
                Return 0
            EndIf
            jm_addItem_2__hSS(l_basket, BasketRequestHelper__uget_id(this), BasketRequestHelper__uget_num(this))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLTAGS(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_putF_3__hSOS(BasketRequestHelper__uget_logUtil(this), jr_str(jls_2aab41eeb33949cb), this, jr_str(jls_1bc58f2c0697f494))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        Return 1
        Exit
    Forever
    jt_1 = (jexc <> 0)
    If jt_1 Then
        jt_1 = (jr_catch(jcid_Exception))
    EndIf
    If jt_1 Then
        l_e = jexc
        jexc = 0
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLTAGSERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_put_4__hSOSU(BasketRequestHelper__uget_logUtil(this), jgetf_EXCEPTION(BasketRequestHelper__uget_commonStrings(this)), this, jr_str(jls_1bc58f2c0697f494), l_e)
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
Function BasketRequestHelper__m_removeItemFromBasket_0%(this%)
    Local l_basket%, jt_0%, l_e%
    Repeat
        If (BasketRequestHelper__uget_id(this) <> 0) Then
            l_basket = jm_getBasket_0(jm_getOrder_0(BasketRequestHelper__uget_weblisketSession(this)))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_removeItem_1__hS(l_basket, BasketRequestHelper__uget_id(this))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLTAGS(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_putF_3__hSOS(BasketRequestHelper__uget_logUtil(this), jr_str(jls_09d74a0a67eacbac), this, jr_str(jls_8ac16ab998eec364))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        Return 1
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLTAGSERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_put_4__hSOSU(BasketRequestHelper__uget_logUtil(this), jgetf_EXCEPTION(BasketRequestHelper__uget_commonStrings(this)), this, jr_str(jls_8ac16ab998eec364), l_e)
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
Function BasketRequestHelper__m_adjustBasket_0%(this%)
    Local l_basket%, jt_0%, jt_1%, l_e%
    Repeat
        l_basket = jm_getBasket_0(jm_getOrder_0(BasketRequestHelper__uget_weblisketSession(this)))
        If (jexc <> 0) Then
            Exit
        EndIf
        jt_0 = (BasketRequestHelper__uget_id(this) <> 0)
        If jt_0 Then
            jt_0 = (BasketRequestHelper__uget_num(this) <> 0)
        EndIf
        If jt_0 Then
            jm_adjustItem_2__hSS(l_basket, BasketRequestHelper__uget_id(this), BasketRequestHelper__uget_num(this))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLTAGS(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_putF_3__hSOS(BasketRequestHelper__uget_logUtil(this), jr_str(jls_ce40d7090df591bd), this, jr_str(jls_91da0f80df0f6dc6))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        Return 1
        Exit
    Forever
    jt_1 = (jexc <> 0)
    If jt_1 Then
        jt_1 = (jr_catch(jcid_Exception))
    EndIf
    If jt_1 Then
        l_e = jexc
        jexc = 0
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLTAGSERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_put_4__hSOSU(BasketRequestHelper__uget_logUtil(this), jgetf_EXCEPTION(BasketRequestHelper__uget_commonStrings(this)), this, jr_str(jls_91da0f80df0f6dc6), l_e)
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
; jstr jls_09d74a0a67eacbac "Successfully removed item from Basket"
; jstr jls_1bc58f2c0697f494 "addItemToBasket()"
; jstr jls_2aab41eeb33949cb "Successfully added item to Basket"
; jstr jls_8ac16ab998eec364 "removeItemFromBasket()"
; jstr jls_91da0f80df0f6dc6 "adjustBasket()"
; jstr jls_ce40d7090df591bd "Successfull Adjusted Basket"

