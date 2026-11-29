; jpackage org.allbinary.business.user.commerce.shipping.modules
; jclass UspsShippingModule extends Object implements ShippingInterface
; jfield UspsShippingModule name description
Global UspsShippingModule__sinit% = 0
Function UspsShippingModule__clinit%()
    If (UspsShippingModule__sinit <> 0) Then
        Return 0
    EndIf
    UspsShippingModule__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function UspsShippingModule__initFields%(this%)
    UspsShippingModule__uset_name(this, jr_str(jls_75cb0ec04419956c))
    If (jexc <> 0) Then
        Return 0
    EndIf
    UspsShippingModule__uset_description(this, jr_str(jls_a529b6bb7cd14b73))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function UspsShippingModule__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    UspsShippingModule__initFields(this)
    Return 0
    Return 0
End Function
Function UspsShippingModule__new_0%()
    Local this%
    UspsShippingModule__clinit()
    this = jnew(jcid_UspsShippingModule, jsize_UspsShippingModule)
    UspsShippingModule__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function UspsShippingModule__m_getCost_1__pO%(this%, p_order%)
    Local l_order%
    l_order = p_order
    Return Money__new_0()
    Return 0
    Return 0
End Function
Function UspsShippingModule__m_getDescription_0%(this%)
    Return UspsShippingModule__uget_description(this)
    Return 0
    Return 0
End Function
Function UspsShippingModule__m_getName_0%(this%)
    Return UspsShippingModule__uget_name(this)
    Return 0
    Return 0
End Function
; jstr jls_75cb0ec04419956c "USPS"
; jstr jls_a529b6bb7cd14b73 "Snail Mail"

