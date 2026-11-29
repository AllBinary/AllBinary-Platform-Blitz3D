; jpackage org.allbinary.business.user.role
; jclass StoreRoleFactory extends Object
; jfield StoreRoleFactory roles subscriberRoles wholesaleRoles
Global StoreRoleFactory__sinit% = 0
Global StoreRoleFactory__sv_instance% = 0
Function StoreRoleFactory__sget_instance%()
    StoreRoleFactory__clinit()
    Return StoreRoleFactory__sv_instance
    Return 0
End Function
Function StoreRoleFactory__sset_instance%(v%)
    StoreRoleFactory__clinit()
    StoreRoleFactory__sv_instance = v
    Return v
    Return 0
End Function
Function StoreRoleFactory__clinit%()
    If (StoreRoleFactory__sinit <> 0) Then
        Return 0
    EndIf
    StoreRoleFactory__sinit = 1
    Object__clinit()
    StoreRoleFactory__sv_instance = StoreRoleFactory__new_0()
    Return 0
    Return 0
End Function
Function StoreRoleFactory__initFields%(this%)
    StoreRoleFactory__uset_roles(this, BasicArrayListD__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    StoreRoleFactory__uset_subscriberRoles(this, BasicArrayListD__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    StoreRoleFactory__uset_wholesaleRoles(this, BasicArrayListD__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function StoreRoleFactory__s_getInstance_0%()
    StoreRoleFactory__clinit()
    Return StoreRoleFactory__sget_instance()
    Return 0
    Return 0
End Function
Function StoreRoleFactory__init_0%(this%)
    Local l_basicUserRoleFactory%
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    StoreRoleFactory__initFields(this)
    l_basicUserRoleFactory = BasicUserRoleFactory__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hU(StoreRoleFactory__uget_roles(this), jgetf_CUSTOMER(l_basicUserRoleFactory))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hU(StoreRoleFactory__uget_roles(this), jgetf_SUBSCRIBERCUSTOMER(l_basicUserRoleFactory))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hU(StoreRoleFactory__uget_roles(this), jgetf_WHOLESALECUSTOMER(l_basicUserRoleFactory))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hU(StoreRoleFactory__uget_subscriberRoles(this), jgetf_SUBSCRIBERCUSTOMER(l_basicUserRoleFactory))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hU(StoreRoleFactory__uget_wholesaleRoles(this), jgetf_WHOLESALECUSTOMER(l_basicUserRoleFactory))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function StoreRoleFactory__new_0%()
    Local this%
    StoreRoleFactory__clinit()
    this = jnew(jcid_StoreRoleFactory, jsize_StoreRoleFactory)
    StoreRoleFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function StoreRoleFactory__m_getRoles_0%(this%)
    Return StoreRoleFactory__uget_roles(this)
    Return 0
    Return 0
End Function
Function StoreRoleFactory__m_getSubscriberRoles_0%(this%)
    Return StoreRoleFactory__uget_subscriberRoles(this)
    Return 0
    Return 0
End Function
Function StoreRoleFactory__m_getWholesaleRoles_0%(this%)
    Return StoreRoleFactory__uget_wholesaleRoles(this)
    Return 0
    Return 0
End Function

