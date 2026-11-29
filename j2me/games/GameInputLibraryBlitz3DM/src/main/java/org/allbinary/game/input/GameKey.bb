; jpackage org.allbinary.game.input
; jclass GameKey extends Input
Global GameKey__sinit% = 0
Global GameKey__sv_NULL_GAME_KEY% = 0
Function GameKey__sget_NULL_GAME_KEY%()
    GameKey__clinit()
    Return GameKey__sv_NULL_GAME_KEY
    Return 0
End Function
Function GameKey__sset_NULL_GAME_KEY%(v%)
    GameKey__clinit()
    GameKey__sv_NULL_GAME_KEY = v
    Return v
    Return 0
End Function
Function GameKey__clinit%()
    If (GameKey__sinit <> 0) Then
        Return 0
    EndIf
    GameKey__sinit = 1
    Input__clinit()
    GameKey__sv_NULL_GAME_KEY = GameKey__new_2(($FFFFFFFF), jgetf_NULL_STRING(StringUtil__s_getInstance_0()))
    Return 0
    Return 0
End Function
Function GameKey__initFields%(this%)
    Return 0
    Return 0
End Function
Function GameKey__init_2%(this%, p_key%, p_name%)
    Local l_key%, l_name%
    l_key = p_key
    l_name = p_name
    Input__init_2(this, l_key, l_name)
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameKey__initFields(this)
    Return 0
    Return 0
End Function
Function GameKey__new_2%(p_key%, p_name%)
    Local this%
    GameKey__clinit()
    this = jnew(jcid_GameKey, jsize_GameKey)
    GameKey__init_2(this, p_key, p_name)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function GameKey__m_toString_0%(this%)
    Return jm_toString_0(jm_append_1__hS(jm_append_1__hS(StringMaker__new_0(), jr_str(jls_955c068ccede40f6)), Input__m_toString_0(this)))
    Return 0
    Return 0
End Function
; jstr jls_955c068ccede40f6 "GameKey "

