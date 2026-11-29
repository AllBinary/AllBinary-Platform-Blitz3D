; jpackage org.allbinary.business.user.commerce.shipping.modules
; jclass PickUpShippingModule extends Object implements ShippingInterface
; jfield PickUpShippingModule commonStrings name description
Global PickUpShippingModule__sinit% = 0
Function PickUpShippingModule__clinit%()
    If (PickUpShippingModule__sinit <> 0) Then
        Return 0
    EndIf
    PickUpShippingModule__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function PickUpShippingModule__initFields%(this%)
    PickUpShippingModule__uset_commonStrings(this, CommonStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    PickUpShippingModule__uset_name(this, jr_str(jls_c72a991b13e089ac))
    If (jexc <> 0) Then
        Return 0
    EndIf
    PickUpShippingModule__uset_description(this, jr_str(jls_b8d3e0c33e75938f))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function PickUpShippingModule__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    PickUpShippingModule__initFields(this)
    Return 0
    Return 0
End Function
Function PickUpShippingModule__new_0%()
    Local this%
    PickUpShippingModule__clinit()
    this = jnew(jcid_PickUpShippingModule, jsize_PickUpShippingModule)
    PickUpShippingModule__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function PickUpShippingModule__m_getCost_1__pO%(this%, p_order%)
    Local l_order%
    l_order = p_order
    Return Money__new_0()
    Return 0
    Return 0
End Function
Function PickUpShippingModule__m_getDescription_0%(this%)
    Return PickUpShippingModule__uget_description(this)
    Return 0
    Return 0
End Function
Function PickUpShippingModule__m_getName_0%(this%)
    Return PickUpShippingModule__uget_name(this)
    Return 0
    Return 0
End Function
; jstr jls_b8d3e0c33e75938f "This shipping method is for pickup orders only."
; jstr jls_c72a991b13e089ac "No Shipping (For Pickup Orders Only)"

