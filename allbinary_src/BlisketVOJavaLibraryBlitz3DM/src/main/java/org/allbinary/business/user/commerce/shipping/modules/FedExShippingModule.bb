; jpackage org.allbinary.business.user.commerce.shipping.modules
; jclass FedExShippingModule extends Object implements ShippingInterface
; jfield FedExShippingModule name description
Global FedExShippingModule__sinit% = 0
Function FedExShippingModule__clinit%()
    If (FedExShippingModule__sinit <> 0) Then
        Return 0
    EndIf
    FedExShippingModule__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function FedExShippingModule__initFields%(this%)
    FedExShippingModule__uset_name(this, jr_str(jls_f2d4a36f60a5f4df))
    If (jexc <> 0) Then
        Return 0
    EndIf
    FedExShippingModule__uset_description(this, jr_str(jls_154263a6c449bcf0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function FedExShippingModule__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    FedExShippingModule__initFields(this)
    Return 0
    Return 0
End Function
Function FedExShippingModule__new_0%()
    Local this%
    FedExShippingModule__clinit()
    this = jnew(jcid_FedExShippingModule, jsize_FedExShippingModule)
    FedExShippingModule__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function FedExShippingModule__m_getCost_1__pO%(this%, p_order%)
    Local l_order%
    l_order = p_order
    Return Money__new_0()
    Return 0
    Return 0
End Function
Function FedExShippingModule__m_getDescription_0%(this%)
    Return FedExShippingModule__uget_description(this)
    Return 0
    Return 0
End Function
Function FedExShippingModule__m_getName_0%(this%)
    Return FedExShippingModule__uget_name(this)
    Return 0
    Return 0
End Function
; jstr jls_154263a6c449bcf0 "Fast Mail"
; jstr jls_f2d4a36f60a5f4df "FedEx"

