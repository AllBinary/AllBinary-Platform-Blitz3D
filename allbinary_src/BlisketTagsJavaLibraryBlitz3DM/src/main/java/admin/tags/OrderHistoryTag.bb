; jpackage admin.tags
; jclass OrderHistoryTag extends TableTag
; jfield OrderHistoryTag logUtil status
Global OrderHistoryTag__sinit% = 0
Function OrderHistoryTag__clinit%()
    If (OrderHistoryTag__sinit <> 0) Then
        Return 0
    EndIf
    OrderHistoryTag__sinit = 1
    TableTag__clinit()
    Return 0
    Return 0
End Function
Function OrderHistoryTag__initFields%(this%)
    OrderHistoryTag__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function OrderHistoryTag__init_0%(this%)
    TableTag__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    OrderHistoryTag__initFields(this)
    jm_setTagHelperFactory_1__hO(this, OrderHistoryHelperFactory__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setTagRequestHelperFactory_1__hO(this, OrderHistoryRequestHelperFactory__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function OrderHistoryTag__new_0%()
    Local this%
    OrderHistoryTag__clinit()
    this = jnew(jcid_OrderHistoryTag, jsize_OrderHistoryTag)
    OrderHistoryTag__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function OrderHistoryTag__m_setStatus_1__pS%(this%, p_value%)
    Local l_value%
    l_value = p_value
    OrderHistoryTag__uset_status(this, l_value)
    Return 0
    Return 0
End Function
Function OrderHistoryTag__m_setOrderStatus_0%(this%)
    Local l_request%, l_anyType%, l_helperClass%, l_method%, l_result%, jt_0%, l_methodParams%
    Local jt_1%, l_methodArgs%, jt_2%, l_e%, jt_3%, l_error%
    Repeat
        l_request = jm_getRequest_0(OrderHistoryTag__uget_pageContext(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_anyType = jm_getInstance_2__hUU(OrderHistoryRequestHelperFactory__new_0(), jm_getPropertiesHashMap_0(this), OrderHistoryTag__uget_pageContext(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        If (OrderHistoryTag__uget_status(this) = 0) Then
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
            jr_aput(jt_0, 0, jr_classNameOf(OrderHistoryTag__uget_status(this)))
            l_methodParams = jt_0
            If (jexc <> 0) Then
                Exit
            EndIf
            l_method = jm_getMethod_2__hSA(l_helperClass, jr_str(jls_0359d97688bdb5be), l_methodParams)
            If (jexc <> 0) Then
                Exit
            EndIf
            jt_1 = jr_newArray(1)
            jr_aput(jt_1, 0, OrderHistoryTag__uget_status(this))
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
            l_error = jr_str(jls_22ece6a15377c6ea)
            If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLTAGSERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
                jm_put_4__hSOSU(OrderHistoryTag__uget_logUtil(this), jgetf_EXCEPTION(OrderHistoryTag__uget_commonStrings(this)), this, jr_str(jls_b3f76f4b44336a2c), l_e)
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
Function OrderHistoryTag__m_doStartTag_0%(this%)
    Local jt_0%, l_e%, jt_1%
    Repeat
        If (jm_isEnabled_0(this) <> 0) Then
            If (jm_getCommand_0(this) <> 0) Then
                jm_put_2__hSS(jm_getPropertiesHashMap_0(this), OrderHistoryData__sget_STATUS(), OrderHistoryTag__uget_status(this))
                If (jexc <> 0) Then
                    Exit
                EndIf
                If (jm_compareTo_1__hS(jm_getCommand_0(this), OrderHistoryData__sget_SETSTATUS()) = 0) Then
                    jm_setOrderStatus_0(this)
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                Else
                    Return TableTag__m_doStartTag_0(this)
                EndIf
            EndIf
        EndIf
        Return OrderHistoryTag__uget_SKIP_BODY(this)
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_LicensingException))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        AbResponseHandler__s_sendJspTagLicensingRedirect_2__hUU(OrderHistoryTag__uget_pageContext(this), l_e)
        If (jexc <> 0) Then
            Return 0
        EndIf
        Return OrderHistoryTag__uget_SKIP_BODY(this)
    Else
        jt_1 = (jexc <> 0)
        If jt_1 Then
            jt_1 = (jr_catch(jcid_Exception))
        EndIf
        If jt_1 Then
            l_e = jexc
            jexc = 0
            AbResponseHandler__s_sendJspTagRedirect_2__hUU(OrderHistoryTag__uget_pageContext(this), l_e)
            If (jexc <> 0) Then
                Return 0
            EndIf
            Return OrderHistoryTag__uget_SKIP_BODY(this)
        EndIf
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_0359d97688bdb5be "setOrderStatus"
; jstr jls_22ece6a15377c6ea "Failed to set Order Status"
; jstr jls_b3f76f4b44336a2c "setOrderStatus()"

