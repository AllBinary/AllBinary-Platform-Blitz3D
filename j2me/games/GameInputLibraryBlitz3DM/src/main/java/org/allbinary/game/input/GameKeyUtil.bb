; jpackage org.allbinary.game.input
; jclass GameKeyUtil extends Object
Global GameKeyUtil__sinit% = 0
Global GameKeyUtil__sv_instance% = 0
Function GameKeyUtil__sget_instance%()
    GameKeyUtil__clinit()
    Return GameKeyUtil__sv_instance
    Return 0
End Function
Function GameKeyUtil__sset_instance%(v%)
    GameKeyUtil__clinit()
    GameKeyUtil__sv_instance = v
    Return v
    Return 0
End Function
Function GameKeyUtil__clinit%()
    If (GameKeyUtil__sinit <> 0) Then
        Return 0
    EndIf
    GameKeyUtil__sinit = 1
    Object__clinit()
    GameKeyUtil__sv_instance = GameKeyUtil__new_0()
    Return 0
    Return 0
End Function
Function GameKeyUtil__initFields%(this%)
    Return 0
    Return 0
End Function
Function GameKeyUtil__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return GameKeyUtil__initFields(this)
    Return 0
End Function
Function GameKeyUtil__new_0%()
    Local this%
    GameKeyUtil__clinit()
    this = jnew(jcid_GameKeyUtil, jsize_GameKeyUtil)
    GameKeyUtil__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function GameKeyUtil__m_isDirectionKey_1__pI%(this%, p_key%)
    Local l_key%, jt_0%, jt_1%, jt_2%
    l_key = p_key
    jt_0 = (l_key = Canvas__sget_UP())
    If Not jt_0 Then
        jt_0 = (l_key = Canvas__sget_DOWN())
    EndIf
    jt_1 = jt_0
    If Not jt_1 Then
        jt_1 = (l_key = Canvas__sget_LEFT())
    EndIf
    jt_2 = jt_1
    If Not jt_2 Then
        jt_2 = (l_key = Canvas__sget_RIGHT())
    EndIf
    If jt_2 Then
        Return 1
    Else
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GameKeyUtil__s_getInstance_0%()
    GameKeyUtil__clinit()
    Return GameKeyUtil__sget_instance()
    Return 0
    Return 0
End Function

