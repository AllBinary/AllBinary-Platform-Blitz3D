; jpackage org.allbinary.business.user.role
; jclass BasicUserRoleData extends Object
Global BasicUserRoleData__sinit% = 0
Global BasicUserRoleData__sv_NAME% = 0
Function BasicUserRoleData__sget_NAME%()
    BasicUserRoleData__clinit()
    Return BasicUserRoleData__sv_NAME
    Return 0
End Function
Function BasicUserRoleData__sset_NAME%(v%)
    BasicUserRoleData__clinit()
    BasicUserRoleData__sv_NAME = v
    Return v
    Return 0
End Function
Function BasicUserRoleData__clinit%()
    If (BasicUserRoleData__sinit <> 0) Then
        Return 0
    EndIf
    BasicUserRoleData__sinit = 1
    Object__clinit()
    BasicUserRoleData__sv_NAME = jr_str(jls_bb51720e5c8c2866)
    Return 0
    Return 0
End Function
Function BasicUserRoleData__initFields%(this%)
    Return 0
    Return 0
End Function
Function BasicUserRoleData__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicUserRoleData__initFields(this)
    Return 0
    Return 0
End Function
Function BasicUserRoleData__new_0%()
    Local this%
    BasicUserRoleData__clinit()
    this = jnew(jcid_BasicUserRoleData, jsize_BasicUserRoleData)
    BasicUserRoleData__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
; jstr jls_bb51720e5c8c2866 "BASIC_USER_ROLE_NAME"

