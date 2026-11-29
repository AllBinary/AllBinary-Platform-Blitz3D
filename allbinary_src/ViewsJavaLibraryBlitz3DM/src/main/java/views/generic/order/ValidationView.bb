; jpackage views.generic.order
; jclass ValidationView extends OrderView implements ValidationComponentInterface
; jfield ValidationView logUtil
Global ValidationView__sinit% = 0
Function ValidationView__clinit%()
    If (ValidationView__sinit <> 0) Then
        Return 0
    EndIf
    ValidationView__sinit = 1
    OrderView__clinit()
    Return 0
    Return 0
End Function
Function ValidationView__initFields%(this%)
    ValidationView__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ValidationView__init_1%(this%, p_transformInfoInterface%)
    Local l_transformInfoInterface%
    l_transformInfoInterface = p_transformInfoInterface
    OrderView__init_1(this, l_transformInfoInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ValidationView__initFields(this)
    Return 0
    Return 0
End Function
Function ValidationView__new_1%(p_transformInfoInterface%)
    Local this%
    ValidationView__clinit()
    this = jnew(jcid_ValidationView, jsize_ValidationView)
    ValidationView__init_1(this, p_transformInfoInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ValidationView__m_isValid_0%(this%)
    Local l_valid%, jt_0%, l_orderItems%, jt_1%, jt_2%, l_e%
    Repeat
        l_valid = 1
        If (jm_isIdValid_0(ValidationView__uget_order(this)) = 0) Then
            Return 0
        Else
            ValidationView__uset_orderHistory(this, OrderHistoryFactory__s_getInstance_1__hS(jm_getId_0(ValidationView__uget_order(this))))
            If (jexc <> 0) Then
                Exit
            EndIf
            jt_0 = (ValidationView__uget_orderHistory(this) = 0)
            If Not jt_0 Then
                jt_0 = (jm_isValid_0(ValidationView__uget_orderHistory(this)) = 0)
            EndIf
            If jt_0 Then
                Return 0
            EndIf
            l_orderItems = OrderItemsEntity__new_0()
            If (jexc <> 0) Then
                Exit
            EndIf
            ValidationView__uset_basketReview(this, jm_getBasketReview_1__hS(l_orderItems, jm_getId_0(ValidationView__uget_order(this))))
            If (jexc <> 0) Then
                Exit
            EndIf
            jt_1 = (ValidationView__uget_basketReview(this) = 0)
            If Not jt_1 Then
                jt_1 = (jm_isValid_0(ValidationView__uget_basketReview(this)) = 0)
            EndIf
            If jt_1 Then
                Return 0
            EndIf
        EndIf
        Return l_valid
        Exit
    Forever
    jt_2 = (jexc <> 0)
    If jt_2 Then
        jt_2 = (jr_catch(jcid_Exception))
    EndIf
    If jt_2 Then
        l_e = jexc
        jexc = 0
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_VIEWERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_put_4__hSOSU(ValidationView__uget_logUtil(this), jr_str(jls_cf4fe4ac1f89af91), this, jgetf_IS_VALID(ValidationView__uget_commonStrings(this)), l_e)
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
Function ValidationView__m_validationInfo_0%(this%)
    Local l_stringBuffer%, jt_0%, l_orderItems%, jt_1%, l_e%
    Repeat
        l_stringBuffer = StringMaker__new_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_isIdValid_0(ValidationView__uget_order(this)) = 0) Then
            jm_append_1__hS(l_stringBuffer, jm_getIdValidationInfo_0(ValidationView__uget_order(this)))
            If (jexc <> 0) Then
                Exit
            EndIf
        Else
            ValidationView__uset_orderHistory(this, OrderHistoryFactory__s_getInstance_1__hS(jm_getId_0(ValidationView__uget_order(this))))
            If (jexc <> 0) Then
                Exit
            EndIf
            jt_0 = (ValidationView__uget_orderHistory(this) = 0)
            If Not jt_0 Then
                jt_0 = (jm_isValid_0(ValidationView__uget_orderHistory(this)) = 0)
            EndIf
            If jt_0 Then
                jm_append_1__hS(l_stringBuffer, jr_str(jls_e656a2920d702538))
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_append_1__hS(l_stringBuffer, jm_getId_0(ValidationView__uget_order(this)))
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_append_1__hS(l_stringBuffer, jr_str(jls_9039450fb67fb805))
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
            l_orderItems = OrderItemsEntity__new_0()
            If (jexc <> 0) Then
                Exit
            EndIf
            ValidationView__uset_basketReview(this, jm_getBasketReview_1__hS(l_orderItems, jm_getId_0(ValidationView__uget_order(this))))
            If (jexc <> 0) Then
                Exit
            EndIf
            If (ValidationView__uget_basketReview(this) = 0) Then
                jm_append_1__hS(l_stringBuffer, jr_str(jls_5e8334d63d87e758))
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_append_1__hS(l_stringBuffer, jm_getId_0(ValidationView__uget_order(this)))
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_append_1__hS(l_stringBuffer, jr_str(jls_9039450fb67fb805))
                If (jexc <> 0) Then
                    Exit
                EndIf
            ElseIf (jm_isValid_0(ValidationView__uget_basketReview(this)) = 0) Then
                jm_append_1__hS(l_stringBuffer, jr_str(jls_64f8dac07728eb81))
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_append_1__hS(l_stringBuffer, jm_getId_0(ValidationView__uget_order(this)))
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_append_1__hS(l_stringBuffer, jr_str(jls_9039450fb67fb805))
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
        EndIf
        Return jm_toString_0(l_stringBuffer)
        Exit
    Forever
    jt_1 = (jexc <> 0)
    If jt_1 Then
        jt_1 = (jr_catch(jcid_Exception))
    EndIf
    If jt_1 Then
        l_e = jexc
        jexc = 0
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_VIEWERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_put_4__hSOSU(ValidationView__uget_logUtil(this), jr_str(jls_9ecf65e27f9ebd5e), this, jr_str(jls_214e90bdefb51a26), l_e)
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        Return jr_str(jls_ecb5124b1671ae89)
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ValidationView__m_toValidationInfoDoc_0%(this%)
    Return 0
    Return 0
    Return 0
End Function
Function ValidationView__m_toValidationInfoNode_1__pO%(this%, p_document%)
    Local l_document%
    l_document = p_document
    Return 0
    Return 0
    Return 0
End Function
Function ValidationView__m_getTransformInfoInterface_0%(this%)
    Return OrderView__m_getTransformInfoInterface_0(this)
    Return 0
    Return 0
End Function
; jstr jls_214e90bdefb51a26 "validationInfo()"
; jstr jls_5e8334d63d87e758 "Order Items data error - does not exist for: "
; jstr jls_64f8dac07728eb81 "Order Items data error - not valid for: "
; jstr jls_9039450fb67fb805 "<br />"
; jstr jls_9ecf65e27f9ebd5e "Failed to generate validation error info"
; jstr jls_cf4fe4ac1f89af91 "Failed to validate form"
; jstr jls_e656a2920d702538 "Order History data error for: "
; jstr jls_ecb5124b1671ae89 "Error Validating Form"

