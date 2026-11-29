; jpackage views.admin.payment.gateways
; jclass SelectNewView extends PaymentGatewayViewAbstract
; jfield SelectNewView logUtil
Global SelectNewView__sinit% = 0
Function SelectNewView__clinit%()
    If (SelectNewView__sinit <> 0) Then
        Return 0
    EndIf
    SelectNewView__sinit = 1
    PaymentGatewayViewAbstract__clinit()
    Return 0
    Return 0
End Function
Function SelectNewView__initFields%(this%)
    SelectNewView__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function SelectNewView__init_1%(this%, p_transformInfoInterface%)
    Local l_transformInfoInterface%
    l_transformInfoInterface = p_transformInfoInterface
    PaymentGatewayViewAbstract__init_1(this, l_transformInfoInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    SelectNewView__initFields(this)
    Return 0
    Return 0
End Function
Function SelectNewView__new_1%(p_transformInfoInterface%)
    Local this%
    SelectNewView__clinit()
    this = jnew(jcid_SelectNewView, jsize_SelectNewView)
    SelectNewView__init_1(this, p_transformInfoInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function SelectNewView__m_view_0%(this%)
    Local l_paymentGatewayEntityInterface%, l_existingGateways%, l_allGatewaysLessExisting%
    Local jt_0%, l_e%
    Repeat
        l_paymentGatewayEntityInterface = PaymentGatewayEntityFactory__s_getInstance_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        l_existingGateways = jm_findPaymentTypeVectorByStore_1__hS(l_paymentGatewayEntityInterface, jm_getStoreName_0(jm_getPaymentGatewayPrimaryKey_0(this)))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_allGatewaysLessExisting = jm_difference_1__hO(BasicPaymentTypeUtil__s_getInstance_0(), l_existingGateways)
        If (jexc <> 0) Then
            Exit
        EndIf
        Return jm_view_0(PaymentGatewaysView__new_2(jm_getTransformInfoInterface_0(this), l_allGatewaysLessExisting))
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_VIEWERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_put_4__hSOSU(SelectNewView__uget_logUtil(this), jgetf_EXCEPTION(SelectNewView__uget_commonStrings(this)), this, jr_str(jls_1bda80f2be4d3658), l_e)
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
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
; jstr jls_1bda80f2be4d3658 "view"

