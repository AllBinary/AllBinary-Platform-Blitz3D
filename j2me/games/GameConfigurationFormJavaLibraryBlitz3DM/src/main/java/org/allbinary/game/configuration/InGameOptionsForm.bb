; jpackage org.allbinary.game.configuration
; jclass InGameOptionsForm extends CommandForm
Global InGameOptionsForm__sinit% = 0
Global InGameOptionsForm__sv_DISPLAY% = 0
Function InGameOptionsForm__sget_DISPLAY%()
    InGameOptionsForm__clinit()
    Return InGameOptionsForm__sv_DISPLAY
    Return 0
End Function
Function InGameOptionsForm__sset_DISPLAY%(v%)
    InGameOptionsForm__clinit()
    InGameOptionsForm__sv_DISPLAY = v
    Return v
    Return 0
End Function
Global InGameOptionsForm__sv_SAVE% = 0
Function InGameOptionsForm__sget_SAVE%()
    InGameOptionsForm__clinit()
    Return InGameOptionsForm__sv_SAVE
    Return 0
End Function
Function InGameOptionsForm__sset_SAVE%(v%)
    InGameOptionsForm__clinit()
    InGameOptionsForm__sv_SAVE = v
    Return v
    Return 0
End Function
Global InGameOptionsForm__sv_DEFAULT% = 0
Function InGameOptionsForm__sget_DEFAULT%()
    InGameOptionsForm__clinit()
    Return InGameOptionsForm__sv_DEFAULT
    Return 0
End Function
Function InGameOptionsForm__sset_DEFAULT%(v%)
    InGameOptionsForm__clinit()
    InGameOptionsForm__sv_DEFAULT = v
    Return v
    Return 0
End Function
Function InGameOptionsForm__clinit%()
    If (InGameOptionsForm__sinit <> 0) Then
        Return 0
    EndIf
    InGameOptionsForm__sinit = 1
    CommandForm__clinit()
    InGameOptionsForm__sv_DISPLAY = Command__new_4(jr_str(jls_993e518e5dec5c39), jgetf_EMPTY_STRING(StringUtil__s_getInstance_0()), Command__sget_SCREEN(), 1)
    InGameOptionsForm__sv_SAVE = Command__new_4(jr_str(jls_c9cc8cce247e49ba), jgetf_EMPTY_STRING(StringUtil__s_getInstance_0()), Command__sget_SCREEN(), 1)
    InGameOptionsForm__sv_DEFAULT = Command__new_4(jr_str(jls_7a1920d61156abc0), jgetf_EMPTY_STRING(StringUtil__s_getInstance_0()), Command__sget_SCREEN(), 1)
    Return 0
    Return 0
End Function
Function InGameOptionsForm__initFields%(this%)
    Return 0
    Return 0
End Function
Function InGameOptionsForm__init_4%(this%, p_commandListener%, p_title%, p_backgrounBasicColor%, p_foregroundBasicColor%)
    Local l_commandListener%, l_title%, l_backgrounBasicColor%, l_foregroundBasicColor%, l_gameFeatureFormUtil%
    l_commandListener = p_commandListener
    l_title = p_title
    l_backgrounBasicColor = p_backgrounBasicColor
    l_foregroundBasicColor = p_foregroundBasicColor
    CommandForm__init_4(this, l_commandListener, l_title, l_backgrounBasicColor, l_foregroundBasicColor)
    If (jexc <> 0) Then
        Return 0
    EndIf
    InGameOptionsForm__initFields(this)
    jm_putF_3__hSOS(InGameOptionsForm__uget_logUtil(this), jgetf_START(InGameOptionsForm__uget_commonStrings(this)), this, jgetf_CONSTRUCTOR(InGameOptionsForm__uget_commonStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_gameFeatureFormUtil = GameFeatureFormUtil__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_addChoiceGroup_3__hOUI(l_gameFeatureFormUtil, this, jm_get_0(InGameFeatureChoiceGroups__s_getExclusiveInstance_0()), Choice__sget_EXCLUSIVE())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_addChoiceGroup_3__hOUI(l_gameFeatureFormUtil, this, jm_get_0(InGameFeatureChoiceGroups__s_getMultipleInstance_0()), Choice__sget_MULTIPLE())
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
Function InGameOptionsForm__new_4%(p_commandListener%, p_title%, p_backgrounBasicColor%, p_foregroundBasicColor%)
    Local this%
    InGameOptionsForm__clinit()
    this = jnew(jcid_InGameOptionsForm, jsize_InGameOptionsForm)
    InGameOptionsForm__init_4(this, p_commandListener, p_title, p_backgrounBasicColor, p_foregroundBasicColor)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function InGameOptionsForm__m_initCommands_1__pO%(this%, p_cmdListener%)
    Local l_cmdListener%
    l_cmdListener = p_cmdListener
    jm_removeAllCommands_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_addCommand_1__hU(this, jgetf_CLOSE_AND_SHOW_GAME_CANVAS(GameCommandsFactory__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_addCommand_1__hO(this, InGameOptionsForm__sget_DEFAULT())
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
; jstr jls_7a1920d61156abc0 "Default"
; jstr jls_993e518e5dec5c39 "Options In Game"
; jstr jls_c9cc8cce247e49ba "Save"

