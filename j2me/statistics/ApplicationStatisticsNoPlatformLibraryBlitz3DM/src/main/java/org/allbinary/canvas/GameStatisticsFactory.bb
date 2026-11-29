; jpackage org.allbinary.canvas
; jclass GameStatisticsFactory extends BaseGameStatistics
Global GameStatisticsFactory__sinit% = 0
Global GameStatisticsFactory__sv_instance% = 0
Function GameStatisticsFactory__sget_instance%()
    GameStatisticsFactory__clinit()
    Return GameStatisticsFactory__sv_instance
    Return 0
End Function
Function GameStatisticsFactory__sset_instance%(v%)
    GameStatisticsFactory__clinit()
    GameStatisticsFactory__sv_instance = v
    Return v
    Return 0
End Function
Function GameStatisticsFactory__clinit%()
    If (GameStatisticsFactory__sinit <> 0) Then
        Return 0
    EndIf
    GameStatisticsFactory__sinit = 1
    BaseGameStatistics__clinit()
    GameStatisticsFactory__sv_instance = GameStatisticsFactory__new_0()
    Return 0
    Return 0
End Function
Function GameStatisticsFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function GameStatisticsFactory__init_0%(this%)
    BaseGameStatistics__init_0(this)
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
    Return GameStatisticsFactory__sget_instance()
    Return 0
    Return 0
End Function
Function GameStatisticsFactory__m_add_1__pS%(this%, p_string%)
    Local l_string%
    l_string = p_string
    Return 0
    Return 0
End Function
Function GameStatisticsFactory__m_toString_0%(this%)
    jthrow(RuntimeException__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

