; jpackage admin.tags
; jclass PaymentGatewayTag extends TableTag
; jfield PaymentGatewayTag logUtil
Global PaymentGatewayTag__sinit% = 0
Function PaymentGatewayTag__clinit%()
    If (PaymentGatewayTag__sinit <> 0) Then
        Return 0
    EndIf
    PaymentGatewayTag__sinit = 1
    TableTag__clinit()
    Return 0
    Return 0
End Function
Function PaymentGatewayTag__initFields%(this%)
    PaymentGatewayTag__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function PaymentGatewayTag__init_0%(this%)
    TableTag__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    PaymentGatewayTag__initFields(this)
    jm_setTagHelperFactory_1__hO(this, PaymentGatewayHelperFactory__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setTagRequestHelperFactory_1__hO(this, PaymentGatewayHelperFactory__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function PaymentGatewayTag__new_0%()
    Local this%
    PaymentGatewayTag__clinit()
    this = jnew(jcid_PaymentGatewayTag, jsize_PaymentGatewayTag)
    PaymentGatewayTag__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function PaymentGatewayTag__m_process_0%(this%)
    Local l_anyType%, l_helperClass%, l_method%, l_result%, jt_0%, l_e%, jt_1%
    Repeat
        l_anyType = jm_getInstance_2__hUU(PaymentGatewayHelperFactory__new_0(), jm_getPropertiesHashMap_0(this), PaymentGatewayTag__uget_pageContext(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_helperClass = jr_classNameOf(l_anyType)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_method = jm_getMethod_2__hSN(l_helperClass, jgetf_PROCESS(PaymentGatewayTag__uget_commonStrings(this)), 0)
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
        jm_put_4__hSOSU(PaymentGatewayTag__uget_logUtil(this), jr_str(jls_96f65850264229de), this, jgetf_PROCESS(PaymentGatewayTag__uget_commonStrings(this)), l_e)
        If (jexc <> 0) Then
            Return 0
        EndIf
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
            If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLTAGSERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
                jm_put_4__hSOSU(PaymentGatewayTag__uget_logUtil(this), jgetf_EXCEPTION(PaymentGatewayTag__uget_commonStrings(this)), this, jgetf_PROCESS(PaymentGatewayTag__uget_commonStrings(this)), l_e)
                If (jexc <> 0) Then
                    Return 0
                EndIf
            EndIf
            jthrow(l_e)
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
Function PaymentGatewayTag__m_doStartTag_0%(this%)
    Local jt_0%, jt_1%, l_output%, jt_2%, l_e%
    Repeat
        If (jm_isEnabled_0(this) <> 0) Then
            jt_0 = (jm_compareTo_1__hS(jm_getCommand_0(this), GLOBALS2__sget_AUTHORIZEORDEREVALBODYONERROR()) = 0)
            If Not jt_0 Then
                jt_0 = (jm_compareTo_1__hS(jm_getCommand_0(this), GLOBALS2__sget_AUTHORIZEORDERANDEVALBODY()) = 0)
            EndIf
            jt_1 = jt_0
            If Not jt_1 Then
                jt_1 = (jm_compareTo_1__hS(jm_getCommand_0(this), GLOBALS2__sget_AUTHORIZEFORMEVALBODYONERROR()) = 0)
            EndIf
            If jt_1 Then
                l_output = jm_process_0(this)
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_print_1__hS(jm_getOut_0(PaymentGatewayTag__uget_pageContext(this)), jr_concat(l_output, jr_str(jls_9039450fb67fb805)))
                If (jexc <> 0) Then
                    Exit
                EndIf
                If (jm_compareTo_1__hS(jm_getCommand_0(this), GLOBALS2__sget_AUTHORIZEORDEREVALBODYONERROR()) = 0) Then
                    Return PaymentGatewayTag__uget_SKIP_BODY(this)
                Else
                    Return PaymentGatewayTag__uget_EVAL_BODY_INCLUDE(this)
                EndIf
            Else
                Return TableTag__m_doStartTag_0(this)
            EndIf
        EndIf
        Return PaymentGatewayTag__uget_SKIP_BODY(this)
        Exit
    Forever
    jt_2 = (jexc <> 0)
    If jt_2 Then
        jt_2 = (jr_catch(jcid_Exception))
    EndIf
    If jt_2 Then
        l_e = jexc
        jexc = 0
        AbResponseHandler__s_sendJspTagRedirect_2__hUU(PaymentGatewayTag__uget_pageContext(this), l_e)
        If (jexc <> 0) Then
            Return 0
        EndIf
        Return PaymentGatewayTag__uget_SKIP_BODY(this)
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_9039450fb67fb805 "<br />"
; jstr jls_96f65850264229de "LicensingException"

