; jpackage org.allbinary.game.displayable.canvas
; jclass GameInputMappingInstructionsCanvas extends GameCommandCanvas
; jfield GameInputMappingInstructionsCanvas drawStringUtil TITLE instructions colorFillPaintable anchor
Global GameInputMappingInstructionsCanvas__sinit% = 0
Global GameInputMappingInstructionsCanvas__sv_DISPLAY% = 0
Function GameInputMappingInstructionsCanvas__sget_DISPLAY%()
    GameInputMappingInstructionsCanvas__clinit()
    Return GameInputMappingInstructionsCanvas__sv_DISPLAY
    Return 0
End Function
Function GameInputMappingInstructionsCanvas__sset_DISPLAY%(v%)
    GameInputMappingInstructionsCanvas__clinit()
    GameInputMappingInstructionsCanvas__sv_DISPLAY = v
    Return v
    Return 0
End Function
Global GameInputMappingInstructionsCanvas__sv_CLOSE% = 0
Function GameInputMappingInstructionsCanvas__sget_CLOSE%()
    GameInputMappingInstructionsCanvas__clinit()
    Return GameInputMappingInstructionsCanvas__sv_CLOSE
    Return 0
End Function
Function GameInputMappingInstructionsCanvas__sset_CLOSE%(v%)
    GameInputMappingInstructionsCanvas__clinit()
    GameInputMappingInstructionsCanvas__sv_CLOSE = v
    Return v
    Return 0
End Function
Global GameInputMappingInstructionsCanvas__sv_NAME% = 0
Function GameInputMappingInstructionsCanvas__sget_NAME%()
    GameInputMappingInstructionsCanvas__clinit()
    Return GameInputMappingInstructionsCanvas__sv_NAME
    Return 0
End Function
Function GameInputMappingInstructionsCanvas__sset_NAME%(v%)
    GameInputMappingInstructionsCanvas__clinit()
    GameInputMappingInstructionsCanvas__sv_NAME = v
    Return v
    Return 0
End Function
Function GameInputMappingInstructionsCanvas__clinit%()
    If (GameInputMappingInstructionsCanvas__sinit <> 0) Then
        Return 0
    EndIf
    GameInputMappingInstructionsCanvas__sinit = 1
    GameCommandCanvas__clinit()
    GameInputMappingInstructionsCanvas__sv_DISPLAY = Command__new_4(jr_str(jls_6a26f548831e6a8c), jgetf_EMPTY_STRING(StringUtil__s_getInstance_0()), Command__sget_SCREEN(), 1)
    GameInputMappingInstructionsCanvas__sv_CLOSE = Command__new_4(jr_str(jls_d3d2e617335f08df), jgetf_EMPTY_STRING(StringUtil__s_getInstance_0()), Command__sget_SCREEN(), 1)
    GameInputMappingInstructionsCanvas__sv_NAME = jr_str(jls_94dca64aef3093e8)
    Return 0
    Return 0
End Function
Function GameInputMappingInstructionsCanvas__initFields%(this%)
    Local jt_0%, jt_1%
    GameInputMappingInstructionsCanvas__uset_drawStringUtil(this, DrawStringUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameInputMappingInstructionsCanvas__uset_TITLE(this, jr_str(jls_87ddd62456a073cc))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jt_1 = this
    jt_0 = jr_newArray(15)
    jr_aput(jt_0, 0, jr_str(jls_55c2a9d5ff661100))
    jr_aput(jt_0, 1, jr_str(jls_47d85c146a5760d3))
    jr_aput(jt_0, 2, jr_str(jls_50e37a57c8b4cf16))
    jr_aput(jt_0, 3, jr_str(jls_42c0169388c9f805))
    jr_aput(jt_0, 4, jr_str(jls_05eefef83f097441))
    jr_aput(jt_0, 5, jr_str(jls_f88c3b89fc3a7692))
    jr_aput(jt_0, 6, jr_str(jls_3eaa4a5f7b4417f8))
    jr_aput(jt_0, 7, jr_str(jls_a073fbc084c1fa15))
    jr_aput(jt_0, 8, jgetf_EMPTY_STRING(StringUtil__s_getInstance_0()))
    jr_aput(jt_0, 9, jr_str(jls_9039cec594f0496d))
    jr_aput(jt_0, 10, jr_str(jls_47d85c146a5760d3))
    jr_aput(jt_0, 11, jr_str(jls_0f81406322cfa0d1))
    jr_aput(jt_0, 12, jr_str(jls_afac4487c8938706))
    jr_aput(jt_0, 13, jr_str(jls_1905d1cb7e0fb01c))
    jr_aput(jt_0, 14, jr_str(jls_b0304f1468563d58))
    GameInputMappingInstructionsCanvas__uset_instructions(jt_1, jt_0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameInputMappingInstructionsCanvas__uset_anchor(this, Anchor__sget_TOP_LEFT())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GameInputMappingInstructionsCanvas__init_2%(this%, p_commandListener%, p_allBinaryGameLayerManager%)
    Local l_commandListener%, l_allBinaryGameLayerManager%
    l_commandListener = p_commandListener
    l_allBinaryGameLayerManager = p_allBinaryGameLayerManager
    GameCommandCanvas__init_4(this, l_commandListener, GameInputMappingInstructionsCanvas__sget_NAME(), jm_getBackgroundBasicColor_0(l_allBinaryGameLayerManager), jm_getForegroundBasicColor_0(l_allBinaryGameLayerManager))
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameInputMappingInstructionsCanvas__initFields(this)
    jm_putF_3__hSOS(GameInputMappingInstructionsCanvas__uget_logUtil(this), jgetf_START(GameInputMappingInstructionsCanvas__uget_commonStrings(this)), this, jgetf_CONSTRUCTOR(GameInputMappingInstructionsCanvas__uget_commonStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameInputMappingInstructionsCanvas__uset_colorFillPaintable(this, jm_getInstance_2__hUZ(ColorFillPaintableFactory__s_getInstance_0(), jm_getBackgroundBasicColor_0(l_allBinaryGameLayerManager), 0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GameInputMappingInstructionsCanvas__new_2%(p_commandListener%, p_allBinaryGameLayerManager%)
    Local this%
    GameInputMappingInstructionsCanvas__clinit()
    this = jnew(jcid_GameInputMappingInstructionsCanvas, jsize_GameInputMappingInstructionsCanvas)
    GameInputMappingInstructionsCanvas__init_2(this, p_commandListener, p_allBinaryGameLayerManager)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function GameInputMappingInstructionsCanvas__m_initCommands_1__pO%(this%, p_cmdListener%)
    Local l_cmdListener%
    l_cmdListener = p_cmdListener
    jm_removeAllCommands_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_addCommand_1__hO(this, GameInputMappingInstructionsCanvas__sget_CLOSE())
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
Function GameInputMappingInstructionsCanvas__m_paint_1__pO%(this%, p_graphics%)
    Local l_graphics%, l_halfWidth%, l_beginWidth%
    l_graphics = p_graphics
    jm_process_1__hO__xGraphics(GameInputMappingInstructionsCanvas__uget_myFontProcessor(this), l_graphics)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_paint_1__hO__xGraphics(GameInputMappingInstructionsCanvas__uget_colorFillPaintable(this), l_graphics)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_halfWidth = jm_getLastHalfWidth_0(GameInputMappingInstructionsCanvas__uget_displayInfo(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_beginWidth = (jishr(jm_stringWidth_1__hS(jm_getFont_0(l_graphics), GameInputMappingInstructionsCanvas__uget_TITLE(this)), 1))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setColor_1__hU(l_graphics, GameInputMappingInstructionsCanvas__uget_foregroundColor(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_drawString_4__hSIUI(l_graphics, GameInputMappingInstructionsCanvas__uget_TITLE(this), (l_halfWidth - l_beginWidth), GameInputMappingInstructionsCanvas__uget_fontHeight(this), GameInputMappingInstructionsCanvas__uget_anchor(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_drawCenterStrings_6__hOAIUIU(GameInputMappingInstructionsCanvas__uget_drawStringUtil(this), l_graphics, GameInputMappingInstructionsCanvas__uget_instructions(this), jm_getLastWidth_0(GameInputMappingInstructionsCanvas__uget_displayInfo(this)), GameInputMappingInstructionsCanvas__uget_fontHeight(this), l_halfWidth, (3 * GameInputMappingInstructionsCanvas__uget_fontHeight(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameCommandCanvas__m_paint_1__hO__xGraphics(this, l_graphics)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_05eefef83f097441 "(Example: Press 'f' to add it to the selected action)"
; jstr jls_0f81406322cfa0d1 "(Example: Press the key '1' to select the Fire action)"
; jstr jls_1905d1cb7e0fb01c "(Example: Press the key '1' to select the '1' key input for the selected Fire action)"
; jstr jls_3eaa4a5f7b4417f8 "will need to deleted from the other action before adding it to another."
; jstr jls_42c0169388c9f805 "2. Make the newly desired input for the selected action."
; jstr jls_47d85c146a5760d3 "1. Select the desired action by generating a currently defined input for a given action."
; jstr jls_50e37a57c8b4cf16 "(Example: Press the '1' key to select the Fire action)"
; jstr jls_55c2a9d5ff661100 "Add Input Mapping:"
; jstr jls_6a26f548831e6a8c "Help"
; jstr jls_87ddd62456a073cc "Input Instructions"
; jstr jls_9039cec594f0496d "Remove Input Mapping:"
; jstr jls_94dca64aef3093e8 "GameInputMappingInstructionsCanvas"
; jstr jls_a073fbc084c1fa15 "Warning: Not all keys map for a given platform and show as Unknown."
; jstr jls_afac4487c8938706 "2. Select a mapped input for the selected action."
; jstr jls_b0304f1468563d58 "3. Press the Delete Key."
; jstr jls_d3d2e617335f08df "Close"
; jstr jls_f88c3b89fc3a7692 "Note: If the input is already mapped to another action then it will not be added. You"

