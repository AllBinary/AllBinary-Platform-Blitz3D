; jpackage org.allbinary.game
; jclass Intermission extends Object implements IntermissionInterface
; jfield Intermission enabled timeElapsedHelper intermissionEnableListener
Global Intermission__sinit% = 0
Function Intermission__clinit%()
    If (Intermission__sinit <> 0) Then
        Return 0
    EndIf
    Intermission__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function Intermission__initFields%(this%)
    Intermission__uset_timeElapsedHelper(this, TimeDelayHelper__new_1(0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Intermission__uset_intermissionEnableListener(this, NullIntermissionEnableListener__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function Intermission__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Intermission__initFields(this)
    Return 0
    Return 0
End Function
Function Intermission__new_0%()
    Local this%
    Intermission__clinit()
    this = jnew(jcid_Intermission, jsize_Intermission)
    Intermission__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function Intermission__m_setListener_1__pO%(this%, p_enableListener%)
    Local l_enableListener%
    l_enableListener = p_enableListener
    Intermission__uset_intermissionEnableListener(this, l_enableListener)
    Return 0
    Return 0
End Function
Function Intermission__m_getTimeDelayHelper_0%(this%)
    Return Intermission__uget_timeElapsedHelper(this)
    Return 0
    Return 0
End Function
Function Intermission__m_setEnabled_1__pZ%(this%, p_enabled%)
    Local l_enabled%
    l_enabled = p_enabled
    Intermission__uset_enabled(this, l_enabled)
    If (jm_isEnabled_0(this) <> 0) Then
        jm_setStartTimeTNT_0(jm_getTimeDelayHelper_0(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    jm_notifyIntermission_1__hZ(Intermission__uget_intermissionEnableListener(this), l_enabled)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function Intermission__m_isEnabled_0%(this%)
    Return Intermission__uget_enabled(this)
    Return 0
    Return 0
End Function

