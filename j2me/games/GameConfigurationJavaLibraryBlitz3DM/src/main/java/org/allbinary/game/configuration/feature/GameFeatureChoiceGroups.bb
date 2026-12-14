; jpackage org.allbinary.game.configuration.feature
; jclass GameFeatureChoiceGroups extends Object
; jfield GameFeatureChoiceGroups hashtable
Global GameFeatureChoiceGroups__sinit% = 0
Global GameFeatureChoiceGroups__sv_gameFeatureChoiceGroupsExclusive% = 0
Function GameFeatureChoiceGroups__sget_gameFeatureChoiceGroupsExclusive%()
    GameFeatureChoiceGroups__clinit()
    Return GameFeatureChoiceGroups__sv_gameFeatureChoiceGroupsExclusive
    Return 0
End Function
Function GameFeatureChoiceGroups__sset_gameFeatureChoiceGroupsExclusive%(v%)
    GameFeatureChoiceGroups__clinit()
    GameFeatureChoiceGroups__sv_gameFeatureChoiceGroupsExclusive = v
    Return v
    Return 0
End Function
Global GameFeatureChoiceGroups__sv_gameFeatureChoiceGroupsMultiple% = 0
Function GameFeatureChoiceGroups__sget_gameFeatureChoiceGroupsMultiple%()
    GameFeatureChoiceGroups__clinit()
    Return GameFeatureChoiceGroups__sv_gameFeatureChoiceGroupsMultiple
    Return 0
End Function
Function GameFeatureChoiceGroups__sset_gameFeatureChoiceGroupsMultiple%(v%)
    GameFeatureChoiceGroups__clinit()
    GameFeatureChoiceGroups__sv_gameFeatureChoiceGroupsMultiple = v
    Return v
    Return 0
End Function
Function GameFeatureChoiceGroups__clinit%()
    If (GameFeatureChoiceGroups__sinit <> 0) Then
        Return 0
    EndIf
    GameFeatureChoiceGroups__sinit = 1
    Object__clinit()
    GameFeatureChoiceGroups__sv_gameFeatureChoiceGroupsExclusive = GameFeatureChoiceGroups__new_0()
    GameFeatureChoiceGroups__sv_gameFeatureChoiceGroupsMultiple = GameFeatureChoiceGroups__new_0()
    Return 0
    Return 0
End Function
Function GameFeatureChoiceGroups__initFields%(this%)
    GameFeatureChoiceGroups__uset_hashtable(this, jm_createHashtable_0(StdUtil__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GameFeatureChoiceGroups__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameFeatureChoiceGroups__initFields(this)
    Return 0
    Return 0
End Function
Function GameFeatureChoiceGroups__new_0%()
    Local this%
    GameFeatureChoiceGroups__clinit()
    this = jnew(jcid_GameFeatureChoiceGroups, jsize_GameFeatureChoiceGroups)
    GameFeatureChoiceGroups__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function GameFeatureChoiceGroups__s_getExclusiveInstance_0%()
    GameFeatureChoiceGroups__clinit()
    Return GameFeatureChoiceGroups__sget_gameFeatureChoiceGroupsExclusive()
    Return 0
    Return 0
End Function
Function GameFeatureChoiceGroups__s_getMultipleInstance_0%()
    GameFeatureChoiceGroups__clinit()
    Return GameFeatureChoiceGroups__sget_gameFeatureChoiceGroupsMultiple()
    Return 0
    Return 0
End Function
Function GameFeatureChoiceGroups__m_get_0%(this%)
    Return GameFeatureChoiceGroups__uget_hashtable(this)
    Return 0
    Return 0
End Function
Function GameFeatureChoiceGroups__m_add_2__pSO%(this%, p_name%, p_list%)
    Local l_name%, l_list%
    l_name = p_name
    l_list = p_list
    jm_put_2__hSO__xString_BasicArrayList(GameFeatureChoiceGroups__uget_hashtable(this), l_name, l_list)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

