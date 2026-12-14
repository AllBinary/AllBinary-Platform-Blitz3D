; jpackage org.allbinary.game.input.mapping
; jclass GameInputMapping extends Object
; jfield GameInputMapping name gameKey
Global GameInputMapping__sinit% = 0
Function GameInputMapping__clinit%()
    If (GameInputMapping__sinit <> 0) Then
        Return 0
    EndIf
    GameInputMapping__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function GameInputMapping__initFields%(this%)
    GameInputMapping__uset_name(this, jgetf_EMPTY_STRING(StringUtil__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameInputMapping__uset_gameKey(this, GameKey__sget_NULL_GAME_KEY())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GameInputMapping__init_2%(this%, p_name%, p_gameKey%)
    Local l_name%, l_gameKey%
    l_name = p_name
    l_gameKey = p_gameKey
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameInputMapping__initFields(this)
    jm_setName_1__hS(this, l_name)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setGameKey_1__hO__xGameKey(this, l_gameKey)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GameInputMapping__new_2%(p_name%, p_gameKey%)
    Local this%
    GameInputMapping__clinit()
    this = jnew(jcid_GameInputMapping, jsize_GameInputMapping)
    GameInputMapping__init_2(this, p_name, p_gameKey)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function GameInputMapping__m_setGameKey_1__pO%(this%, p_gameKey%)
    Local l_gameKey%
    l_gameKey = p_gameKey
    GameInputMapping__uset_gameKey(this, l_gameKey)
    Return 0
    Return 0
End Function
Function GameInputMapping__m_getGameKey_0%(this%)
    Return GameInputMapping__uget_gameKey(this)
    Return 0
    Return 0
End Function
Function GameInputMapping__m_setName_1__pS%(this%, p_name%)
    Local l_name%
    l_name = p_name
    GameInputMapping__uset_name(this, l_name)
    Return 0
    Return 0
End Function
Function GameInputMapping__m_getName_0%(this%)
    Return GameInputMapping__uget_name(this)
    Return 0
    Return 0
End Function

