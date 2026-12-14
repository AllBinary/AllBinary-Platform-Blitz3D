; jpackage org.allbinary.game.configuration
; jclass SaveGameForm extends CommandForm
; jfield SaveGameForm meUtil
Global SaveGameForm__sinit% = 0
Global SaveGameForm__sv_FORM% = 0
Function SaveGameForm__sget_FORM%()
    SaveGameForm__clinit()
    Return SaveGameForm__sv_FORM
    Return 0
End Function
Function SaveGameForm__sset_FORM%(v%)
    SaveGameForm__clinit()
    SaveGameForm__sv_FORM = v
    Return v
    Return 0
End Function
Function SaveGameForm__clinit%()
    If (SaveGameForm__sinit <> 0) Then
        Return 0
    EndIf
    SaveGameForm__sinit = 1
    CommandForm__clinit()
    SaveGameForm__sv_FORM = CommandForm__s_getNullCommandForm_0()
    Return 0
    Return 0
End Function
Function SaveGameForm__initFields%(this%)
    SaveGameForm__uset_meUtil(this, MIDPUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function SaveGameForm__s_createForm_4__pOSOO%(p_commandListener%, p_title%, p_backgrounBasicColor%, p_foregroundBasicColor%)
    Local l_commandListener%, l_title%, l_backgrounBasicColor%, l_foregroundBasicColor%
    SaveGameForm__clinit()
    l_commandListener = p_commandListener
    l_title = p_title
    l_backgrounBasicColor = p_backgrounBasicColor
    l_foregroundBasicColor = p_foregroundBasicColor
    SaveGameForm__sset_FORM(SaveGameForm__new_4(l_commandListener, l_title, l_backgrounBasicColor, l_foregroundBasicColor))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return SaveGameForm__sget_FORM()
    Return 0
    Return 0
End Function
Function SaveGameForm__s_getInstance_0%()
    SaveGameForm__clinit()
    Return SaveGameForm__sget_FORM()
    Return 0
    Return 0
End Function
Function SaveGameForm__init_4%(this%, p_commandListener%, p_title%, p_backgrounBasicColor%, p_foregroundBasicColor%)
    Local l_commandListener%, l_title%, l_backgrounBasicColor%, l_foregroundBasicColor%, l_timeString%
    l_commandListener = p_commandListener
    l_title = p_title
    l_backgrounBasicColor = p_backgrounBasicColor
    l_foregroundBasicColor = p_foregroundBasicColor
    CommandForm__init_4(this, l_commandListener, l_title, l_backgrounBasicColor, l_foregroundBasicColor)
    If (jexc <> 0) Then
        Return 0
    EndIf
    SaveGameForm__initFields(this)
    jm_putF_3__hSOS(SaveGameForm__uget_logUtil(this), jgetf_START(SaveGameForm__uget_commonStrings(this)), this, jgetf_CONSTRUCTOR(SaveGameForm__uget_commonStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_timeString = jr_strOfLong(jm_currentTimeMillis_0(ABSystemWrapper__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendItem_2__hOO(SaveGameForm__uget_meUtil(this), this, TextField__new_4(jr_str(jls_ade219425cdcce27), l_timeString, 30, TextField__sget_ANY()))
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
Function SaveGameForm__new_4%(p_commandListener%, p_title%, p_backgrounBasicColor%, p_foregroundBasicColor%)
    Local this%
    SaveGameForm__clinit()
    this = jnew(jcid_SaveGameForm, jsize_SaveGameForm)
    SaveGameForm__init_4(this, p_commandListener, p_title, p_backgrounBasicColor, p_foregroundBasicColor)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function SaveGameForm__m_initCommands_1__pO%(this%, p_cmdListener%)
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
    jm_addCommand_1__hU(this, jgetf_SAVE(l_gameCommandsFactory))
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
; jstr jls_ade219425cdcce27 "Name: "

