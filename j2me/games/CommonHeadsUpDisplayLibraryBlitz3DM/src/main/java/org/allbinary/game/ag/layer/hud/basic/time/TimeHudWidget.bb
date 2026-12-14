; jpackage org.allbinary.game.ag.layer.hud.basic.time
; jclass TimeHudWidget extends BasicHud
; jfield TimeHudWidget TIME_STRING TIME_CHAR_ARRAY offset string totalDigits timer
Global TimeHudWidget__sinit% = 0
Function TimeHudWidget__clinit%()
    If (TimeHudWidget__sinit <> 0) Then
        Return 0
    EndIf
    TimeHudWidget__sinit = 1
    BasicHud__clinit()
    Return 0
    Return 0
End Function
Function TimeHudWidget__initFields%(this%)
    Local jt_0%, jt_1%
    TimeHudWidget__uset_TIME_STRING(this, jr_str(jls_4258cdcb274adf46))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jt_1 = this
    jt_0 = jr_newArray(5)
    jr_aput(jt_0, 0, 84)
    jr_aput(jt_0, 1, 105)
    jr_aput(jt_0, 2, 109)
    jr_aput(jt_0, 3, 101)
    jr_aput(jt_0, 4, 32)
    TimeHudWidget__uset_TIME_CHAR_ARRAY(jt_1, jt_0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    TimeHudWidget__uset_string(this, jgetf_ZERO(PrimitiveLongSingleton__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    TimeHudWidget__uset_totalDigits(this, 1)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function TimeHudWidget__s_getInstance_4__pIIOO%(p_location%, p_direction%, p_basicColor%, p_timer%)
    Local l_location%, l_direction%, l_basicColor%, l_timer%
    TimeHudWidget__clinit()
    l_location = p_location
    l_direction = p_direction
    l_basicColor = p_basicColor
    l_timer = p_timer
    Return TimeHudWidget__new_5(l_location, l_direction, 2, l_basicColor, l_timer)
    Return 0
    Return 0
End Function
Function TimeHudWidget__init_5%(this%, p_location%, p_direction%, p_bufferZone%, p_basicColor%, p_timer%)
    Local l_location%, l_direction%, l_bufferZone%, l_basicColor%, l_timer%
    l_location = p_location
    l_direction = p_direction
    l_bufferZone = p_bufferZone
    l_basicColor = p_basicColor
    l_timer = p_timer
    BasicHud__init_4(this, l_location, l_direction, l_bufferZone, l_basicColor)
    If (jexc <> 0) Then
        Return 0
    EndIf
    TimeHudWidget__initFields(this)
    TimeHudWidget__uset_timer(this, l_timer)
    jm_set_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    TimeHudWidget__uset_updateMaxHeight(this, 14)
    Return 0
    Return 0
End Function
Function TimeHudWidget__new_5%(p_location%, p_direction%, p_bufferZone%, p_basicColor%, p_timer%)
    Local this%
    TimeHudWidget__clinit()
    this = jnew(jcid_TimeHudWidget, jsize_TimeHudWidget)
    TimeHudWidget__init_5(this, p_location, p_direction, p_bufferZone, p_basicColor, p_timer)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function TimeHudWidget__m_updateMeasurement_1__pO%(this%, p_graphics%)
    Local l_graphics%, l_font%
    l_graphics = p_graphics
    l_font = jm_getFont_0(l_graphics)
    If (jexc <> 0) Then
        Return 0
    EndIf
    TimeHudWidget__uset_updateMaxWidth(this, (jm_getSize_0(l_font) * 5))
    If (jexc <> 0) Then
        Return 0
    EndIf
    TimeHudWidget__uset_offset(this, (jm_stringWidth_1__hS(l_font, TimeHudWidget__uget_TIME_STRING(this)) + MyFontProcessor__s_defaultStringWidth_2__hOI__xFont_int(l_font, 3)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicHud__m_updateMeasurement_1__hO__xGraphics(this, l_graphics)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function TimeHudWidget__m_update_0%(this%)
    jm_update_0(TimeHudWidget__uget_timer(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_set_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function TimeHudWidget__m_set_0%(this%)
    TimeHudWidget__uset_string(this, jm_getTimeChars_0(TimeHudWidget__uget_timer(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    TimeHudWidget__uset_totalDigits(this, jm_getCurrentTotalDigits_0(TimeHudWidget__uget_timer(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function TimeHudWidget__m_getTimer_0%(this%)
    Return TimeHudWidget__uget_timer(this)
    Return 0
    Return 0
End Function
Function TimeHudWidget__m_paint_1__pO%(this%, p_graphics%)
    Local l_graphics%
    l_graphics = p_graphics
    BasicHud__m_paintDX_8__hOAIIAIII(this, l_graphics, TimeHudWidget__uget_TIME_CHAR_ARRAY(this), 0, jr_alen(TimeHudWidget__uget_TIME_CHAR_ARRAY(this)), TimeHudWidget__uget_string(this), 0, TimeHudWidget__uget_totalDigits(this), TimeHudWidget__uget_offset(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_4258cdcb274adf46 "Time "

