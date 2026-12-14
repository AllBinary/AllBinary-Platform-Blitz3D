; jpackage org.allbinary.game.configuration.event
; jclass ChangedGameFeatureListener extends BaseChangedGameFeatureListener
Global ChangedGameFeatureListener__sinit% = 0
Global ChangedGameFeatureListener__sv_gameFeatureListener% = 0
Function ChangedGameFeatureListener__sget_gameFeatureListener%()
    ChangedGameFeatureListener__clinit()
    Return ChangedGameFeatureListener__sv_gameFeatureListener
    Return 0
End Function
Function ChangedGameFeatureListener__sset_gameFeatureListener%(v%)
    ChangedGameFeatureListener__clinit()
    ChangedGameFeatureListener__sv_gameFeatureListener = v
    Return v
    Return 0
End Function
Function ChangedGameFeatureListener__clinit%()
    If (ChangedGameFeatureListener__sinit <> 0) Then
        Return 0
    EndIf
    ChangedGameFeatureListener__sinit = 1
    BaseChangedGameFeatureListener__clinit()
    ChangedGameFeatureListener__sv_gameFeatureListener = ChangedGameFeatureListener__new_0()
    Return 0
    Return 0
End Function
Function ChangedGameFeatureListener__initFields%(this%)
    Return 0
    Return 0
End Function
Function ChangedGameFeatureListener__init_0%(this%)
    BaseChangedGameFeatureListener__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return ChangedGameFeatureListener__initFields(this)
    Return 0
End Function
Function ChangedGameFeatureListener__new_0%()
    Local this%
    ChangedGameFeatureListener__clinit()
    this = jnew(jcid_ChangedGameFeatureListener, jsize_ChangedGameFeatureListener)
    ChangedGameFeatureListener__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ChangedGameFeatureListener__s_getInstance_0%()
    ChangedGameFeatureListener__clinit()
    Return ChangedGameFeatureListener__sget_gameFeatureListener()
    Return 0
    Return 0
End Function
Function ChangedGameFeatureListener__m_isChangedGameConfiguration_1__pO%(this%, p_gameConfiguration%)
    Local l_gameConfiguration%
    l_gameConfiguration = p_gameConfiguration
    Return jm_contains_1__hO__xGameConfiguration(ChangedGameFeatureListener__uget_list(this), l_gameConfiguration)
    Return 0
    Return 0
End Function

