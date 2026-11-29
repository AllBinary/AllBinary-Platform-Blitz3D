; jpackage admin.tags
; jclass PaymentTag extends TableTag
; jfield PaymentTag logUtil storeName propertiesHashMap
Global PaymentTag__sinit% = 0
Function PaymentTag__clinit%()
    If (PaymentTag__sinit <> 0) Then
        Return 0
    EndIf
    PaymentTag__sinit = 1
    TableTag__clinit()
    Return 0
    Return 0
End Function
Function PaymentTag__initFields%(this%)
    PaymentTag__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function PaymentTag__init_0%(this%)
    TableTag__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    PaymentTag__initFields(this)
    jm_setTagHelperFactory_1__hO(this, PaymentHelperFactory__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setTagRequestHelperFactory_1__hO(this, PaymentHelperFactory__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function PaymentTag__new_0%()
    Local this%
    PaymentTag__clinit()
    this = jnew(jcid_PaymentTag, jsize_PaymentTag)
    PaymentTag__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function PaymentTag__m_setStoreName_1__pS%(this%, p_value%)
    Local l_value%
    l_value = p_value
    PaymentTag__uset_storeName(this, l_value)
    Return 0
    Return 0
End Function
Function PaymentTag__m_select_0%(this%)
    Local l_anyType%, l_addressHelperClass%, l_method%, l_result%, jt_0%, l_e%, jt_1%, l_error%
    Repeat
        l_anyType = jm_getInstance_2__hUU(PaymentHelperFactory__new_0(), jm_getPropertiesHashMap_0(this), PaymentTag__uget_pageContext(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_addressHelperClass = jr_classNameOf(l_anyType)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_method = jm_getMethod_2__hSN(l_addressHelperClass, jr_str(jls_99938282f0407185), 0)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_result = jm_invoke_2__hON(l_method, l_anyType, 0)
        If (jexc <> 0) Then
            Exit
        EndIf
        Return l_result
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_LicensingException))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        jthrow(l_e)
        If (jexc <> 0) Then
            Return 0
        EndIf
    Else
        jt_1 = (jexc <> 0)
        If jt_1 Then
            jt_1 = (jr_catch(jcid_Exception))
        EndIf
        If jt_1 Then
            l_e = jexc
            jexc = 0
            l_error = jr_str(jls_16da93112760b3f0)
            If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLTAGSERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
                jm_put_4__hSOSU(PaymentTag__uget_logUtil(this), jgetf_EXCEPTION(PaymentTag__uget_commonStrings(this)), this, jr_str(jls_1689fbb26299da12), l_e)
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
Function PaymentTag__m_doStartTag_0%(this%)
    Local l_output%, jt_0%, l_e%, jt_1%
    Repeat
        If (jm_isEnabled_0(this) <> 0) Then
            PaymentTag__uset_propertiesHashMap(this, jm_createHashMap_0(StdUtil__s_getInstance_0()))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_put_2__hSS(PaymentTag__uget_propertiesHashMap(this), jgetf_NAME(StoreFrontData__s_getInstance_0()), PaymentTag__uget_storeName(this))
            If (jexc <> 0) Then
                Exit
            EndIf
            If (jm_getCommand_0(this) <> 0) Then
                If (jm_compareTo_1__hS(jm_getCommand_0(this), PaymentData__sget_SELECT()) = 0) Then
                    l_output = jm_select_0(this)
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                    If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_JSPTAGEXTRAOUTPUT(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
                        jm_print_1__hS(jm_getOut_0(PaymentTag__uget_pageContext(this)), jr_concat(l_output, jr_str(jls_9039450fb67fb805)))
                        If (jexc <> 0) Then
                            Exit
                        EndIf
                    EndIf
                    Return PaymentTag__uget_EVAL_BODY_INCLUDE(this)
                Else
                    Return TableTag__m_doStartTag_0(this)
                EndIf
            EndIf
        EndIf
        Return PaymentTag__uget_SKIP_BODY(this)
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_LicensingException))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        AbResponseHandler__s_sendJspTagLicensingRedirect_2__hUU(PaymentTag__uget_pageContext(this), l_e)
        If (jexc <> 0) Then
            Return 0
        EndIf
        Return PaymentTag__uget_SKIP_BODY(this)
    Else
        jt_1 = (jexc <> 0)
        If jt_1 Then
            jt_1 = (jr_catch(jcid_Exception))
        EndIf
        If jt_1 Then
            l_e = jexc
            jexc = 0
            AbResponseHandler__s_sendJspTagRedirect_2__hUU(PaymentTag__uget_pageContext(this), l_e)
            If (jexc <> 0) Then
                Return 0
            EndIf
            Return PaymentTag__uget_SKIP_BODY(this)
        EndIf
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_1689fbb26299da12 "selectPayment()"
; jstr jls_16da93112760b3f0 "Failed to select Payment"
; jstr jls_9039450fb67fb805 "<br />"
; jstr jls_99938282f0407185 "select"

