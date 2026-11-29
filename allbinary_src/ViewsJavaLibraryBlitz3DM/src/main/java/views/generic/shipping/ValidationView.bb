; jpackage views.generic.shipping
; jclass ValidationView extends ShippingMethodsView implements ValidationComponentInterface
Global ValidationView__sinit% = 0
Function ValidationView__clinit%()
    If (ValidationView__sinit <> 0) Then
        Return 0
    EndIf
    ValidationView__sinit = 1
    ShippingMethodsView__clinit()
    Return 0
    Return 0
End Function
Function ValidationView__initFields%(this%)
    Return 0
    Return 0
End Function
Function ValidationView__init_1%(this%, p_transformInfoInterface%)
    Local l_transformInfoInterface%
    l_transformInfoInterface = p_transformInfoInterface
    ShippingMethodsView__init_1(this, l_transformInfoInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ValidationView__initFields(this)
    Return 0
    Return 0
End Function
Function ValidationView__new_1%(p_transformInfoInterface%)
    Local this%
    ValidationView__clinit()
    this = jnew(jcid_ValidationView, jsize_ValidationView)
    ValidationView__init_1(this, p_transformInfoInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ValidationView__m_isValid_0%(this%)
    Return 1
    Return 0
    Return 0
End Function
Function ValidationView__m_toValidationInfoDoc_0%(this%)
    Return 0
    Return 0
    Return 0
End Function
Function ValidationView__m_toValidationInfoNode_1__pO%(this%, p_document%)
    Local l_document%
    l_document = p_document
    Return 0
    Return 0
    Return 0
End Function
Function ValidationView__m_validationInfo_0%(this%)
    Return MESSAGES__sget_CONTACTADMIN()
    Return 0
    Return 0
End Function
Function ValidationView__m_getTransformInfoInterface_0%(this%)
    Return ShippingMethodsView__m_getTransformInfoInterface_0(this)
    Return 0
    Return 0
End Function

