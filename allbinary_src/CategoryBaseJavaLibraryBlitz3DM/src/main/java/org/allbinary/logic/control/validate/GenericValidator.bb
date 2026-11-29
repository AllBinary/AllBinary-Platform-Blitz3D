; jpackage org.allbinary.logic.control.validate
; jclass GenericValidator extends ValidatorBase
Global GenericValidator__sinit% = 0
Function GenericValidator__clinit%()
    If (GenericValidator__sinit <> 0) Then
        Return 0
    EndIf
    GenericValidator__sinit = 1
    ValidatorBase__clinit()
    Return 0
    Return 0
End Function
Function GenericValidator__initFields%(this%)
    Return 0
    Return 0
End Function
Function GenericValidator__init_0%(this%)
    ValidatorBase__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    GenericValidator__initFields(this)
    Return 0
    Return 0
End Function
Function GenericValidator__new_0%()
    Local this%
    GenericValidator__clinit()
    this = jnew(jcid_GenericValidator, jsize_GenericValidator)
    GenericValidator__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function GenericValidator__m_toValidationInfoDoc_0%(this%)
    Return 0
    Return 0
    Return 0
End Function
Function GenericValidator__m_toValidationInfoNode_1__pO%(this%, p_document%)
    Local l_document%
    l_document = p_document
    Return 0
    Return 0
    Return 0
End Function

