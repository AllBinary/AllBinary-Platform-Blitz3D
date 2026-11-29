; jpackage org.allbinary.game
; jclass GameInfoCopyFactory extends Object
Global GameInfoCopyFactory__sinit% = 0
Function GameInfoCopyFactory__clinit%()
    If (GameInfoCopyFactory__sinit <> 0) Then
        Return 0
    EndIf
    GameInfoCopyFactory__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function GameInfoCopyFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function GameInfoCopyFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return GameInfoCopyFactory__initFields(this)
    Return 0
End Function
Function GameInfoCopyFactory__new_0%()
    Local this%
    GameInfoCopyFactory__clinit()
    this = jnew(jcid_GameInfoCopyFactory, jsize_GameInfoCopyFactory)
    GameInfoCopyFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function GameInfoCopyFactory__s_getInstanceMaxLevel_2__pOI%(p_gameInfo%, p_maxLevel%)
    Local l_gameInfo%, l_maxLevel%
    GameInfoCopyFactory__clinit()
    l_gameInfo = p_gameInfo
    l_maxLevel = p_maxLevel
    Return GameInfo__new_5(jm_getGameType_0(l_gameInfo), jm_getGameMode_0(l_gameInfo), jm_getPlayerType_0(l_gameInfo), l_maxLevel, jm_getCurrentLevel_0(l_gameInfo))
    Return 0
    Return 0
End Function
Function GameInfoCopyFactory__s_getInstance_1__pO%(p_gameInfo%)
    Local l_gameInfo%
    GameInfoCopyFactory__clinit()
    l_gameInfo = p_gameInfo
    Return GameInfo__new_5(jm_getGameType_0(l_gameInfo), jm_getGameMode_0(l_gameInfo), jm_getPlayerType_0(l_gameInfo), jm_getHighestLevel_0(l_gameInfo), jm_getCurrentLevel_0(l_gameInfo))
    Return 0
    Return 0
End Function

