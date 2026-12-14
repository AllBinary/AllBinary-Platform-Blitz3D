; jpackage org.allbinary.game.displayable.canvas
; jclass GameInputMappingCanvas extends GameCommandCanvas implements InputMappingInterface
; jfield GameInputMappingCanvas paintable helpPaintable colorFillPaintable inputMapping NONE abeClientInformation selectedGameKey selectedInput inputFactory
Global GameInputMappingCanvas__sinit% = 0
Global GameInputMappingCanvas__sv_NAME% = 0
Function GameInputMappingCanvas__sget_NAME%()
    GameInputMappingCanvas__clinit()
    Return GameInputMappingCanvas__sv_NAME
    Return 0
End Function
Function GameInputMappingCanvas__sset_NAME%(v%)
    GameInputMappingCanvas__clinit()
    GameInputMappingCanvas__sv_NAME = v
    Return v
    Return 0
End Function
Global GameInputMappingCanvas__sv_DISPLAY% = 0
Function GameInputMappingCanvas__sget_DISPLAY%()
    GameInputMappingCanvas__clinit()
    Return GameInputMappingCanvas__sv_DISPLAY
    Return 0
End Function
Function GameInputMappingCanvas__sset_DISPLAY%(v%)
    GameInputMappingCanvas__clinit()
    GameInputMappingCanvas__sv_DISPLAY = v
    Return v
    Return 0
End Function
Global GameInputMappingCanvas__sv_DEFAULT% = 0
Function GameInputMappingCanvas__sget_DEFAULT%()
    GameInputMappingCanvas__clinit()
    Return GameInputMappingCanvas__sv_DEFAULT
    Return 0
End Function
Function GameInputMappingCanvas__sset_DEFAULT%(v%)
    GameInputMappingCanvas__clinit()
    GameInputMappingCanvas__sv_DEFAULT = v
    Return v
    Return 0
End Function
Function GameInputMappingCanvas__clinit%()
    If (GameInputMappingCanvas__sinit <> 0) Then
        Return 0
    EndIf
    GameInputMappingCanvas__sinit = 1
    GameCommandCanvas__clinit()
    GameInputMappingCanvas__sv_NAME = jr_str(jls_1331af14bc8acbea)
    GameInputMappingCanvas__sv_DISPLAY = Command__new_4(jr_str(jls_24b6472fcfa59cdd), jgetf_EMPTY_STRING(StringUtil__s_getInstance_0()), Command__sget_SCREEN(), 2)
    GameInputMappingCanvas__sv_DEFAULT = Command__new_4(jr_str(jls_7a1920d61156abc0), jgetf_EMPTY_STRING(StringUtil__s_getInstance_0()), Command__sget_SCREEN(), 2)
    Return 0
    Return 0
End Function
Function GameInputMappingCanvas__initFields%(this%)
    GameInputMappingCanvas__uset_NONE(this, jgetf_NONE(GameKeyFactory__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameInputMappingCanvas__uset_selectedGameKey(this, GameInputMappingCanvas__uget_NONE(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameInputMappingCanvas__uset_selectedInput(this, GameInputMappingCanvas__uget_NONE(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameInputMappingCanvas__uset_inputFactory(this, InputFactory__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GameInputMappingCanvas__init_4%(this%, p_abeClientInformation%, p_commandListener%, p_allBinaryGameLayerManager%, p_helpPaintable%)
    Local l_abeClientInformation%, l_commandListener%, l_allBinaryGameLayerManager%, l_helpPaintable%
    l_abeClientInformation = p_abeClientInformation
    l_commandListener = p_commandListener
    l_allBinaryGameLayerManager = p_allBinaryGameLayerManager
    l_helpPaintable = p_helpPaintable
    GameCommandCanvas__init_4(this, l_commandListener, GameInputMappingCanvas__sget_NAME(), jm_getBackgroundBasicColor_0(l_allBinaryGameLayerManager), jm_getForegroundBasicColor_0(l_allBinaryGameLayerManager))
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameInputMappingCanvas__initFields(this)
    jm_putF_3__hSOS(GameInputMappingCanvas__uget_logUtil(this), jgetf_START(GameInputMappingCanvas__uget_commonStrings(this)), this, jgetf_CONSTRUCTOR(GameInputMappingCanvas__uget_commonStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_helpPaintable = 0) Then
        jthrow(Exception__new_1(jr_str(jls_22954c1803facb9d)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    GameInputMappingCanvas__uset_abeClientInformation(this, l_abeClientInformation)
    GameInputMappingCanvas__uset_helpPaintable(this, l_helpPaintable)
    GameInputMappingCanvas__uset_inputMapping(this, jm_getPersistentInputMappingInstance_0(PlatformInputMappingFactory__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameInputMappingCanvas__uset_paintable(this, ProcessPaintable__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameInputMappingCanvas__uset_colorFillPaintable(this, jm_getInstance_2__hUZ(ColorFillPaintableFactory__s_getInstance_0(), jm_getBackgroundBasicColor_0(l_allBinaryGameLayerManager), 0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GameInputMappingCanvas__new_4%(p_abeClientInformation%, p_commandListener%, p_allBinaryGameLayerManager%, p_helpPaintable%)
    Local this%
    GameInputMappingCanvas__clinit()
    this = jnew(jcid_GameInputMappingCanvas, jsize_GameInputMappingCanvas)
    GameInputMappingCanvas__init_4(this, p_abeClientInformation, p_commandListener, p_allBinaryGameLayerManager, p_helpPaintable)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function GameInputMappingCanvas__m_close_0%(this%)
    GameCommandCanvas__m_close_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_process_0(GameInputMappingCanvas__uget_paintable(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameInputMappingCanvas__uset_selectedGameKey(this, GameInputMappingCanvas__uget_NONE(this))
    GameInputMappingCanvas__uset_selectedInput(this, GameInputMappingCanvas__uget_NONE(this))
    jm_update_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GameInputMappingCanvas__m_initCommands_1__pO%(this%, p_cmdListener%)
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
    jm_addCommand_1__hO(this, GameInputMappingCanvas__sget_DEFAULT())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_addCommand_1__hU(this, GameInputMappingInstructionsCanvas__sget_DISPLAY())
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
Function GameInputMappingCanvas__m_keyPressed_1__pI%(this%, p_keyCode%)
    Local l_keyCode%
    l_keyCode = p_keyCode
    jm_keyPressedByDevice_2__hII(this, l_keyCode, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GameInputMappingCanvas__m_keyReleased_1__pI%(this%, p_keyCode%)
    Local l_keyCode%
    l_keyCode = p_keyCode
    jm_keyReleasedByDevice_2__hII(this, l_keyCode, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GameInputMappingCanvas__m_keyRepeated_1__pI%(this%, p_keyCode%)
    Local l_keyCode%
    l_keyCode = p_keyCode
    jm_keyRepeatedByDevice_2__hII(this, l_keyCode, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GameInputMappingCanvas__m_keyPressedByDevice_2__pII%(this%, p_keyCode%, p_deviceId%)
    Local l_keyCode%, l_deviceId%
    l_keyCode = p_keyCode
    l_deviceId = p_deviceId
    jm_addGameKey_2__hIZ(this, l_keyCode, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameCommandCanvas__m_keyPressedByDevice_2__hII(this, l_keyCode, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GameInputMappingCanvas__m_addGameKey_2__pIZ%(this%, p_keyCode%, p_repeated%)
    Local l_keyCode%, l_repeated%, l_gameKey%, l_input%, jt_0%, l_e%
    l_keyCode = p_keyCode
    l_repeated = p_repeated
    Repeat
        jm_putF_3__hSOS(GameInputMappingCanvas__uget_logUtil(this), jm_toString_0(jm_append_1__hS(jm_append_1__hS(StringMaker__new_0(), jr_str(jls_7d91d5aee34885f4)), Integer__s_toHexString_1__hI(l_keyCode))), this, jgetf_ADD_KEY_EVENT(GameInputMappingCanvas__uget_gameInputStrings(this)))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_gameKey = jm_getInstanceForCanvas_2__hOI(GameInputMappingCanvas__uget_inputToGameKeyMapping(this), this, l_keyCode)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_input = jm_getInstanceById_1__hI(GameInputMappingCanvas__uget_inputFactory(this), l_keyCode)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_processInputMapping_2__hOO__xGameKey_Input(this, l_gameKey, l_input)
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
        jm_put_4__hSOSU(GameInputMappingCanvas__uget_logUtil(this), jr_str(jls_63e7df8783eba40b), this, jgetf_ADD_KEY_EVENT(GameInputMappingCanvas__uget_gameInputStrings(this)), l_e)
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
Function GameInputMappingCanvas__m_processInputMapping_2__pOO%(this%, p_gameKey%, p_input%)
    Local l_gameKey%, l_input%, l_stringBuffer%
    l_gameKey = p_gameKey
    l_input = p_input
    l_stringBuffer = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_fa6e169f0246dec4))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jm_toString_1__hO__xGameKey(GameInputMappingCanvas__uget_stringUtil(this), l_gameKey))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_41e4a282d4feb48d))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jm_toString_1__hO__xInput(GameInputMappingCanvas__uget_stringUtil(this), l_input))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_putF_3__hSOS(GameInputMappingCanvas__uget_logUtil(this), jm_toString_0(l_stringBuffer), this, jgetf_PROCESS(GameInputMappingCanvas__uget_commonStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (GameInputMappingCanvas__uget_selectedGameKey(this) <> GameInputMappingCanvas__uget_NONE(this)) Then
        jm_gameActionCrud_2__hOO__xGameKey_Input(this, l_gameKey, l_input)
        If (jexc <> 0) Then
            Return 0
        EndIf
    Else
        jm_setSelectedAction_1__hO__xGameKey(this, l_gameKey)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function GameInputMappingCanvas__m_setSelectedAction_1__pO%(this%, p_gameKey%)
    Local l_gameKey%
    l_gameKey = p_gameKey
    jm_putF_3__hSOS(GameInputMappingCanvas__uget_logUtil(this), jm_toString_0(jm_append_1__hS(jm_append_1__hS(StringMaker__new_0(), jr_str(jls_4616ce0de0707fe6)), jm_toString_1__hO__xGameKey(GameInputMappingCanvas__uget_stringUtil(this), l_gameKey))), this, jr_str(jls_f63befd1537b6275))
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameInputMappingCanvas__uset_selectedGameKey(this, l_gameKey)
    GameInputMappingCanvas__uset_selectedInput(this, GameInputMappingCanvas__uget_NONE(this))
    jm_update_2__hOO(GameInputMappingCanvas__uget_helpPaintable(this), GameInputMappingCanvas__uget_selectedGameKey(this), GameInputMappingCanvas__uget_selectedInput(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_onChangeRepaint_1__hO(GameInputMappingCanvas__uget_repaintBehavior(this), this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GameInputMappingCanvas__m_gameActionCrud_2__pOO%(this%, p_gameKey%, p_input%)
    Local l_gameKey%, l_input%, l_stringBuffer%, l_list%, l_isInputAlreadyMappedToSelectedAction%
    l_gameKey = p_gameKey
    l_input = p_input
    l_stringBuffer = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_07b0bf628bec7002))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jm_toString_1__hO(GameInputMappingCanvas__uget_stringUtil(this), GameInputMappingCanvas__uget_selectedGameKey(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_41e4a282d4feb48d))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jm_toString_1__hO(GameInputMappingCanvas__uget_stringUtil(this), GameInputMappingCanvas__uget_selectedInput(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_putF_3__hSOS(GameInputMappingCanvas__uget_logUtil(this), jm_toString_0(l_stringBuffer), this, jr_str(jls_ba3dad1f72d8d9ca))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (GameInputMappingCanvas__uget_selectedInput(this) = GameInputMappingCanvas__uget_NONE(this)) Then
        l_list = jm_getMappedInput_1__hO(jm_getInputMapping_0(GameInputMappingCanvas__uget_inputMapping(this)), GameInputMappingCanvas__uget_selectedGameKey(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_isInputAlreadyMappedToSelectedAction = jm_contains_1__hO__xInput(l_list, l_input)
        If (jexc <> 0) Then
            Return 0
        EndIf
        If (l_isInputAlreadyMappedToSelectedAction <> 0) Then
            jm_putF_3__hSOS(GameInputMappingCanvas__uget_logUtil(this), jm_toString_0(jm_append_1__hS(jm_append_1__hS(StringMaker__new_0(), jr_str(jls_b9dc8fe1f55f84d7)), jm_toString_1__hO__xInput(GameInputMappingCanvas__uget_stringUtil(this), l_input))), this, jr_str(jls_ba3dad1f72d8d9ca))
            If (jexc <> 0) Then
                Return 0
            EndIf
            GameInputMappingCanvas__uset_selectedInput(this, l_input)
            jm_update_2__hOO(GameInputMappingCanvas__uget_helpPaintable(this), GameInputMappingCanvas__uget_selectedGameKey(this), GameInputMappingCanvas__uget_selectedInput(this))
            If (jexc <> 0) Then
                Return 0
            EndIf
            jm_onChangeRepaint_1__hO(GameInputMappingCanvas__uget_repaintBehavior(this), this)
            If (jexc <> 0) Then
                Return 0
            EndIf
        Else
            jm_addNewMapping_2__hOO__xGameKey_Input(this, l_gameKey, l_input)
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
    ElseIf (jm_isDelete_1__hO__xInput(GameInputMappingCanvas__uget_inputMapping(this), l_input) <> 0) Then
        jm_deleteCurrentMapping_0(this)
        If (jexc <> 0) Then
            Return 0
        EndIf
    Else
        jm_setSelectedAction_1__hO__xGameKey(this, l_gameKey)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function GameInputMappingCanvas__m_addNewMapping_2__pOO%(this%, p_gameKey%, p_input%)
    Local l_gameKey%, l_input%, l_METHOD_NAME%, l_isInputAlreadyMapped%, jt_0%, l_stringBuffer%
    l_gameKey = p_gameKey
    l_input = p_input
    l_METHOD_NAME = jr_str(jls_bba912fb04890e7b)
    jm_putF_3__hSOS(GameInputMappingCanvas__uget_logUtil(this), jgetf_START(GameInputMappingCanvas__uget_commonStrings(this)), this, l_METHOD_NAME)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_isInputAlreadyMapped = jm_isMapped_1__hO__xInput(jm_getInputMapping_0(GameInputMappingCanvas__uget_inputMapping(this)), l_input)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jt_0 = (l_isInputAlreadyMapped = 0)
    If jt_0 Then
        jt_0 = (jm_isSystemInput_1__hO__xInput(GameInputMappingCanvas__uget_inputMapping(this), l_input) = 0)
    EndIf
    If jt_0 Then
        l_stringBuffer = StringMaker__new_0()
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_append_1__hS(l_stringBuffer, jr_str(jls_3fd52011664fc5ba))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_append_1__hS(l_stringBuffer, jm_toString_1__hO(GameInputMappingCanvas__uget_stringUtil(this), GameInputMappingCanvas__uget_selectedGameKey(this)))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_append_1__hS(l_stringBuffer, jr_str(jls_41e4a282d4feb48d))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_append_1__hS(l_stringBuffer, jm_toString_1__hO(GameInputMappingCanvas__uget_stringUtil(this), GameInputMappingCanvas__uget_selectedInput(this)))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_putF_3__hSOS(GameInputMappingCanvas__uget_logUtil(this), jm_toString_0(l_stringBuffer), this, l_METHOD_NAME)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_add_2__hOO(jm_getInputMapping_0(GameInputMappingCanvas__uget_inputMapping(this)), GameInputMappingCanvas__uget_selectedGameKey(this), l_input)
        If (jexc <> 0) Then
            Return 0
        EndIf
        GameInputMappingCanvas__uset_selectedInput(this, l_input)
        jm_update_0(this)
        If (jexc <> 0) Then
            Return 0
        EndIf
    Else
        jm_putF_3__hSOS(GameInputMappingCanvas__uget_logUtil(this), jr_str(jls_98e1ae840651ae46), this, l_METHOD_NAME)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_setSelectedAction_1__hO__xGameKey(this, l_gameKey)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function GameInputMappingCanvas__m_deleteCurrentMapping_0%(this%)
    Local l_METHOD_NAME%, l_list%, l_stringBuffer%
    l_METHOD_NAME = jr_str(jls_ac8c2b0a9f18ead6)
    l_list = jm_getMappedInput_1__hO(jm_getInputMapping_0(GameInputMappingCanvas__uget_inputMapping(this)), GameInputMappingCanvas__uget_selectedGameKey(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_size_0(l_list) > 1) Then
        l_stringBuffer = StringMaker__new_0()
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_append_1__hS(l_stringBuffer, jr_str(jls_07b0bf628bec7002))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_append_1__hS(l_stringBuffer, jr_str(jls_51ab6ded94bc7178))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_append_1__hS(l_stringBuffer, jm_toString_1__hO(GameInputMappingCanvas__uget_stringUtil(this), GameInputMappingCanvas__uget_selectedGameKey(this)))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_append_1__hS(l_stringBuffer, jr_str(jls_41e4a282d4feb48d))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_append_1__hS(l_stringBuffer, jm_toString_1__hO(GameInputMappingCanvas__uget_stringUtil(this), GameInputMappingCanvas__uget_selectedInput(this)))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_putF_3__hSOS(GameInputMappingCanvas__uget_logUtil(this), jm_toString_0(l_stringBuffer), this, l_METHOD_NAME)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_remove_2__hOO(jm_getInputMapping_0(GameInputMappingCanvas__uget_inputMapping(this)), GameInputMappingCanvas__uget_selectedGameKey(this), GameInputMappingCanvas__uget_selectedInput(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
        GameInputMappingCanvas__uset_selectedInput(this, GameInputMappingCanvas__uget_NONE(this))
        jm_update_0(this)
        If (jexc <> 0) Then
            Return 0
        EndIf
    Else
        jm_putF_3__hSOS(GameInputMappingCanvas__uget_logUtil(this), jr_str(jls_381f0964cbe2390a), this, l_METHOD_NAME)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function GameInputMappingCanvas__m_setDefault_0%(this%)
    jm_setDefault_1__hO(GameInputMappingCanvas__uget_inputMapping(this), GameInputMappingCanvas__uget_abeClientInformation(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_update_2__hOO(GameInputMappingCanvas__uget_helpPaintable(this), GameInputMappingCanvas__uget_NONE(this), GameInputMappingCanvas__uget_NONE(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_onChangeRepaint_1__hO(GameInputMappingCanvas__uget_repaintBehavior(this), this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GameInputMappingCanvas__m_update_0%(this%)
    jm_update_1__hO(GameInputMappingCanvas__uget_inputMapping(this), GameInputMappingCanvas__uget_abeClientInformation(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_update_2__hOO(GameInputMappingCanvas__uget_helpPaintable(this), GameInputMappingCanvas__uget_selectedGameKey(this), GameInputMappingCanvas__uget_selectedInput(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_onChangeRepaint_1__hO(GameInputMappingCanvas__uget_repaintBehavior(this), this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GameInputMappingCanvas__m_paint_1__pO%(this%, p_graphics%)
    Local l_graphics%
    l_graphics = p_graphics
    jm_paint_1__hO__xGraphics(GameInputMappingCanvas__uget_colorFillPaintable(this), l_graphics)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_paint_1__hO__xGraphics(GameInputMappingCanvas__uget_helpPaintable(this), l_graphics)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_paint_1__hO__xGraphics(GameInputMappingCanvas__uget_paintable(this), l_graphics)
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
; jstr jls_07b0bf628bec7002 "Start GameKey: "
; jstr jls_1331af14bc8acbea "GameInputMappingCanvas"
; jstr jls_22954c1803facb9d "Help Paintable Exception"
; jstr jls_24b6472fcfa59cdd "Controls"
; jstr jls_381f0964cbe2390a "Can't Remove Last Key Mapping"
; jstr jls_3fd52011664fc5ba "Add Key Mapping : GameKey: "
; jstr jls_41e4a282d4feb48d " Input: "
; jstr jls_4616ce0de0707fe6 "Selected GameKey: "
; jstr jls_51ab6ded94bc7178 "Remove Key Mapping: GameKey: "
; jstr jls_63e7df8783eba40b "Key Event Error"
; jstr jls_7a1920d61156abc0 "Default"
; jstr jls_7d91d5aee34885f4 "Raw Device Key Code: "
; jstr jls_98e1ae840651ae46 "Unable to add Mapping since one already exists or is MENU, HOME, or BACK key and setting selected action to what it is already mapped to"
; jstr jls_ac8c2b0a9f18ead6 "deleteCurrentMapping"
; jstr jls_b9dc8fe1f55f84d7 "Already Mapped Input: "
; jstr jls_ba3dad1f72d8d9ca "gameActionCrud"
; jstr jls_bba912fb04890e7b "addNewMapping"
; jstr jls_f63befd1537b6275 "setSelectedAction"
; jstr jls_fa6e169f0246dec4 "Start Passed GameKey: "

