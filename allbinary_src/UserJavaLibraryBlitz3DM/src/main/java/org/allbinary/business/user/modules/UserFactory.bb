; jpackage org.allbinary.business.user.modules
; jclass UserFactory extends Object implements UserFactoryInterface
Global UserFactory__sinit% = 0
Function UserFactory__clinit%()
    If (UserFactory__sinit <> 0) Then
        Return 0
    EndIf
    UserFactory__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function UserFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function UserFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    UserFactory__initFields(this)
    Return 0
    Return 0
End Function
Function UserFactory__new_0%()
    Local this%
    UserFactory__clinit()
    this = jnew(jcid_UserFactory, jsize_UserFactory)
    UserFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function UserFactory__m_getInstance_1__pO%(this%, p_hashMap%)
    Local l_hashMap%
    l_hashMap = p_hashMap
    Return User__new_1(l_hashMap)
    Return 0
    Return 0
End Function

