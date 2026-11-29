; jpackage org.allbinary.business.user.commerce.money.payment.types
; jclass AuthorizationType extends Object
; jfield AuthorizationType name
Global AuthorizationType__sinit% = 0
Function AuthorizationType__clinit%()
    If (AuthorizationType__sinit <> 0) Then
        Return 0
    EndIf
    AuthorizationType__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function AuthorizationType__initFields%(this%)
    Return 0
    Return 0
End Function
Function AuthorizationType__init_1%(this%, p_name%)
    Local l_name%
    l_name = p_name
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    AuthorizationType__initFields(this)
    AuthorizationType__uset_name(this, l_name)
    Return 0
    Return 0
End Function
Function AuthorizationType__new_1%(p_name%)
    Local this%
    AuthorizationType__clinit()
    this = jnew(jcid_AuthorizationType, jsize_AuthorizationType)
    AuthorizationType__init_1(this, p_name)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function AuthorizationType__m_toString_0%(this%)
    Return AuthorizationType__uget_name(this)
    Return 0
    Return 0
End Function

