; jpackage org.allbinary.business.user.role
; jclass BasicUserRole extends Object implements Serializable
; jfield BasicUserRole m_int_RoleId role displayValue sessionTimeout sessionInactivityTimeout
Global BasicUserRole__sinit% = 0
Function BasicUserRole__clinit%()
    If (BasicUserRole__sinit <> 0) Then
        Return 0
    EndIf
    BasicUserRole__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function BasicUserRole__initFields%(this%)
    Return 0
    Return 0
End Function
Function BasicUserRole__init_4%(this%, p_aRole%, p_a_int_RoleId%, p_aSessionTimeout%, p_aSessionInactivityTimeout%)
    Local l_aRole%, l_a_int_RoleId%, l_aSessionTimeout%, l_aSessionInactivityTimeout%
    l_aRole = p_aRole
    l_a_int_RoleId = p_a_int_RoleId
    l_aSessionTimeout = p_aSessionTimeout
    l_aSessionInactivityTimeout = p_aSessionInactivityTimeout
    BasicUserRole__init_5(this, l_aRole, l_aRole, l_a_int_RoleId, l_aSessionTimeout, l_aSessionInactivityTimeout)
    Return 0
    Return 0
End Function
Function BasicUserRole__new_4%(p_aRole%, p_a_int_RoleId%, p_aSessionTimeout%, p_aSessionInactivityTimeout%)
    Local this%
    BasicUserRole__clinit()
    this = jnew(jcid_BasicUserRole, jsize_BasicUserRole)
    BasicUserRole__init_4(this, p_aRole, p_a_int_RoleId, p_aSessionTimeout, p_aSessionInactivityTimeout)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function BasicUserRole__init_5%(this%, p_aRole%, p_aDisplayValue%, p_a_int_RoleId%, p_aSessionTimeout%, p_aSessionInactivityTimeout%)
    Local l_aRole%, l_aDisplayValue%, l_a_int_RoleId%, l_aSessionTimeout%, l_aSessionInactivityTimeout%
    l_aRole = p_aRole
    l_aDisplayValue = p_aDisplayValue
    l_a_int_RoleId = p_a_int_RoleId
    l_aSessionTimeout = p_aSessionTimeout
    l_aSessionInactivityTimeout = p_aSessionInactivityTimeout
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicUserRole__initFields(this)
    BasicUserRole__uset_m_int_RoleId(this, l_a_int_RoleId)
    BasicUserRole__uset_role(this, l_aRole)
    BasicUserRole__uset_displayValue(this, l_aDisplayValue)
    BasicUserRole__uset_sessionTimeout(this, l_aSessionTimeout)
    BasicUserRole__uset_sessionInactivityTimeout(this, l_aSessionInactivityTimeout)
    jm_add_1__hO(jgetf_roleVector(BasicUserRoles__s_getInstance_0()), this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BasicUserRole__new_5%(p_aRole%, p_aDisplayValue%, p_a_int_RoleId%, p_aSessionTimeout%, p_aSessionInactivityTimeout%)
    Local this%
    BasicUserRole__clinit()
    this = jnew(jcid_BasicUserRole, jsize_BasicUserRole)
    BasicUserRole__init_5(this, p_aRole, p_aDisplayValue, p_a_int_RoleId, p_aSessionTimeout, p_aSessionInactivityTimeout)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function BasicUserRole__m_getRoleId_0%(this%)
    Return BasicUserRole__uget_m_int_RoleId(this)
    Return 0
    Return 0
End Function
Function BasicUserRole__m_getRole_0%(this%)
    Return BasicUserRole__uget_role(this)
    Return 0
    Return 0
End Function
Function BasicUserRole__m_getSessionTimeout_0%(this%)
    Return BasicUserRole__uget_sessionTimeout(this)
    Return 0
    Return 0
End Function
Function BasicUserRole__m_getSessionInactivityTimeout_0%(this%)
    Return BasicUserRole__uget_sessionInactivityTimeout(this)
    Return 0
    Return 0
End Function
Function BasicUserRole__m_equals_1__pO%(this%, p_basicUserRole%)
    Local l_basicUserRole%
    l_basicUserRole = p_basicUserRole
    If (jm_getRoleId_0(this) = jm_getRoleId_0(l_basicUserRole)) Then
        Return 1
    EndIf
    Return 0
    Return 0
    Return 0
End Function
Function BasicUserRole__m_toString_0%(this%)
    Return jm_getRole_0(this)
    Return 0
    Return 0
End Function

