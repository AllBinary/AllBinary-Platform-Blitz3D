; jpackage org.allbinary.game.configuration.feature
; jclass InGameFeatureChoiceGroups extends Object
; jfield InGameFeatureChoiceGroups hashtable
Global InGameFeatureChoiceGroups__sinit% = 0
Global InGameFeatureChoiceGroups__sv_gameFeatureChoiceGroupsExclusive% = 0
Function InGameFeatureChoiceGroups__sget_gameFeatureChoiceGroupsExclusive%()
    InGameFeatureChoiceGroups__clinit()
    Return InGameFeatureChoiceGroups__sv_gameFeatureChoiceGroupsExclusive
    Return 0
End Function
Function InGameFeatureChoiceGroups__sset_gameFeatureChoiceGroupsExclusive%(v%)
    InGameFeatureChoiceGroups__clinit()
    InGameFeatureChoiceGroups__sv_gameFeatureChoiceGroupsExclusive = v
    Return v
    Return 0
End Function
Global InGameFeatureChoiceGroups__sv_gameFeatureChoiceGroupsMultiple% = 0
Function InGameFeatureChoiceGroups__sget_gameFeatureChoiceGroupsMultiple%()
    InGameFeatureChoiceGroups__clinit()
    Return InGameFeatureChoiceGroups__sv_gameFeatureChoiceGroupsMultiple
    Return 0
End Function
Function InGameFeatureChoiceGroups__sset_gameFeatureChoiceGroupsMultiple%(v%)
    InGameFeatureChoiceGroups__clinit()
    InGameFeatureChoiceGroups__sv_gameFeatureChoiceGroupsMultiple = v
    Return v
    Return 0
End Function
Function InGameFeatureChoiceGroups__clinit%()
    If (InGameFeatureChoiceGroups__sinit <> 0) Then
        Return 0
    EndIf
    InGameFeatureChoiceGroups__sinit = 1
    Object__clinit()
    InGameFeatureChoiceGroups__sv_gameFeatureChoiceGroupsExclusive = InGameFeatureChoiceGroups__new_0()
    InGameFeatureChoiceGroups__sv_gameFeatureChoiceGroupsMultiple = InGameFeatureChoiceGroups__new_0()
    Return 0
    Return 0
End Function
Function InGameFeatureChoiceGroups__initFields%(this%)
    InGameFeatureChoiceGroups__uset_hashtable(this, jm_createHashtable_0(StdUtil__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function InGameFeatureChoiceGroups__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    InGameFeatureChoiceGroups__initFields(this)
    Return 0
    Return 0
End Function
Function InGameFeatureChoiceGroups__new_0%()
    Local this%
    InGameFeatureChoiceGroups__clinit()
    this = jnew(jcid_InGameFeatureChoiceGroups, jsize_InGameFeatureChoiceGroups)
    InGameFeatureChoiceGroups__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function InGameFeatureChoiceGroups__s_getExclusiveInstance_0%()
    InGameFeatureChoiceGroups__clinit()
    Return InGameFeatureChoiceGroups__sget_gameFeatureChoiceGroupsExclusive()
    Return 0
    Return 0
End Function
Function InGameFeatureChoiceGroups__s_getMultipleInstance_0%()
    InGameFeatureChoiceGroups__clinit()
    Return InGameFeatureChoiceGroups__sget_gameFeatureChoiceGroupsMultiple()
    Return 0
    Return 0
End Function
Function InGameFeatureChoiceGroups__m_get_0%(this%)
    Return InGameFeatureChoiceGroups__uget_hashtable(this)
    Return 0
    Return 0
End Function
Function InGameFeatureChoiceGroups__m_add_2__pSO%(this%, p_name%, p_list%)
    Local l_name%, l_list%
    l_name = p_name
    l_list = p_list
    jm_put_2__hSO__xString_BasicArrayList(InGameFeatureChoiceGroups__uget_hashtable(this), l_name, l_list)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

