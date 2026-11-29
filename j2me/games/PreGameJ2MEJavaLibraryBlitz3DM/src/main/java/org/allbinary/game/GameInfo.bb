; jpackage org.allbinary.game
; jclass GameInfo extends Object
; jfield GameInfo logUtil gameInfoData gameType gameMode playerType highestLevel currentLevel NEW_LEVEL SET_CURRENT_LEVEL NEXT_GAME_LEVEL
Global GameInfo__sinit% = 0
Global GameInfo__sv_NONE% = 0
Function GameInfo__sget_NONE%()
    GameInfo__clinit()
    Return GameInfo__sv_NONE
    Return 0
End Function
Function GameInfo__sset_NONE%(v%)
    GameInfo__clinit()
    GameInfo__sv_NONE = v
    Return v
    Return 0
End Function
Global GameInfo__sv_LEVEL_NAME% = 0
Function GameInfo__sget_LEVEL_NAME%()
    GameInfo__clinit()
    Return GameInfo__sv_LEVEL_NAME
    Return 0
End Function
Function GameInfo__sset_LEVEL_NAME%(v%)
    GameInfo__clinit()
    GameInfo__sv_LEVEL_NAME = v
    Return v
    Return 0
End Function
Function GameInfo__clinit%()
    If (GameInfo__sinit <> 0) Then
        Return 0
    EndIf
    GameInfo__sinit = 1
    Object__clinit()
    GameInfo__sv_NONE = GameInfo__new_5(jgetf_NONE(GameTypeFactory__s_getInstance_0()), GameMode__sget_NONE(), jgetf_PLAYER_TYPE_ONE(PlayerTypesFactory__s_getInstance_0()), ($FFFFFFFF), ($FFFFFFFF))
    GameInfo__sv_LEVEL_NAME = jr_str(jls_ec46cfef93df98a4)
    Return 0
    Return 0
End Function
Function GameInfo__initFields%(this%)
    GameInfo__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameInfo__uset_gameInfoData(this, GameInfoData__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameInfo__uset_NEW_LEVEL(this, jr_str(jls_1af34180b0e6e10a))
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameInfo__uset_SET_CURRENT_LEVEL(this, jr_str(jls_0230aab13056d8e3))
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameInfo__uset_NEXT_GAME_LEVEL(this, jr_str(jls_5d6dcd18e21f70e8))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GameInfo__init_5%(this%, p_gameType%, p_gameMode%, p_playerType%, p_highestLevel%, p_currentLevel%)
    Local l_gameType%, l_gameMode%, l_playerType%, l_highestLevel%, l_currentLevel%
    l_gameType = p_gameType
    l_gameMode = p_gameMode
    l_playerType = p_playerType
    l_highestLevel = p_highestLevel
    l_currentLevel = p_currentLevel
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameInfo__initFields(this)
    GameInfo__uset_gameType(this, l_gameType)
    GameInfo__uset_gameMode(this, l_gameMode)
    jm_setHighestLevel_1__hI(this, l_highestLevel)
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameInfo__uset_currentLevel(this, l_currentLevel)
    GameInfo__uset_playerType(this, l_playerType)
    Return 0
    Return 0
End Function
Function GameInfo__new_5%(p_gameType%, p_gameMode%, p_playerType%, p_highestLevel%, p_currentLevel%)
    Local this%
    GameInfo__clinit()
    this = jnew(jcid_GameInfo, jsize_GameInfo)
    GameInfo__init_5(this, p_gameType, p_gameMode, p_playerType, p_highestLevel, p_currentLevel)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function GameInfo__m_getGameType_0%(this%)
    Return GameInfo__uget_gameType(this)
    Return 0
    Return 0
End Function
Function GameInfo__m_getGameMode_0%(this%)
    Return GameInfo__uget_gameMode(this)
    Return 0
    Return 0
End Function
Function GameInfo__m_getPlayerType_0%(this%)
    Return GameInfo__uget_playerType(this)
    Return 0
    Return 0
End Function
Function GameInfo__m_getHighestLevel_0%(this%)
    Return GameInfo__uget_highestLevel(this)
    Return 0
    Return 0
End Function
Function GameInfo__m_setHighestLevel_1__pI%(this%, p_highestLevel%)
    Local l_highestLevel%
    l_highestLevel = p_highestLevel
    GameInfo__uset_highestLevel(this, l_highestLevel)
    Return 0
    Return 0
End Function
Function GameInfo__m_getCurrentLevel_0%(this%)
    Return GameInfo__uget_currentLevel(this)
    Return 0
    Return 0
End Function
Function GameInfo__m_setCurrentLevel_1__pI%(this%, p_currentLevel%)
    Local l_currentLevel%
    l_currentLevel = p_currentLevel
    GameInfo__uset_currentLevel(this, l_currentLevel)
    jm_putF_3__hSOS(GameInfo__uget_logUtil(this), jm_toString_0(jm_appendint_1__hI(jm_append_1__hS(StringMaker__new_0(), GameInfo__uget_NEW_LEVEL(this)), jm_getCurrentLevel_0(this))), this, GameInfo__uget_SET_CURRENT_LEVEL(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GameInfo__m_nextGameLevel_0%(this%)
    If (jm_getCurrentLevel_0(this) < jm_getHighestLevel_0(this)) Then
        GameInfo__uset_currentLevel(this, (GameInfo__uget_currentLevel(this) + 1))
    EndIf
    jm_putF_3__hSOS(GameInfo__uget_logUtil(this), jm_toString_0(jm_appendint_1__hI(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(StringMaker__new_0(), jgetf_NEXT(CommonLabels__s_getInstance_0())), jgetf_SPACE(CommonSeps__s_getInstance_0())), GameInfo__uget_NEW_LEVEL(this)), jm_getCurrentLevel_0(this))), this, GameInfo__uget_NEXT_GAME_LEVEL(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GameInfo__m_previousGameLevel_0%(this%)
    If (jm_getCurrentLevel_0(this) > 1) Then
        GameInfo__uset_currentLevel(this, (GameInfo__uget_currentLevel(this) - 1))
    EndIf
    Return 0
    Return 0
End Function
Function GameInfo__m_isLastLevel_0%(this%)
    If (jm_getCurrentLevel_0(this) >= jm_getHighestLevel_0(this)) Then
        Return 1
    Else
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GameInfo__m_toHashtable_0%(this%)
    Local l_hashtable%
    l_hashtable = jm_createHashtable_0(StdUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_hashtable, jgetf_GAME_TYPE(GameInfo__uget_gameInfoData(this)), jm_toString_0(jm_getGameType_0(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_hashtable, jgetf_GAME_MODE(GameInfo__uget_gameInfoData(this)), jm_toString_0(GameInfo__uget_gameMode(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_hashtable, jgetf_PLAYER_TYPE(GameInfo__uget_gameInfoData(this)), jm_toString_0(GameInfo__uget_playerType(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_hashtable, jgetf_HIGHEST_LEVEL(GameInfo__uget_gameInfoData(this)), jr_strOfLong(jm_getHighestLevel_0(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_hashtable, jgetf_CURRENT_LEVEL(GameInfo__uget_gameInfoData(this)), jr_strOfLong(GameInfo__uget_currentLevel(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_hashtable
    Return 0
    Return 0
End Function
Function GameInfo__m_toString_0%(this%)
    Local l_stringBuffer%, l_commonSeps%
    l_stringBuffer = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_commonSeps = CommonSeps__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_GAME_TYPE(GameInfo__uget_gameInfoData(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_EQUALS(l_commonSeps))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jm_toString_0(jm_getGameType_0(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_COMMA_SEP(l_commonSeps))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_GAME_MODE(GameInfo__uget_gameInfoData(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_EQUALS(l_commonSeps))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jm_toString_0(GameInfo__uget_gameMode(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_COMMA_SEP(l_commonSeps))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_PLAYER_TYPE(GameInfo__uget_gameInfoData(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_EQUALS(l_commonSeps))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jm_toString_1__hO(StringUtil__s_getInstance_0(), GameInfo__uget_playerType(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_COMMA_SEP(l_commonSeps))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_HIGHEST_LEVEL(GameInfo__uget_gameInfoData(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_EQUALS(l_commonSeps))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendint_1__hI(l_stringBuffer, jm_getHighestLevel_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_COMMA_SEP(l_commonSeps))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_CURRENT_LEVEL(GameInfo__uget_gameInfoData(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_EQUALS(l_commonSeps))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendint_1__hI(l_stringBuffer, GameInfo__uget_currentLevel(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return jm_toString_0(l_stringBuffer)
    Return 0
    Return 0
End Function
; jstr jls_0230aab13056d8e3 "setCurrentLevel"
; jstr jls_1af34180b0e6e10a "New Level: "
; jstr jls_5d6dcd18e21f70e8 "nextGameLevel"
; jstr jls_ec46cfef93df98a4 "LEVEL"

