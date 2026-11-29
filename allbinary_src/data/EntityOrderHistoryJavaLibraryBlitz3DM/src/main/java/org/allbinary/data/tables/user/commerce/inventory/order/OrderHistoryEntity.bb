; jpackage org.allbinary.data.tables.user.commerce.inventory.order
; jclass OrderHistoryEntity extends AbSqlBean implements OrderHistoryEntityInterface
; jfield OrderHistoryEntity logUtil tableName
Global OrderHistoryEntity__sinit% = 0
Function OrderHistoryEntity__clinit%()
    If (OrderHistoryEntity__sinit <> 0) Then
        Return 0
    EndIf
    OrderHistoryEntity__sinit = 1
    AbSqlBean__clinit()
    Return 0
    Return 0
End Function
Function OrderHistoryEntity__initFields%(this%)
    OrderHistoryEntity__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    OrderHistoryEntity__uset_tableName(this, jr_str(jls_27553c0561973bee))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function OrderHistoryEntity__init_0%(this%)
    AbSqlBean__init_1(this, HistoryDbInitInfo__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    OrderHistoryEntity__initFields(this)
    jm_setTableName_1__hS(this, OrderHistoryEntity__uget_tableName(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function OrderHistoryEntity__new_0%()
    Local this%
    OrderHistoryEntity__clinit()
    this = jnew(jcid_OrderHistoryEntity, jsize_OrderHistoryEntity)
    OrderHistoryEntity__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function OrderHistoryEntity__m_insert_2__pSO%(this%, p_userName%, p_order%)
    Local l_userName%, l_order%, l_vector%, l_paymentInterface%, l_billingAddress%, l_shippingAddress%
    Local l_abeClientInformation%, l_storeFrontInterface%, l_shippingInterface%, l_shippingCost%
    Local l_basketInterface%, l_subTotal%, l_taxRate%, l_tax%, l_total%, l_empty%, l_ZERO%, l_calendar%
    Local l_time%, l_random%, jt_0%, l_e%
    l_userName = p_userName
    l_order = p_order
    l_vector = BasicArrayListD__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    Repeat
        l_paymentInterface = jm_getDefault_1__hS(PaymentEntity__new_0(), l_userName)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_billingAddress = jm_getDefault_0(BillingAddressesEntity__new_1(l_userName))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_shippingAddress = jm_getDefault_0(ShippingAddressesEntity__new_1(l_userName))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_abeClientInformation = ServiceClientInformationInterfaceFactory__s_getInstance_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        l_storeFrontInterface = StoreFrontFactory__s_getInstance_1__hS(jm_getStoreName_0(l_order))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_shippingInterface = jm_getShippingInterface_1__hS(ShippingMethods__new_2(l_abeClientInformation, l_storeFrontInterface), jm_getShippingMethod_0(l_order))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_shippingCost = jm_getCost_1__hO(l_shippingInterface, l_order)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_basketInterface = jm_getBasket_0(l_order)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_subTotal = jm_getSubTotal_0(l_basketInterface)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_taxRate = jm_getTaxRate_2__hOO(jm_getInstance_2__hOO(TaxFactory__s_getInstance_0(), l_abeClientInformation, l_storeFrontInterface), l_shippingAddress, l_storeFrontInterface)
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
        l_empty = jgetf_EMPTY_STRING(StringUtil__s_getInstance_0())
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_add_1__hS(l_vector, jm_getNext_0(OrderHistoryIdGenerator__new_0()))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_ZERO = jgetf_ZERO_STRING(TableDataFactory__s_getInstance_0())
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_add_1__hS(l_vector, jm_getId_0(l_order))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_add_1__hS(l_vector, l_userName)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_add_1__hS(l_vector, jm_getStoreName_0(l_order))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_calendar = Calendar__s_getInstance_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        l_time = jr_newString1(jm_toString_0(Long__new_1(jm_getTimeInMillis_0(l_calendar))))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_add_1__hS(l_vector, l_ZERO)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_add_1__hS(l_vector, l_time)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_add_1__hS(l_vector, l_ZERO)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_add_1__hS(l_vector, l_ZERO)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_add_1__hS(l_vector, OrderHistoryData__sget_PREPROCESSING())
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_add_1__hS(l_vector, jm_getPaymentMethod_0(l_order))
        If (jexc <> 0) Then
            Exit
        EndIf
        If (l_paymentInterface <> 0) Then
            jm_add_1__hS(l_vector, jm_getName_0(l_paymentInterface))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_add_1__hS(l_vector, jm_getType_0(l_paymentInterface))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_add_1__hU(l_vector, jm_getExpiration_0(l_paymentInterface))
            If (jexc <> 0) Then
                Exit
            EndIf
            l_random = jm_nextInt_1__hI(Random__new_0(), SuperCrypt__sget_KEYMAX())
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_add_1__hU(l_vector, jm_encrypt_1__hS(SuperCrypt__new_1(l_random), jm_getNumber_0(l_paymentInterface)))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_add_1__hS(l_vector, jm_toString_0(Integer__new_1(l_random)))
            If (jexc <> 0) Then
                Exit
            EndIf
        Else
            jm_add_1__hS(l_vector, l_empty)
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_add_1__hS(l_vector, l_empty)
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_add_1__hS(l_vector, l_empty)
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_add_1__hS(l_vector, l_empty)
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_add_1__hS(l_vector, l_ZERO)
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        If (l_billingAddress <> 0) Then
            jm_add_1__hS(l_vector, jm_getName_0(l_billingAddress))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_add_1__hS(l_vector, jm_getStreet_0(l_billingAddress))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_add_1__hS(l_vector, jm_getCity_0(l_billingAddress))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_add_1__hS(l_vector, jm_getState_0(l_billingAddress))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_add_1__hS(l_vector, jm_getCode_0(l_billingAddress))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_add_1__hS(l_vector, jm_getCountry_0(l_billingAddress))
            If (jexc <> 0) Then
                Exit
            EndIf
        Else
            jm_add_1__hS(l_vector, l_empty)
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_add_1__hS(l_vector, l_empty)
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_add_1__hS(l_vector, l_empty)
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_add_1__hS(l_vector, l_empty)
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_add_1__hS(l_vector, l_empty)
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_add_1__hS(l_vector, l_empty)
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        If (l_shippingAddress <> 0) Then
            jm_add_1__hS(l_vector, jm_getName_0(l_shippingAddress))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_add_1__hS(l_vector, jm_getStreet_0(l_shippingAddress))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_add_1__hS(l_vector, jm_getCity_0(l_shippingAddress))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_add_1__hS(l_vector, jm_getState_0(l_shippingAddress))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_add_1__hS(l_vector, jm_getCode_0(l_shippingAddress))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_add_1__hS(l_vector, jm_getCountry_0(l_shippingAddress))
            If (jexc <> 0) Then
                Exit
            EndIf
        Else
            jm_add_1__hS(l_vector, l_empty)
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_add_1__hS(l_vector, l_empty)
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_add_1__hS(l_vector, l_empty)
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_add_1__hS(l_vector, l_empty)
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_add_1__hS(l_vector, l_empty)
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_add_1__hS(l_vector, l_empty)
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        jm_add_1__hS(l_vector, jm_getShippingMethod_0(l_order))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_add_1__hS(l_vector, jm_toString_0(l_subTotal))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_add_1__hS(l_vector, jm_toString_0(l_shippingCost))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_add_1__hS(l_vector, jm_toString_0(l_tax))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_add_1__hS(l_vector, jm_toString_0(l_total))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_add_1__hS(l_vector, jm_getSpecial_0(l_order))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_add_1__hS(l_vector, jm_getUserComments_0(l_order))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_add_1__hS(l_vector, jm_getUserCancelComments_0(l_order))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_add_1__hS(l_vector, jm_getStoreComments_0(l_order))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_add_1__hS(l_vector, jm_getStoreCancelComments_0(l_order))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_insert_1__hO(this, l_vector)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLLOGGING(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_putF_3__hSOU(OrderHistoryEntity__uget_logUtil(this), jgetf_SUCCESS(OrderHistoryEntity__uget_commonStrings(this)), this, OrderHistoryEntity__uget_INSERT(this))
            If (jexc <> 0) Then
                Exit
            EndIf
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
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLLOGGING(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_put_4__hSOUU(OrderHistoryEntity__uget_logUtil(this), jr_concat(jr_str(jls_b2c4679533f8dc89), jr_strOf(l_vector)), this, OrderHistoryEntity__uget_INSERT(this), l_e)
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function OrderHistoryEntity__m_insert_1__pO%(this%, p_values%)
    Local l_values%, jt_0%, l_e%
    l_values = p_values
    Repeat
        AbSqlBean__m_insert_1__hO(this, l_values)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLLOGGING(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_putF_3__hSOU(OrderHistoryEntity__uget_logUtil(this), jgetf_SUCCESS(OrderHistoryEntity__uget_commonStrings(this)), this, OrderHistoryEntity__uget_INSERT(this))
            If (jexc <> 0) Then
                Exit
            EndIf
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
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLLOGGING(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_put_4__hSOUU(OrderHistoryEntity__uget_logUtil(this), jgetf_FAILURE(OrderHistoryEntity__uget_commonStrings(this)), this, OrderHistoryEntity__uget_INSERT(this), l_e)
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function OrderHistoryEntity__m_setStatus_2__pSS%(this%, p_orderId%, p_status%)
    Local l_orderId%, l_status%, l_calendar%, l_time%, l_updateHashMap%, jt_0%, l_e%
    l_orderId = p_orderId
    l_status = p_status
    Repeat
        l_calendar = Calendar__s_getInstance_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        l_time = jr_newString1(jm_toString_0(Long__new_1(jm_getTimeInMillis_0(l_calendar))))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_updateHashMap = jm_createHashMap_0(StdUtil__s_getInstance_0())
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_put_2__hSS(l_updateHashMap, OrderHistoryData__sget_STATUS(), l_status)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_compareTo_1__hS(l_status, OrderHistoryData__sget_CANCELLED()) = 0) Then
            jm_put_2__hSS(l_updateHashMap, OrderHistoryData__sget_CANCELDATE(), l_time)
            If (jexc <> 0) Then
                Exit
            EndIf
        ElseIf (jm_compareTo_1__hS(l_status, OrderHistoryData__sget_SHIPPED()) = 0) Then
            jm_put_2__hSS(l_updateHashMap, OrderHistoryData__sget_SHIPPEDDATE(), l_time)
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        AbSqlBean__m_updateWhere_3__hSSO(this, OrderData__sget_ID(), l_orderId, l_updateHashMap)
        If (jexc <> 0) Then
            Exit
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
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLLOGGING(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_put_4__hSOSU(OrderHistoryEntity__uget_logUtil(this), jgetf_FAILURE(OrderHistoryEntity__uget_commonStrings(this)), this, jr_str(jls_37bfbdde861cda1a), l_e)
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function OrderHistoryEntity__m_setPaymentMethod_2__pSS%(this%, p_orderId%, p_paymentMethod%)
    Local l_orderId%, l_paymentMethod%, l_calendar%, l_time%, l_updateHashMap%, jt_0%, l_e%
    l_orderId = p_orderId
    l_paymentMethod = p_paymentMethod
    Repeat
        l_calendar = Calendar__s_getInstance_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        l_time = jr_newString1(jm_toString_0(Long__new_1(jm_getTimeInMillis_0(l_calendar))))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_updateHashMap = jm_createHashMap_0(StdUtil__s_getInstance_0())
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_put_2__hSS(l_updateHashMap, PaymentData__sget_METHOD(), l_paymentMethod)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_put_2__hSS(l_updateHashMap, OrderHistoryData__sget_TRANSDATE(), l_time)
        If (jexc <> 0) Then
            Exit
        EndIf
        AbSqlBean__m_updateWhere_3__hSSO(this, OrderData__sget_ID(), l_orderId, l_updateHashMap)
        If (jexc <> 0) Then
            Exit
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
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLLOGGING(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_put_4__hSOSU(OrderHistoryEntity__uget_logUtil(this), jgetf_FAILURE(OrderHistoryEntity__uget_commonStrings(this)), this, jr_str(jls_b13360c5a686770c), l_e)
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function OrderHistoryEntity__m_getStoreOrders_1__pO%(this%, p_storeFrontInterface%)
    Local l_storeFrontInterface%, l_orderReviewVector%, l_whereHashMap%, l_orderHashMapVector%
    Local l_size%, l_i%, jfirst_N86272%, l_orderReviewHashMap%, l_orderReview%
    l_storeFrontInterface = p_storeFrontInterface
    l_orderReviewVector = BasicArrayListD__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_whereHashMap = jm_createHashMap_0(StdUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_whereHashMap, jgetf_NAME(StoreFrontData__s_getInstance_0()), jm_getName_0(l_storeFrontInterface))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_orderHashMapVector = AbSqlBean__m_getRows_1__hO(this, l_whereHashMap)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_size = jm_size_0(l_orderHashMapVector)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_i = 0
    jfirst_N86272 = 1
    Repeat
        If (Not jfirst_N86272) Then
            l_i = (l_i + 1)
        EndIf
        jfirst_N86272 = 0
        If (Not (l_i < l_size)) Then
            Exit
        EndIf
        l_orderReviewHashMap = jm_get_1__hI(l_orderHashMapVector, l_i)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_orderReview = OrderHistory__new_2(Basket__new_0(), l_orderReviewHashMap)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_add_1__hO(l_orderReviewVector, l_orderReview)
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_orderReviewVector
    Return 0
    Return 0
End Function
Function OrderHistoryEntity__m_getOrders_1__pS%(this%, p_userName%)
    Local l_userName%, l_orderReviewVector%, l_whereHashMap%, l_orderHashMapVector%, l_size%
    Local l_index%, jfirst_N86814%, l_orderReviewHashMap%, l_orderReview%
    l_userName = p_userName
    l_orderReviewVector = BasicArrayListD__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_whereHashMap = jm_createHashMap_0(StdUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_whereHashMap, UserData__sget_USERNAME(), l_userName)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_orderHashMapVector = AbSqlBean__m_getRows_1__hO(this, l_whereHashMap)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_size = jm_size_0(l_orderHashMapVector)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = 0
    jfirst_N86814 = 1
    Repeat
        If (Not jfirst_N86814) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N86814 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        l_orderReviewHashMap = jm_get_1__hI(l_orderHashMapVector, l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_orderReview = OrderHistory__new_2(Basket__new_0(), l_orderReviewHashMap)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_add_1__hO(l_orderReviewVector, l_orderReview)
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_orderReviewVector
    Return 0
    Return 0
End Function
Function OrderHistoryEntity__m_getOrders_3__pSSS%(this%, p_status%, p_fromDate%, p_toDate%)
    Local l_status%, l_fromDate%, l_toDate%, l_orderReviewVector%, l_whereHashMap%, l_orderHashMapVector%
    Local l_size%, l_index%, jfirst_N87384%, l_orderReviewHashMap%, l_orderReview%
    l_status = p_status
    l_fromDate = p_fromDate
    l_toDate = p_toDate
    l_orderReviewVector = BasicArrayListD__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_whereHashMap = jm_createHashMap_0(StdUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_whereHashMap, OrderHistoryData__sget_STATUS(), l_status)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_orderHashMapVector = AbSqlBean__m_getRowsWhereBetween_4__hOSSS(this, l_whereHashMap, OrderHistoryData__sget_ORDERDATE(), l_fromDate, l_toDate)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_size = jm_size_0(l_orderHashMapVector)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = 0
    jfirst_N87384 = 1
    Repeat
        If (Not jfirst_N87384) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N87384 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        l_orderReviewHashMap = jm_get_1__hI(l_orderHashMapVector, l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_orderReview = OrderHistory__new_2(Basket__new_0(), l_orderReviewHashMap)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_add_1__hO(l_orderReviewVector, l_orderReview)
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_orderReviewVector
    Return 0
    Return 0
End Function
Function OrderHistoryEntity__m_getOrders_2__pSS%(this%, p_fromDate%, p_toDate%)
    Local l_fromDate%, l_toDate%, l_orderReviewVector%, l_orderHashMapVector%, l_size%, l_index%
    Local jfirst_N87882%, l_orderReviewHashMap%, l_orderReview%
    l_fromDate = p_fromDate
    l_toDate = p_toDate
    l_orderReviewVector = BasicArrayListD__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_orderHashMapVector = AbSqlBean__m_getRowsWhereBetween_3__hSSS(this, OrderHistoryData__sget_ORDERDATE(), l_fromDate, l_toDate)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_size = jm_size_0(l_orderHashMapVector)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = 0
    jfirst_N87882 = 1
    Repeat
        If (Not jfirst_N87882) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N87882 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        l_orderReviewHashMap = jm_get_1__hI(l_orderHashMapVector, l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_orderReview = OrderHistory__new_2(Basket__new_0(), l_orderReviewHashMap)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_add_1__hO(l_orderReviewVector, l_orderReview)
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_orderReviewVector
    Return 0
    Return 0
End Function
Function OrderHistoryEntity__m_getOrder_1__pS%(this%, p_id%)
    Local l_id%, l_whereHashMap%, l_orderReviewHashMap%, l_orderHistory%
    l_id = p_id
    l_whereHashMap = jm_createHashMap_0(StdUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_whereHashMap, OrderData__sget_ID(), l_id)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_orderReviewHashMap = AbSqlBean__m_getRow_1__hO(this, l_whereHashMap)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_orderReviewHashMap <> 0) Then
        l_orderHistory = OrderHistory__new_2(Basket__new_0(), l_orderReviewHashMap)
        If (jexc <> 0) Then
            Return 0
        EndIf
        Return l_orderHistory
    Else
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function OrderHistoryEntity__m_createTableStatement_0%(this%)
    Local l_entryData%, l_stringBuffer%
    l_entryData = EntryData__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_stringBuffer = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_f587077792fd994a))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, OrderHistoryEntity__uget_tableName(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_bbee82c7d7ba77f5))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_ID(l_entryData))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_MAX_BIG_INT_UNSIGNED_NOT_NULL(OrderHistoryEntity__uget_sqlTypeStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, OrderData__sget_ID())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_MAX_BIG_INT_UNSIGNED_NOT_NULL(OrderHistoryEntity__uget_sqlTypeStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, UserData__sget_USERNAME())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_MAX_CHAR_COLUMN_NOT_NULL(OrderHistoryEntity__uget_sqlTypeStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_NAME(StoreFrontData__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_MAX_CHAR_COLUMN_NOT_NULL(OrderHistoryEntity__uget_sqlTypeStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, OrderHistoryData__sget_SHIPPEDDATE())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_6c6282270c79f023))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, OrderHistoryData__sget_ORDERDATE())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_MAX_BIG_INT_UNSIGNED_NOT_NULL(OrderHistoryEntity__uget_sqlTypeStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, OrderHistoryData__sget_TRANSDATE())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_6c6282270c79f023))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, OrderHistoryData__sget_CANCELDATE())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_6c6282270c79f023))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, OrderHistoryData__sget_STATUS())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_MAX_CHAR_COLUMN_NOT_NULL(OrderHistoryEntity__uget_sqlTypeStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, PaymentData__sget_METHOD())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_MAX_CHAR_COLUMN_NOT_NULL(OrderHistoryEntity__uget_sqlTypeStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, PaymentData__sget_NAME())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_a79dddc510b0a8cf))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, PaymentData__sget_TYPE())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_a79dddc510b0a8cf))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, PaymentData__sget_EXPIRATION())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_a79dddc510b0a8cf))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, PaymentData__sget_NUMBER())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_a79dddc510b0a8cf))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_ENCRYPTION(l_entryData))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_6c6282270c79f023))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, BillingAddressData__sget_NAME())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_MAX_CHAR_COLUMN_NOT_NULL(OrderHistoryEntity__uget_sqlTypeStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, BillingAddressData__sget_STREET())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_MAX_CHAR_COLUMN_NOT_NULL(OrderHistoryEntity__uget_sqlTypeStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, BillingAddressData__sget_CITY())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_MAX_CHAR_COLUMN_NOT_NULL(OrderHistoryEntity__uget_sqlTypeStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, BillingAddressData__sget_STATE())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_MAX_CHAR_COLUMN_NOT_NULL(OrderHistoryEntity__uget_sqlTypeStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, BillingAddressData__sget_CODE())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_MAX_CHAR_COLUMN_NOT_NULL(OrderHistoryEntity__uget_sqlTypeStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, BillingAddressData__sget_COUNTRY())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_MAX_CHAR_COLUMN_NOT_NULL(OrderHistoryEntity__uget_sqlTypeStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, ShippingAddressData__sget_NAME())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_MAX_CHAR_COLUMN_NOT_NULL(OrderHistoryEntity__uget_sqlTypeStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, ShippingAddressData__sget_STREET())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_MAX_CHAR_COLUMN_NOT_NULL(OrderHistoryEntity__uget_sqlTypeStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, ShippingAddressData__sget_CITY())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_MAX_CHAR_COLUMN_NOT_NULL(OrderHistoryEntity__uget_sqlTypeStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, ShippingAddressData__sget_STATE())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_MAX_CHAR_COLUMN_NOT_NULL(OrderHistoryEntity__uget_sqlTypeStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, ShippingAddressData__sget_CODE())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_MAX_CHAR_COLUMN_NOT_NULL(OrderHistoryEntity__uget_sqlTypeStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, ShippingAddressData__sget_COUNTRY())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_MAX_CHAR_COLUMN_NOT_NULL(OrderHistoryEntity__uget_sqlTypeStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, ShippingMethodData__sget_NAME())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_MAX_CHAR_COLUMN_NOT_NULL(OrderHistoryEntity__uget_sqlTypeStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, OrderHistoryData__sget_SUBTOTAL())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_MAX_CHAR_COLUMN_NOT_NULL(OrderHistoryEntity__uget_sqlTypeStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, OrderHistoryData__sget_SHIPPINGCOST())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_MAX_CHAR_COLUMN_NOT_NULL(OrderHistoryEntity__uget_sqlTypeStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hU(l_stringBuffer, OrderHistoryData__sget_TAX())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_MAX_CHAR_COLUMN_NOT_NULL(OrderHistoryEntity__uget_sqlTypeStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, OrderHistoryData__sget_TOTAL())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_MAX_CHAR_COLUMN_NOT_NULL(OrderHistoryEntity__uget_sqlTypeStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_SPECIAL(l_entryData))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_a79dddc510b0a8cf))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, OrderData__sget_CUSTOMERCOMMENT())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_BLOB_NOT_NULL(OrderHistoryEntity__uget_sqlTypeStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, OrderData__sget_CUSTOMERCANCELCOMMENT())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_BLOB_NOT_NULL(OrderHistoryEntity__uget_sqlTypeStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, OrderData__sget_STORECOMMENT())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_BLOB_NOT_NULL(OrderHistoryEntity__uget_sqlTypeStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, OrderData__sget_STORECANCELCOMMENT())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_BLOB_NOT_NULL(OrderHistoryEntity__uget_sqlTypeStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_7ed6a231b886969c))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_ID(l_entryData))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_9afe002a02e3c342))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return jm_toString_0(l_stringBuffer)
    Return 0
    Return 0
End Function
Function OrderHistoryEntity__m_createTable_0%(this%)
    Return AbSqlBean__m_createTable_1__hO(this, jm_createTableStatement_0(this))
    Return 0
    Return 0
End Function
Function OrderHistoryEntity__m_dropTable_0%(this%)
    Return AbSqlBean__m_dropTable_0(this)
    Return 0
    Return 0
End Function
Function OrderHistoryEntity__m_update_2__pOO%(this%, p_whereHashMap%, p_orderHashMap%)
    Local l_whereHashMap%, l_orderHashMap%, jt_0%, l_e%
    l_whereHashMap = p_whereHashMap
    l_orderHashMap = p_orderHashMap
    Repeat
        OrderHistoryEntity__u_updateWhere_2__hOO(this, l_whereHashMap, l_orderHashMap)
        If (jexc <> 0) Then
            Exit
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
; jstr jls_27553c0561973bee "orderhistory"
; jstr jls_37bfbdde861cda1a "setStatus"
; jstr jls_6c6282270c79f023 " BIGINT(19) UNSIGNED ,"
; jstr jls_7ed6a231b886969c "PRIMARY KEY("
; jstr jls_9afe002a02e3c342 ") )"
; jstr jls_a79dddc510b0a8cf " VARCHAR(255) ,"
; jstr jls_b13360c5a686770c "setPaymentMethod"
; jstr jls_b2c4679533f8dc89 "Command Failed: "
; jstr jls_bbee82c7d7ba77f5 " ("
; jstr jls_f587077792fd994a "CREATE TABLE "

