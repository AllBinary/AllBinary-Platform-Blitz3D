; jpackage org.allbinary.game.score.displayable
; jclass HighScoreTextBox extends CustomTextBox
; jfield HighScoreTextBox virtualKeyboardEventHandler highScoreUtil pleaseWait paintable submitted
Global HighScoreTextBox__sinit% = 0
Function HighScoreTextBox__clinit%()
    If (HighScoreTextBox__sinit <> 0) Then
        Return 0
    EndIf
    HighScoreTextBox__sinit = 1
    CustomTextBox__clinit()
    Return 0
    Return 0
End Function
Function HighScoreTextBox__initFields%(this%)
    HighScoreTextBox__uset_virtualKeyboardEventHandler(this, VirtualKeyboardEventHandler__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    HighScoreTextBox__uset_pleaseWait(this, SimpleTextPaintable__new_2(jgetf_PLEASE_WAIT(HighScoreTextBox__uget_commonStrings(this)), jgetf_WHITE(BasicColorFactory__s_getInstance_0())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    HighScoreTextBox__uset_paintable(this, NullPaintable__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    HighScoreTextBox__uset_submitted(this, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function HighScoreTextBox__init_9%(this%, p_highScoresFactoryInterface%, p_highScoresHelper%, p_abeClientInformation%, p_gameInfo%, p_cmdListener%, p_name%, p_highScore%, p_backgrounBasicColor%, p_foregroundBasicColor%)
    Local l_highScoresFactoryInterface%, l_highScoresHelper%, l_abeClientInformation%, l_gameInfo%
    Local l_cmdListener%, l_name%, l_highScore%, l_backgrounBasicColor%, l_foregroundBasicColor%
    Local l_operatingSystemInterface%, l_username%
    l_highScoresFactoryInterface = p_highScoresFactoryInterface
    l_highScoresHelper = p_highScoresHelper
    l_abeClientInformation = p_abeClientInformation
    l_gameInfo = p_gameInfo
    l_cmdListener = p_cmdListener
    l_name = p_name
    l_highScore = p_highScore
    l_backgrounBasicColor = p_backgrounBasicColor
    l_foregroundBasicColor = p_foregroundBasicColor
    CustomTextBox__init_8(this, l_cmdListener, jr_str(jls_7673143d45af3d99), l_name, 12, TextField__sget_ANY(), Font__s_getDefaultFont_0(), l_backgrounBasicColor, l_foregroundBasicColor)
    If (jexc <> 0) Then
        Return 0
    EndIf
    HighScoreTextBox__initFields(this)
    HighScoreTextBox__uset_highScoreUtil(this, HighScoreUtil__new_7(l_highScoresFactoryInterface, l_highScoresHelper, l_abeClientInformation, l_gameInfo, l_cmdListener, l_name, l_highScore))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_operatingSystemInterface = jm_getOperatingSystemInstance_0(OperatingSystemFactory__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_isOverScan_0(l_operatingSystemInterface) <> 0) Then
        l_username = jm_getUserName_0(InApplicationPurchaseFactory__s_getInstance_0())
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_setString_1__hS(jm_getTextFieldItem_0(this), l_username)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function HighScoreTextBox__new_9%(p_highScoresFactoryInterface%, p_highScoresHelper%, p_abeClientInformation%, p_gameInfo%, p_cmdListener%, p_name%, p_highScore%, p_backgrounBasicColor%, p_foregroundBasicColor%)
    Local this%
    HighScoreTextBox__clinit()
    this = jnew(jcid_HighScoreTextBox, jsize_HighScoreTextBox)
    HighScoreTextBox__init_9(this, p_highScoresFactoryInterface, p_highScoresHelper, p_abeClientInformation, p_gameInfo, p_cmdListener, p_name, p_highScore, p_backgrounBasicColor, p_foregroundBasicColor)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function HighScoreTextBox__m_initCommands_1__pO%(this%, p_cmdListener%)
    Local l_cmdListener%
    l_cmdListener = p_cmdListener
    jm_removeAllCommands_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_addCommands_1__hO(PostGameCommandFactory__s_getInstance_0(), this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_addCommand_1__hU(this, HighScoreUtil__sget_SUBMIT_TEXTBOX_COMMAND())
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
Function HighScoreTextBox__m_open_0%(this%)
    jm_open_0(HighScoreTextBox__uget_virtualKeyboardEventHandler(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    HighScoreTextBox__uset_paintable(this, NullPaintable__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    CustomTextBox__m_open_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function HighScoreTextBox__m_close_0%(this%)
    jm_close_0(HighScoreTextBox__uget_virtualKeyboardEventHandler(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    HighScoreTextBox__uset_paintable(this, HighScoreTextBox__uget_pleaseWait(this))
    jm_onChangeRepaint_1__hO(HighScoreTextBox__uget_repaintBehavior(this), this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    CustomTextBox__m_close_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_removeCommand_1__hU(this, HighScoreUtil__sget_SUBMIT_TEXTBOX_COMMAND())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_update_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (HighScoreTextBox__uget_submitted(this) <> 0) Then
        jm_saveHighScore_0(HighScoreTextBox__uget_highScoreUtil(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
    Else
    EndIf
    HighScoreTextBox__uset_paintable(this, NullPaintable__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_onChangeRepaint_1__hO(HighScoreTextBox__uget_repaintBehavior(this), this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function HighScoreTextBox__m_update_0%(this%)
    Local l_name%
    l_name = jm_getString_0(jm_getTextFieldItem_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_update_1__hS(HighScoreTextBox__uget_highScoreUtil(this), l_name)
    If (jexc <> 0) Then
        Return 0
    EndIf
    CustomTextBox__m_update_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function HighScoreTextBox__m_paint_1__pO%(this%, p_graphics%)
    Local l_graphics%
    l_graphics = p_graphics
    CustomTextBox__m_paint_1__hO__xGraphics(this, l_graphics)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_paint_1__hO__xGraphics(HighScoreTextBox__uget_paintable(this), l_graphics)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function HighScoreTextBox__m_saveHighScore_0%(this%)
    jm_saveHighScore_0(HighScoreTextBox__uget_highScoreUtil(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function HighScoreTextBox__m_submit_0%(this%)
    jm_submit_1__hO(HighScoreTextBox__uget_highScoreUtil(this), this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_7673143d45af3d99 "New High Score Enter Name:"

