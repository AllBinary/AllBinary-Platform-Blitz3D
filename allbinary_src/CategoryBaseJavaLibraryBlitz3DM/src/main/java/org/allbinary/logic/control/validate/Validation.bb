; jpackage org.allbinary.logic.control.validate
; jclass Validation extends Object implements ValidationInterface
; jfield Validation commonStrings
Global Validation__sinit% = 0
Function Validation__clinit%()
    If (Validation__sinit <> 0) Then
        Return 0
    EndIf
    Validation__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function Validation__initFields%(this%)
    Validation__uset_commonStrings(this, CommonStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function Validation__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return Validation__initFields(this)
    Return 0
End Function
Function Validation__new_0%()
    Local this%
    Validation__clinit()
    this = jnew(jcid_Validation, jsize_Validation)
    Validation__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function Validation__m_isValid_0%(this%)
    jthrow(RuntimeException__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function Validation__m_toValidationInfoNode_1__pO%(this%, p_document%)
    Local l_document%
    l_document = p_document
    jthrow(RuntimeException__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function Validation__m_toValidationInfoDoc_0%(this%)
    jthrow(RuntimeException__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function Validation__m_validationInfo_0%(this%)
    jthrow(RuntimeException__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

