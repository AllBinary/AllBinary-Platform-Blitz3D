; jpackage org.allbinary.business.user.commerce.shipping.modules
; jclass NoShippingModule extends Object implements ShippingInterface
; jfield NoShippingModule commonStrings name description
Global NoShippingModule__sinit% = 0
Function NoShippingModule__clinit%()
    If (NoShippingModule__sinit <> 0) Then
        Return 0
    EndIf
    NoShippingModule__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function NoShippingModule__initFields%(this%)
    NoShippingModule__uset_commonStrings(this, CommonStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    NoShippingModule__uset_name(this, jr_str(jls_b0fd4ce19f8b17f9))
    If (jexc <> 0) Then
        Return 0
    EndIf
    NoShippingModule__uset_description(this, jr_str(jls_8cd46c0722148857))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function NoShippingModule__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    NoShippingModule__initFields(this)
    Return 0
    Return 0
End Function
Function NoShippingModule__new_0%()
    Local this%
    NoShippingModule__clinit()
    this = jnew(jcid_NoShippingModule, jsize_NoShippingModule)
    NoShippingModule__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function NoShippingModule__m_getCost_1__pO%(this%, p_order%)
    Local l_order%
    l_order = p_order
    Return Money__new_0()
    Return 0
    Return 0
End Function
Function NoShippingModule__m_getDescription_0%(this%)
    Return NoShippingModule__uget_description(this)
    Return 0
    Return 0
End Function
Function NoShippingModule__m_getName_0%(this%)
    Return NoShippingModule__uget_name(this)
    Return 0
    Return 0
End Function
; jstr jls_8cd46c0722148857 "This shipping method is for items that are not shipped."
; jstr jls_b0fd4ce19f8b17f9 "No Shipping"

