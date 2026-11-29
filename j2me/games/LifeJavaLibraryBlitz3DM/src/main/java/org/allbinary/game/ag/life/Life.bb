; jpackage org.allbinary.game.ag.life
; jclass Life extends Object implements LifeInterface
; jfield Life lives startLives maxlives
Global Life__sinit% = 0
Global Life__sv_NO_LIFE% = 0
Function Life__sget_NO_LIFE%()
    Life__clinit()
    Return Life__sv_NO_LIFE
    Return 0
End Function
Function Life__sset_NO_LIFE%(v%)
    Life__clinit()
    Life__sv_NO_LIFE = v
    Return v
    Return 0
End Function
Function Life__clinit%()
    If (Life__sinit <> 0) Then
        Return 0
    EndIf
    Life__sinit = 1
    Object__clinit()
    Life__sv_NO_LIFE = Life__s_createLife_0()
    Return 0
    Return 0
End Function
Function Life__initFields%(this%)
    Return 0
    Return 0
End Function
Function Life__s_createLife_0%()
    Local jt_0%, l_e%
    Life__clinit()
    Repeat
        Return Life__new_2(jr_i16(0), jr_i16(0))
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        jthrow(RuntimeException__new_0())
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function Life__init_2%(this%, p_lives%, p_maxlives%)
    Local l_lives%, l_maxlives%
    l_lives = p_lives
    l_maxlives = p_maxlives
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Life__initFields(this)
    Life__uset_maxlives(this, l_maxlives)
    If (l_lives > Life__uget_maxlives(this)) Then
        jthrow(Exception__new_1(jr_str(jls_8b30a8c907fa2b3b)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Life__uset_lives(this, l_lives)
    Life__uset_startLives(this, l_lives)
    Return 0
    Return 0
End Function
Function Life__new_2%(p_lives%, p_maxlives%)
    Local this%
    Life__clinit()
    this = jnew(jcid_Life, jsize_Life)
    Life__init_2(this, p_lives, p_maxlives)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function Life__m_get_0%(this%)
    Return Life__uget_lives(this)
    Return 0
    Return 0
End Function
Function Life__m_set_1__pI%(this%, p_lives%)
    Local l_lives%
    l_lives = p_lives
    Life__uset_lives(this, l_lives)
    Return 0
    Return 0
End Function
Function Life__m_reset_0%(this%)
    Life__uset_lives(this, Life__uget_startLives(this))
    Return 0
    Return 0
End Function
Function Life__m_add_1__pI%(this%, p_lives%)
    Local l_lives%
    l_lives = p_lives
    If (jm_reachedLimit_0(this) = 0) Then
        If ((Life__uget_lives(this) + l_lives) <= jm_getMaxlives_0(this)) Then
            Life__uset_lives(this, jr_i16(((Life__uget_lives(this) + l_lives))))
        Else
            Life__uset_lives(this, jm_getMaxlives_0(this))
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function Life__m_isAlive_0%(this%)
    If (Life__uget_lives(this) <= 0) Then
        Return 0
    Else
        Return 1
    EndIf
    Return 0
    Return 0
End Function
Function Life__m_getMaxlives_0%(this%)
    Return Life__uget_maxlives(this)
    Return 0
    Return 0
End Function
Function Life__m_reachedLimit_0%(this%)
    Local jt_0%
    jt_0 = (Life__uget_lives(this) > Life__uget_maxlives(this))
    If Not jt_0 Then
        jt_0 = (Life__uget_lives(this) < 0)
    EndIf
    If jt_0 Then
        Return 1
    Else
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function Life__m_deaths_1__pI%(this%, p_lives%)
    Local l_lives%
    l_lives = p_lives
    If (jm_reachedLimit_0(this) = 0) Then
        If ((Life__uget_lives(this) - l_lives) >= 0) Then
            Life__uset_lives(this, jr_i16(((Life__uget_lives(this) - l_lives))))
        Else
            Life__uset_lives(this, 0)
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function Life__m_getStartLives_0%(this%)
    Return Life__uget_startLives(this)
    Return 0
    Return 0
End Function
Function Life__m_setStartLives_1__pI%(this%, p_startLives%)
    Local l_startLives%
    l_startLives = p_startLives
    Life__uset_startLives(this, l_startLives)
    Return 0
    Return 0
End Function
; jstr jls_8b30a8c907fa2b3b "To Many Lives"

