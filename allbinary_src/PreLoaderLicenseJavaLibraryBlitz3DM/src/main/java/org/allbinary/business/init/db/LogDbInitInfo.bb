; jpackage org.allbinary.business.init.db
; jclass LogDbInitInfo extends DbInitInfo
Global LogDbInitInfo__sinit% = 0
Global LogDbInitInfo__sv_INITFILE% = 0
Function LogDbInitInfo__sget_INITFILE%()
    LogDbInitInfo__clinit()
    Return LogDbInitInfo__sv_INITFILE
    Return 0
End Function
Function LogDbInitInfo__sset_INITFILE%(v%)
    LogDbInitInfo__clinit()
    LogDbInitInfo__sv_INITFILE = v
    Return v
    Return 0
End Function
Function LogDbInitInfo__clinit%()
    If (LogDbInitInfo__sinit <> 0) Then
        Return 0
    EndIf
    LogDbInitInfo__sinit = 1
    DbInitInfo__clinit()
    LogDbInitInfo__sv_INITFILE = jr_str(jls_cf24153651e3c0fa)
    Return 0
    Return 0
End Function
Function LogDbInitInfo__initFields%(this%)
    Return 0
    Return 0
End Function
Function LogDbInitInfo__init_0%(this%)
    DbInitInfo__init_2(this, LogDbInitInfo__uget_INITFILE(this), 1)
    If (jexc <> 0) Then
        Return 0
    EndIf
    LogDbInitInfo__initFields(this)
    Return 0
    Return 0
End Function
Function LogDbInitInfo__new_0%()
    Local this%
    LogDbInitInfo__clinit()
    this = jnew(jcid_LogDbInitInfo, jsize_LogDbInitInfo)
    LogDbInitInfo__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function LogDbInitInfo__init_1%(this%, p_read%)
    Local l_read%
    l_read = p_read
    DbInitInfo__init_2(this, LogDbInitInfo__uget_INITFILE(this), l_read)
    If (jexc <> 0) Then
        Return 0
    EndIf
    LogDbInitInfo__initFields(this)
    Return 0
    Return 0
End Function
Function LogDbInitInfo__new_1%(p_read%)
    Local this%
    LogDbInitInfo__clinit()
    this = jnew(jcid_LogDbInitInfo, jsize_LogDbInitInfo)
    LogDbInitInfo__init_1(this, p_read)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
; jstr jls_cf24153651e3c0fa "logdbinitdata.dat"

