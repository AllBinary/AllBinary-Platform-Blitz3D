; jpackage views.generic.inventory
; jclass AutoValidationInventoryView extends InventoryView implements ValidationComponentInterface
Global AutoValidationInventoryView__sinit% = 0
Function AutoValidationInventoryView__clinit%()
    If (AutoValidationInventoryView__sinit <> 0) Then
        Return 0
    EndIf
    AutoValidationInventoryView__sinit = 1
    InventoryView__clinit()
    Return 0
    Return 0
End Function
Function AutoValidationInventoryView__initFields%(this%)
    Return 0
    Return 0
End Function
Function AutoValidationInventoryView__init_1%(this%, p_transformInfoInterface%)
    Local l_transformInfoInterface%
    l_transformInfoInterface = p_transformInfoInterface
    InventoryView__init_1(this, l_transformInfoInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    AutoValidationInventoryView__initFields(this)
    Return 0
    Return 0
End Function
Function AutoValidationInventoryView__new_1%(p_transformInfoInterface%)
    Local this%
    AutoValidationInventoryView__clinit()
    this = jnew(jcid_AutoValidationInventoryView, jsize_AutoValidationInventoryView)
    AutoValidationInventoryView__init_1(this, p_transformInfoInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function AutoValidationInventoryView__m_isValid_0%(this%)
    Return 1
    Return 0
    Return 0
End Function
Function AutoValidationInventoryView__m_toValidationInfoDoc_0%(this%)
    Return 0
    Return 0
    Return 0
End Function
Function AutoValidationInventoryView__m_toValidationInfoNode_1__pO%(this%, p_document%)
    Local l_document%
    l_document = p_document
    Return 0
    Return 0
    Return 0
End Function
Function AutoValidationInventoryView__m_validationInfo_0%(this%)
    Return 0
    Return 0
    Return 0
End Function
Function AutoValidationInventoryView__m_getTransformInfoInterface_0%(this%)
    Return InventoryView__m_getTransformInfoInterface_0(this)
    Return 0
    Return 0
End Function

