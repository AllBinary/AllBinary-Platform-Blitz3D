; jpackage org.allbinary.business.user.role
; jclass BasicUserRoles extends Object
; jfield BasicUserRoles roleVector
Global BasicUserRoles__sinit% = 0
Global BasicUserRoles__sv_instance% = 0
Function BasicUserRoles__sget_instance%()
    BasicUserRoles__clinit()
    Return BasicUserRoles__sv_instance
    Return 0
End Function
Function BasicUserRoles__sset_instance%(v%)
    BasicUserRoles__clinit()
    BasicUserRoles__sv_instance = v
    Return v
    Return 0
End Function
Function BasicUserRoles__clinit%()
    If (BasicUserRoles__sinit <> 0) Then
        Return 0
    EndIf
    BasicUserRoles__sinit = 1
    Object__clinit()
    BasicUserRoles__sv_instance = BasicUserRoles__new_0()
    Return 0
    Return 0
End Function
Function BasicUserRoles__initFields%(this%)
    BasicUserRoles__uset_roleVector(this, BasicArrayListD__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BasicUserRoles__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return BasicUserRoles__initFields(this)
    Return 0
End Function
Function BasicUserRoles__new_0%()
    Local this%
    BasicUserRoles__clinit()
    this = jnew(jcid_BasicUserRoles, jsize_BasicUserRoles)
    BasicUserRoles__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function BasicUserRoles__s_getInstance_0%()
    BasicUserRoles__clinit()
    Return BasicUserRoles__sget_instance()
    Return 0
    Return 0
End Function
Function BasicUserRoles__m_getRole_1__pS%(this%, p_role%)
    Local l_role%, l_roleVector%, l_size%, l_index%, jfirst_N66691%, l_userRole%
    l_role = p_role
    l_roleVector = jm_getAll_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_size = jm_size_0(l_roleVector)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = 0
    jfirst_N66691 = 1
    Repeat
        If (Not jfirst_N66691) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N66691 = 0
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
    jthrow(Exception__new_1(jr_str(jls_10f50e8a1bcbfad7)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BasicUserRoles__m_getAll_0%(this%)
    Return BasicUserRoles__uget_roleVector(this)
    Return 0
    Return 0
End Function
; jstr jls_10f50e8a1bcbfad7 "Unable to get role - Unknown Role"

