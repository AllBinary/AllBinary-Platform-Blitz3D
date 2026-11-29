; jpackage org.allbinary.game.input
; jclass GameKeyMappingFactory extends Object
; jfield GameKeyMappingFactory intKeyToGameKey
Global GameKeyMappingFactory__sinit% = 0
Global GameKeyMappingFactory__sv_instance% = 0
Function GameKeyMappingFactory__sget_instance%()
    GameKeyMappingFactory__clinit()
    Return GameKeyMappingFactory__sv_instance
    Return 0
End Function
Function GameKeyMappingFactory__sset_instance%(v%)
    GameKeyMappingFactory__clinit()
    GameKeyMappingFactory__sv_instance = v
    Return v
    Return 0
End Function
Function GameKeyMappingFactory__clinit%()
    If (GameKeyMappingFactory__sinit <> 0) Then
        Return 0
    EndIf
    GameKeyMappingFactory__sinit = 1
    Object__clinit()
    GameKeyMappingFactory__sv_instance = jgetf_NULL_OBJECT(NullUtil__s_getInstance_0())
    Return 0
    Return 0
End Function
Function GameKeyMappingFactory__initFields%(this%)
    GameKeyMappingFactory__uset_intKeyToGameKey(this, jr_newArray(jgetf_MAX(InputFactory__s_getInstance_0())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GameKeyMappingFactory__s_getInstance_0%()
    GameKeyMappingFactory__clinit()
    If (GameKeyMappingFactory__sget_instance() = jgetf_NULL_OBJECT(NullUtil__s_getInstance_0())) Then
        GameKeyMappingFactory__sset_instance(GameKeyMappingFactory__new_0())
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return GameKeyMappingFactory__sget_instance()
    Return 0
    Return 0
End Function
Function GameKeyMappingFactory__init_0%(this%)
    Local l_gameKeyFactory%
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameKeyMappingFactory__initFields(this)
    l_gameKeyFactory = GameKeyFactory__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setGameKey_1__hU(this, jgetf_NONE(l_gameKeyFactory))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setGameKey_1__hU(this, jgetf_UP(l_gameKeyFactory))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setGameKey_1__hU(this, jgetf_DOWN(l_gameKeyFactory))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setGameKey_1__hU(this, jgetf_LEFT(l_gameKeyFactory))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setGameKey_1__hU(this, jgetf_RIGHT(l_gameKeyFactory))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setGameKey_1__hU(this, jgetf_KEY_POUND(l_gameKeyFactory))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setGameKey_1__hU(this, jgetf_KEY_STAR(l_gameKeyFactory))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setGameKey_1__hU(this, jgetf_KEY_NUM0(l_gameKeyFactory))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setGameKey_1__hU(this, jgetf_KEY_NUM1(l_gameKeyFactory))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setGameKey_1__hU(this, jgetf_KEY_NUM2(l_gameKeyFactory))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setGameKey_1__hU(this, jgetf_KEY_NUM3(l_gameKeyFactory))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setGameKey_1__hU(this, jgetf_KEY_NUM4(l_gameKeyFactory))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setGameKey_1__hU(this, jgetf_KEY_NUM5(l_gameKeyFactory))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setGameKey_1__hU(this, jgetf_KEY_NUM6(l_gameKeyFactory))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setGameKey_1__hU(this, jgetf_KEY_NUM7(l_gameKeyFactory))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setGameKey_1__hU(this, jgetf_KEY_NUM8(l_gameKeyFactory))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setGameKey_1__hU(this, jgetf_KEY_NUM9(l_gameKeyFactory))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setGameKey_1__hU(this, jgetf_GAME_A(l_gameKeyFactory))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setGameKey_1__hU(this, jgetf_GAME_B(l_gameKeyFactory))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setGameKey_1__hU(this, jgetf_GAME_C(l_gameKeyFactory))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setGameKey_1__hU(this, jgetf_GAME_D(l_gameKeyFactory))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setGameKey_1__hU(this, jgetf_FIRE(l_gameKeyFactory))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setGameKey_1__hU(this, jgetf_LEVEL_DOWN(l_gameKeyFactory))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setGameKey_1__hU(this, jgetf_LEVEL_UP(l_gameKeyFactory))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GameKeyMappingFactory__new_0%()
    Local this%
    GameKeyMappingFactory__clinit()
    this = jnew(jcid_GameKeyMappingFactory, jsize_GameKeyMappingFactory)
    GameKeyMappingFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function GameKeyMappingFactory__m_getGameKey_1__pI%(this%, p_key%)
    Local l_key%
    l_key = p_key
    Return jr_aget(GameKeyMappingFactory__uget_intKeyToGameKey(this), l_key)
    Return 0
    Return 0
End Function
Function GameKeyMappingFactory__m_setGameKey_1__pO%(this%, p_gameKey%)
    Local l_gameKey%
    l_gameKey = p_gameKey
    jr_aset(GameKeyMappingFactory__uget_intKeyToGameKey(this), jm_getId_0(l_gameKey), l_gameKey)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

