; jpackage org.allbinary.graphics.displayable
; jclass MyCanvas extends Canvas implements DisplayableInterface MyCommandInterface
; jfield MyCanvas logUtil commonStrings canvasStrings stringUtil displayInfo name childNameList commandStack commandListener paused touchME
Global MyCanvas__sinit% = 0
Function MyCanvas__clinit%()
    If (MyCanvas__sinit <> 0) Then
        Return 0
    EndIf
    MyCanvas__sinit = 1
    Canvas__clinit()
    Return 0
    Return 0
End Function
Function MyCanvas__initFields%(this%)
    MyCanvas__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    MyCanvas__uset_commonStrings(this, CommonStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    MyCanvas__uset_canvasStrings(this, CanvasStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    MyCanvas__uset_stringUtil(this, StringUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    MyCanvas__uset_displayInfo(this, DisplayInfoSingleton__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    MyCanvas__uset_commandListener(this, NullCommandListener__sget_NULL_COMMAND_LISTENER())
    If (jexc <> 0) Then
        Return 0
    EndIf
    MyCanvas__uset_touchME(this, TouchJ2ME__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function MyCanvas__init_2%(this%, p_name%, p_childNameList%)
    Local l_name%, l_childNameList%
    l_name = p_name
    l_childNameList = p_childNameList
    Canvas__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    MyCanvas__initFields(this)
    jm_putF_3__hSOS(MyCanvas__uget_logUtil(this), jgetf_CONSTRUCTOR(MyCanvas__uget_commonStrings(this)), this, jgetf_CONSTRUCTOR(MyCanvas__uget_commonStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_update_2__hOS(MyCanvas__uget_displayInfo(this), this, jgetf_CONSTRUCTOR(MyCanvas__uget_canvasStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    MyCanvas__uset_name(this, l_name)
    MyCanvas__uset_childNameList(this, l_childNameList)
    MyCanvas__uset_commandStack(this, jm_createStack_0(StdUtil__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function MyCanvas__new_2%(p_name%, p_childNameList%)
    Local this%
    MyCanvas__clinit()
    this = jnew(jcid_MyCanvas, jsize_MyCanvas)
    MyCanvas__init_2(this, p_name, p_childNameList)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function MyCanvas__m_getWidth_0%(this%)
    Return Canvas__m_getWidth_0(this)
    Return 0
    Return 0
End Function
Function MyCanvas__m_getHeight_0%(this%)
    Return Canvas__m_getHeight_0(this)
    Return 0
    Return 0
End Function
Function MyCanvas__m_setFullScreenMode_1__pZ%(this%, p_mode%)
    Local l_mode%
    l_mode = p_mode
    Canvas__m_setFullScreenMode_1__hZ(this, l_mode)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_update_2__hOS(MyCanvas__uget_displayInfo(this), this, jgetf_SET_FULL_SCREEN_MODE(MyCanvas__uget_canvasStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function MyCanvas__m_sizeChanged_2__pII%(this%, p_w%, p_h%)
    Local l_w%, l_h%
    l_w = p_w
    l_h = p_h
    jm_update_2__hOS(MyCanvas__uget_displayInfo(this), this, jgetf_SIZE_CHANGED(MyCanvas__uget_canvasStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function MyCanvas__m_getCommandStack_0%(this%)
    Return MyCanvas__uget_commandStack(this)
    Return 0
    Return 0
End Function
Function MyCanvas__m_isCommand_1__pO%(this%, p_command%)
    Local l_command%
    l_command = p_command
    Return jm_contains_1__hO__xCommand(MyCanvas__uget_commandStack(this), l_command)
    Return 0
    Return 0
End Function
Function MyCanvas__m_addCommand_1__pO%(this%, p_command%)
    Local l_command%
    l_command = p_command
    If (jm_contains_1__hO__xCommand(MyCanvas__uget_commandStack(this), l_command) = 0) Then
        jm_push_1__hO__xCommand(MyCanvas__uget_commandStack(this), l_command)
        If (jexc <> 0) Then
            Return 0
        EndIf
        Canvas__m_addCommand_1__hO__xCommand(this, l_command)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function MyCanvas__m_removeCommand_1__pO%(this%, p_command%)
    Local l_command%
    l_command = p_command
    jm_removeElement_1__hO__xCommand(MyCanvas__uget_commandStack(this), l_command)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Canvas__m_removeCommand_1__hO__xCommand(this, l_command)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function MyCanvas__m_removeAllCommands_0%(this%)
    Local l_size%, l_index%, jfirst_N80708%
    l_size = jm_size_0(MyCanvas__uget_commandStack(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = 0
    jfirst_N80708 = 1
    Repeat
        If (Not jfirst_N80708) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N80708 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        Canvas__m_removeCommand_1__hO__xCommand(this, jm_pop_0(MyCanvas__uget_commandStack(this)))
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
Function MyCanvas__m_setCommandListener_1__pO%(this%, p_l%)
    Local l_l%
    l_l = p_l
    Canvas__m_setCommandListener_1__hO__xCommandListener(this, l_l)
    If (jexc <> 0) Then
        Return 0
    EndIf
    MyCanvas__uset_commandListener(this, l_l)
    Return 0
    Return 0
End Function
Function MyCanvas__m_getCustomCommandListener_0%(this%)
    Return MyCanvas__uget_commandListener(this)
    Return 0
    Return 0
End Function
Function MyCanvas__m_isPaused_0%(this%)
    Return MyCanvas__uget_paused(this)
    Return 0
    Return 0
End Function
Function MyCanvas__m_removePauseCommand_0%(this%)
    jm_removeCommand_1__hU(this, jgetf_PAUSE_COMMAND(MyCommandsFactory__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function MyCanvas__m_pause_0%(this%)
    jm_putF_3__hSOS(MyCanvas__uget_logUtil(this), jgetf_START(MyCanvas__uget_commonStrings(this)), this, jgetf_PAUSE(MyCanvas__uget_canvasStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_removePauseCommand_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_addCommand_1__hU(this, jgetf_RESUME_COMMAND(MyCommandsFactory__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setPaused_1__hZ(this, 1)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function MyCanvas__m_unPause_0%(this%)
    jm_putF_3__hSOS(MyCanvas__uget_logUtil(this), jgetf_START(MyCanvas__uget_commonStrings(this)), this, jgetf_UN_PAUSE(MyCanvas__uget_canvasStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_removeCommand_1__hU(this, jgetf_RESUME_COMMAND(MyCommandsFactory__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_addCommand_1__hU(this, jgetf_PAUSE_COMMAND(MyCommandsFactory__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setPaused_1__hZ(this, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function MyCanvas__m_process_0%(this%)
    jm_process_0(MyCanvas__uget_displayInfo(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function MyCanvas__m_paint_1__pO%(this%, p_graphics%)
    Local l_graphics%
    l_graphics = p_graphics
    Return 0
    Return 0
End Function
Function MyCanvas__m_draw_1__pO%(this%, p_graphics%)
    Local l_graphics%
    l_graphics = p_graphics
    Return 0
    Return 0
End Function
Function MyCanvas__m_hasChild_1__pO%(this%, p_displayable%)
    Local l_displayable%
    l_displayable = p_displayable
    Return jm_contains_1__hS(MyCanvas__uget_childNameList(this), jgetf_name(l_displayable))
    Return 0
    Return 0
End Function
Function MyCanvas__m_destroy_0%(this%)
    jm_putF_3__hSOS(MyCanvas__uget_logUtil(this), jr_str(jls_48a9413206b53330), this, jr_str(jls_fb14982288108e1f))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function MyCanvas__m_setPaused_1__pZ%(this%, p_isPaused%)
    Local l_isPaused%
    l_isPaused = p_isPaused
    MyCanvas__uset_paused(this, l_isPaused)
    Return 0
    Return 0
End Function
Function MyCanvas__m_keyPressedByDevice_2__pII%(this%, p_keyCode%, p_deviceId%)
    Local l_keyCode%, l_deviceId%
    l_keyCode = p_keyCode
    l_deviceId = p_deviceId
    Return 0
    Return 0
End Function
Function MyCanvas__m_keyRepeatedByDevice_2__pII%(this%, p_keyCode%, p_deviceId%)
    Local l_keyCode%, l_deviceId%
    l_keyCode = p_keyCode
    l_deviceId = p_deviceId
    Return 0
    Return 0
End Function
Function MyCanvas__m_keyReleasedByDevice_2__pII%(this%, p_keyCode%, p_deviceId%)
    Local l_keyCode%, l_deviceId%
    l_keyCode = p_keyCode
    l_deviceId = p_deviceId
    Return 0
    Return 0
End Function
Function MyCanvas__m_pointerDragged_2__pII%(this%, p_x%, p_y%)
    Local l_x%, l_y%
    l_x = p_x
    l_y = p_y
    jm_pointerDragged_2__hII(MyCanvas__uget_touchME(this), l_x, l_y)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function MyCanvas__m_pointerPressed_2__pII%(this%, p_x%, p_y%)
    Local l_x%, l_y%
    l_x = p_x
    l_y = p_y
    jm_pointerPressed_2__hII(MyCanvas__uget_touchME(this), l_x, l_y)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function MyCanvas__m_pointerReleased_2__pII%(this%, p_x%, p_y%)
    Local l_x%, l_y%
    l_x = p_x
    l_y = p_y
    jm_pointerReleased_2__hII(MyCanvas__uget_touchME(this), l_x, l_y)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function MyCanvas__m_nextSong_3__pOII%(this%, p_nextSongSound%, p_leftVolume%, p_rightVolume%)
    Local l_nextSongSound%, l_leftVolume%, l_rightVolume%
    l_nextSongSound = p_nextSongSound
    l_leftVolume = p_leftVolume
    l_rightVolume = p_rightVolume
    Return 0
    Return 0
End Function
; jstr jls_48a9413206b53330 "Destroyed MyCanvas"
; jstr jls_fb14982288108e1f "destroy"

