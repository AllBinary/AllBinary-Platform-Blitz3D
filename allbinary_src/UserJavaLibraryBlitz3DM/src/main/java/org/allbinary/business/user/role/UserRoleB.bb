; jpackage org.allbinary.business.user.role
; jclass UserRoleB extends UserRole
Global UserRoleB__sinit% = 0
Global UserRoleB__sv_roleVector% = 0
Function UserRoleB__sget_roleVector%()
    UserRoleB__clinit()
    Return UserRoleB__sv_roleVector
    Return 0
End Function
Function UserRoleB__sset_roleVector%(v%)
    UserRoleB__clinit()
    UserRoleB__sv_roleVector = v
    Return v
    Return 0
End Function
Function UserRoleB__clinit%()
    If (UserRoleB__sinit <> 0) Then
        Return 0
    EndIf
    UserRoleB__sinit = 1
    UserRole__clinit()
    UserRoleB__sv_roleVector = BasicArrayListD__new_0()
    Return 0
    Return 0
End Function
Function UserRoleB__initFields%(this%)
    Return 0
    Return 0
End Function
Function UserRoleB__init_2%(this%, p_aBasicUserRole%, p_aUserFactoryInterface%)
    Local l_aBasicUserRole%, l_aUserFactoryInterface%
    l_aBasicUserRole = p_aBasicUserRole
    l_aUserFactoryInterface = p_aUserFactoryInterface
    UserRole__init_2(this, l_aBasicUserRole, l_aUserFactoryInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    UserRoleB__initFields(this)
    jm_add_1__hO(UserRoleB__sget_roleVector(), this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function UserRoleB__new_2%(p_aBasicUserRole%, p_aUserFactoryInterface%)
    Local this%
    UserRoleB__clinit()
    this = jnew(jcid_UserRoleB, jsize_UserRoleB)
    UserRoleB__init_2(this, p_aBasicUserRole, p_aUserFactoryInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function UserRoleB__s_getRole_1__pS%(p_role%)
    Local l_role%, l_roleVector%, l_size%, l_index%, jfirst_N68735%, l_userRole%
    UserRoleB__clinit()
    l_role = p_role
    UserRoleFactory__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_isEmpty_1__hS(StringValidationUtil__s_getInstance_0(), l_role) = 0) Then
        l_roleVector = UserRoleB__s_getAll_0()
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_size = jm_size_0(l_roleVector)
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_index = 0
        jfirst_N68735 = 1
        Repeat
            If (Not jfirst_N68735) Then
                l_index = (l_index + 1)
            EndIf
            jfirst_N68735 = 0
            If (Not (l_index < l_size)) Then
                Exit
            EndIf
            l_userRole = jm_get_1__hI(l_roleVector, l_index)
            If (jexc <> 0) Then
                Exit
            EndIf
            If (jm_compareTo_1__hS(l_role, jm_toString_0(l_userRole)) = 0) Then
                Return l_userRole
            EndIf
        Forever
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    jthrow(Exception__new_1(jr_concat(jr_str(jls_133c8975784e0184), l_role)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function UserRoleB__s_getAll_0%()
    UserRoleB__clinit()
    UserRoleFactory__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return UserRoleB__sget_roleVector()
    Return 0
    Return 0
End Function
; jstr jls_133c8975784e0184 "Unable to get role - Unknown Role = "

