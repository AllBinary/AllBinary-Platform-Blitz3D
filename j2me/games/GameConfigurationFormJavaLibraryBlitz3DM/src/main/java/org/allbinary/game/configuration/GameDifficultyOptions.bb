; jpackage org.allbinary.game.configuration
; jclass GameDifficultyOptions extends CommandForm
; jfield GameDifficultyOptions meUtil list
Global GameDifficultyOptions__sinit% = 0
Function GameDifficultyOptions__clinit%()
    If (GameDifficultyOptions__sinit <> 0) Then
        Return 0
    EndIf
    GameDifficultyOptions__sinit = 1
    CommandForm__clinit()
    Return 0
    Return 0
End Function
Function GameDifficultyOptions__initFields%(this%)
    GameDifficultyOptions__uset_meUtil(this, MIDPUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GameDifficultyOptions__init_5%(this%, p_commandListener%, p_title%, p_list%, p_backgrounBasicColor%, p_foregroundBasicColor%)
    Local l_commandListener%, l_title%, l_list%, l_backgrounBasicColor%, l_foregroundBasicColor%
    Local l_gameDifficultyFactory%
    l_commandListener = p_commandListener
    l_title = p_title
    l_list = p_list
    l_backgrounBasicColor = p_backgrounBasicColor
    l_foregroundBasicColor = p_foregroundBasicColor
    CommandForm__init_4(this, l_commandListener, l_title, l_backgrounBasicColor, l_foregroundBasicColor)
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameDifficultyOptions__initFields(this)
    jm_putF_3__hSOS(GameDifficultyOptions__uget_logUtil(this), jgetf_START(GameDifficultyOptions__uget_commonStrings(this)), this, jgetf_CONSTRUCTOR(GameDifficultyOptions__uget_commonStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameDifficultyOptions__uset_list(this, l_list)
    jm_update_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_initCommands_1__hO__xCommandListener(this, l_commandListener)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_gameDifficultyFactory = GameDifficultyFactory__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setSelectedId_1__hI(this, jm_getLevel_0(l_gameDifficultyFactory))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GameDifficultyOptions__new_5%(p_commandListener%, p_title%, p_list%, p_backgrounBasicColor%, p_foregroundBasicColor%)
    Local this%
    GameDifficultyOptions__clinit()
    this = jnew(jcid_GameDifficultyOptions, jsize_GameDifficultyOptions)
    GameDifficultyOptions__init_5(this, p_commandListener, p_title, p_list, p_backgrounBasicColor, p_foregroundBasicColor)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function GameDifficultyOptions__m_open_0%(this%)
    CommandForm__m_open_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GameDifficultyOptions__m_close_0%(this%)
    CommandForm__m_close_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_save_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GameDifficultyOptions__m_save_0%(this%)
    Local l_gameDifficultyFactory%
    l_gameDifficultyFactory = GameDifficultyFactory__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setLevel_1__hI(l_gameDifficultyFactory, jm_getSelectedId_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GameDifficultyOptions__m_initCommands_1__pO%(this%, p_cmdListener%)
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
    jm_addCommand_1__hU(this, jgetf_CLOSE_AND_SHOW_GAME_CANVAS(l_gameCommandsFactory))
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
Function GameDifficultyOptions__m_update_0%(this%)
    jm_deleteAll_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_3__hOSI(this, GameDifficultyOptions__uget_list(this), jr_str(jls_7b29ca96ada2afa3), Choice__sget_EXCLUSIVE())
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommandForm__m_update_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GameDifficultyOptions__m_add_3__pOSI%(this%, p_list%, p_name%, p_option%)
    Local l_list%, l_name%, l_option%, l_choiceGroup%
    l_list = p_list
    l_name = p_name
    l_option = p_option
    l_choiceGroup = jm_getChoiceGroup_3__hOSI__xBasicArrayList_String_int(this, l_list, l_name, l_option)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_size_0(l_list) > 0) Then
        jm_setSelectedIndex_2__hIZ(l_choiceGroup, 0, 1)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    jm_appendItem_2__hOO(GameDifficultyOptions__uget_meUtil(this), this, l_choiceGroup)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GameDifficultyOptions__m_getChoiceGroup_3__pOSI%(this%, p_list%, p_name%, p_option%)
    Local l_list%, l_name%, l_option%, l_METHOD_NAME%, l_NAME_c1%, l_choiceGroup%, l_size%, l_anyType%
    Local l_index%, jfirst_N80178%
    l_list = p_list
    l_name = p_name
    l_option = p_option
    l_METHOD_NAME = jr_str(jls_11b7240038a2faaa)
    l_NAME_c1 = jr_str(jls_81282c935db04508)
    l_choiceGroup = ChoiceGroup__new_4(l_name, l_option, jm_getArrayInstance_0(StringUtil__s_getInstance_0()), NullImage__sget_NULL_IMAGE_ARRAY())
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_size = jm_size_0(l_list)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_anyType = 0
    l_index = 0
    jfirst_N80178 = 1
    Repeat
        If (Not jfirst_N80178) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N80178 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        l_anyType = jr_aget(jgetf_objectArray(l_list), l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_putF_3__hSOS(GameDifficultyOptions__uget_logUtil(this), jm_toString_0(jm_append_1__hS(jm_append_1__hS(StringMaker__new_0(), l_NAME_c1), jm_toString_0(l_anyType))), this, l_METHOD_NAME)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_append_2__hSU(l_choiceGroup, jm_toString_0(l_anyType), NullImage__sget_NULL_IMAGE())
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_choiceGroup
    Return 0
    Return 0
End Function
Function GameDifficultyOptions__m_setSelectedId_1__pI%(this%, p_id%)
    Local l_id%, l_choiceGroup%
    l_id = p_id
    l_choiceGroup = jm_get_1__hI(this, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setSelectedIndex_2__hIZ(l_choiceGroup, l_id, 1)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GameDifficultyOptions__m_getSelectedId_0%(this%)
    Local l_choiceGroup%
    l_choiceGroup = jm_get_1__hI(this, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return jm_getSelectedIndex_0(l_choiceGroup)
    Return 0
    Return 0
End Function
Function GameDifficultyOptions__m_getSelectedText_0%(this%)
    Local l_choiceGroup%, l_value%
    l_choiceGroup = jm_get_1__hI(this, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_value = jm_intValue_0(Integer__s_valueOfString_1(jm_getString_1__hI(l_choiceGroup, jm_getSelectedIndex_0(l_choiceGroup))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_value
    Return 0
    Return 0
End Function
; jstr jls_11b7240038a2faaa "addChoiceGroup"
; jstr jls_7b29ca96ada2afa3 "Difficulty"
; jstr jls_81282c935db04508 "Adding Choice: "

