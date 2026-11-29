; jpackage org.allbinary.business.user.commerce.money.payment.types
; jclass BasicPaymentTypeUtil extends Object
; jfield BasicPaymentTypeUtil paymentTypeVector
Global BasicPaymentTypeUtil__sinit% = 0
Global BasicPaymentTypeUtil__sv_instance% = 0
Function BasicPaymentTypeUtil__sget_instance%()
    BasicPaymentTypeUtil__clinit()
    Return BasicPaymentTypeUtil__sv_instance
    Return 0
End Function
Function BasicPaymentTypeUtil__sset_instance%(v%)
    BasicPaymentTypeUtil__clinit()
    BasicPaymentTypeUtil__sv_instance = v
    Return v
    Return 0
End Function
Function BasicPaymentTypeUtil__clinit%()
    If (BasicPaymentTypeUtil__sinit <> 0) Then
        Return 0
    EndIf
    BasicPaymentTypeUtil__sinit = 1
    Object__clinit()
    BasicPaymentTypeUtil__sv_instance = BasicPaymentTypeUtil__new_0()
    Return 0
    Return 0
End Function
Function BasicPaymentTypeUtil__initFields%(this%)
    BasicPaymentTypeUtil__uset_paymentTypeVector(this, BasicArrayListD__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BasicPaymentTypeUtil__s_getInstance_0%()
    BasicPaymentTypeUtil__clinit()
    Return BasicPaymentTypeUtil__sget_instance()
    Return 0
    Return 0
End Function
Function BasicPaymentTypeUtil__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicPaymentTypeUtil__initFields(this)
    Return 0
    Return 0
End Function
Function BasicPaymentTypeUtil__new_0%()
    Local this%
    BasicPaymentTypeUtil__clinit()
    this = jnew(jcid_BasicPaymentTypeUtil, jsize_BasicPaymentTypeUtil)
    BasicPaymentTypeUtil__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function BasicPaymentTypeUtil__m_add_1__pO%(this%, p_paymentType%)
    Local l_paymentType%
    l_paymentType = p_paymentType
    jm_add_1__hO(BasicPaymentTypeUtil__uget_paymentTypeVector(this), l_paymentType)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BasicPaymentTypeUtil__m_get_1__pS%(this%, p_paymentTypeString%)
    Local l_paymentTypeString%, l_size%, l_i%, jfirst_N67760%, l_paymentType%
    l_paymentTypeString = p_paymentTypeString
    l_size = jm_size_0(BasicPaymentTypeUtil__uget_paymentTypeVector(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_i = 0
    jfirst_N67760 = 1
    Repeat
        If (Not jfirst_N67760) Then
            l_i = (l_i + 1)
        EndIf
        jfirst_N67760 = 0
        If (Not (l_i < l_size)) Then
            Exit
        EndIf
        l_paymentType = jm_get_1__hI(BasicPaymentTypeUtil__uget_paymentTypeVector(this), l_i)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_compareTo_1__hS(jm_getName_0(l_paymentType), l_paymentTypeString) = 0) Then
            Return l_paymentType
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    jthrow(Exception__new_1(jr_concat(jr_str(jls_fd79aeae757566bb), l_paymentTypeString)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BasicPaymentTypeUtil__m_isContain_1__pO%(this%, p_paymentType%)
    Local l_paymentType%
    l_paymentType = p_paymentType
    Return jm_contains_1__hO(BasicPaymentTypeUtil__uget_paymentTypeVector(this), l_paymentType)
    Return 0
    Return 0
End Function
Function BasicPaymentTypeUtil__m_difference_1__pO%(this%, p_a_PaymentTypeVector%)
    Local l_a_PaymentTypeVector%, l_diff%, l_size%, l_i%, jfirst_N68228%, l_paymentType%
    l_a_PaymentTypeVector = p_a_PaymentTypeVector
    l_diff = BasicArrayListD__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_size = jm_size_0(BasicPaymentTypeUtil__uget_paymentTypeVector(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_i = 0
    jfirst_N68228 = 1
    Repeat
        If (Not jfirst_N68228) Then
            l_i = (l_i + 1)
        EndIf
        jfirst_N68228 = 0
        If (Not (l_i < l_size)) Then
            Exit
        EndIf
        l_paymentType = jm_get_1__hI(BasicPaymentTypeUtil__uget_paymentTypeVector(this), l_i)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_contains_1__hO(l_a_PaymentTypeVector, l_paymentType) = 0) Then
            jm_add_1__hO(l_diff, l_paymentType)
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_diff
    Return 0
    Return 0
End Function
; jstr jls_fd79aeae757566bb "Unknown PaymentType: "

