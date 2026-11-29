; jpackage org.allbinary.business.user.role
; jclass UserRoleData extends Object
Global UserRoleData__sinit% = 0
Global UserRoleData__sv_NAME% = 0
Function UserRoleData__sget_NAME%()
    UserRoleData__clinit()
    Return UserRoleData__sv_NAME
    Return 0
End Function
Function UserRoleData__sset_NAME%(v%)
    UserRoleData__clinit()
    UserRoleData__sv_NAME = v
    Return v
    Return 0
End Function
Function UserRoleData__clinit%()
    If (UserRoleData__sinit <> 0) Then
        Return 0
    EndIf
    UserRoleData__sinit = 1
    Object__clinit()
    UserRoleData__sv_NAME = jr_str(jls_612f9988ac7994ee)
    Return 0
    Return 0
End Function
Function UserRoleData__initFields%(this%)
    Return 0
    Return 0
End Function
Function UserRoleData__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    UserRoleData__initFields(this)
    Return 0
    Return 0
End Function
Function UserRoleData__new_0%()
    Local this%
    UserRoleData__clinit()
    this = jnew(jcid_UserRoleData, jsize_UserRoleData)
    UserRoleData__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
; jstr jls_612f9988ac7994ee "ROLE"

