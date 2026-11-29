; jpackage org.allbinary.game.layer.hud
; jclass LapInfo extends Object
; jfield LapInfo numberOfLaps totalLaps
Global LapInfo__sinit% = 0
Global LapInfo__sv_NULL_LAP_INFO% = 0
Function LapInfo__sget_NULL_LAP_INFO%()
    LapInfo__clinit()
    Return LapInfo__sv_NULL_LAP_INFO
    Return 0
End Function
Function LapInfo__sset_NULL_LAP_INFO%(v%)
    LapInfo__clinit()
    LapInfo__sv_NULL_LAP_INFO = v
    Return v
    Return 0
End Function
Function LapInfo__clinit%()
    If (LapInfo__sinit <> 0) Then
        Return 0
    EndIf
    LapInfo__sinit = 1
    Object__clinit()
    LapInfo__sv_NULL_LAP_INFO = LapInfo__new_1(($FFFFFFFF))
    Return 0
    Return 0
End Function
Function LapInfo__initFields%(this%)
    Return 0
    Return 0
End Function
Function LapInfo__init_1%(this%, p_totalLaps%)
    Local l_totalLaps%
    l_totalLaps = p_totalLaps
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    LapInfo__initFields(this)
    LapInfo__uset_totalLaps(this, l_totalLaps)
    LapInfo__uset_numberOfLaps(this, 1)
    Return 0
    Return 0
End Function
Function LapInfo__new_1%(p_totalLaps%)
    Local this%
    LapInfo__clinit()
    this = jnew(jcid_LapInfo, jsize_LapInfo)
    LapInfo__init_1(this, p_totalLaps)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function LapInfo__m_add_0%(this%)
    LapInfo__uset_numberOfLaps(this, (LapInfo__uget_numberOfLaps(this) + 1))
    Return 0
    Return 0
End Function
Function LapInfo__m_getCurrentLap_0%(this%)
    Return LapInfo__uget_numberOfLaps(this)
    Return 0
    Return 0
End Function
Function LapInfo__m_getTotalLaps_0%(this%)
    Return LapInfo__uget_totalLaps(this)
    Return 0
    Return 0
End Function
Function LapInfo__m_isDone_0%(this%)
    If (LapInfo__uget_numberOfLaps(this) >= LapInfo__uget_totalLaps(this)) Then
        Return 1
    EndIf
    Return 0
    Return 0
    Return 0
End Function
Function LapInfo__m_toString_0%(this%)
    Local l_stringBuffer%
    l_stringBuffer = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_5c5c1c51246fc5c1))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendboolean_1__hZ(l_stringBuffer, jm_isDone_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_ef16fe08cd9cd139))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendint_1__hI(l_stringBuffer, jm_getCurrentLap_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_76c67bdb3d9bb2b1))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendint_1__hI(l_stringBuffer, jm_getTotalLaps_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return jm_toString_0(l_stringBuffer)
    Return 0
    Return 0
End Function
; jstr jls_5c5c1c51246fc5c1 "isDone: "
; jstr jls_76c67bdb3d9bb2b1 " Total Laps: "
; jstr jls_ef16fe08cd9cd139 " CurrentLap: "

