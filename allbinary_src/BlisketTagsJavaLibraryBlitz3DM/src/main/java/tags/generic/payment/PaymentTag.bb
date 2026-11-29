; jpackage tags.generic.payment
; jclass PaymentTag extends StoreValidationTransformTag
Global PaymentTag__sinit% = 0
Function PaymentTag__clinit%()
    If (PaymentTag__sinit <> 0) Then
        Return 0
    EndIf
    PaymentTag__sinit = 1
    StoreValidationTransformTag__clinit()
    Return 0
    Return 0
End Function
Function PaymentTag__initFields%(this%)
    Return 0
    Return 0
End Function
Function PaymentTag__init_0%(this%)
    StoreValidationTransformTag__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    PaymentTag__initFields(this)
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
Function PaymentTag__m_doStartTag_0%(this%)
    Local jt_0%, jt_1%, jt_2%, l_e%, jt_3%
    Repeat
        jm_setName_1__hS(this, jr_str(jls_78348aebaf083896))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_setObjectFile_1__hS(this, jr_str(jls_b9feb4fc07d2e497))
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_getCommand_0(this) <> 0) Then
            jt_0 = (jm_compareTo_1__hS(jm_getCommand_0(this), PaymentData__sget_VIEW()) = 0)
            If Not jt_0 Then
                jt_0 = (jm_compareTo_1__hS(jm_getCommand_0(this), PaymentData__sget_CHANGE()) = 0)
            EndIf
            jt_1 = jt_0
            If Not jt_1 Then
                jt_1 = (jm_compareTo_1__hS(jm_getCommand_0(this), PaymentData__sget_ADDNEW()) = 0)
            EndIf
            If jt_1 Then
            ElseIf (jm_compareTo_1__hS(jm_getCommand_0(this), jgetf_INSERT(PaymentTag__uget_commonStrings(this))) = 0) Then
            ElseIf (jm_compareTo_1__hS(jm_getCommand_0(this), jgetf_DELETE(PaymentTag__uget_commonStrings(this))) = 0) Then
                Return PaymentTag__uget_EVAL_BODY_INCLUDE(this)
            ElseIf (jm_compareTo_1__hS(jm_getCommand_0(this), PaymentData__sget_SELECT()) = 0) Then
                Return PaymentTag__uget_EVAL_BODY_INCLUDE(this)
            Else
                jthrow(Exception__new_1(jr_concat(jr_str(jls_1249c38411b28ec9), jr_strOf(jm_getCommand_0(this)))))
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
            Return StoreValidationTransformTag__m_doStartTag_0(this)
        EndIf
        jthrow(Exception__new_1(jr_str(jls_9dc8fcc0780ca77c)))
        If (jexc <> 0) Then
            Exit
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
        AbResponseHandler__s_sendJspTagLicensingRedirect_2__hUU(PaymentTag__uget_pageContext(this), l_e)
        If (jexc <> 0) Then
            Return 0
        EndIf
        Return PaymentTag__uget_SKIP_BODY(this)
    Else
        jt_3 = (jexc <> 0)
        If jt_3 Then
            jt_3 = (jr_catch(jcid_Exception))
        EndIf
        If jt_3 Then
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
; jstr jls_1249c38411b28ec9 "No Such View Command: "
; jstr jls_78348aebaf083896 "Basic Payment View"
; jstr jls_9dc8fcc0780ca77c "Command Null"
; jstr jls_b9feb4fc07d2e497 "views.generic.payment.ValidationView"

