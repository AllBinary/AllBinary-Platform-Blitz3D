; jpackage org.allbinary.game.displayable.screen
; jclass LicenseRegistrationTextBox extends CustomTextBox
; jfield LicenseRegistrationTextBox logUtil pleaseWaitPaintable paintable
Global LicenseRegistrationTextBox__sinit% = 0
Global LicenseRegistrationTextBox__sv_DISPLAY_COMMAND% = 0
Function LicenseRegistrationTextBox__sget_DISPLAY_COMMAND%()
    LicenseRegistrationTextBox__clinit()
    Return LicenseRegistrationTextBox__sv_DISPLAY_COMMAND
    Return 0
End Function
Function LicenseRegistrationTextBox__sset_DISPLAY_COMMAND%(v%)
    LicenseRegistrationTextBox__clinit()
    LicenseRegistrationTextBox__sv_DISPLAY_COMMAND = v
    Return v
    Return 0
End Function
Global LicenseRegistrationTextBox__sv_SUBMIT_COMMAND% = 0
Function LicenseRegistrationTextBox__sget_SUBMIT_COMMAND%()
    LicenseRegistrationTextBox__clinit()
    Return LicenseRegistrationTextBox__sv_SUBMIT_COMMAND
    Return 0
End Function
Function LicenseRegistrationTextBox__sset_SUBMIT_COMMAND%(v%)
    LicenseRegistrationTextBox__clinit()
    LicenseRegistrationTextBox__sv_SUBMIT_COMMAND = v
    Return v
    Return 0
End Function
Function LicenseRegistrationTextBox__clinit%()
    If (LicenseRegistrationTextBox__sinit <> 0) Then
        Return 0
    EndIf
    LicenseRegistrationTextBox__sinit = 1
    CustomTextBox__clinit()
    LicenseRegistrationTextBox__sv_DISPLAY_COMMAND = Command__new_4(jr_str(jls_0ba7583639a274c4), jgetf_EMPTY_STRING(StringUtil__s_getInstance_0()), Command__sget_SCREEN(), 3)
    LicenseRegistrationTextBox__sv_SUBMIT_COMMAND = Command__new_4(jr_str(jls_a4d3b161ce1309df), jgetf_EMPTY_STRING(StringUtil__s_getInstance_0()), Command__sget_SCREEN(), 3)
    Return 0
    Return 0
End Function
Function LicenseRegistrationTextBox__initFields%(this%)
    LicenseRegistrationTextBox__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    LicenseRegistrationTextBox__uset_pleaseWaitPaintable(this, SimpleTextPaintable__new_2(jgetf_PLEASE_WAIT(LicenseRegistrationTextBox__uget_commonStrings(this)), jgetf_WHITE(BasicColorFactory__s_getInstance_0())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    LicenseRegistrationTextBox__uset_paintable(this, NullPaintable__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function LicenseRegistrationTextBox__init_3%(this%, p_cmdListener%, p_backgrounBasicColor%, p_foregroundBasicColor%)
    Local l_cmdListener%, l_backgrounBasicColor%, l_foregroundBasicColor%
    l_cmdListener = p_cmdListener
    l_backgrounBasicColor = p_backgrounBasicColor
    l_foregroundBasicColor = p_foregroundBasicColor
    CustomTextBox__init_8(this, l_cmdListener, jr_str(jls_34a8e6239d1a58fb), jgetf_EMPTY_STRING(StringUtil__s_getInstance_0()), 60, TextField__sget_ANY(), Font__s_getDefaultFont_0(), l_backgrounBasicColor, l_foregroundBasicColor)
    If (jexc <> 0) Then
        Return 0
    EndIf
    LicenseRegistrationTextBox__initFields(this)
    Return 0
    Return 0
End Function
Function LicenseRegistrationTextBox__new_3%(p_cmdListener%, p_backgrounBasicColor%, p_foregroundBasicColor%)
    Local this%
    LicenseRegistrationTextBox__clinit()
    this = jnew(jcid_LicenseRegistrationTextBox, jsize_LicenseRegistrationTextBox)
    LicenseRegistrationTextBox__init_3(this, p_cmdListener, p_backgrounBasicColor, p_foregroundBasicColor)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function LicenseRegistrationTextBox__m_initCommands_1__pO%(this%, p_cmdListener%)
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
    jm_addCommand_1__hU(this, jgetf_TOGGLE_KEYBOARD(GameCommandsFactory__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_addCommand_1__hO(this, LicenseRegistrationTextBox__uget_SUBMIT_COMMAND(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setCommandListener_1__hO(this, l_cmdListener)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function LicenseRegistrationTextBox__m_open_0%(this%)
    Local l_virtualKeyboardEventHandler%, jt_0%, l_e%
    Repeat
        l_virtualKeyboardEventHandler = VirtualKeyboardEventHandler__s_getInstance_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_fireEvent_1__hU(l_virtualKeyboardEventHandler, jgetf_SHOW_EVENT(l_virtualKeyboardEventHandler))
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
        jm_put_4__hSOSU(LicenseRegistrationTextBox__uget_logUtil(this), jgetf_EXCEPTION(LicenseRegistrationTextBox__uget_commonStrings(this)), this, jr_str(jls_7cef8a734855777c), l_e)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    CustomTextBox__m_open_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    LicenseRegistrationTextBox__uset_paintable(this, NullPaintable__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_repaint_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function LicenseRegistrationTextBox__m_close_0%(this%)
    Local l_virtualKeyboardEventHandler%, jt_0%, l_e%
    Repeat
        l_virtualKeyboardEventHandler = VirtualKeyboardEventHandler__s_getInstance_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_fireEvent_1__hU(l_virtualKeyboardEventHandler, jgetf_HIDE_EVENT(l_virtualKeyboardEventHandler))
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
        jm_put_4__hSOSU(LicenseRegistrationTextBox__uget_logUtil(this), jgetf_EXCEPTION(LicenseRegistrationTextBox__uget_commonStrings(this)), this, jr_str(jls_7cef8a734855777c), l_e)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    LicenseRegistrationTextBox__uset_paintable(this, LicenseRegistrationTextBox__uget_pleaseWaitPaintable(this))
    jm_repaint_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    CustomTextBox__m_close_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function LicenseRegistrationTextBox__m_paint_1__pO%(this%, p_graphics%)
    Local l_graphics%
    l_graphics = p_graphics
    CustomTextBox__m_paint_1__hO(this, l_graphics)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_paint_1__hO(LicenseRegistrationTextBox__uget_paintable(this), l_graphics)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function LicenseRegistrationTextBox__m_submit_0%(this%)
    Local l_commandListener%
    l_commandListener = jm_getCustomCommandListener_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_commandAction_2__hOO(l_commandListener, LicenseRegistrationTextBox__uget_SUBMIT_COMMAND(this), this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_0ba7583639a274c4 "Register"
; jstr jls_34a8e6239d1a58fb "Enter Registration Code:"
; jstr jls_7cef8a734855777c "open"
; jstr jls_a4d3b161ce1309df "Submit"

