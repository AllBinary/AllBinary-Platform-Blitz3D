; jpackage org.allbinary.business.init.db
; jclass UserDbInitInfo extends DbInitInfo
Global UserDbInitInfo__sinit% = 0
Global UserDbInitInfo__sv_INITFILE% = 0
Function UserDbInitInfo__sget_INITFILE%()
    UserDbInitInfo__clinit()
    Return UserDbInitInfo__sv_INITFILE
    Return 0
End Function
Function UserDbInitInfo__sset_INITFILE%(v%)
    UserDbInitInfo__clinit()
    UserDbInitInfo__sv_INITFILE = v
    Return v
    Return 0
End Function
Function UserDbInitInfo__clinit%()
    If (UserDbInitInfo__sinit <> 0) Then
        Return 0
    EndIf
    UserDbInitInfo__sinit = 1
    DbInitInfo__clinit()
    UserDbInitInfo__sv_INITFILE = jr_str(jls_e03f5afb20831c5d)
    Return 0
    Return 0
End Function
Function UserDbInitInfo__initFields%(this%)
    Return 0
    Return 0
End Function
Function UserDbInitInfo__init_0%(this%)
    DbInitInfo__init_2(this, UserDbInitInfo__uget_INITFILE(this), 1)
    If (jexc <> 0) Then
        Return 0
    EndIf
    UserDbInitInfo__initFields(this)
    Return 0
    Return 0
End Function
Function UserDbInitInfo__new_0%()
    Local this%
    UserDbInitInfo__clinit()
    this = jnew(jcid_UserDbInitInfo, jsize_UserDbInitInfo)
    UserDbInitInfo__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function UserDbInitInfo__init_1%(this%, p_read%)
    Local l_read%
    l_read = p_read
    DbInitInfo__init_2(this, UserDbInitInfo__uget_INITFILE(this), l_read)
    If (jexc <> 0) Then
        Return 0
    EndIf
    UserDbInitInfo__initFields(this)
    Return 0
    Return 0
End Function
Function UserDbInitInfo__new_1%(p_read%)
    Local this%
    UserDbInitInfo__clinit()
    this = jnew(jcid_UserDbInitInfo, jsize_UserDbInitInfo)
    UserDbInitInfo__init_1(this, p_read)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
; jstr jls_e03f5afb20831c5d "userdbinitdata.dat"

