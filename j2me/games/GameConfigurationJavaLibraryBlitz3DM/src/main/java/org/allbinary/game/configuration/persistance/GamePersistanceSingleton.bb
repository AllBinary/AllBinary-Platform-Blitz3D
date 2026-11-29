; jpackage org.allbinary.game.configuration.persistance
; jclass GamePersistanceSingleton extends KeyValuePersistance
Global GamePersistanceSingleton__sinit% = 0
Global GamePersistanceSingleton__sv_GAME_PERSISTANCE% = 0
Function GamePersistanceSingleton__sget_GAME_PERSISTANCE%()
    GamePersistanceSingleton__clinit()
    Return GamePersistanceSingleton__sv_GAME_PERSISTANCE
    Return 0
End Function
Function GamePersistanceSingleton__sset_GAME_PERSISTANCE%(v%)
    GamePersistanceSingleton__clinit()
    GamePersistanceSingleton__sv_GAME_PERSISTANCE = v
    Return v
    Return 0
End Function
Function GamePersistanceSingleton__clinit%()
    If (GamePersistanceSingleton__sinit <> 0) Then
        Return 0
    EndIf
    GamePersistanceSingleton__sinit = 1
    KeyValuePersistance__clinit()
    GamePersistanceSingleton__sv_GAME_PERSISTANCE = GamePersistanceSingleton__new_0()
    Return 0
    Return 0
End Function
Function GamePersistanceSingleton__initFields%(this%)
    Return 0
    Return 0
End Function
Function GamePersistanceSingleton__s_getInstance_0%()
    GamePersistanceSingleton__clinit()
    Return GamePersistanceSingleton__sget_GAME_PERSISTANCE()
    Return 0
    Return 0
End Function
Function GamePersistanceSingleton__init_0%(this%)
    KeyValuePersistance__init_1(this, jgetf_SAVED_GAME_RECORD_ID(GamePersistanceStrings__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    GamePersistanceSingleton__initFields(this)
    Return 0
    Return 0
End Function
Function GamePersistanceSingleton__new_0%()
    Local this%
    GamePersistanceSingleton__clinit()
    this = jnew(jcid_GamePersistanceSingleton, jsize_GamePersistanceSingleton)
    GamePersistanceSingleton__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function

