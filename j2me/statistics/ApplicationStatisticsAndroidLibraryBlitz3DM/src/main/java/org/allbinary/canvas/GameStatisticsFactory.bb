; jpackage org.allbinary.canvas
; jclass GameStatisticsFactory extends AndroidGameStatistics
; jfield GameStatisticsFactory stringBuffer
Global GameStatisticsFactory__sinit% = 0
Global GameStatisticsFactory__sv_SINGLETON% = 0
Function GameStatisticsFactory__sget_SINGLETON%()
    GameStatisticsFactory__clinit()
    Return GameStatisticsFactory__sv_SINGLETON
    Return 0
End Function
Function GameStatisticsFactory__sset_SINGLETON%(v%)
    GameStatisticsFactory__clinit()
    GameStatisticsFactory__sv_SINGLETON = v
    Return v
    Return 0
End Function
Function GameStatisticsFactory__clinit%()
    If (GameStatisticsFactory__sinit <> 0) Then
        Return 0
    EndIf
    GameStatisticsFactory__sinit = 1
    AndroidGameStatistics__clinit()
    GameStatisticsFactory__sv_SINGLETON = GameStatisticsFactory__new_0()
    Return 0
    Return 0
End Function
Function GameStatisticsFactory__initFields%(this%)
    GameStatisticsFactory__uset_stringBuffer(this, StringMaker__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GameStatisticsFactory__init_0%(this%)
    AndroidGameStatistics__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return GameStatisticsFactory__initFields(this)
    Return 0
End Function
Function GameStatisticsFactory__new_0%()
    Local this%
    GameStatisticsFactory__clinit()
    this = jnew(jcid_GameStatisticsFactory, jsize_GameStatisticsFactory)
    GameStatisticsFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function GameStatisticsFactory__s_getInstance_0%()
    GameStatisticsFactory__clinit()
    Return GameStatisticsFactory__sget_SINGLETON()
    Return 0
    Return 0
End Function
Function GameStatisticsFactory__m_add_1__pS%(this%, p_string%)
    Local l_string%
    l_string = p_string
    If (jm_length_0(GameStatisticsFactory__uget_stringBuffer(this)) > 12000) Then
        jm_delete_2__hII(GameStatisticsFactory__uget_stringBuffer(this), 0, jm_length_0(GameStatisticsFactory__uget_stringBuffer(this)))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_append_1__hS(GameStatisticsFactory__uget_stringBuffer(this), jr_str(jls_23e75e48b029efa7))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    jm_append_1__hS(GameStatisticsFactory__uget_stringBuffer(this), l_string)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GameStatisticsFactory__m_toString_0%(this%)
    Return jm_toString_0(jm_append_1__hS(jm_append_1__hS(StringMaker__new_0(), AndroidGameStatistics__m_toString_0(this)), jm_toString_0(GameStatisticsFactory__uget_stringBuffer(this))))
    Return 0
    Return 0
End Function
; jstr jls_23e75e48b029efa7 "Old Stats Cleared"

