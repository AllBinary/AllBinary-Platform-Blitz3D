; jpackage org.allbinary.business.user.role
; jclass UserRole extends Object implements Serializable
; jfield UserRole basicUserRole userFactoryInterface
Global UserRole__sinit% = 0
Function UserRole__clinit%()
    If (UserRole__sinit <> 0) Then
        Return 0
    EndIf
    UserRole__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function UserRole__initFields%(this%)
    Return 0
    Return 0
End Function
Function UserRole__init_2%(this%, p_aBasicUserRole%, p_aUserFactoryInterface%)
    Local l_aBasicUserRole%, l_aUserFactoryInterface%
    l_aBasicUserRole = p_aBasicUserRole
    l_aUserFactoryInterface = p_aUserFactoryInterface
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    UserRole__initFields(this)
    UserRole__uset_basicUserRole(this, l_aBasicUserRole)
    UserRole__uset_userFactoryInterface(this, l_aUserFactoryInterface)
    Return 0
    Return 0
End Function
Function UserRole__new_2%(p_aBasicUserRole%, p_aUserFactoryInterface%)
    Local this%
    UserRole__clinit()
    this = jnew(jcid_UserRole, jsize_UserRole)
    UserRole__init_2(this, p_aBasicUserRole, p_aUserFactoryInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function UserRole__m_toString_0%(this%)
    Return jm_toString_0(UserRole__uget_basicUserRole(this))
    Return 0
    Return 0
End Function
Function UserRole__m_getBasicUserRole_0%(this%)
    Return UserRole__uget_basicUserRole(this)
    Return 0
    Return 0
End Function
Function UserRole__m_getUserFactory_0%(this%)
    Return UserRole__uget_userFactoryInterface(this)
    Return 0
    Return 0
End Function
Function UserRole__m_getSessionTimeout_0%(this%)
    Return jm_getSessionTimeout_0(UserRole__uget_basicUserRole(this))
    Return 0
    Return 0
End Function
Function UserRole__m_getSessionInactivityTimeout_0%(this%)
    Return jm_getSessionInactivityTimeout_0(UserRole__uget_basicUserRole(this))
    Return 0
    Return 0
End Function

