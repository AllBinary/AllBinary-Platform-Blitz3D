; jpackage admin.taghelpers
; jclass PaymentProcessHelper extends TagHelper
; jfield PaymentProcessHelper paymentProcessorComponent
Global PaymentProcessHelper__sinit% = 0
Function PaymentProcessHelper__clinit%()
    If (PaymentProcessHelper__sinit <> 0) Then
        Return 0
    EndIf
    PaymentProcessHelper__sinit = 1
    TagHelper__clinit()
    Return 0
    Return 0
End Function
Function PaymentProcessHelper__initFields%(this%)
    Return 0
    Return 0
End Function
Function PaymentProcessHelper__init_2%(this%, p_propertiesHashMap%, p_pageContext%)
    Local l_propertiesHashMap%, l_pageContext%, l_transformInfoInterface%
    l_propertiesHashMap = p_propertiesHashMap
    l_pageContext = p_pageContext
    TagHelper__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    PaymentProcessHelper__initFields(this)
    l_transformInfoInterface = TransformInfoHttpFactory__s_getInstance_2__hOO(l_propertiesHashMap, l_pageContext)
    If (jexc <> 0) Then
        Return 0
    EndIf
    PaymentProcessHelper__uset_paymentProcessorComponent(this, PaymentProcessorComponent__new_1(l_transformInfoInterface))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function PaymentProcessHelper__new_2%(p_propertiesHashMap%, p_pageContext%)
    Local this%
    PaymentProcessHelper__clinit()
    this = jnew(jcid_PaymentProcessHelper, jsize_PaymentProcessHelper)
    PaymentProcessHelper__init_2(this, p_propertiesHashMap, p_pageContext)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function PaymentProcessHelper__m_process_0%(this%)
    Return jm_view_0(PaymentProcessHelper__uget_paymentProcessorComponent(this))
    Return 0
    Return 0
End Function

