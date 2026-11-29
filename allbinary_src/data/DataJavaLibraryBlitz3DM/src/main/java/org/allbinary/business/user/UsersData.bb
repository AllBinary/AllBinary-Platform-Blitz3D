; jpackage org.allbinary.business.user
; jclass UsersData extends Object
Global UsersData__sinit% = 0
Global UsersData__sv_NAME% = 0
Function UsersData__sget_NAME%()
    UsersData__clinit()
    Return UsersData__sv_NAME
    Return 0
End Function
Function UsersData__sset_NAME%(v%)
    UsersData__clinit()
    UsersData__sv_NAME = v
    Return v
    Return 0
End Function
Function UsersData__clinit%()
    If (UsersData__sinit <> 0) Then
        Return 0
    EndIf
    UsersData__sinit = 1
    Object__clinit()
    UsersData__sv_NAME = jr_str(jls_f26217f55070ae16)
    Return 0
    Return 0
End Function
Function UsersData__initFields%(this%)
    Return 0
    Return 0
End Function
Function UsersData__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    UsersData__initFields(this)
    Return 0
    Return 0
End Function
Function UsersData__new_0%()
    Local this%
    UsersData__clinit()
    this = jnew(jcid_UsersData, jsize_UsersData)
    UsersData__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
; jstr jls_f26217f55070ae16 "USERS_NAME"

