; jpackage org.allbinary.business.user.commerce.shipping.modules
; jclass UpsShippingModule extends Object implements ShippingInterface
; jfield UpsShippingModule name description
Global UpsShippingModule__sinit% = 0
Function UpsShippingModule__clinit%()
    If (UpsShippingModule__sinit <> 0) Then
        Return 0
    EndIf
    UpsShippingModule__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function UpsShippingModule__initFields%(this%)
    UpsShippingModule__uset_name(this, jr_str(jls_0e60ac85bc39f1e2))
    If (jexc <> 0) Then
        Return 0
    EndIf
    UpsShippingModule__uset_description(this, jr_str(jls_ab800f583f6878b5))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function UpsShippingModule__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    UpsShippingModule__initFields(this)
    Return 0
    Return 0
End Function
Function UpsShippingModule__new_0%()
    Local this%
    UpsShippingModule__clinit()
    this = jnew(jcid_UpsShippingModule, jsize_UpsShippingModule)
    UpsShippingModule__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function UpsShippingModule__m_getCost_1__pO%(this%, p_order%)
    Local l_order%
    l_order = p_order
    Return Money__new_0()
    Return 0
    Return 0
End Function
Function UpsShippingModule__m_getDescription_0%(this%)
    Return UpsShippingModule__uget_description(this)
    Return 0
    Return 0
End Function
Function UpsShippingModule__m_getName_0%(this%)
    Return UpsShippingModule__uget_name(this)
    Return 0
    Return 0
End Function
; jstr jls_0e60ac85bc39f1e2 "UPS"
; jstr jls_ab800f583f6878b5 "Brown Mail"

