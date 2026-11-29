; jpackage admin.tags
; jclass OrderItemsTag extends TableTag
; jfield OrderItemsTag logUtil status
Global OrderItemsTag__sinit% = 0
Function OrderItemsTag__clinit%()
    If (OrderItemsTag__sinit <> 0) Then
        Return 0
    EndIf
    OrderItemsTag__sinit = 1
    TableTag__clinit()
    Return 0
    Return 0
End Function
Function OrderItemsTag__initFields%(this%)
    OrderItemsTag__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function OrderItemsTag__init_0%(this%)
    TableTag__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    OrderItemsTag__initFields(this)
    jm_setTagHelperFactory_1__hO(this, OrderItemsHelperFactory__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setTagRequestHelperFactory_1__hO(this, OrderItemsRequestHelperFactory__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function OrderItemsTag__new_0%()
    Local this%
    OrderItemsTag__clinit()
    this = jnew(jcid_OrderItemsTag, jsize_OrderItemsTag)
    OrderItemsTag__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function OrderItemsTag__m_setStatus_1__pS%(this%, p_value%)
    Local l_value%
    l_value = p_value
    OrderItemsTag__uset_status(this, l_value)
    Return 0
    Return 0
End Function
Function OrderItemsTag__m_setOrderStatus_0%(this%)
    Local l_anyType%, l_helperClass%, l_method%, l_result%, jt_0%, l_methodParams%, jt_1%, l_methodArgs%
    Local jt_2%, l_e%, jt_3%, l_error%
    Repeat
        l_anyType = jm_getInstance_2__hUU(OrderItemsRequestHelperFactory__new_0(), jm_getPropertiesHashMap_0(this), OrderItemsTag__uget_pageContext(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        If (OrderItemsTag__uget_status(this) = 0) Then
            l_helperClass = jr_classNameOf(l_anyType)
            If (jexc <> 0) Then
                Exit
            EndIf
            l_method = jm_getMethod_2__hSN(l_helperClass, jr_str(jls_0359d97688bdb5be), 0)
            If (jexc <> 0) Then
                Exit
            EndIf
            l_result = jm_invoke_2__hON(l_method, l_anyType, 0)
            If (jexc <> 0) Then
                Exit
            EndIf
            Return l_result
        Else
            l_helperClass = jr_classNameOf(l_anyType)
            If (jexc <> 0) Then
                Exit
            EndIf
            jt_0 = jr_newArray(1)
            jr_aput(jt_0, 0, jr_classNameOf(OrderItemsTag__uget_status(this)))
            l_methodParams = jt_0
            If (jexc <> 0) Then
                Exit
            EndIf
            l_method = jm_getMethod_2__hSA(l_helperClass, jr_str(jls_0359d97688bdb5be), l_methodParams)
            If (jexc <> 0) Then
                Exit
            EndIf
            jt_1 = jr_newArray(1)
            jr_aput(jt_1, 0, OrderItemsTag__uget_status(this))
            l_methodArgs = jt_1
            l_result = jm_invoke_2__hOA(l_method, l_anyType, l_methodArgs)
            If (jexc <> 0) Then
                Exit
            EndIf
            Return l_result
        EndIf
        Exit
    Forever
    jt_2 = (jexc <> 0)
    If jt_2 Then
        jt_2 = (jr_catch(jcid_LicensingException))
    EndIf
    If jt_2 Then
        l_e = jexc
        jexc = 0
        jthrow(l_e)
        If (jexc <> 0) Then
            Return 0
        EndIf
    Else
        jt_3 = (jexc <> 0)
        If jt_3 Then
            jt_3 = (jr_catch(jcid_Exception))
        EndIf
        If jt_3 Then
            l_e = jexc
            jexc = 0
            l_error = jr_concat(jr_str(jls_80a6d9b4caa0887b), OrderItemsTag__uget_status(this))
            If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLTAGSERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
                jm_put_4__hSOSU(OrderItemsTag__uget_logUtil(this), jgetf_EXCEPTION(OrderItemsTag__uget_commonStrings(this)), this, jr_str(jls_b3f76f4b44336a2c), l_e)
                If (jexc <> 0) Then
                    Return 0
                EndIf
            EndIf
            Return l_error
        EndIf
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function OrderItemsTag__m_doStartTag_0%(this%)
    Local jt_0%, l_e%, jt_1%
    Repeat
        If (jm_isEnabled_0(this) <> 0) Then
            If (jm_getCommand_0(this) <> 0) Then
                jm_put_2__hSS(jm_getPropertiesHashMap_0(this), OrderHistoryData__sget_STATUS(), OrderItemsTag__uget_status(this))
                If (jexc <> 0) Then
                    Exit
                EndIf
                If (jm_compareTo_1__hS(jm_getCommand_0(this), OrderHistoryData__sget_SETSTATUS()) = 0) Then
                    jm_print_1(jm_getOut_0(OrderItemsTag__uget_pageContext(this)), jr_strOf(jm_setOrderStatus_0(this)))
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                Else
                    Return TableTag__m_doStartTag_0(this)
                EndIf
            EndIf
        EndIf
        Return OrderItemsTag__uget_SKIP_BODY(this)
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_LicensingException))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        AbResponseHandler__s_sendJspTagLicensingRedirect_2__hUU(OrderItemsTag__uget_pageContext(this), l_e)
        If (jexc <> 0) Then
            Return 0
        EndIf
        Return OrderItemsTag__uget_SKIP_BODY(this)
    Else
        jt_1 = (jexc <> 0)
        If jt_1 Then
            jt_1 = (jr_catch(jcid_Exception))
        EndIf
        If jt_1 Then
            l_e = jexc
            jexc = 0
            AbResponseHandler__s_sendJspTagRedirect_2__hUU(OrderItemsTag__uget_pageContext(this), l_e)
            If (jexc <> 0) Then
                Return 0
            EndIf
            Return OrderItemsTag__uget_SKIP_BODY(this)
        EndIf
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_0359d97688bdb5be "setOrderStatus"
; jstr jls_80a6d9b4caa0887b "Failed to set Order status to: "
; jstr jls_b3f76f4b44336a2c "setOrderStatus()"

