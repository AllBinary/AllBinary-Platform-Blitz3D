; jpackage org.allbinary.game.configuration.feature
; jclass GameFeatureFormUtil extends Object
; jfield GameFeatureFormUtil logUtil meUtil
Global GameFeatureFormUtil__sinit% = 0
Global GameFeatureFormUtil__sv_instance% = 0
Function GameFeatureFormUtil__sget_instance%()
    GameFeatureFormUtil__clinit()
    Return GameFeatureFormUtil__sv_instance
    Return 0
End Function
Function GameFeatureFormUtil__sset_instance%(v%)
    GameFeatureFormUtil__clinit()
    GameFeatureFormUtil__sv_instance = v
    Return v
    Return 0
End Function
Function GameFeatureFormUtil__clinit%()
    If (GameFeatureFormUtil__sinit <> 0) Then
        Return 0
    EndIf
    GameFeatureFormUtil__sinit = 1
    Object__clinit()
    GameFeatureFormUtil__sv_instance = GameFeatureFormUtil__new_0()
    Return 0
    Return 0
End Function
Function GameFeatureFormUtil__initFields%(this%)
    GameFeatureFormUtil__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameFeatureFormUtil__uset_meUtil(this, MIDPUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GameFeatureFormUtil__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return GameFeatureFormUtil__initFields(this)
    Return 0
End Function
Function GameFeatureFormUtil__new_0%()
    Local this%
    GameFeatureFormUtil__clinit()
    this = jnew(jcid_GameFeatureFormUtil, jsize_GameFeatureFormUtil)
    GameFeatureFormUtil__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function GameFeatureFormUtil__s_getInstance_0%()
    GameFeatureFormUtil__clinit()
    Return GameFeatureFormUtil__sget_instance()
    Return 0
    Return 0
End Function
Function GameFeatureFormUtil__m_getChoiceGroup_3__pOSI%(this%, p_hashtable%, p_name%, p_option%)
    Local l_hashtable%, l_name%, l_option%, l_stringMaker%, l_choiceGroup%, l_list%, l_features%
    Local l_ADD_CHOICE%, l_GET_CHOICE_GROUP%, l_size%, l_index%, jfirst_N81198%, l_gameFeature%
    l_hashtable = p_hashtable
    l_name = p_name
    l_option = p_option
    l_stringMaker = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_choiceGroup = ChoiceGroup__new_4(l_name, l_option, jm_getArrayInstance_0(StringUtil__s_getInstance_0()), NullImage__sget_NULL_IMAGE_ARRAY())
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_list = jm_get_1__hO__xAny(l_hashtable, l_name)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_features = Features__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_ADD_CHOICE = jr_str(jls_df8e5641f3962146)
    l_GET_CHOICE_GROUP = jr_str(jls_49baed6e3bd28153)
    l_size = jm_size_0(l_list)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = 0
    jfirst_N81198 = 1
    Repeat
        If (Not jfirst_N81198) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N81198 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        l_gameFeature = jr_aget(jgetf_objectArray(l_list), l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_delete_2__hII(l_stringMaker, 0, jm_length_0(l_stringMaker))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_putF_3__hSOS(GameFeatureFormUtil__uget_logUtil(this), jm_toString_0(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(l_stringMaker, l_name), l_ADD_CHOICE), jm_toString_0(l_gameFeature))), this, l_GET_CHOICE_GROUP)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_append_2__hSU(l_choiceGroup, jm_toString_0(l_gameFeature), NullImage__sget_NULL_IMAGE())
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_isFeature_1__hO__xFeature(l_features, l_gameFeature) <> 0) Then
            jm_setSelectedIndex_2__hIZ(l_choiceGroup, l_index, 1)
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_choiceGroup
    Return 0
    Return 0
End Function
Function GameFeatureFormUtil__m_addChoiceGroup_3__pOOI%(this%, p_form%, p_hashtable%, p_option%)
    Local l_form%, l_hashtable%, l_option%, l_stringMaker%, l_ADDING_CHOICE_GROUP%, l_ADD_CHOICE_GROUP%
    Local l_size%, l_objectArray%, l_name%, l_index%, jfirst_N82015%
    l_form = p_form
    l_hashtable = p_hashtable
    l_option = p_option
    l_stringMaker = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_ADDING_CHOICE_GROUP = jr_str(jls_979a428bc4f57088)
    l_ADD_CHOICE_GROUP = jr_str(jls_11b7240038a2faaa)
    l_size = jm_size_0(l_hashtable)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_objectArray = jm_getKeysAsArray_1__hO__xABHashtable(HashtableUtil__s_getInstance_0(), l_hashtable)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_name = 0
    l_index = 0
    jfirst_N82015 = 1
    Repeat
        If (Not jfirst_N82015) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N82015 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        l_name = jr_aget(l_objectArray, l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_delete_2__hII(l_stringMaker, 0, jm_length_0(l_stringMaker))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_putF_3__hSOS(GameFeatureFormUtil__uget_logUtil(this), jm_toString_0(jm_append_1__hS(jm_append_1__hS(l_stringMaker, l_ADDING_CHOICE_GROUP), l_name)), this, l_ADD_CHOICE_GROUP)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_appendItem_2__hOO(GameFeatureFormUtil__uget_meUtil(this), l_form, jm_getChoiceGroup_3__hOSI__xABHashtable_String_int(this, l_hashtable, l_name, l_option))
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
Function GameFeatureFormUtil__m_setDefault_1__pO%(this%, p_form%)
    Local l_form%, l_size%, l_index%, jfirst_N82505%, l_item%
    l_form = p_form
    l_size = jm_size_0(l_form)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = 0
    jfirst_N82505 = 1
    Repeat
        If (Not jfirst_N82505) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N82505 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        l_item = jm_get_1__hI(l_form, l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        If jisa(jclass(l_item), jcid_GameConfigurationGauge) Then
            jm_setDefault_1__hO__xGameConfigurationGauge(GameConfigurationUtil__s_getInstance_0(), l_item)
            If (jexc <> 0) Then
                Exit
            EndIf
        ElseIf jisa(jclass(l_item), jcid_ChoiceGroup) Then
            jm_setDefault_1__hO__xChoiceGroup(GameFeatureUtil__s_getInstance_0(), l_item)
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
; jstr jls_11b7240038a2faaa "addChoiceGroup"
; jstr jls_49baed6e3bd28153 "getChoiceGroup"
; jstr jls_979a428bc4f57088 "Adding Choice Group: "
; jstr jls_df8e5641f3962146 ": Adding Choice: "

