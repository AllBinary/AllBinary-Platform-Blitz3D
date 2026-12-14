; jpackage org.allbinary.game.graphics.hud
; jclass BasicHud extends Object implements UpdateMyFontInterface
; jfield BasicHud logUtil commonStrings canvasStrings basicSetColorUtil displayInfo updateMyFontProcessor myFontProcessor location direction bufferZone bufferZoneY hudGraphicsPosition x y basicColor color updateMaxWidth updateMaxHeight offsetY
Global BasicHud__sinit% = 0
Function BasicHud__clinit%()
    If (BasicHud__sinit <> 0) Then
        Return 0
    EndIf
    BasicHud__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function BasicHud__initFields%(this%)
    BasicHud__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicHud__uset_commonStrings(this, CommonStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicHud__uset_canvasStrings(this, CanvasStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicHud__uset_basicSetColorUtil(this, BasicColorSetUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicHud__uset_displayInfo(this, DisplayInfoSingleton__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicHud__uset_updateMyFontProcessor(this, UpdateMyFontProcessor__new_1(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicHud__uset_myFontProcessor(this, BasicHud__uget_updateMyFontProcessor(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicHud__uset_hudGraphicsPosition(this, HudGraphicsPosition__sget_NULL_HUD_GRAPHICS_POSITION())
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicHud__uset_basicColor(this, jgetf_BLACK(BasicColorFactory__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BasicHud__init_4%(this%, p_location%, p_direction%, p_bufferZone%, p_basicColor%)
    Local l_location%, l_direction%, l_bufferZone%, l_basicColor%
    l_location = p_location
    l_direction = p_direction
    l_bufferZone = p_bufferZone
    l_basicColor = p_basicColor
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicHud__initFields(this)
    jm_setLocation_1__hI(this, l_location)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setDirection_1__hI(this, l_direction)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setBufferZone_1__hI(this, l_bufferZone)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_onDisplayChangeEvent_1__hU(this, jgetf_displayChangeEvent(DisplayInfoSingleton__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setBasicColorP_1__hO__xBasicColor(this, l_basicColor)
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicHud__uset_color(this, jm_intValue_0(l_basicColor))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BasicHud__new_4%(p_location%, p_direction%, p_bufferZone%, p_basicColor%)
    Local this%
    BasicHud__clinit()
    this = jnew(jcid_BasicHud, jsize_BasicHud)
    BasicHud__init_4(this, p_location, p_direction, p_bufferZone, p_basicColor)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function BasicHud__m_updateMeasurement_1__pO%(this%, p_graphics%)
    Local l_graphics%, jt_0%, l_e%, l_commonStrings%
    l_graphics = p_graphics
    Repeat
        BasicHud__uset_hudGraphicsPosition(this, jm_getHudGraphicsPositionWH_4__hIIII(this, jm_getLastWidth_0(BasicHud__uget_displayInfo(this)), jm_getLastHeight_0(BasicHud__uget_displayInfo(this)), BasicHud__uget_updateMaxWidth(this), BasicHud__uget_updateMaxHeight(this)))
        If (jexc <> 0) Then
            Exit
        EndIf
        BasicHud__uset_x(this, jm_getX_0(jm_getPoint_0(BasicHud__uget_hudGraphicsPosition(this))))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_setY_1__hU(this, jm_getY_0(jm_getPoint_0(BasicHud__uget_hudGraphicsPosition(this))))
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
        l_commonStrings = CommonStrings__s_getInstance_0()
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_put_4__hSOSU(BasicHud__uget_logUtil(this), jgetf_EXCEPTION(l_commonStrings), this, jgetf_ON_DISPLAY_CHANGE_EVENT(BasicHud__uget_canvasStrings(this)), l_e)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicHud__uset_myFontProcessor(this, MyFontProcessor__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BasicHud__m_getLocation_0%(this%)
    Return BasicHud__uget_location(this)
    Return 0
    Return 0
End Function
Function BasicHud__m_getDirection_0%(this%)
    Return BasicHud__uget_direction(this)
    Return 0
    Return 0
End Function
Function BasicHud__m_getHudGraphicsPositionWH_4__pIIII%(this%, p_width%, p_height%, p_maxWidth%, p_maxHeight%)
    Local l_width%, l_height%, l_maxWidth%, l_maxHeight%, l_x%, l_y%, l_anchor%, l_basicHudFactory%
    l_width = p_width
    l_height = p_height
    l_maxWidth = p_maxWidth
    l_maxHeight = p_maxHeight
    l_x = 0
    l_y = 0
    l_anchor = 0
    l_basicHudFactory = BasicHudFactory__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jgetf_BOTTOMLEFT(l_basicHudFactory) = jm_getLocation_0(this)) Then
        l_x = (BasicHud__uget_bufferZone(this) + 2)
        l_y = ((l_height - l_maxHeight) - BasicHud__uget_bufferZone(this))
        l_anchor = ((Graphics__sget_BOTTOM() And Graphics__sget_LEFT()))
    ElseIf (jgetf_BOTTOMRIGHT(l_basicHudFactory) = jm_getLocation_0(this)) Then
        l_x = (l_width - l_maxWidth)
        l_y = ((l_height - l_maxHeight) - BasicHud__uget_bufferZone(this))
        l_anchor = ((Graphics__sget_BOTTOM() And Graphics__sget_RIGHT()))
    ElseIf (jgetf_TOPLEFT(l_basicHudFactory) = jm_getLocation_0(this)) Then
        l_x = (BasicHud__uget_bufferZone(this) + 2)
        l_y = BasicHud__uget_bufferZoneY(this)
        l_anchor = Anchor__sget_TOP_LEFT()
    ElseIf (jgetf_TOPRIGHT(l_basicHudFactory) = jm_getLocation_0(this)) Then
        l_x = (l_width - l_maxWidth)
        l_y = BasicHud__uget_bufferZoneY(this)
        l_anchor = ((Graphics__sget_TOP() And Graphics__sget_RIGHT()))
    ElseIf (jgetf_TOPCENTER(l_basicHudFactory) = jm_getLocation_0(this)) Then
        l_x = (jidiv(((l_width - l_maxWidth)), 2))
        l_y = BasicHud__uget_bufferZoneY(this)
        l_anchor = ((Graphics__sget_TOP() And Graphics__sget_HCENTER()))
    ElseIf (jgetf_BOTTOMCENTER(l_basicHudFactory) = jm_getLocation_0(this)) Then
        l_x = (jidiv(((l_width - l_maxWidth)), 2))
        l_y = ((l_height - l_maxHeight) - BasicHud__uget_bufferZone(this))
        l_anchor = ((Graphics__sget_BOTTOM() And Graphics__sget_HCENTER()))
    ElseIf (jgetf_ABSOLUTE(l_basicHudFactory) = jm_getLocation_0(this)) Then
        l_x = l_maxHeight
        l_y = l_maxWidth
        l_anchor = 0
    EndIf
    Return HudGraphicsPosition__new_2(jm_getPoint_2__hII(this, l_x, l_y), l_anchor)
    Return 0
    Return 0
End Function
Function BasicHud__m_onEvent_1__pO%(this%, p_eventObject%)
    Local l_eventObject%
    l_eventObject = p_eventObject
    ForcedLogUtil__s_log_2__hSO(jgetf_PERFORMANCE_MESSAGE(EventStrings__s_getInstance_0()), this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BasicHud__m_onDisplayChangeEvent_1__pO%(this%, p_displayChangeEvent%)
    Local l_displayChangeEvent%
    l_displayChangeEvent = p_displayChangeEvent
    BasicHud__uset_myFontProcessor(this, BasicHud__uget_updateMyFontProcessor(this))
    Return 0
    Return 0
End Function
Function BasicHud__m_getPoint_2__pII%(this%, p_x%, p_y%)
    Local l_x%, l_y%
    l_x = p_x
    l_y = p_y
    Return jm_createXY_2__hII(PointFactory__s_getInstance_0(), l_x, l_y)
    Return 0
    Return 0
End Function
Function BasicHud__m_getBufferZone_0%(this%)
    Return BasicHud__uget_bufferZone(this)
    Return 0
    Return 0
End Function
Function BasicHud__m_setBufferZone_1__pI%(this%, p_bufferZone%)
    Local l_bufferZone%
    l_bufferZone = p_bufferZone
    BasicHud__uset_bufferZone(this, l_bufferZone)
    If (J2MEUtil__s_isHTML_0() <> 0) Then
        BasicHud__uset_bufferZoneY(this, BasicHud__uget_bufferZone(this))
    Else
        BasicHud__uset_bufferZoneY(this, (BasicHud__uget_bufferZone(this) + 5))
    EndIf
    Return 0
    Return 0
End Function
Function BasicHud__m_setLocation_1__pI%(this%, p_location%)
    Local l_location%
    l_location = p_location
    BasicHud__uset_location(this, l_location)
    Return 0
    Return 0
End Function
Function BasicHud__m_setDirection_1__pI%(this%, p_direction%)
    Local l_direction%
    l_direction = p_direction
    BasicHud__uset_direction(this, l_direction)
    Return 0
    Return 0
End Function
Function BasicHud__m_getHudGraphicsPosition_0%(this%)
    Return BasicHud__uget_hudGraphicsPosition(this)
    Return 0
    Return 0
End Function
Function BasicHud__m_getColor_0%(this%)
    Return BasicHud__uget_color(this)
    Return 0
    Return 0
End Function
Function BasicHud__m_getX_0%(this%)
    Return BasicHud__uget_x(this)
    Return 0
    Return 0
End Function
Function BasicHud__m_setX_1__pI%(this%, p_x%)
    Local l_x%
    l_x = p_x
    BasicHud__uset_x(this, l_x)
    Return 0
    Return 0
End Function
Function BasicHud__m_setBasicColorP_1__pO%(this%, p_basicColor%)
    Local l_basicColor%
    l_basicColor = p_basicColor
    BasicHud__uset_basicColor(this, l_basicColor)
    Return 0
    Return 0
End Function
Function BasicHud__m_getBasicColorP_0%(this%)
    Return BasicHud__uget_basicColor(this)
    Return 0
    Return 0
End Function
Function BasicHud__m_setY_1__pI%(this%, p_y%)
    Local l_y%
    l_y = p_y
    BasicHud__uset_y(this, l_y)
    Return 0
    Return 0
End Function
Function BasicHud__m_getY_0%(this%)
    Return BasicHud__uget_y(this)
    Return 0
    Return 0
End Function
Function BasicHud__m_paintSSO_4__pOSSI%(this%, p_graphics%, p_string%, p_string2%, p_offset%)
    Local l_graphics%, l_string%, l_string2%, l_offset%
    l_graphics = p_graphics
    l_string = p_string
    l_string2 = p_string2
    l_offset = p_offset
    jm_process_1__hO__xGraphics(BasicHud__uget_myFontProcessor(this), l_graphics)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setBasicColorP_2__hOO(BasicHud__uget_basicSetColorUtil(this), l_graphics, jm_getBasicColorP_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_drawString_4__hSIII(l_graphics, l_string, BasicHud__uget_x(this), jm_getY_0(this), jm_getAnchor_0(BasicHud__uget_hudGraphicsPosition(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_drawString_4__hSIII(l_graphics, l_string2, (BasicHud__uget_x(this) + l_offset), jm_getY_0(this), jm_getAnchor_0(BasicHud__uget_hudGraphicsPosition(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BasicHud__m_paintSSOO_5__pOSSII%(this%, p_graphics%, p_string%, p_string2%, p_offset%, p_offset2%)
    Local l_graphics%, l_string%, l_string2%, l_offset%, l_offset2%
    l_graphics = p_graphics
    l_string = p_string
    l_string2 = p_string2
    l_offset = p_offset
    l_offset2 = p_offset2
    jm_process_1__hO__xGraphics(BasicHud__uget_myFontProcessor(this), l_graphics)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setColor_1__hI(l_graphics, jm_getColor_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_drawString_4__hSIII(l_graphics, l_string, (BasicHud__uget_x(this) + l_offset), jm_getY_0(this), jm_getAnchor_0(BasicHud__uget_hudGraphicsPosition(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_drawString_4__hSIII(l_graphics, l_string2, (BasicHud__uget_x(this) + l_offset2), jm_getY_0(this), jm_getAnchor_0(BasicHud__uget_hudGraphicsPosition(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BasicHud__m_paintDXY_9__pOAIIAIIII%(this%, p_graphics%, p_charArray%, p_offset%, p_len%, p_charArray2%, p_offset2%, p_len2%, p_xOffset%, p_xOffset2%)
    Local l_graphics%, l_charArray%, l_offset%, l_len%, l_charArray2%, l_offset2%, l_len2%, l_xOffset%
    Local l_xOffset2%, l_y%
    l_graphics = p_graphics
    l_charArray = p_charArray
    l_offset = p_offset
    l_len = p_len
    l_charArray2 = p_charArray2
    l_offset2 = p_offset2
    l_len2 = p_len2
    l_xOffset = p_xOffset
    l_xOffset2 = p_xOffset2
    jm_process_1__hO__xGraphics(BasicHud__uget_myFontProcessor(this), l_graphics)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setBasicColorP_2__hOO(BasicHud__uget_basicSetColorUtil(this), l_graphics, jm_getBasicColorP_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_y = jm_getY_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_drawChars_6__hAIIIII(l_graphics, l_charArray, l_offset, l_len, (BasicHud__uget_x(this) + l_xOffset), l_y, jm_getAnchor_0(BasicHud__uget_hudGraphicsPosition(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_drawChars_6__hAIIIII(l_graphics, l_charArray2, l_offset2, l_len2, (BasicHud__uget_x(this) + l_xOffset2), l_y, jm_getAnchor_0(BasicHud__uget_hudGraphicsPosition(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BasicHud__m_paintDX_8__pOAIIAIII%(this%, p_graphics%, p_charArray%, p_offset%, p_len%, p_charArray2%, p_offset2%, p_len2%, p_xOffset%)
    Local l_graphics%, l_charArray%, l_offset%, l_len%, l_charArray2%, l_offset2%, l_len2%, l_xOffset%
    Local l_y%
    l_graphics = p_graphics
    l_charArray = p_charArray
    l_offset = p_offset
    l_len = p_len
    l_charArray2 = p_charArray2
    l_offset2 = p_offset2
    l_len2 = p_len2
    l_xOffset = p_xOffset
    jm_process_1__hO__xGraphics(BasicHud__uget_myFontProcessor(this), l_graphics)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setBasicColorP_2__hOO(BasicHud__uget_basicSetColorUtil(this), l_graphics, jm_getBasicColorP_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_y = jm_getY_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_drawChars_6__hAIIIII(l_graphics, l_charArray, l_offset, l_len, BasicHud__uget_x(this), l_y, jm_getAnchor_0(BasicHud__uget_hudGraphicsPosition(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_drawChars_6__hAIIIII(l_graphics, l_charArray2, l_offset2, l_len2, (BasicHud__uget_x(this) + l_xOffset), l_y, jm_getAnchor_0(BasicHud__uget_hudGraphicsPosition(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BasicHud__m_paintOffsetAndLength_4__pOAII%(this%, p_graphics%, p_charArray%, p_offset%, p_len%)
    Local l_graphics%, l_charArray%, l_offset%, l_len%, l_y%
    l_graphics = p_graphics
    l_charArray = p_charArray
    l_offset = p_offset
    l_len = p_len
    jm_process_1__hO__xGraphics(BasicHud__uget_myFontProcessor(this), l_graphics)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setBasicColorP_2__hOO(BasicHud__uget_basicSetColorUtil(this), l_graphics, jm_getBasicColorP_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_y = jm_getY_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_drawChars_6__hAIIIII(l_graphics, l_charArray, l_offset, l_len, BasicHud__uget_x(this), l_y, jm_getAnchor_0(BasicHud__uget_hudGraphicsPosition(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BasicHud__m_paintString_2__pOS%(this%, p_graphics%, p_string%)
    Local l_graphics%, l_string%, l_y%
    l_graphics = p_graphics
    l_string = p_string
    jm_process_1__hO__xGraphics(BasicHud__uget_myFontProcessor(this), l_graphics)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setBasicColorP_2__hOO(BasicHud__uget_basicSetColorUtil(this), l_graphics, jm_getBasicColorP_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_y = (jm_getY_0(this) + BasicHud__uget_offsetY(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_drawString_4__hSIII(l_graphics, l_string, BasicHud__uget_x(this), l_y, jm_getAnchor_0(BasicHud__uget_hudGraphicsPosition(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

