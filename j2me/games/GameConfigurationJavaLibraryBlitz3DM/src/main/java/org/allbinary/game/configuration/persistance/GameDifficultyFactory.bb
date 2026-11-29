; jpackage org.allbinary.game.configuration.persistance
; jclass GameDifficultyFactory extends Object
; jfield GameDifficultyFactory level
Global GameDifficultyFactory__sinit% = 0
Global GameDifficultyFactory__sv_instance% = 0
Function GameDifficultyFactory__sget_instance%()
    GameDifficultyFactory__clinit()
    Return GameDifficultyFactory__sv_instance
    Return 0
End Function
Function GameDifficultyFactory__sset_instance%(v%)
    GameDifficultyFactory__clinit()
    GameDifficultyFactory__sv_instance = v
    Return v
    Return 0
End Function
Function GameDifficultyFactory__clinit%()
    If (GameDifficultyFactory__sinit <> 0) Then
        Return 0
    EndIf
    GameDifficultyFactory__sinit = 1
    Object__clinit()
    GameDifficultyFactory__sv_instance = GameDifficultyFactory__new_0()
    Return 0
    Return 0
End Function
Function GameDifficultyFactory__initFields%(this%)
    GameDifficultyFactory__uset_level(this, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GameDifficultyFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return GameDifficultyFactory__initFields(this)
    Return 0
End Function
Function GameDifficultyFactory__new_0%()
    Local this%
    GameDifficultyFactory__clinit()
    this = jnew(jcid_GameDifficultyFactory, jsize_GameDifficultyFactory)
    GameDifficultyFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function GameDifficultyFactory__s_getInstance_0%()
    GameDifficultyFactory__clinit()
    Return GameDifficultyFactory__sget_instance()
    Return 0
    Return 0
End Function
Function GameDifficultyFactory__m_setLevel_1__pI%(this%, p_level%)
    Local l_level%
    l_level = p_level
    GameDifficultyFactory__uset_level(this, l_level)
    Return 0
    Return 0
End Function
Function GameDifficultyFactory__m_getLevel_0%(this%)
    Return GameDifficultyFactory__uget_level(this)
    Return 0
    Return 0
End Function

