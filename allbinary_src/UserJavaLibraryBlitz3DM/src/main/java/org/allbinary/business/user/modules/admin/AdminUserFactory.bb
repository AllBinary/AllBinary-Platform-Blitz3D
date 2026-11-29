; jpackage org.allbinary.business.user.modules.admin
; jclass AdminUserFactory extends Object implements UserFactoryInterface
Global AdminUserFactory__sinit% = 0
Function AdminUserFactory__clinit%()
    If (AdminUserFactory__sinit <> 0) Then
        Return 0
    EndIf
    AdminUserFactory__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function AdminUserFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function AdminUserFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    AdminUserFactory__initFields(this)
    Return 0
    Return 0
End Function
Function AdminUserFactory__new_0%()
    Local this%
    AdminUserFactory__clinit()
    this = jnew(jcid_AdminUserFactory, jsize_AdminUserFactory)
    AdminUserFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function AdminUserFactory__m_getInstance_0%(this%)
    Return AdminUser__new_0()
    Return 0
    Return 0
End Function
Function AdminUserFactory__m_getInstance_1__pO%(this%, p_hashMap%)
    Local l_hashMap%
    l_hashMap = p_hashMap
    Return AdminUser__new_1(l_hashMap)
    Return 0
    Return 0
End Function

