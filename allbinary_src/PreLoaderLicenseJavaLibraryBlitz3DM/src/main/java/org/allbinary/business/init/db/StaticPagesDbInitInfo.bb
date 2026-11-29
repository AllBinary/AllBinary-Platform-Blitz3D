; jpackage org.allbinary.business.init.db
; jclass StaticPagesDbInitInfo extends DbInitInfo
Global StaticPagesDbInitInfo__sinit% = 0
Global StaticPagesDbInitInfo__sv_INITFILE% = 0
Function StaticPagesDbInitInfo__sget_INITFILE%()
    StaticPagesDbInitInfo__clinit()
    Return StaticPagesDbInitInfo__sv_INITFILE
    Return 0
End Function
Function StaticPagesDbInitInfo__sset_INITFILE%(v%)
    StaticPagesDbInitInfo__clinit()
    StaticPagesDbInitInfo__sv_INITFILE = v
    Return v
    Return 0
End Function
Function StaticPagesDbInitInfo__clinit%()
    If (StaticPagesDbInitInfo__sinit <> 0) Then
        Return 0
    EndIf
    StaticPagesDbInitInfo__sinit = 1
    DbInitInfo__clinit()
    StaticPagesDbInitInfo__sv_INITFILE = jr_str(jls_0cfbae053e055aa4)
    Return 0
    Return 0
End Function
Function StaticPagesDbInitInfo__initFields%(this%)
    Return 0
    Return 0
End Function
Function StaticPagesDbInitInfo__init_0%(this%)
    DbInitInfo__init_2(this, StaticPagesDbInitInfo__uget_INITFILE(this), 1)
    If (jexc <> 0) Then
        Return 0
    EndIf
    StaticPagesDbInitInfo__initFields(this)
    Return 0
    Return 0
End Function
Function StaticPagesDbInitInfo__new_0%()
    Local this%
    StaticPagesDbInitInfo__clinit()
    this = jnew(jcid_StaticPagesDbInitInfo, jsize_StaticPagesDbInitInfo)
    StaticPagesDbInitInfo__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function StaticPagesDbInitInfo__init_1%(this%, p_read%)
    Local l_read%
    l_read = p_read
    DbInitInfo__init_2(this, StaticPagesDbInitInfo__uget_INITFILE(this), l_read)
    If (jexc <> 0) Then
        Return 0
    EndIf
    StaticPagesDbInitInfo__initFields(this)
    Return 0
    Return 0
End Function
Function StaticPagesDbInitInfo__new_1%(p_read%)
    Local this%
    StaticPagesDbInitInfo__clinit()
    this = jnew(jcid_StaticPagesDbInitInfo, jsize_StaticPagesDbInitInfo)
    StaticPagesDbInitInfo__init_1(this, p_read)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
; jstr jls_0cfbae053e055aa4 "staticpagesbinitdata.dat"

