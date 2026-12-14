; jpackage org.allbinary.game.configuration.feature
; jclass GameFeatureUtil extends Object
; jfield GameFeatureUtil logUtil tsUtil enumerationUtil ON_GAME_FEATURE_CHANGE GAME_FEATURE_CHANGED
Global GameFeatureUtil__sinit% = 0
Global GameFeatureUtil__sv_instance% = 0
Function GameFeatureUtil__sget_instance%()
    GameFeatureUtil__clinit()
    Return GameFeatureUtil__sv_instance
    Return 0
End Function
Function GameFeatureUtil__sset_instance%(v%)
    GameFeatureUtil__clinit()
    GameFeatureUtil__sv_instance = v
    Return v
    Return 0
End Function
Function GameFeatureUtil__clinit%()
    If (GameFeatureUtil__sinit <> 0) Then
        Return 0
    EndIf
    GameFeatureUtil__sinit = 1
    Object__clinit()
    GameFeatureUtil__sv_instance = GameFeatureUtil__new_0()
    Return 0
    Return 0
End Function
Function GameFeatureUtil__initFields%(this%)
    GameFeatureUtil__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameFeatureUtil__uset_tsUtil(this, TsUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameFeatureUtil__uset_enumerationUtil(this, EnumerationUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameFeatureUtil__uset_ON_GAME_FEATURE_CHANGE(this, jr_str(jls_3678b383b358c8e1))
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameFeatureUtil__uset_GAME_FEATURE_CHANGED(this, jr_str(jls_faf783f7b1bf0062))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GameFeatureUtil__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return GameFeatureUtil__initFields(this)
    Return 0
End Function
Function GameFeatureUtil__new_0%()
    Local this%
    GameFeatureUtil__clinit()
    this = jnew(jcid_GameFeatureUtil, jsize_GameFeatureUtil)
    GameFeatureUtil__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function GameFeatureUtil__s_getInstance_0%()
    GameFeatureUtil__clinit()
    Return GameFeatureUtil__sget_instance()
    Return 0
    Return 0
End Function
Function GameFeatureUtil__m_setDefault_1__pO%(this%, p_choiceGroup%)
    Local l_choiceGroup%, l_stringBuffer%, l_METHOD_NAME%, l_SELECTED_ARRAY_RETURN%, l_SELECTED_SEP%
    Local l_selectedArray_return%, l_total%, l_features%, l_index%, jfirst_N75258%, l_isSelected%
    Local l_selectedChoiceLabel%, l_gameFeature%
    l_choiceGroup = p_choiceGroup
    l_stringBuffer = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_METHOD_NAME = jr_str(jls_d16b26f218cfb8cd)
    l_SELECTED_ARRAY_RETURN = jr_str(jls_7fc14b42e869feba)
    l_SELECTED_SEP = jr_str(jls_c2f23c359105ac30)
    l_selectedArray_return = jr_newArray(jm_size_0(l_choiceGroup))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_total = jm_getSelectedFlags_1__hA(l_choiceGroup, l_selectedArray_return)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_f3761798349ce3be))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendint_1__hI(l_stringBuffer, l_total)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_putF_3__hSOS(GameFeatureUtil__uget_logUtil(this), jm_toString_0(l_stringBuffer), this, l_METHOD_NAME)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_features = Features__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = 0
    jfirst_N75258 = 1
    Repeat
        If (Not jfirst_N75258) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N75258 = 0
        If (Not (l_index < jr_alen(l_selectedArray_return))) Then
            Exit
        EndIf
        l_isSelected = jr_aget(l_selectedArray_return, l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_delete_2__hII(l_stringBuffer, 0, jm_length_0(l_stringBuffer))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_append_1__hS(l_stringBuffer, l_SELECTED_ARRAY_RETURN)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_appendint_1__hI(l_stringBuffer, l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_append_1__hS(l_stringBuffer, l_SELECTED_SEP)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_appendboolean_1__hZ(l_stringBuffer, l_isSelected)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_putF_3__hSOS(GameFeatureUtil__uget_logUtil(this), jm_toString_0(l_stringBuffer), this, l_METHOD_NAME)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_selectedChoiceLabel = jm_getString_1__hI(l_choiceGroup, l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_gameFeature = Feature__s_getInstance_1__hS(l_selectedChoiceLabel)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_isDefault_1__hO__xFeature(l_features, l_gameFeature) <> 0) Then
            jm_add_1__hO__xFeature(l_features, l_gameFeature)
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_setSelectedIndex_2__hIZ(l_choiceGroup, l_index, 1)
            If (jexc <> 0) Then
                Exit
            EndIf
        Else
            jm_remove_1__hO__xFeature(l_features, l_gameFeature)
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_setSelectedIndex_2__hIZ(l_choiceGroup, l_index, 0)
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GameFeatureUtil__m_updateMultiple_1__pO%(this%, p_choiceGroup%)
    Local l_choiceGroup%, l_stringBuffer%, l_METHOD_NAME%, l_SELECTED_ARRAY_RETURN%, l_SELECTED_SEP%
    Local l_selectedArray_return%, l_total%, l_features%, l_index%, jfirst_N76360%, l_isSelected%
    Local l_selectedChoiceLabel%, l_gameFeature%, jt_0%, jt_1%
    l_choiceGroup = p_choiceGroup
    l_stringBuffer = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_METHOD_NAME = jr_str(jls_e09df37815a13d91)
    l_SELECTED_ARRAY_RETURN = jr_str(jls_7fc14b42e869feba)
    l_SELECTED_SEP = jr_str(jls_c2f23c359105ac30)
    l_selectedArray_return = jr_newArray(jm_size_0(l_choiceGroup))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_total = jm_getSelectedFlags_1__hA(l_choiceGroup, l_selectedArray_return)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_f3761798349ce3be))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendint_1__hI(l_stringBuffer, l_total)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_putF_3__hSOS(GameFeatureUtil__uget_logUtil(this), jm_toString_0(l_stringBuffer), this, l_METHOD_NAME)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_features = Features__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = 0
    jfirst_N76360 = 1
    Repeat
        If (Not jfirst_N76360) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N76360 = 0
        If (Not (l_index < jr_alen(l_selectedArray_return))) Then
            Exit
        EndIf
        l_isSelected = jr_aget(l_selectedArray_return, l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_delete_2__hII(l_stringBuffer, 0, jm_length_0(l_stringBuffer))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_append_1__hS(l_stringBuffer, l_SELECTED_ARRAY_RETURN)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_appendint_1__hI(l_stringBuffer, l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_append_1__hS(l_stringBuffer, l_SELECTED_SEP)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_appendboolean_1__hZ(l_stringBuffer, l_isSelected)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_putF_3__hSOS(GameFeatureUtil__uget_logUtil(this), jm_toString_0(l_stringBuffer), this, l_METHOD_NAME)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_selectedChoiceLabel = jm_getString_1__hI(l_choiceGroup, l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_gameFeature = Feature__s_getInstance_1__hS(l_selectedChoiceLabel)
        If (jexc <> 0) Then
            Exit
        EndIf
        jt_0 = (l_isSelected = 0)
        If jt_0 Then
            jt_0 = (jm_isFeature_1__hO__xFeature(l_features, l_gameFeature) <> 0)
        EndIf
        If jt_0 Then
            jm_remove_1__hO__xFeature(l_features, l_gameFeature)
            If (jexc <> 0) Then
                Exit
            EndIf
        Else
            jt_1 = (l_isSelected <> 0)
            If jt_1 Then
                jt_1 = (jm_isFeature_1__hO__xFeature(l_features, l_gameFeature) = 0)
            EndIf
            If jt_1 Then
                jm_add_1__hO__xFeature(l_features, l_gameFeature)
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GameFeatureUtil__m_updateExclusiveForChoiceGroup_1__pO%(this%, p_choiceGroup%)
    Local l_choiceGroup%, l_stringBuffer%, l_METHOD_NAME%, l_SELECTED_ARRAY_RETURN%, l_SELECTED_SEP%
    Local l_selectedArray_return%, l_total%, l_index%, jfirst_N77416%, l_isSelected%, l_selectedChoiceLabel%
    l_choiceGroup = p_choiceGroup
    l_stringBuffer = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_METHOD_NAME = jr_str(jls_a40b0f2a7e2bf625)
    l_SELECTED_ARRAY_RETURN = jr_str(jls_7fc14b42e869feba)
    l_SELECTED_SEP = jr_str(jls_c2f23c359105ac30)
    l_selectedArray_return = jr_newArray(jm_size_0(l_choiceGroup))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_total = jm_getSelectedFlags_1__hA(l_choiceGroup, l_selectedArray_return)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_23349de642251f6a))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendint_1__hI(l_stringBuffer, l_total)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_putF_3__hSOS(GameFeatureUtil__uget_logUtil(this), jm_toString_0(l_stringBuffer), this, l_METHOD_NAME)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = 0
    jfirst_N77416 = 1
    Repeat
        If (Not jfirst_N77416) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N77416 = 0
        If (Not (l_index < jr_alen(l_selectedArray_return))) Then
            Exit
        EndIf
        l_isSelected = jr_aget(l_selectedArray_return, l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_delete_2__hII(l_stringBuffer, 0, jm_length_0(l_stringBuffer))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_append_1__hS(l_stringBuffer, l_SELECTED_ARRAY_RETURN)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_appendint_1__hI(l_stringBuffer, l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_append_1__hS(l_stringBuffer, l_SELECTED_SEP)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_appendboolean_1__hZ(l_stringBuffer, l_isSelected)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_putF_3__hSOS(GameFeatureUtil__uget_logUtil(this), jm_toString_0(l_stringBuffer), this, l_METHOD_NAME)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (l_isSelected <> 0) Then
            l_selectedChoiceLabel = jm_getString_1__hI(l_choiceGroup, l_index)
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_updateExclusive_1__hS(this, l_selectedChoiceLabel)
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GameFeatureUtil__m_isExclusive_1__pS%(this%, p_itemLabel%)
    Local l_itemLabel%, l_enumeration%, l_name%
    l_itemLabel = p_itemLabel
    l_enumeration = jm_keys_0(jm_get_0(GameFeatureChoiceGroups__s_getExclusiveInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_name = 0
    While (jm_hasMoreElements_1__hO__xEnumeration(GameFeatureUtil__uget_enumerationUtil(this), l_enumeration) <> 0)
        l_name = jm_nextElement_1__hO__xEnumeration(GameFeatureUtil__uget_enumerationUtil(this), l_enumeration)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_compareTo_2__hSS(GameFeatureUtil__uget_tsUtil(this), l_itemLabel, l_name) = 0) Then
            Return 1
        EndIf
    Wend
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
    Return 0
End Function
Function GameFeatureUtil__m_updateExclusive_1__pS%(this%, p_selectedChoiceLabel%)
    Local l_selectedChoiceLabel%, l_gameFeature%, l_hashtable%, l_objectArray%, l_basicArrayList%
    Local l_anyType%, l_size%, l_index%, jfirst_N78641%
    l_selectedChoiceLabel = p_selectedChoiceLabel
    jm_putF_3__hSOS(GameFeatureUtil__uget_logUtil(this), jm_toString_0(jm_append_1__hS(jm_append_1__hS(StringMaker__new_0(), jgetf_ITEM_LABEL(CommonLabels__s_getInstance_0())), l_selectedChoiceLabel)), this, jr_str(jls_a40b0f2a7e2bf625))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_gameFeature = Feature__s_getInstance_1__hS(l_selectedChoiceLabel)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_hashtable = jm_get_0(GameFeatureChoiceGroups__s_getExclusiveInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_objectArray = jm_getKeysAsArray_1__hO__xABHashtable(HashtableUtil__s_getInstance_0(), l_hashtable)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_basicArrayList = 0
    l_anyType = 0
    l_size = jr_alen(l_objectArray)
    l_index = 0
    jfirst_N78641 = 1
    Repeat
        If (Not jfirst_N78641) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N78641 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        l_anyType = jr_aget(l_objectArray, l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_basicArrayList = jm_get_1__hO__xAny(l_hashtable, l_anyType)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_updateExclusiveList_2__hOO__xFeature_BasicArrayList(this, l_gameFeature, l_basicArrayList)
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GameFeatureUtil__m_updateExclusiveList_2__pOO%(this%, p_gameFeature%, p_list%)
    Local l_gameFeature%, l_list%, l_features%, l_addIndex%, l_size%, l_index%, jfirst_N79084%
    l_gameFeature = p_gameFeature
    l_list = p_list
    If (jm_contains_1__hO__xFeature(l_list, l_gameFeature) <> 0) Then
        l_features = Features__s_getInstance_0()
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_addIndex = jm_indexOf_1__hO__xFeature(l_list, l_gameFeature)
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_size = jm_size_0(l_list)
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_index = 0
        jfirst_N79084 = 1
        Repeat
            If (Not jfirst_N79084) Then
                l_index = (l_index + 1)
            EndIf
            jfirst_N79084 = 0
            If (Not (l_index < l_size)) Then
                Exit
            EndIf
            If (l_addIndex <> l_index) Then
                jm_remove_1__hO__xFeature(l_features, jr_aget(jgetf_objectArray(l_list), l_index))
                If (jexc <> 0) Then
                    Exit
                EndIf
            Else
                jm_add_1__hO__xFeature(l_features, jr_aget(jgetf_objectArray(l_list), l_index))
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
        Forever
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_23349de642251f6a "Exclusive Total Choices: 1=="
; jstr jls_3678b383b358c8e1 "onGameFeatureChange"
; jstr jls_7fc14b42e869feba "selectedArray_return["
; jstr jls_a40b0f2a7e2bf625 "updateExclusive"
; jstr jls_c2f23c359105ac30 "] = "
; jstr jls_d16b26f218cfb8cd "setDefault"
; jstr jls_e09df37815a13d91 "updateMultiple"
; jstr jls_f3761798349ce3be "Multiple Total Choices: "
; jstr jls_faf783f7b1bf0062 "Game Feature Changed: "

