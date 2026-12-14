; jpackage org.allbinary.game.configuration
; jclass GameOptionsForm extends CommandForm
; jfield GameOptionsForm meUtil
Global GameOptionsForm__sinit% = 0
Function GameOptionsForm__clinit%()
    If (GameOptionsForm__sinit <> 0) Then
        Return 0
    EndIf
    GameOptionsForm__sinit = 1
    CommandForm__clinit()
    Return 0
    Return 0
End Function
Function GameOptionsForm__initFields%(this%)
    GameOptionsForm__uset_meUtil(this, MIDPUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GameOptionsForm__init_4%(this%, p_commandListener%, p_title%, p_backgrounBasicColor%, p_foregroundBasicColor%)
    Local l_commandListener%, l_title%, l_backgrounBasicColor%, l_foregroundBasicColor%, l_gameFeatureFormUtil%
    l_commandListener = p_commandListener
    l_title = p_title
    l_backgrounBasicColor = p_backgrounBasicColor
    l_foregroundBasicColor = p_foregroundBasicColor
    CommandForm__init_4(this, l_commandListener, l_title, l_backgrounBasicColor, l_foregroundBasicColor)
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameOptionsForm__initFields(this)
    jm_putF_3__hSOS(GameOptionsForm__uget_logUtil(this), jgetf_START(GameOptionsForm__uget_commonStrings(this)), this, jgetf_CONSTRUCTOR(GameOptionsForm__uget_commonStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_addConfiguration_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_gameFeatureFormUtil = GameFeatureFormUtil__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_addChoiceGroup_3__hOUI(l_gameFeatureFormUtil, this, jm_get_0(GameFeatureChoiceGroups__s_getExclusiveInstance_0()), Choice__sget_EXCLUSIVE())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_addChoiceGroup_3__hOUI(l_gameFeatureFormUtil, this, jm_get_0(GameFeatureChoiceGroups__s_getMultipleInstance_0()), Choice__sget_MULTIPLE())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_initCommands_1__hO__xCommandListener(this, l_commandListener)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setItemStateListener_1__hO__xGameFeatureItemStateListener(this, GameFeatureItemStateListener__new_1(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_addTextFieldsIfSimulated_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GameOptionsForm__new_4%(p_commandListener%, p_title%, p_backgrounBasicColor%, p_foregroundBasicColor%)
    Local this%
    GameOptionsForm__clinit()
    this = jnew(jcid_GameOptionsForm, jsize_GameOptionsForm)
    GameOptionsForm__init_4(this, p_commandListener, p_title, p_backgrounBasicColor, p_foregroundBasicColor)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function GameOptionsForm__m_closeClientInformation_1__pO%(this%, p_abeClientInformation%)
    Local l_abeClientInformation%
    l_abeClientInformation = p_abeClientInformation
    CommandForm__m_close_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_save_1__hO__xAbeClientInformationInterface(this, l_abeClientInformation)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GameOptionsForm__m_addTextFieldsIfSimulated_0%(this%)
    Local l_key%, l_hashtable%, l_listCanBeNull%, l_list%
    l_key = jgetf_ORIENTATION_SENSOR_INPUT(OrientationData__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_hashtable = jm_get_0(GameFeatureChoiceGroups__s_getExclusiveInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_hashtable <> 0) Then
        l_listCanBeNull = jm_get_1__hS(l_hashtable, l_key)
        If (jexc <> 0) Then
            Return 0
        EndIf
        If (l_listCanBeNull <> 0) Then
            l_list = l_listCanBeNull
            If (jm_contains_1__hU(l_list, jgetf_SIMULATED_ORIENTATION_SENSORS(SensorFeatureFactory__s_getInstance_0())) <> 0) Then
                jm_addTextFields_0(this)
                If (jexc <> 0) Then
                    Return 0
                EndIf
            EndIf
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function GameOptionsForm__m_addTextFields_0%(this%)
    Local l_hashtable%, l_size%, l_objectArray%, l_gameConfigurationTextInput%, l_textField%
    Local l_index%, jfirst_N83527%
    l_hashtable = GameConfigurationTextInput__s_getHashtable_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_size = jm_size_0(l_hashtable)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_objectArray = jm_getKeysAsArray_1__hO__xABHashtable(HashtableUtil__s_getInstance_0(), l_hashtable)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_gameConfigurationTextInput = 0
    l_textField = 0
    l_index = 0
    jfirst_N83527 = 1
    Repeat
        If (Not jfirst_N83527) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N83527 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        l_gameConfigurationTextInput = jm_get_1__hO__xAny(l_hashtable, jr_aget(l_objectArray, l_index))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_textField = TextField__new_4(jm_getLabel_0(l_gameConfigurationTextInput), jm_getText_0(l_gameConfigurationTextInput), 30, TextField__sget_ANY())
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_appendItem_2__hOO(GameOptionsForm__uget_meUtil(this), this, l_textField)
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
Function GameOptionsForm__m_addConfiguration_0%(this%)
    Local l_METHOD_NAME%, l_NAME%, l_list%, l_GAUGE_CHANGE%, l_stringMaker%, l_size%, l_gameConfiguration%
    Local l_gauge%, l_index%, jfirst_N84165%
    l_METHOD_NAME = jr_str(jls_edb8be92cd5cbd4c)
    l_NAME = jr_str(jls_ade219425cdcce27)
    l_list = jm_getOptionsBasicArrayList_0(GameConfigurationSingleton__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_GAUGE_CHANGE = jgetf_GAUGE_CHANGE(MyCommandsFactory__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_stringMaker = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_size = jm_size_0(l_list)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_gameConfiguration = 0
    l_gauge = 0
    l_index = 0
    jfirst_N84165 = 1
    Repeat
        If (Not jfirst_N84165) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N84165 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        l_gameConfiguration = jr_aget(jgetf_objectArray(l_list), l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_delete_2__hII(l_stringMaker, 0, jm_length_0(l_stringMaker))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_putF_3__hSOS(GameOptionsForm__uget_logUtil(this), jm_toString_0(jm_append_1__hS(jm_append_1__hS(l_stringMaker, l_NAME), jm_toString_0(l_gameConfiguration))), this, l_METHOD_NAME)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_gauge = GameConfigurationGauge__new_1(l_gameConfiguration)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_setDefaultCommand_1__hO__xCommand(l_gauge, l_GAUGE_CHANGE)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_setItemCommandListener_1__hO__xGameFeatureItemCommandListener(l_gauge, GameFeatureItemCommandListener__new_1(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_appendItem_2__hOO(GameOptionsForm__uget_meUtil(this), this, l_gauge)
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
Function GameOptionsForm__m_initCommands_1__pO%(this%, p_cmdListener%)
    Local l_cmdListener%, l_gameCommandsFactory%
    l_cmdListener = p_cmdListener
    l_gameCommandsFactory = GameCommandsFactory__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_removeAllCommands_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_addCommand_1__hU(this, jgetf_CLOSE_OPTIONS(l_gameCommandsFactory))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_addCommand_1__hU(this, jgetf_DEFAULT_OPTIONS(l_gameCommandsFactory))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setCommandListener_1__hO__xCommandListener(this, l_cmdListener)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GameOptionsForm__m_save_1__pO%(this%, p_abeClientInformation%)
    Local l_abeClientInformation%, l_size%, l_item%, l_index%, jfirst_N84906%, l_hashtable%
    Local l_SCALE%, l_keyValuePersistance%, l_list%, l_size2%, l_integer%, jfirst_N85683%
    l_abeClientInformation = p_abeClientInformation
    l_size = jm_size_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_item = 0
    l_index = 0
    jfirst_N84906 = 1
    Repeat
        If (Not jfirst_N84906) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N84906 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        l_item = jm_get_1__hI(this, l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        If jisa(jclass(l_item), jcid_GameConfigurationGauge) Then
            jm_update_1__hO__xGameConfigurationGauge(GameConfigurationUtil__s_getInstance_0(), l_item)
            If (jexc <> 0) Then
                Exit
            EndIf
        ElseIf jisa(jclass(l_item), jcid_TextField) Then
            GameConfigurationTextInput__s_update_1__hO__xTextField(l_item)
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_updateCompetitionValue_0(GameConfigurationUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_hashtable = jm_createHashtable_0(StdUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_SCALE = jgetf_SCALE(GameConfigurationCentral__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_hashtable, jm_getName_0(l_SCALE), jr_strOfLong(jm_intValue_0(jm_getValue_0(l_SCALE))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_keyValuePersistance = GameConfigurationPersistanceSingleton__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_clear_0(l_keyValuePersistance)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_loadAll_1__hO__xAbeClientInformationInterface(l_keyValuePersistance, l_abeClientInformation)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_list = jm_getIds_0(l_keyValuePersistance)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_save_2__hOO__xAbeClientInformationInterface_ABHashtable(l_keyValuePersistance, l_abeClientInformation, l_hashtable)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_size2 = jm_size_0(l_list)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_integer = 0
    l_index = 0
    jfirst_N85683 = 1
    Repeat
        If (Not jfirst_N85683) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N85683 = 0
        If (Not (l_index < l_size2)) Then
            Exit
        EndIf
        l_integer = jr_aget(jgetf_objectArray(l_list), l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_delete_2__hOI__xAbeClientInformationInterface_int(l_keyValuePersistance, l_abeClientInformation, jm_intValue_0(l_integer))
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
; jstr jls_ade219425cdcce27 "Name: "
; jstr jls_edb8be92cd5cbd4c "addConfiguration"

