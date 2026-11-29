; jpackage views.generic.address.billing
; jclass NewValidationView extends BillingAddressView implements ValidationComponentInterface
Global NewValidationView__sinit% = 0
Function NewValidationView__clinit%()
    If (NewValidationView__sinit <> 0) Then
        Return 0
    EndIf
    NewValidationView__sinit = 1
    BillingAddressView__clinit()
    Return 0
    Return 0
End Function
Function NewValidationView__initFields%(this%)
    Return 0
    Return 0
End Function
Function NewValidationView__init_1%(this%, p_transformInfoInterface%)
    Local l_transformInfoInterface%
    l_transformInfoInterface = p_transformInfoInterface
    BillingAddressView__init_1(this, l_transformInfoInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    NewValidationView__initFields(this)
    Return 0
    Return 0
End Function
Function NewValidationView__new_1%(p_transformInfoInterface%)
    Local this%
    NewValidationView__clinit()
    this = jnew(jcid_NewValidationView, jsize_NewValidationView)
    NewValidationView__init_1(this, p_transformInfoInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function NewValidationView__m_isValid_0%(this%)
    NewValidationView__uset_streetAddress(this, StreetAddress__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 1
    Return 0
    Return 0
End Function
Function NewValidationView__m_validationInfo_0%(this%)
    Return jr_str(jls_00500b8e03fdfe27)
    Return 0
    Return 0
End Function
Function NewValidationView__m_toValidationInfoDoc_0%(this%)
    Return 0
    Return 0
    Return 0
End Function
Function NewValidationView__m_toValidationInfoNode_1__pO%(this%, p_document%)
    Local l_document%
    l_document = p_document
    Return 0
    Return 0
    Return 0
End Function
Function NewValidationView__m_getTransformInfoInterface_0%(this%)
    Return BillingAddressView__m_getTransformInfoInterface_0(this)
    Return 0
    Return 0
End Function
; jstr jls_00500b8e03fdfe27 "Please contact the administrator."

