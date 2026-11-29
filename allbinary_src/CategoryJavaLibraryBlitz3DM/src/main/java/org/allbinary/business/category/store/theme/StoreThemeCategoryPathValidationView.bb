; jpackage org.allbinary.business.category.store.theme
; jclass StoreThemeCategoryPathValidationView extends StoreThemeCategoryPathView implements ValidationInterface
Global StoreThemeCategoryPathValidationView__sinit% = 0
Function StoreThemeCategoryPathValidationView__clinit%()
    If (StoreThemeCategoryPathValidationView__sinit <> 0) Then
        Return 0
    EndIf
    StoreThemeCategoryPathValidationView__sinit = 1
    StoreThemeCategoryPathView__clinit()
    Return 0
    Return 0
End Function
Function StoreThemeCategoryPathValidationView__initFields%(this%)
    Return 0
    Return 0
End Function
Function StoreThemeCategoryPathValidationView__init_1%(this%, p_categoryInterface%)
    Local l_categoryInterface%
    l_categoryInterface = p_categoryInterface
    StoreThemeCategoryPathView__init_1(this, l_categoryInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    StoreThemeCategoryPathValidationView__initFields(this)
    Return 0
    Return 0
End Function
Function StoreThemeCategoryPathValidationView__new_1%(p_categoryInterface%)
    Local this%
    StoreThemeCategoryPathValidationView__clinit()
    this = jnew(jcid_StoreThemeCategoryPathValidationView, jsize_StoreThemeCategoryPathValidationView)
    StoreThemeCategoryPathValidationView__init_1(this, p_categoryInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function StoreThemeCategoryPathValidationView__m_isValid_0%(this%)
    Return 1
    Return 0
    Return 0
End Function
Function StoreThemeCategoryPathValidationView__m_toValidationInfoDoc_0%(this%)
    Return 0
    Return 0
    Return 0
End Function
Function StoreThemeCategoryPathValidationView__m_toValidationInfoNode_1__pO%(this%, p_document%)
    Local l_document%
    l_document = p_document
    Return 0
    Return 0
    Return 0
End Function
Function StoreThemeCategoryPathValidationView__m_validationInfo_0%(this%)
    Return jr_str(jls_902b0d55fddef6f8)
    Return 0
    Return 0
End Function
; jstr jls_902b0d55fddef6f8 "Error"

