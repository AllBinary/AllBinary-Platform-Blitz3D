; jpackage org.allbinary.game.ag.layer.hud.basic
; jclass PlayerGameNotificationHud extends GameNotificationHud implements UpdateMyFontInterface
; jfield PlayerGameNotificationHud gameTickTimeDelayHelper EMPTY_STRING displayInfo timeDelayHelper circularIndexUtil gameNotification permanentGameNotification setAndRemoveProcessor nextUnremoveableProcessor processor PERMANENT_GAME_NOTIFICATION lastString string point width
Global PlayerGameNotificationHud__sinit% = 0
Function PlayerGameNotificationHud__clinit%()
    If (PlayerGameNotificationHud__sinit <> 0) Then
        Return 0
    EndIf
    PlayerGameNotificationHud__sinit = 1
    GameNotificationHud__clinit()
    Return 0
    Return 0
End Function
Function PlayerGameNotificationHud__initFields%(this%)
    PlayerGameNotificationHud__uset_gameTickTimeDelayHelper(this, GameTickTimeDelayHelperFactory__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    PlayerGameNotificationHud__uset_EMPTY_STRING(this, jgetf_EMPTY_STRING(StringUtil__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    PlayerGameNotificationHud__uset_displayInfo(this, DisplayInfoSingleton__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    PlayerGameNotificationHud__uset_timeDelayHelper(this, TimeDelayHelper__new_1(0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    PlayerGameNotificationHud__uset_gameNotification(this, GameNotification__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    PlayerGameNotificationHud__uset_permanentGameNotification(this, GameNotification__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    PlayerGameNotificationHud__uset_setAndRemoveProcessor(this, SetAndRemoveProcessor__new_1(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    PlayerGameNotificationHud__uset_nextUnremoveableProcessor(this, NextUnremoveableProcessor__new_1(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    PlayerGameNotificationHud__uset_processor(this, Processor__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    PlayerGameNotificationHud__uset_PERMANENT_GAME_NOTIFICATION(this, jr_str(jls_adb2753797883422))
    If (jexc <> 0) Then
        Return 0
    EndIf
    PlayerGameNotificationHud__uset_lastString(this, jgetf_EMPTY_STRING(StringUtil__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    PlayerGameNotificationHud__uset_string(this, PlayerGameNotificationHud__uget_EMPTY_STRING(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    PlayerGameNotificationHud__uset_point(this, CustomGPoint__sget_NULL_CUSTOM_POINT())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function PlayerGameNotificationHud__init_4%(this%, p_location%, p_direction%, p_bufferZone%, p_basicColor%)
    Local l_location%, l_direction%, l_bufferZone%, l_basicColor%, l_gameNotificationEventHandler%
    l_location = p_location
    l_direction = p_direction
    l_bufferZone = p_bufferZone
    l_basicColor = p_basicColor
    GameNotificationHud__init_4(this, l_location, l_direction, l_bufferZone, l_basicColor)
    If (jexc <> 0) Then
        Return 0
    EndIf
    PlayerGameNotificationHud__initFields(this)
    PlayerGameNotificationHud__uset_circularIndexUtil(this, CircularIndexUtil__s_createInstance_1__hI(0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_gameNotificationEventHandler = GameNotificationEventHandler__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_removeAllListeners_0(l_gameNotificationEventHandler)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_addListenerInterface_1__hO(l_gameNotificationEventHandler, this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function PlayerGameNotificationHud__new_4%(p_location%, p_direction%, p_bufferZone%, p_basicColor%)
    Local this%
    PlayerGameNotificationHud__clinit()
    this = jnew(jcid_PlayerGameNotificationHud, jsize_PlayerGameNotificationHud)
    PlayerGameNotificationHud__init_4(this, p_location, p_direction, p_bufferZone, p_basicColor)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function PlayerGameNotificationHud__m_updateMeasurement_1__pO__xGraphics%(this%, p_graphics%)
    Local l_graphics%, l_font%, jt_0%, l_e%, l_logUtil%, l_commonStrings%
    l_graphics = p_graphics
    Repeat
        GameNotificationHud__m_updateMeasurement_1__hO__xGraphics(this, l_graphics)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_font = jm_getFont_0(l_graphics)
        If (jexc <> 0) Then
            Exit
        EndIf
        PlayerGameNotificationHud__uset_width(this, jm_stringWidth_1__hS(l_font, PlayerGameNotificationHud__uget_string(this)))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_process_0(PlayerGameNotificationHud__uget_processor(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        PlayerGameNotificationHud__uset_processor(this, Processor__s_getInstance_0())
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
        l_logUtil = LogUtil__s_getInstance_0()
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_commonStrings = CommonStrings__s_getInstance_0()
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_put_4__hSOSU(l_logUtil, jgetf_EXCEPTION(l_commonStrings), this, jgetf_UPDATE(l_commonStrings), l_e)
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
Function PlayerGameNotificationHud__m_getPoint_2__pII%(this%, p_x%, p_y%)
    Local l_x%, l_y%
    l_x = p_x
    l_y = p_y
    PlayerGameNotificationHud__uset_point(this, CustomGPoint__s_getInstance3_2__hII(0, 0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setX_1__hI(PlayerGameNotificationHud__uget_point(this), l_x)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setY_1__hI(PlayerGameNotificationHud__uget_point(this), l_y)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return PlayerGameNotificationHud__uget_point(this)
    Return 0
    Return 0
End Function
Function PlayerGameNotificationHud__m_add_4__pSOOO__xString_Integer_BasicColor_Boolean%(this%, p_string%, p_seconds%, p_basicColor%, p_permanent%)
    Local l_string%, l_seconds%, l_basicColor%, l_permanent%
    l_string = p_string
    l_seconds = p_seconds
    l_basicColor = p_basicColor
    l_permanent = p_permanent
    If (jm_booleanValue_0(l_permanent) <> 0) Then
        If (PlayerGameNotificationHud__uget_lastString(this) <> l_string) Then
            PlayerGameNotificationHud__uset_lastString(this, l_string)
            jm_putF_3__hSOS(PlayerGameNotificationHud__uget_logUtil(this), jm_toString_0(jm_append_1__hS(jm_append_1__hS(StringMaker__new_0(), PlayerGameNotificationHud__uget_PERMANENT_GAME_NOTIFICATION(this)), l_string)), this, jgetf_ADD(PlayerGameNotificationHud__uget_commonStrings(this)))
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        jm_add_3__hSOO__xString_Integer_BasicColor(PlayerGameNotificationHud__uget_permanentGameNotification(this), l_string, l_seconds, l_basicColor)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_setSize_1__hI(PlayerGameNotificationHud__uget_circularIndexUtil(this), jm_getSize_0(PlayerGameNotificationHud__uget_permanentGameNotification(this)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    Else
        jm_add_3__hSOO__xString_Integer_BasicColor(PlayerGameNotificationHud__uget_gameNotification(this), l_string, l_seconds, l_basicColor)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function PlayerGameNotificationHud__m_processTick_0%(this%)
    Local l_gameAdState%
    If (jm_isTime_1__hL(PlayerGameNotificationHud__uget_timeDelayHelper(this), jgetf_startTime(PlayerGameNotificationHud__uget_gameTickTimeDelayHelper(this))) <> 0) Then
        l_gameAdState = jm_getCurrentInstance_0(GameAdStateFactory__s_getInstance_0())
        If (jexc <> 0) Then
            Return 0
        EndIf
        If (jm_isShowingAtLocation_1__hI(l_gameAdState, jm_getLocation_0(this)) <> 0) Then
            PlayerGameNotificationHud__uset_offsetY(this, ($FFFFFFCA))
        Else
            PlayerGameNotificationHud__uset_offsetY(this, 0)
        EndIf
        If (jm_getSize_0(PlayerGameNotificationHud__uget_gameNotification(this)) > 0) Then
            jm_setAndRemove_0(this)
            If (jexc <> 0) Then
                Return 0
            EndIf
        ElseIf (jm_getSize_0(PlayerGameNotificationHud__uget_permanentGameNotification(this)) > 0) Then
            jm_setNextUnremoveable_0(this)
            If (jexc <> 0) Then
                Return 0
            EndIf
        Else
            PlayerGameNotificationHud__uset_string(this, PlayerGameNotificationHud__uget_EMPTY_STRING(this))
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function PlayerGameNotificationHud__m_setAndRemove_0%(this%)
    PlayerGameNotificationHud__uset_string(this, jm_removeAt_1__hI(jgetf_stringList(PlayerGameNotificationHud__uget_gameNotification(this)), 0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    PlayerGameNotificationHud__uset_processor(this, PlayerGameNotificationHud__uget_setAndRemoveProcessor(this))
    PlayerGameNotificationHud__uset_myFontProcessor(this, PlayerGameNotificationHud__uget_updateMyFontProcessor(this))
    Return 0
    Return 0
End Function
Function PlayerGameNotificationHud__m_setAndRemoveProcess_0%(this%)
    Local l_time%, l_iTime%
    jm_setX_1__hI(this, jishr(((jm_getLastWidth_0(PlayerGameNotificationHud__uget_displayInfo(this)) - PlayerGameNotificationHud__uget_width(this))), 1))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setX_1__hI(PlayerGameNotificationHud__uget_point(this), jm_getX_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setY_1__hI(PlayerGameNotificationHud__uget_point(this), jm_getY_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_time = jm_removeAt_1__hI(jgetf_timeList(PlayerGameNotificationHud__uget_gameNotification(this)), 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_iTime = (jm_intValue_0(l_time) * 1000)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_iTime = 0) Then
        l_iTime = 500
    EndIf
    jsetf_delay(PlayerGameNotificationHud__uget_timeDelayHelper(this), l_iTime)
    jm_setBasicColorP_1__hO__xBasicColor(this, jm_removeAt_1__hI(jgetf_colorList(PlayerGameNotificationHud__uget_gameNotification(this)), 0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function PlayerGameNotificationHud__m_setNextUnremoveable_0%(this%)
    Local l_index%
    l_index = jm_getIndex_0(PlayerGameNotificationHud__uget_circularIndexUtil(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    PlayerGameNotificationHud__uset_string(this, jr_aget(jgetf_objectArray(jgetf_stringList(PlayerGameNotificationHud__uget_permanentGameNotification(this))), l_index))
    If (jexc <> 0) Then
        Return 0
    EndIf
    PlayerGameNotificationHud__uset_processor(this, PlayerGameNotificationHud__uget_nextUnremoveableProcessor(this))
    PlayerGameNotificationHud__uset_myFontProcessor(this, PlayerGameNotificationHud__uget_updateMyFontProcessor(this))
    Return 0
    Return 0
End Function
Function PlayerGameNotificationHud__m_setNextUnremoveableProcess_0%(this%)
    Local l_index%, l_time%
    l_index = jm_getIndex_0(PlayerGameNotificationHud__uget_circularIndexUtil(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setX_1__hI(this, jishr(((jm_getLastWidth_0(PlayerGameNotificationHud__uget_displayInfo(this)) - PlayerGameNotificationHud__uget_width(this))), 1))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setX_1__hI(PlayerGameNotificationHud__uget_point(this), jm_getX_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setY_1__hI(PlayerGameNotificationHud__uget_point(this), jm_getY_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_time = jr_aget(jgetf_objectArray(jgetf_timeList(PlayerGameNotificationHud__uget_permanentGameNotification(this))), l_index)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jsetf_delay(PlayerGameNotificationHud__uget_timeDelayHelper(this), (jm_intValue_0(l_time) * 1000))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setBasicColorP_1__hO__xBasicColor(this, jr_aget(jgetf_objectArray(jgetf_colorList(PlayerGameNotificationHud__uget_permanentGameNotification(this))), l_index))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_next_0(PlayerGameNotificationHud__uget_circularIndexUtil(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function PlayerGameNotificationHud__m_clear_0%(this%)
    jm_clear_0(PlayerGameNotificationHud__uget_gameNotification(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_clear_0(PlayerGameNotificationHud__uget_permanentGameNotification(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function PlayerGameNotificationHud__m_paint_1__pO__xGraphics%(this%, p_graphics%)
    Local l_graphics%
    l_graphics = p_graphics
    jm_process_1__hO__xGraphics(PlayerGameNotificationHud__uget_myFontProcessor(this), l_graphics)
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameNotificationHud__m_paintString_2__hOS__xGraphics_String(this, l_graphics, PlayerGameNotificationHud__uget_string(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_adb2753797883422 "Permanent Game Notification: "

