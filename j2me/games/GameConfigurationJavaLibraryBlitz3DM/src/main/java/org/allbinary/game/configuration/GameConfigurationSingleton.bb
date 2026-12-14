; jpackage org.allbinary.game.configuration
; jclass GameConfigurationSingleton extends Object
; jfield GameConfigurationSingleton list hashtable
Global GameConfigurationSingleton__sinit% = 0
Global GameConfigurationSingleton__sv_SINGLETON% = 0
Function GameConfigurationSingleton__sget_SINGLETON%()
    GameConfigurationSingleton__clinit()
    Return GameConfigurationSingleton__sv_SINGLETON
    Return 0
End Function
Function GameConfigurationSingleton__sset_SINGLETON%(v%)
    GameConfigurationSingleton__clinit()
    GameConfigurationSingleton__sv_SINGLETON = v
    Return v
    Return 0
End Function
Function GameConfigurationSingleton__clinit%()
    If (GameConfigurationSingleton__sinit <> 0) Then
        Return 0
    EndIf
    GameConfigurationSingleton__sinit = 1
    Object__clinit()
    GameConfigurationSingleton__sv_SINGLETON = GameConfigurationSingleton__new_0()
    Return 0
    Return 0
End Function
Function GameConfigurationSingleton__initFields%(this%)
    Return 0
    Return 0
End Function
Function GameConfigurationSingleton__s_getInstance_0%()
    GameConfigurationSingleton__clinit()
    Return GameConfigurationSingleton__sget_SINGLETON()
    Return 0
    Return 0
End Function
Function GameConfigurationSingleton__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameConfigurationSingleton__initFields(this)
    GameConfigurationSingleton__uset_list(this, BasicArrayListD__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameConfigurationSingleton__uset_hashtable(this, jm_createHashtable_0(StdUtil__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GameConfigurationSingleton__new_0%()
    Local this%
    GameConfigurationSingleton__clinit()
    this = jnew(jcid_GameConfigurationSingleton, jsize_GameConfigurationSingleton)
    GameConfigurationSingleton__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function GameConfigurationSingleton__m_getInstanceByName_1__pS%(this%, p_name%)
    Local l_name%
    l_name = p_name
    Return jm_get_1__hS(GameConfigurationSingleton__uget_hashtable(this), l_name)
    Return 0
    Return 0
End Function
Function GameConfigurationSingleton__m_getOptionsBasicArrayList_0%(this%)
    Return GameConfigurationSingleton__uget_list(this)
    Return 0
    Return 0
End Function
Function GameConfigurationSingleton__m_add_1__pO%(this%, p_gameConfiguration%)
    Local l_gameConfiguration%
    l_gameConfiguration = p_gameConfiguration
    jm_add_1__hO__xGameConfiguration(GameConfigurationSingleton__uget_list(this), l_gameConfiguration)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GameConfigurationSingleton__m_getHashtable_0%(this%)
    Return GameConfigurationSingleton__uget_hashtable(this)
    Return 0
    Return 0
End Function

