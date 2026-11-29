; jpackage admin.taghelpers
; jclass BasketHelper extends TagHelper
; jfield BasketHelper logUtil weblisketSession storeFrontInterface propertiesHashMap pageContext MAX
Global BasketHelper__sinit% = 0
Function BasketHelper__clinit%()
    If (BasketHelper__sinit <> 0) Then
        Return 0
    EndIf
    BasketHelper__sinit = 1
    TagHelper__clinit()
    Return 0
    Return 0
End Function
Function BasketHelper__initFields%(this%)
    BasketHelper__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasketHelper__uset_MAX(this, 200)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BasketHelper__init_2%(this%, p_hashMap%, p_pageContext%)
    Local l_hashMap%, l_pageContext%, l_storeName%
    l_hashMap = p_hashMap
    l_pageContext = p_pageContext
    TagHelper__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasketHelper__initFields(this)
    BasketHelper__uset_propertiesHashMap(this, l_hashMap)
    BasketHelper__uset_pageContext(this, l_pageContext)
    l_storeName = jm_get_1__hS(BasketHelper__uget_propertiesHashMap(this), jgetf_NAME(StoreFrontData__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_storeName <> 0) Then
        BasketHelper__uset_storeFrontInterface(this, StoreFrontFactory__s_getInstance_1__hS(l_storeName))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    BasketHelper__uset_weblisketSession(this, WeblisketSession__new_2(l_hashMap, l_pageContext))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BasketHelper__new_2%(p_hashMap%, p_pageContext%)
    Local this%
    BasketHelper__clinit()
    this = jnew(jcid_BasketHelper, jsize_BasketHelper)
    BasketHelper__init_2(this, p_hashMap, p_pageContext)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function BasketHelper__m_isBasketEmpty_0%(this%)
    Local l_basket%, jt_0%, l_e%
    Repeat
        l_basket = jm_getBasket_0(jm_getOrder_0(BasketHelper__uget_weblisketSession(this)))
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_intValue_0(jm_getNumberOfItems_0(l_basket)) <= 0) Then
            Return 1
        Else
            Return 0
        EndIf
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
            jm_put_4__hSOSU(BasketHelper__uget_logUtil(this), jgetf_EXCEPTION(BasketHelper__uget_commonStrings(this)), this, jr_str(jls_de6c3311f21a8954), l_e)
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        Return 1
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_de6c3311f21a8954 "isBasketEmpty()"

