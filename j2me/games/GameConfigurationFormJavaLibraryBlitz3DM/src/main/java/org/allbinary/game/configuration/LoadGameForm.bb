; jpackage org.allbinary.game.configuration
; jclass LoadGameForm extends CommandForm
; jfield LoadGameForm meUtil areChoices
Global LoadGameForm__sinit% = 0
Function LoadGameForm__clinit%()
    If (LoadGameForm__sinit <> 0) Then
        Return 0
    EndIf
    LoadGameForm__sinit = 1
    CommandForm__clinit()
    Return 0
    Return 0
End Function
Function LoadGameForm__initFields%(this%)
    LoadGameForm__uset_meUtil(this, MIDPUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function LoadGameForm__init_4%(this%, p_commandListener%, p_title%, p_backgrounBasicColor%, p_foregroundBasicColor%)
    Local l_commandListener%, l_title%, l_backgrounBasicColor%, l_foregroundBasicColor%
    l_commandListener = p_commandListener
    l_title = p_title
    l_backgrounBasicColor = p_backgrounBasicColor
    l_foregroundBasicColor = p_foregroundBasicColor
    CommandForm__init_4(this, l_commandListener, l_title, l_backgrounBasicColor, l_foregroundBasicColor)
    If (jexc <> 0) Then
        Return 0
    EndIf
    LoadGameForm__initFields(this)
    jm_putF_3__hSOS(LoadGameForm__uget_logUtil(this), jgetf_START(LoadGameForm__uget_commonStrings(this)), this, jgetf_CONSTRUCTOR(LoadGameForm__uget_commonStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_update_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_initCommands_1__hO__xCommandListener(this, l_commandListener)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function LoadGameForm__new_4%(p_commandListener%, p_title%, p_backgrounBasicColor%, p_foregroundBasicColor%)
    Local this%
    LoadGameForm__clinit()
    this = jnew(jcid_LoadGameForm, jsize_LoadGameForm)
    LoadGameForm__init_4(this, p_commandListener, p_title, p_backgrounBasicColor, p_foregroundBasicColor)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function LoadGameForm__m_initCommands_1__pO%(this%, p_cmdListener%)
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
    jm_addCommand_1__hU(this, jgetf_LOAD_FILE(l_gameCommandsFactory))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_addCommand_1__hU(this, jgetf_DELETE_FILE(l_gameCommandsFactory))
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
Function LoadGameForm__m_update_0%(this%)
    Local l_list%
    l_list = jm_getIds_0(GamePersistanceSingleton__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_deleteAll_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_size_0(l_list) > 0) Then
        jm_add_3__hOSI__xBasicArrayList_String_int(this, l_list, jr_str(jls_27ba9018f6d7d1a5), Choice__sget_EXCLUSIVE())
        If (jexc <> 0) Then
            Return 0
        EndIf
        LoadGameForm__uset_areChoices(this, 1)
    Else
        jm_appendItem_2__hOO(LoadGameForm__uget_meUtil(this), this, StringItem__new_3(jr_str(jls_f60411d1522129f6), jgetf_EMPTY_STRING(StringUtil__s_getInstance_0()), LcduiItem__sget_PLAIN()))
        If (jexc <> 0) Then
            Return 0
        EndIf
        LoadGameForm__uset_areChoices(this, 0)
    EndIf
    CommandForm__m_update_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function LoadGameForm__m_add_3__pOSI%(this%, p_list%, p_name%, p_option%)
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
    jm_appendItem_2__hOO(LoadGameForm__uget_meUtil(this), this, l_choiceGroup)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function LoadGameForm__m_getChoiceGroup_3__pOSI%(this%, p_list%, p_name%, p_option%)
    Local l_list%, l_name%, l_option%, l_METHOD_NAME%, l_ADDING_CHOICE%, l_choiceGroup%, l_size%
    Local l_index%, jfirst_N81226%, l_anyType%
    l_list = p_list
    l_name = p_name
    l_option = p_option
    l_METHOD_NAME = jr_str(jls_49baed6e3bd28153)
    l_ADDING_CHOICE = jr_str(jls_81282c935db04508)
    l_choiceGroup = ChoiceGroup__new_4(l_name, l_option, jm_getArrayInstance_0(StringUtil__s_getInstance_0()), NullImage__sget_NULL_IMAGE_ARRAY())
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_size = jm_size_0(l_list)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = 0
    jfirst_N81226 = 1
    Repeat
        If (Not jfirst_N81226) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N81226 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        l_anyType = jr_aget(jgetf_objectArray(l_list), l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_putF_3__hSOS(LoadGameForm__uget_logUtil(this), jm_toString_0(jm_append_1__hS(jm_append_1__hS(StringMaker__new_0(), l_ADDING_CHOICE), jm_toString_0(l_anyType))), this, l_METHOD_NAME)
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
Function LoadGameForm__m_getSelectedId_0%(this%)
    Local l_choiceGroup%
    If (LoadGameForm__uget_areChoices(this) <> 0) Then
        l_choiceGroup = jm_get_1__hI(this, 0)
        If (jexc <> 0) Then
            Return 0
        EndIf
        Return jm_getSelectedIndex_0(l_choiceGroup)
    Else
        Return ($FFFFFFFF)
    EndIf
    Return 0
    Return 0
End Function
Function LoadGameForm__m_getSelectedText_0%(this%)
    Local l_choiceGroup%, l_value%
    If (LoadGameForm__uget_areChoices(this) <> 0) Then
        l_choiceGroup = jm_get_1__hI(this, 0)
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_value = jm_intValue_0(Integer__s_valueOfString_1(jm_getString_1__hI(l_choiceGroup, jm_getSelectedIndex_0(l_choiceGroup))))
        If (jexc <> 0) Then
            Return 0
        EndIf
        Return l_value
    Else
        Return ($FFFFFFFF)
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_27ba9018f6d7d1a5 "Select A Saved Game"
; jstr jls_49baed6e3bd28153 "getChoiceGroup"
; jstr jls_81282c935db04508 "Adding Choice: "
; jstr jls_f60411d1522129f6 "No Saved Games"

