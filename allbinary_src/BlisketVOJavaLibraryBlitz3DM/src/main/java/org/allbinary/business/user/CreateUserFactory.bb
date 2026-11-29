; jpackage org.allbinary.business.user
; jclass CreateUserFactory extends Object
Global CreateUserFactory__sinit% = 0
Function CreateUserFactory__clinit%()
    If (CreateUserFactory__sinit <> 0) Then
        Return 0
    EndIf
    CreateUserFactory__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function CreateUserFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function CreateUserFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    CreateUserFactory__initFields(this)
    Return 0
    Return 0
End Function
Function CreateUserFactory__new_0%()
    Local this%
    CreateUserFactory__clinit()
    this = jnew(jcid_CreateUserFactory, jsize_CreateUserFactory)
    CreateUserFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function CreateUserFactory__s_getInstance_1__pO%(p_hashMap%)
    Local l_hashMap%, l_roleString%, l_role%
    CreateUserFactory__clinit()
    l_hashMap = p_hashMap
    If (l_hashMap <> 0) Then
        l_roleString = jm_get_1__hS(l_hashMap, jm_toString_0(UserRoleData__sget_NAME()))
        If (jexc <> 0) Then
            Return 0
        EndIf
        If (jm_isEmpty_1__hS(StringValidationUtil__s_getInstance_0(), l_roleString) = 0) Then
            l_role = UserRoleB__s_getRole_1__hS(l_roleString)
            If (jexc <> 0) Then
                Return 0
            EndIf
            Return jm_getInstance_1__hO(jm_getUserFactory_0(l_role), l_hashMap)
        Else
            jthrow(Exception__new_1(jr_str(jls_2e8b5d0cfab84230)))
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
    Else
        jthrow(Exception__new_1(jr_str(jls_aa965fa5a964a836)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_2e8b5d0cfab84230 "No Role Specified"
; jstr jls_aa965fa5a964a836 "Null HashMap"

