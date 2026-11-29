; jpackage org.allbinary.business.user.commerce.shipping.modules
; jclass BasicWeightShippingModule extends Object implements ShippingInterface
; jfield BasicWeightShippingModule commonStrings name description
Global BasicWeightShippingModule__sinit% = 0
Function BasicWeightShippingModule__clinit%()
    If (BasicWeightShippingModule__sinit <> 0) Then
        Return 0
    EndIf
    BasicWeightShippingModule__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function BasicWeightShippingModule__initFields%(this%)
    BasicWeightShippingModule__uset_commonStrings(this, CommonStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicWeightShippingModule__uset_name(this, jr_str(jls_d02a147b90fa441d))
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicWeightShippingModule__uset_description(this, jr_str(jls_4f4685b13562ddaf))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BasicWeightShippingModule__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicWeightShippingModule__initFields(this)
    Return 0
    Return 0
End Function
Function BasicWeightShippingModule__new_0%()
    Local this%
    BasicWeightShippingModule__clinit()
    this = jnew(jcid_BasicWeightShippingModule, jsize_BasicWeightShippingModule)
    BasicWeightShippingModule__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function BasicWeightShippingModule__m_getCost_1__pO%(this%, p_order%)
    Local l_order%, l_basket%, l_money%
    l_order = p_order
    l_basket = jm_getBasket_0(l_order)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_money = Money__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hS(l_money, jm_getTotalWeight_0(l_basket))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_multiply_1__hI(l_money, 1)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hS(l_money, jr_str(jls_5a61d5206ddfc3e9))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_money
    Return 0
    Return 0
End Function
Function BasicWeightShippingModule__m_getDescription_0%(this%)
    Return BasicWeightShippingModule__uget_description(this)
    Return 0
    Return 0
End Function
Function BasicWeightShippingModule__m_getName_0%(this%)
    Return BasicWeightShippingModule__uget_name(this)
    Return 0
    Return 0
End Function
; jstr jls_4f4685b13562ddaf "We will soon provide a variety of shipping methods."
; jstr jls_5a61d5206ddfc3e9 "3.50"
; jstr jls_d02a147b90fa441d "Basic Shipping (5 to 7 working days)"

