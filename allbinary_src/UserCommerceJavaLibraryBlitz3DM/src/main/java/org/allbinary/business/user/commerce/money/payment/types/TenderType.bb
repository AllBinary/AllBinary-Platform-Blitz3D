; jpackage org.allbinary.business.user.commerce.money.payment.types
; jclass TenderType extends Object
; jfield TenderType name
Global TenderType__sinit% = 0
Function TenderType__clinit%()
    If (TenderType__sinit <> 0) Then
        Return 0
    EndIf
    TenderType__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function TenderType__initFields%(this%)
    Return 0
    Return 0
End Function
Function TenderType__init_1%(this%, p_name%)
    Local l_name%
    l_name = p_name
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    TenderType__initFields(this)
    TenderType__uset_name(this, l_name)
    Return 0
    Return 0
End Function
Function TenderType__new_1%(p_name%)
    Local this%
    TenderType__clinit()
    this = jnew(jcid_TenderType, jsize_TenderType)
    TenderType__init_1(this, p_name)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function TenderType__m_isEqual_1__pO%(this%, p_tenderType%)
    Local l_tenderType%
    l_tenderType = p_tenderType
    If (jm_compareTo_1__hS(jm_toString_0(this), jm_toString_0(l_tenderType)) = 0) Then
        Return 1
    Else
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function TenderType__m_toString_0%(this%)
    Return TenderType__uget_name(this)
    Return 0
    Return 0
End Function

