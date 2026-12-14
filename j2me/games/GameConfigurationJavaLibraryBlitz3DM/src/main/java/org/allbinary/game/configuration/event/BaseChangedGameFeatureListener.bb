; jpackage org.allbinary.game.configuration.event
; jclass BaseChangedGameFeatureListener extends Object implements GameFeatureListenerInterface
; jfield BaseChangedGameFeatureListener logUtil gameFeatureUtil list changed
Global BaseChangedGameFeatureListener__sinit% = 0
Function BaseChangedGameFeatureListener__clinit%()
    If (BaseChangedGameFeatureListener__sinit <> 0) Then
        Return 0
    EndIf
    BaseChangedGameFeatureListener__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function BaseChangedGameFeatureListener__initFields%(this%)
    BaseChangedGameFeatureListener__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    BaseChangedGameFeatureListener__uset_gameFeatureUtil(this, GameFeatureUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    BaseChangedGameFeatureListener__uset_list(this, BasicArrayListD__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    BaseChangedGameFeatureListener__uset_changed(this, 1)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BaseChangedGameFeatureListener__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return BaseChangedGameFeatureListener__initFields(this)
    Return 0
End Function
Function BaseChangedGameFeatureListener__new_0%()
    Local this%
    BaseChangedGameFeatureListener__clinit()
    this = jnew(jcid_BaseChangedGameFeatureListener, jsize_BaseChangedGameFeatureListener)
    BaseChangedGameFeatureListener__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function BaseChangedGameFeatureListener__m_onEvent_1__pO%(this%, p_eventObject%)
    Local l_eventObject%
    l_eventObject = p_eventObject
    ForcedLogUtil__s_log_2__hSO(jgetf_NOT_IMPLEMENTED(CommonStrings__s_getInstance_0()), this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BaseChangedGameFeatureListener__m_onGameFeatureChange_1__pO%(this%, p_gameFeatureEvent%)
    Local l_gameFeatureEvent%
    l_gameFeatureEvent = p_gameFeatureEvent
    jm_putF_3__hSOS(BaseChangedGameFeatureListener__uget_logUtil(this), jm_toString_0(jm_append_1__hS(jm_append_1__hS(StringMaker__new_0(), jgetf_GAME_FEATURE_CHANGED(BaseChangedGameFeatureListener__uget_gameFeatureUtil(this))), jm_getWhatChanged_0(l_gameFeatureEvent))), this, jgetf_ON_GAME_FEATURE_CHANGE(BaseChangedGameFeatureListener__uget_gameFeatureUtil(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hU(BaseChangedGameFeatureListener__uget_list(this), jm_getGameOption_0(l_gameFeatureEvent))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setChanged_1__hZ(this, 1)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BaseChangedGameFeatureListener__m_add_1__pO%(this%, p_gameFeature%)
    Local l_gameFeature%
    l_gameFeature = p_gameFeature
    jm_add_1__hO__xFeature(BaseChangedGameFeatureListener__uget_list(this), l_gameFeature)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BaseChangedGameFeatureListener__m_remove_1__pO%(this%, p_gameFeature%)
    Local l_gameFeature%
    l_gameFeature = p_gameFeature
    jm_remove_1__hO__xFeature(BaseChangedGameFeatureListener__uget_list(this), l_gameFeature)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BaseChangedGameFeatureListener__m_setChanged_1__pZ%(this%, p_initialized%)
    Local l_initialized%
    l_initialized = p_initialized
    BaseChangedGameFeatureListener__uset_changed(this, l_initialized)
    If (jm_isChanged_0(this) = 0) Then
        jm_clear_0(BaseChangedGameFeatureListener__uget_list(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function BaseChangedGameFeatureListener__m_isChangedFeature_1__pO%(this%, p_gameFeature%)
    Local l_gameFeature%, l_isChanged%, l_stringBuffer%
    l_gameFeature = p_gameFeature
    l_isChanged = jm_contains_1__hO__xFeature(BaseChangedGameFeatureListener__uget_list(this), l_gameFeature)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_stringBuffer = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_f6b18e9ee6c22635))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jm_toString_1__hO__xFeature(StringUtil__s_getInstance_0(), l_gameFeature))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_00db7d915ff8d0d7))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendboolean_1__hZ(l_stringBuffer, jm_isFeature_1__hO__xFeature(Features__s_getInstance_0(), l_gameFeature))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_6d18c68937f4517a))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendboolean_1__hZ(l_stringBuffer, l_isChanged)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_putF_3__hSOS(BaseChangedGameFeatureListener__uget_logUtil(this), jm_toString_0(l_stringBuffer), this, jr_str(jls_4339767add16b387))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_isChanged
    Return 0
    Return 0
End Function
Function BaseChangedGameFeatureListener__m_isChanged_0%(this%)
    Return BaseChangedGameFeatureListener__uget_changed(this)
    Return 0
    Return 0
End Function
; jstr jls_00db7d915ff8d0d7 " isFeature: "
; jstr jls_4339767add16b387 "isChanged"
; jstr jls_6d18c68937f4517a " isChanged: "
; jstr jls_f6b18e9ee6c22635 "GameFeature: "

