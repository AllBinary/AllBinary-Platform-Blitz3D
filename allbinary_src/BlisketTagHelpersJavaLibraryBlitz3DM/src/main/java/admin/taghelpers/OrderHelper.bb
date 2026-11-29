; jpackage admin.taghelpers
; jclass OrderHelper extends TagHelper
; jfield OrderHelper logUtil weblisketSession storeFrontInterface propertiesHashMap pageContext request
Global OrderHelper__sinit% = 0
Function OrderHelper__clinit%()
    If (OrderHelper__sinit <> 0) Then
        Return 0
    EndIf
    OrderHelper__sinit = 1
    TagHelper__clinit()
    Return 0
    Return 0
End Function
Function OrderHelper__initFields%(this%)
    OrderHelper__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function OrderHelper__init_2%(this%, p_propertiesHashMap%, p_pageContext%)
    Local l_propertiesHashMap%, l_pageContext%, l_storeName%
    l_propertiesHashMap = p_propertiesHashMap
    l_pageContext = p_pageContext
    TagHelper__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    OrderHelper__initFields(this)
    OrderHelper__uset_propertiesHashMap(this, l_propertiesHashMap)
    OrderHelper__uset_pageContext(this, l_pageContext)
    OrderHelper__uset_request(this, jm_getRequest_0(l_pageContext))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_storeName = jm_get_1__hU(l_propertiesHashMap, jgetf_NAME(StoreFrontData__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_isEmpty_1__hS(StringValidationUtil__s_getInstance_0(), l_storeName) = 0) Then
        OrderHelper__uset_storeFrontInterface(this, StoreFrontFactory__s_getInstance_1__hS(l_storeName))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    OrderHelper__uset_weblisketSession(this, WeblisketSession__new_2(OrderHelper__uget_propertiesHashMap(this), OrderHelper__uget_pageContext(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function OrderHelper__new_2%(p_propertiesHashMap%, p_pageContext%)
    Local this%
    OrderHelper__clinit()
    this = jnew(jcid_OrderHelper, jsize_OrderHelper)
    OrderHelper__init_2(this, p_propertiesHashMap, p_pageContext)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function OrderHelper__m_setPaymentGateway_0%(this%)
    Local l_paymentGatewayBoolean%, l_orderInterface%, l_requestPaymentGateway%, l_paymentGatewayEntityInterface%
    Local l_paymentTypeVector%, l_paymentType%, l_paymentGatewayInterface%, l_paymentGateway%
    Local l_stringBuffer%, jt_0%, l_e%, jt_1%, l_ex%
    Repeat
        l_paymentGatewayBoolean = 0
        l_orderInterface = jm_getOrder_0(OrderHelper__uget_weblisketSession(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_requestPaymentGateway = jm_getParameter_1__hS(OrderHelper__uget_request(this), jm_toString_0(PaymentGatewayData__sget_NAME()))
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_isEmpty_1__hS(StringValidationUtil__s_getInstance_0(), l_requestPaymentGateway) = 0) Then
            jm_setPaymentMethod_1__hS(OrderHelper__uget_weblisketSession(this), l_requestPaymentGateway)
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_setPaymentMethod_1__hS(l_orderInterface, l_requestPaymentGateway)
            If (jexc <> 0) Then
                Exit
            EndIf
            l_paymentGatewayBoolean = 1
        EndIf
        l_paymentGatewayEntityInterface = PaymentGatewayEntityFactory__s_getInstance_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        l_paymentTypeVector = jm_findPaymentTypeVectorByStore_1__hS(l_paymentGatewayEntityInterface, jm_getStoreName_0(OrderHelper__uget_weblisketSession(this)))
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_size_0(l_paymentTypeVector) = 1) Then
            l_paymentType = jm_get_1__hI(l_paymentTypeVector, 0)
            If (jexc <> 0) Then
                Exit
            EndIf
            l_paymentGatewayInterface = jm_getPaymentGatewayInterface_2__hSO(l_paymentGatewayEntityInterface, jm_getStoreName_0(OrderHelper__uget_weblisketSession(this)), l_paymentType)
            If (jexc <> 0) Then
                Exit
            EndIf
            l_paymentGateway = jm_getName_0(l_paymentGatewayInterface)
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_setPaymentMethod_1__hS(OrderHelper__uget_weblisketSession(this), l_paymentGateway)
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_setPaymentMethod_1__hS(l_orderInterface, l_paymentGateway)
            If (jexc <> 0) Then
                Exit
            EndIf
            l_paymentGatewayBoolean = 1
        EndIf
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLTAGS(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            l_stringBuffer = StringMaker__new_0()
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_append_1__hS(l_stringBuffer, jr_str(jls_49b9004a34132e5e))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_append_1__hS(l_stringBuffer, jm_getId_0(l_orderInterface))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_append_1__hS(l_stringBuffer, jr_str(jls_5bae7780a31bb89f))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_append_1__hS(l_stringBuffer, jm_getPaymentMethod_0(l_orderInterface))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_putF_3__hSOS(OrderHelper__uget_logUtil(this), jm_toString_0(l_stringBuffer), this, jr_str(jls_d1de8076ea1d1595))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        Return l_paymentGatewayBoolean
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
            l_stringBuffer = StringMaker__new_0()
            If (jexc <> 0) Then
                Return 0
            EndIf
            jm_append_1__hS(l_stringBuffer, jr_str(jls_975818bea34054eb))
            If (jexc <> 0) Then
                Return 0
            EndIf
            Repeat
                l_orderInterface = jm_getOrder_0(OrderHelper__uget_weblisketSession(this))
                If (jexc <> 0) Then
                    Exit
                EndIf
                If (l_orderInterface <> 0) Then
                    jm_append_1__hS(l_stringBuffer, jm_getId_0(l_orderInterface))
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                    jm_append_1__hS(l_stringBuffer, jr_str(jls_5bae7780a31bb89f))
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                    jm_append_1__hS(l_stringBuffer, jm_getPaymentMethod_0(l_orderInterface))
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                EndIf
                Exit
            Forever
            jt_1 = (jexc <> 0)
            If jt_1 Then
                jt_1 = (jr_catch(jcid_Exception))
            EndIf
            If jt_1 Then
                l_ex = jexc
                jexc = 0
                jm_append_1__hS(l_stringBuffer, jr_str(jls_411ca627aa79b7ca))
                If (jexc <> 0) Then
                    Return 0
                EndIf
            EndIf
            If (jexc <> 0) Then
                Return 0
            EndIf
            jm_put_4__hSOSU(OrderHelper__uget_logUtil(this), jm_toString_0(l_stringBuffer), this, jr_str(jls_d1de8076ea1d1595), l_e)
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
Function OrderHelper__m_process_0%(this%)
    Local l_order%, l_result%, jt_0%, l_e%, l_stringBuffer%, jt_1%, l_ex%, l_error%
    Repeat
        l_order = jm_getOrder_0(OrderHelper__uget_weblisketSession(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_setStoreName_1__hS(l_order, jm_getName_0(OrderHelper__uget_storeFrontInterface(this)))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_result = jm_process_2__hSO(OrderProcessorUtil__s_getInstance_0(), jm_getUserName_0(OrderHelper__uget_weblisketSession(this)), l_order)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLTAGS(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_putF_3__hSOS(OrderHelper__uget_logUtil(this), jr_concat(jr_str(jls_f57a2d991605d8b4), l_result), this, jr_str(jls_1a4f995a65d97a8d))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        Return l_result
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        l_stringBuffer = StringMaker__new_0()
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_append_1__hS(l_stringBuffer, jr_str(jls_c4bb4872da91f20f))
        If (jexc <> 0) Then
            Return 0
        EndIf
        Repeat
            jm_append_1__hS(l_stringBuffer, jm_getId_0(jm_getOrder_0(OrderHelper__uget_weblisketSession(this))))
            If (jexc <> 0) Then
                Exit
            EndIf
            Exit
        Forever
        jt_1 = (jexc <> 0)
        If jt_1 Then
            jt_1 = (jr_catch(jcid_Exception))
        EndIf
        If jt_1 Then
            l_ex = jexc
            jexc = 0
            jm_append_1__hS(l_stringBuffer, jr_str(jls_2a1aeea7839b0a0e))
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_error = jm_toString_0(l_stringBuffer)
        If (jexc <> 0) Then
            Return 0
        EndIf
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLTAGSERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_put_4__hSOSU(OrderHelper__uget_logUtil(this), jgetf_EXCEPTION(OrderHelper__uget_commonStrings(this)), this, jgetf_PROCESS(OrderHelper__uget_commonStrings(this)), l_e)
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
; jstr jls_1a4f995a65d97a8d "processOrder()"
; jstr jls_2a1aeea7839b0a0e " Exception Getting Id"
; jstr jls_411ca627aa79b7ca " Exception Getting"
; jstr jls_49b9004a34132e5e "Successfully set PaymentGateway Order: "
; jstr jls_5bae7780a31bb89f " to: "
; jstr jls_975818bea34054eb "Failed to set PaymentGateway for Order: "
; jstr jls_c4bb4872da91f20f "Failed to Process Order: "
; jstr jls_d1de8076ea1d1595 "setPaymentGateway()"
; jstr jls_f57a2d991605d8b4 "Successfully Processed Order: "

