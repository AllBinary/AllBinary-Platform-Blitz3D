; jpackage org.allbinary.graphics.displayable.screen
; jclass CommandForm extends Form implements MyCommandInterface MenuListener
; jfield CommandForm logUtil commonStrings repaintProcessor commandStack
Global CommandForm__sinit% = 0
Global CommandForm__sv_NULL_COMMAND_FORM% = 0
Function CommandForm__sget_NULL_COMMAND_FORM%()
    CommandForm__clinit()
    Return CommandForm__sv_NULL_COMMAND_FORM
    Return 0
End Function
Function CommandForm__sset_NULL_COMMAND_FORM%(v%)
    CommandForm__clinit()
    CommandForm__sv_NULL_COMMAND_FORM = v
    Return v
    Return 0
End Function
Function CommandForm__clinit%()
    If (CommandForm__sinit <> 0) Then
        Return 0
    EndIf
    CommandForm__sinit = 1
    Form__clinit()
    CommandForm__sv_NULL_COMMAND_FORM = jgetf_NULL_OBJECT(NullUtil__s_getInstance_0())
    Return 0
    Return 0
End Function
Function CommandForm__initFields%(this%)
    CommandForm__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommandForm__uset_commonStrings(this, CommonStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommandForm__uset_repaintProcessor(this, jm_create_1__hO(ScreenRepaintProcessorFactory__s_getInstance_0(), this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CommandForm__s_getNullCommandForm_0%()
    CommandForm__clinit()
    If (CommandForm__sget_NULL_COMMAND_FORM() = jgetf_NULL_OBJECT(NullUtil__s_getInstance_0())) Then
        CommandForm__sset_NULL_COMMAND_FORM(CommandForm__new_4(NullCommandListener__sget_NULL_COMMAND_LISTENER(), jgetf_EMPTY_STRING(StringUtil__s_getInstance_0()), jgetf_BLACK(BasicColorFactory__s_getInstance_0()), jgetf_WHITE(BasicColorFactory__s_getInstance_0())))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return CommandForm__sget_NULL_COMMAND_FORM()
    Return 0
    Return 0
End Function
Function CommandForm__init_4%(this%, p_commandListener%, p_formTitle%, p_backgrounBasicColor%, p_foregroundBasicColor%)
    Local l_commandListener%, l_formTitle%, l_backgrounBasicColor%, l_foregroundBasicColor%
    Local jt_0%, l_e%
    l_commandListener = p_commandListener
    l_formTitle = p_formTitle
    l_backgrounBasicColor = p_backgrounBasicColor
    l_foregroundBasicColor = p_foregroundBasicColor
    Form__init_1(this, l_formTitle)
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommandForm__initFields(this)
    CommandForm__uset_commandStack(this, jm_createStack_0(StdUtil__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Repeat
        jm_process_0(CommandForm__uget_repaintProcessor(this))
        If (jexc <> 0) Then
            Exit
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
        jm_put_4__hSOSU(CommandForm__uget_logUtil(this), jgetf_EXCEPTION(CommandForm__uget_commonStrings(this)), this, jgetf_CONSTRUCTOR(CommandForm__uget_commonStrings(this)), l_e)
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
Function CommandForm__new_4%(p_commandListener%, p_formTitle%, p_backgrounBasicColor%, p_foregroundBasicColor%)
    Local this%
    CommandForm__clinit()
    this = jnew(jcid_CommandForm, jsize_CommandForm)
    CommandForm__init_4(this, p_commandListener, p_formTitle, p_backgrounBasicColor, p_foregroundBasicColor)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function CommandForm__m_initCommands_1__pO%(this%, p_cmdListener%)
    Local l_cmdListener%
    l_cmdListener = p_cmdListener
    Return 0
    Return 0
End Function
Function CommandForm__m_open_0%(this%)
    jm_putF_3__hSOS(CommandForm__uget_logUtil(this), jgetf_START(CommandForm__uget_commonStrings(this)), this, jr_str(jls_7cef8a734855777c))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CommandForm__m_close_0%(this%)
    jm_putF_3__hSOS(CommandForm__uget_logUtil(this), jgetf_START(CommandForm__uget_commonStrings(this)), this, jgetf_CLOSE(CommandForm__uget_commonStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CommandForm__m_update_0%(this%)
    jm_process_0(CommandForm__uget_repaintProcessor(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CommandForm__m_getSourceId_0%(this%)
    Return 0
    Return 0
    Return 0
End Function
Function CommandForm__m_addCommand_1__pO%(this%, p_command%)
    Local l_command%
    l_command = p_command
    jm_push_1__hO__xCommand(CommandForm__uget_commandStack(this), l_command)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Form__m_addCommand_1__hO__xCommand(this, l_command)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CommandForm__m_removeAllCommands_0%(this%)
    Local l_size%, l_index%, jfirst_N78666%
    l_size = jm_size_0(CommandForm__uget_commandStack(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = 0
    jfirst_N78666 = 1
    Repeat
        If (Not jfirst_N78666) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N78666 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        Form__m_removeCommand_1__hO__xCommand(this, jm_pop_0(CommandForm__uget_commandStack(this)))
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
; jstr jls_7cef8a734855777c "open"

