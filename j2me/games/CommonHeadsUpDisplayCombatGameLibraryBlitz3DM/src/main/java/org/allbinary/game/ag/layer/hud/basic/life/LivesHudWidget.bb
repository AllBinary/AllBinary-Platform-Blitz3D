; jpackage org.allbinary.game.ag.layer.hud.basic.life
; jclass LivesHudWidget extends BasicHud implements PaintableInterface
; jfield LivesHudWidget lifeInterface xArray animationInterface
Global LivesHudWidget__sinit% = 0
Function LivesHudWidget__clinit%()
    If (LivesHudWidget__sinit <> 0) Then
        Return 0
    EndIf
    LivesHudWidget__sinit = 1
    BasicHud__clinit()
    Return 0
    Return 0
End Function
Function LivesHudWidget__initFields%(this%)
    Return 0
    Return 0
End Function
Function LivesHudWidget__init_4%(this%, p_animationInterface%, p_lifeInterface%, p_location%, p_direction%)
    Local l_animationInterface%, l_lifeInterface%, l_location%, l_direction%, l_size%
    l_animationInterface = p_animationInterface
    l_lifeInterface = p_lifeInterface
    l_location = p_location
    l_direction = p_direction
    BasicHud__init_4(this, l_location, l_direction, 2, jgetf_WHITE(BasicColorFactory__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    LivesHudWidget__initFields(this)
    LivesHudWidget__uset_lifeInterface(this, l_lifeInterface)
    l_size = jm_getMaxlives_0(jm_getLifeInterface_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    LivesHudWidget__uset_xArray(this, jr_newArray(l_size))
    If (jexc <> 0) Then
        Return 0
    EndIf
    LivesHudWidget__uset_animationInterface(this, l_animationInterface)
    LivesHudWidget__uset_updateMaxWidth(this, (jm_getMaxlives_0(LivesHudWidget__uget_lifeInterface(this)) * 16))
    If (jexc <> 0) Then
        Return 0
    EndIf
    LivesHudWidget__uset_updateMaxHeight(this, 16)
    Return 0
    Return 0
End Function
Function LivesHudWidget__new_4%(p_animationInterface%, p_lifeInterface%, p_location%, p_direction%)
    Local this%
    LivesHudWidget__clinit()
    this = jnew(jcid_LivesHudWidget, jsize_LivesHudWidget)
    LivesHudWidget__init_4(this, p_animationInterface, p_lifeInterface, p_location, p_direction)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function LivesHudWidget__m_updateMeasurement_1__pO%(this%, p_graphics%)
    Local l_graphics%, l_maxLives%, l_index%, jfirst_N69809%
    l_graphics = p_graphics
    BasicHud__m_updateMeasurement_1__hO__xGraphics(this, l_graphics)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_maxLives = jm_getMaxlives_0(jm_getLifeInterface_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = 0
    jfirst_N69809 = 1
    Repeat
        If (Not jfirst_N69809) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N69809 = 0
        If (Not (l_index < l_maxLives)) Then
            Exit
        EndIf
        jr_aset(LivesHudWidget__uget_xArray(this), l_index, (jm_getX_0(this) + ((l_index * 16))))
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
Function LivesHudWidget__m_onDisplayChangeEvent_1__pO%(this%, p_displayChangeEvent%)
    Local l_displayChangeEvent%
    l_displayChangeEvent = p_displayChangeEvent
    BasicHud__m_onDisplayChangeEvent_1__hO__xDisplayChangeEvent(this, l_displayChangeEvent)
    If (jexc <> 0) Then
        Return 0
    EndIf
    LivesHudWidget__uset_myFontProcessor(this, LivesHudWidget__uget_updateMyFontProcessor(this))
    Return 0
    Return 0
End Function
Function LivesHudWidget__m_setX_1__pI%(this%, p_x%)
    Local l_x%
    l_x = p_x
    BasicHud__m_setX_1__hI(this, l_x)
    If (jexc <> 0) Then
        Return 0
    EndIf
    LivesHudWidget__uset_myFontProcessor(this, LivesHudWidget__uget_updateMyFontProcessor(this))
    Return 0
    Return 0
End Function
Function LivesHudWidget__m_paint_1__pO%(this%, p_graphics%)
    Local l_graphics%, l_index%, jfirst_N70275%
    l_graphics = p_graphics
    jm_process_1__hO__xGraphics(LivesHudWidget__uget_myFontProcessor(this), l_graphics)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = jm_get_0(jm_getLifeInterface_0(this))
    jfirst_N70275 = 1
    Repeat
        jfirst_N70275 = 0
        l_index = l_index - 1
        If (Not (l_index >= 0)) Then
            Exit
        EndIf
        jm_paintXY_3__hOII__xGraphics_int_int(LivesHudWidget__uget_animationInterface(this), l_graphics, jr_aget(LivesHudWidget__uget_xArray(this), l_index), jm_getY_0(this))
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
Function LivesHudWidget__m_paintThreed_1__pO%(this%, p_graphics%)
    Local l_graphics%
    l_graphics = p_graphics
    Return 0
    Return 0
End Function
Function LivesHudWidget__m_getLifeInterface_0%(this%)
    Return LivesHudWidget__uget_lifeInterface(this)
    Return 0
    Return 0
End Function

