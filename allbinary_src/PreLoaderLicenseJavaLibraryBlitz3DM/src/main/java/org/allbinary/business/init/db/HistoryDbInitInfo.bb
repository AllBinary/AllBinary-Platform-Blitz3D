; jpackage org.allbinary.business.init.db
; jclass HistoryDbInitInfo extends DbInitInfo
Global HistoryDbInitInfo__sinit% = 0
Global HistoryDbInitInfo__sv_INITFILE% = 0
Function HistoryDbInitInfo__sget_INITFILE%()
    HistoryDbInitInfo__clinit()
    Return HistoryDbInitInfo__sv_INITFILE
    Return 0
End Function
Function HistoryDbInitInfo__sset_INITFILE%(v%)
    HistoryDbInitInfo__clinit()
    HistoryDbInitInfo__sv_INITFILE = v
    Return v
    Return 0
End Function
Function HistoryDbInitInfo__clinit%()
    If (HistoryDbInitInfo__sinit <> 0) Then
        Return 0
    EndIf
    HistoryDbInitInfo__sinit = 1
    DbInitInfo__clinit()
    HistoryDbInitInfo__sv_INITFILE = jr_str(jls_df10833cf68310dc)
    Return 0
    Return 0
End Function
Function HistoryDbInitInfo__initFields%(this%)
    Return 0
    Return 0
End Function
Function HistoryDbInitInfo__init_0%(this%)
    DbInitInfo__init_2(this, HistoryDbInitInfo__uget_INITFILE(this), 1)
    If (jexc <> 0) Then
        Return 0
    EndIf
    HistoryDbInitInfo__initFields(this)
    Return 0
    Return 0
End Function
Function HistoryDbInitInfo__new_0%()
    Local this%
    HistoryDbInitInfo__clinit()
    this = jnew(jcid_HistoryDbInitInfo, jsize_HistoryDbInitInfo)
    HistoryDbInitInfo__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function HistoryDbInitInfo__init_1%(this%, p_read%)
    Local l_read%
    l_read = p_read
    DbInitInfo__init_2(this, HistoryDbInitInfo__uget_INITFILE(this), l_read)
    If (jexc <> 0) Then
        Return 0
    EndIf
    HistoryDbInitInfo__initFields(this)
    Return 0
    Return 0
End Function
Function HistoryDbInitInfo__new_1%(p_read%)
    Local this%
    HistoryDbInitInfo__clinit()
    this = jnew(jcid_HistoryDbInitInfo, jsize_HistoryDbInitInfo)
    HistoryDbInitInfo__init_1(this, p_read)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
; jstr jls_df10833cf68310dc "historydbinitdata.dat"

