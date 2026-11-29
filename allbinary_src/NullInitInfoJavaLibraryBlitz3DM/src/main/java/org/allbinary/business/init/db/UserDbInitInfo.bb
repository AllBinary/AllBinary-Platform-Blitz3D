; jpackage org.allbinary.business.init.db
; jclass UserDbInitInfo extends DbInitInfo
Global UserDbInitInfo__sinit% = 0
Function UserDbInitInfo__clinit%()
    If (UserDbInitInfo__sinit <> 0) Then
        Return 0
    EndIf
    UserDbInitInfo__sinit = 1
    DbInitInfo__clinit()
    Return 0
    Return 0
End Function
Function UserDbInitInfo__initFields%(this%)
    Return 0
    Return 0
End Function
Function UserDbInitInfo__init_0%(this%)
    DbInitInfo__init_2(this, 0, 0)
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
    DbInitInfo__init_2(this, 0, 0)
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

