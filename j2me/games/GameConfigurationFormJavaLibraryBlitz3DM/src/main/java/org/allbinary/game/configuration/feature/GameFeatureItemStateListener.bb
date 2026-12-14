; jpackage org.allbinary.game.configuration.feature
; jclass GameFeatureItemStateListener extends Object implements ItemStateListener
; jfield GameFeatureItemStateListener logUtil gameOptionsForm
Global GameFeatureItemStateListener__sinit% = 0
Global GameFeatureItemStateListener__sv_toggleList% = 0
Function GameFeatureItemStateListener__sget_toggleList%()
    GameFeatureItemStateListener__clinit()
    Return GameFeatureItemStateListener__sv_toggleList
    Return 0
End Function
Function GameFeatureItemStateListener__sset_toggleList%(v%)
    GameFeatureItemStateListener__clinit()
    GameFeatureItemStateListener__sv_toggleList = v
    Return v
    Return 0
End Function
Function GameFeatureItemStateListener__clinit%()
    If (GameFeatureItemStateListener__sinit <> 0) Then
        Return 0
    EndIf
    GameFeatureItemStateListener__sinit = 1
    Object__clinit()
    GameFeatureItemStateListener__sv_toggleList = BasicArrayListD__new_0()
    Return 0
    Return 0
End Function
Function GameFeatureItemStateListener__initFields%(this%)
    GameFeatureItemStateListener__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GameFeatureItemStateListener__init_1%(this%, p_gameOptionsForm%)
    Local l_gameOptionsForm%, l_gameFeatureFactory%
    l_gameOptionsForm = p_gameOptionsForm
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameFeatureItemStateListener__initFields(this)
    GameFeatureItemStateListener__uset_gameOptionsForm(this, l_gameOptionsForm)
    l_gameFeatureFactory = GameFeatureFactory__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameFeatureItemStateListener__s_add_1__hU(jgetf_ARTIFICIAL_INTELLEGENCE_PROCESSOR(l_gameFeatureFactory))
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameFeatureItemStateListener__s_add_1__hU(jgetf_COLLIDABLE_INTERFACE_LAYER_PROCESSOR(l_gameFeatureFactory))
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameFeatureItemStateListener__s_add_1__hU(jgetf_DAMAGE_FLOATERS(l_gameFeatureFactory))
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameFeatureItemStateListener__s_add_1__hU(jgetf_DROPPED_ITEMS(l_gameFeatureFactory))
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameFeatureItemStateListener__s_add_1__hU(jgetf_GAME_INPUT_LAYER_PROCESSOR(l_gameFeatureFactory))
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameFeatureItemStateListener__s_add_1__hU(jgetf_HEALTH_BARS(l_gameFeatureFactory))
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameFeatureItemStateListener__s_add_1__hU(jgetf_SOUND(l_gameFeatureFactory))
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameFeatureItemStateListener__s_add_1__hU(jgetf_TICKABLE_LAYER_PROCESSOR(l_gameFeatureFactory))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GameFeatureItemStateListener__new_1%(p_gameOptionsForm%)
    Local this%
    GameFeatureItemStateListener__clinit()
    this = jnew(jcid_GameFeatureItemStateListener, jsize_GameFeatureItemStateListener)
    GameFeatureItemStateListener__init_1(this, p_gameOptionsForm)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function GameFeatureItemStateListener__s_add_1__pO%(p_gameFeature%)
    Local l_gameFeature%
    GameFeatureItemStateListener__clinit()
    l_gameFeature = p_gameFeature
    If (jm_contains_1__hO__xGameFeature(GameFeatureItemStateListener__sget_toggleList(), l_gameFeature) = 0) Then
        jm_add_1__hO__xGameFeature(GameFeatureItemStateListener__sget_toggleList(), l_gameFeature)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function GameFeatureItemStateListener__m_itemStateChanged_1__pO%(this%, p_item%)
    Local l_item%, l_itemLabel%, l_gameFeatureUtil%, jt_0%, l_e%, l_commonStrings%
    l_item = p_item
    Repeat
        l_itemLabel = jm_getLabel_0(l_item)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_putF_3__hSOS(GameFeatureItemStateListener__uget_logUtil(this), jm_toString_0(jm_append_1__hS(jm_append_1__hS(StringMaker__new_0(), jgetf_ITEM_LABEL(CommonLabels__s_getInstance_0())), l_itemLabel)), this, jr_str(jls_af349e97947dec35))
        If (jexc <> 0) Then
            Exit
        EndIf
        If jisa(jclass(l_item), jcid_GameConfigurationGauge) Then
            jm_change_2__hOO(GameConfigurationUtil__s_getInstance_0(), GameFeatureItemStateListener__uget_gameOptionsForm(this), l_item)
            If (jexc <> 0) Then
                Exit
            EndIf
        ElseIf jisa(jclass(l_item), jcid_ChoiceGroup) Then
            l_gameFeatureUtil = GameFeatureUtil__s_getInstance_0()
            If (jexc <> 0) Then
                Exit
            EndIf
            If (jm_isExclusive_1__hS(l_gameFeatureUtil, l_itemLabel) <> 0) Then
                jm_updateExclusiveForChoiceGroup_1__hO__xChoiceGroup(l_gameFeatureUtil, l_item)
                If (jexc <> 0) Then
                    Exit
                EndIf
            Else
                jm_updateMultiple_1__hO__xChoiceGroup(l_gameFeatureUtil, l_item)
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
        EndIf
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        l_commonStrings = CommonStrings__s_getInstance_0()
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_put_4__hSOSU(GameFeatureItemStateListener__uget_logUtil(this), jgetf_EXCEPTION(l_commonStrings), this, jr_str(jls_af349e97947dec35), l_e)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_af349e97947dec35 "itemStateChanged"

