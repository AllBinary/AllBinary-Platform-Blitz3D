; jpackage org.allbinary.business.user.commerce.money.payment.types
; jclass TenderTypeFactory extends Object
; jfield TenderTypeFactory CREDITCARD CHECK ACH
Global TenderTypeFactory__sinit% = 0
Global TenderTypeFactory__sv_instance% = 0
Function TenderTypeFactory__sget_instance%()
    TenderTypeFactory__clinit()
    Return TenderTypeFactory__sv_instance
    Return 0
End Function
Function TenderTypeFactory__sset_instance%(v%)
    TenderTypeFactory__clinit()
    TenderTypeFactory__sv_instance = v
    Return v
    Return 0
End Function
Function TenderTypeFactory__clinit%()
    If (TenderTypeFactory__sinit <> 0) Then
        Return 0
    EndIf
    TenderTypeFactory__sinit = 1
    Object__clinit()
    TenderTypeFactory__sv_instance = TenderTypeFactory__new_0()
    Return 0
    Return 0
End Function
Function TenderTypeFactory__initFields%(this%)
    TenderTypeFactory__uset_CREDITCARD(this, TenderType__new_1(jr_str(jls_73a61696f100b385)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    TenderTypeFactory__uset_CHECK(this, TenderType__new_1(jr_str(jls_060bf2d587991d8f)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    TenderTypeFactory__uset_ACH(this, TenderType__new_1(jr_str(jls_5498b6b754427b23)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function TenderTypeFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return TenderTypeFactory__initFields(this)
    Return 0
End Function
Function TenderTypeFactory__new_0%()
    Local this%
    TenderTypeFactory__clinit()
    this = jnew(jcid_TenderTypeFactory, jsize_TenderTypeFactory)
    TenderTypeFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function TenderTypeFactory__s_getInstance_0%()
    TenderTypeFactory__clinit()
    Return TenderTypeFactory__sget_instance()
    Return 0
    Return 0
End Function
; jstr jls_060bf2d587991d8f "Check"
; jstr jls_5498b6b754427b23 "Ach"
; jstr jls_73a61696f100b385 "Credit Card"

