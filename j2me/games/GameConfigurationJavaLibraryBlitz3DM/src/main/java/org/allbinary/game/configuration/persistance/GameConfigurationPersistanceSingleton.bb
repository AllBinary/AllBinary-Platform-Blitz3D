; jpackage org.allbinary.game.configuration.persistance
; jclass GameConfigurationPersistanceSingleton extends KeyValuePersistance
Global GameConfigurationPersistanceSingleton__sinit% = 0
Global GameConfigurationPersistanceSingleton__sv_GAME_PERSISTANCE% = 0
Function GameConfigurationPersistanceSingleton__sget_GAME_PERSISTANCE%()
    GameConfigurationPersistanceSingleton__clinit()
    Return GameConfigurationPersistanceSingleton__sv_GAME_PERSISTANCE
    Return 0
End Function
Function GameConfigurationPersistanceSingleton__sset_GAME_PERSISTANCE%(v%)
    GameConfigurationPersistanceSingleton__clinit()
    GameConfigurationPersistanceSingleton__sv_GAME_PERSISTANCE = v
    Return v
    Return 0
End Function
Function GameConfigurationPersistanceSingleton__clinit%()
    If (GameConfigurationPersistanceSingleton__sinit <> 0) Then
        Return 0
    EndIf
    GameConfigurationPersistanceSingleton__sinit = 1
    KeyValuePersistance__clinit()
    GameConfigurationPersistanceSingleton__sv_GAME_PERSISTANCE = GameConfigurationPersistanceSingleton__new_0()
    Return 0
    Return 0
End Function
Function GameConfigurationPersistanceSingleton__initFields%(this%)
    Return 0
    Return 0
End Function
Function GameConfigurationPersistanceSingleton__s_getInstance_0%()
    GameConfigurationPersistanceSingleton__clinit()
    Return GameConfigurationPersistanceSingleton__sget_GAME_PERSISTANCE()
    Return 0
    Return 0
End Function
Function GameConfigurationPersistanceSingleton__init_0%(this%)
    KeyValuePersistance__init_1(this, jgetf_SAVED_GAME_CONFIGURATION_RECORD_ID(GamePersistanceStrings__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameConfigurationPersistanceSingleton__initFields(this)
    Return 0
    Return 0
End Function
Function GameConfigurationPersistanceSingleton__new_0%()
    Local this%
    GameConfigurationPersistanceSingleton__clinit()
    this = jnew(jcid_GameConfigurationPersistanceSingleton, jsize_GameConfigurationPersistanceSingleton)
    GameConfigurationPersistanceSingleton__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function

