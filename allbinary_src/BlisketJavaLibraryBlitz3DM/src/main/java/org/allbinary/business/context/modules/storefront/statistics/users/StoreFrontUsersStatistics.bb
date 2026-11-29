; jpackage org.allbinary.business.context.modules.storefront.statistics.users
; jclass StoreFrontUsersStatistics extends Object implements StoreFrontUsersStatisticsInterface
; jfield StoreFrontUsersStatistics totalNumberOfUsers totalUsersByRoleHashMap
Global StoreFrontUsersStatistics__sinit% = 0
Function StoreFrontUsersStatistics__clinit%()
    If (StoreFrontUsersStatistics__sinit <> 0) Then
        Return 0
    EndIf
    StoreFrontUsersStatistics__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function StoreFrontUsersStatistics__initFields%(this%)
    Return 0
    Return 0
End Function
Function StoreFrontUsersStatistics__init_1%(this%, p_storeFrontInterface%)
    Local l_storeFrontInterface%, l_userEntityInterface%, l_userVector%, l_size%, l_index%, jfirst_N70029%
    Local l_userInterface%, l_nextUserRole%, l_currentNumberOfUsersForRole%
    l_storeFrontInterface = p_storeFrontInterface
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    StoreFrontUsersStatistics__initFields(this)
    StoreFrontUsersStatistics__uset_totalUsersByRoleHashMap(this, jm_createHashMap_0(StdUtil__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_userEntityInterface = UserEntityFactory__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_userVector = jm_getCustomers_0(l_userEntityInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    StoreFrontUsersStatistics__uset_totalNumberOfUsers(this, Long__new_1(jm_size_0(l_userVector)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_size = jm_size_0(l_userVector)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = 0
    jfirst_N70029 = 1
    Repeat
        If (Not jfirst_N70029) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N70029 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        l_userInterface = jm_get_1__hI(l_userVector, l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_nextUserRole = jm_getRole_0(l_userInterface)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_currentNumberOfUsersForRole = jm_getNewTotal_1__hO(this, l_nextUserRole)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_put_2__hOO(StoreFrontUsersStatistics__uget_totalUsersByRoleHashMap(this), l_nextUserRole, l_currentNumberOfUsersForRole)
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function StoreFrontUsersStatistics__new_1%(p_storeFrontInterface%)
    Local this%
    StoreFrontUsersStatistics__clinit()
    this = jnew(jcid_StoreFrontUsersStatistics, jsize_StoreFrontUsersStatistics)
    StoreFrontUsersStatistics__init_1(this, p_storeFrontInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function StoreFrontUsersStatistics__m_getNewTotal_1__pO%(this%, p_userRole%)
    Local l_userRole%, l_numberOfUsersForRoleLong%
    l_userRole = p_userRole
    l_numberOfUsersForRoleLong = jm_get_1__hO(StoreFrontUsersStatistics__uget_totalUsersByRoleHashMap(this), l_userRole)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_numberOfUsersForRoleLong = 0) Then
        l_numberOfUsersForRoleLong = Long__new_1(0)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return Long__new_1((jm_longValue_0(l_numberOfUsersForRoleLong) + 1))
    Return 0
    Return 0
End Function
Function StoreFrontUsersStatistics__m_getNumberOfUsers_0%(this%)
    Return StoreFrontUsersStatistics__uget_totalNumberOfUsers(this)
    Return 0
    Return 0
End Function
Function StoreFrontUsersStatistics__m_getNumberOfUsersByRole_1__pS%(this%, p_role%)
    Local l_role%, l_totalForRole%
    l_role = p_role
    l_totalForRole = jm_get_1__hS(StoreFrontUsersStatistics__uget_totalUsersByRoleHashMap(this), l_role)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_totalForRole
    Return 0
    Return 0
End Function
Function StoreFrontUsersStatistics__m_toHashMap_0%(this%)
    Local l_hashMap%, l_setOfUserRoles%, l_nextUserRole%, l_userRoleArray%, l_size%, l_index%
    Local jfirst_N71049%, l_totalForRole%
    l_hashMap = jm_createHashMap_0(StdUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_hashMap, jgetf_NUMBEROFUSERS(StoreFrontUsersStatisticsData__s_getInstance_0()), jm_toString_0(jm_getNumberOfUsers_0(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_setOfUserRoles = jm_keySet_0(StoreFrontUsersStatistics__uget_totalUsersByRoleHashMap(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_nextUserRole = 0
    l_userRoleArray = jm_toArray_0(l_setOfUserRoles)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_size = jr_alen(l_userRoleArray)
    l_index = 0
    jfirst_N71049 = 1
    Repeat
        If (Not jfirst_N71049) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N71049 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        l_nextUserRole = jr_aget(l_userRoleArray, l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_totalForRole = jm_get_1__hO(StoreFrontUsersStatistics__uget_totalUsersByRoleHashMap(this), l_nextUserRole)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_put_2__hSS(l_hashMap, jm_toString_0(l_nextUserRole), jm_toString_0(l_totalForRole))
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_hashMap
    Return 0
    Return 0
End Function
Function StoreFrontUsersStatistics__m_toVector_0%(this%)
    Return 0
    Return 0
    Return 0
End Function
Function StoreFrontUsersStatistics__m_getKey_0%(this%)
    Return 0
    Return 0
    Return 0
End Function

