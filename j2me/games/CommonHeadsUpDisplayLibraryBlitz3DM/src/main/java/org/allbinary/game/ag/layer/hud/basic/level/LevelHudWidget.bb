; jpackage org.allbinary.game.ag.layer.hud.basic.level
; jclass LevelHudWidget extends BasicHud implements PaintableInterface
; jfield LevelHudWidget level maxlevel levelString levelNumberCharArray levelNumberTotalDigits offset primitiveLongUtil
Global LevelHudWidget__sinit% = 0
Function LevelHudWidget__clinit%()
    If (LevelHudWidget__sinit <> 0) Then
        Return 0
    EndIf
    LevelHudWidget__sinit = 1
    BasicHud__clinit()
    Return 0
    Return 0
End Function
Function LevelHudWidget__initFields%(this%)
    LevelHudWidget__uset_levelNumberCharArray(this, jgetf_NULL_CHAR_ARRAY(NullUtil__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function LevelHudWidget__s_createHud_3__pIII%(p_maxlevel%, p_location%, p_direction%)
    Local l_maxlevel%, l_location%, l_direction%
    LevelHudWidget__clinit()
    l_maxlevel = p_maxlevel
    l_location = p_location
    l_direction = p_direction
    Return LevelHudWidget__new_3(l_maxlevel, l_location, l_direction)
    Return 0
    Return 0
End Function
Function LevelHudWidget__init_3%(this%, p_maxlevel%, p_location%, p_direction%)
    Local l_maxlevel%, l_location%, l_direction%, l_LEVEL%
    l_maxlevel = p_maxlevel
    l_location = p_location
    l_direction = p_direction
    BasicHud__init_4(this, l_location, l_direction, 2, jgetf_GREY(BasicColorFactory__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    LevelHudWidget__initFields(this)
    LevelHudWidget__uset_primitiveLongUtil(this, PrimitiveLongUtil__s_createPowerOfTen_1__hI(1000))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_LEVEL = jr_str(jls_b5481d1e8878b15c)
    LevelHudWidget__uset_levelString(this, jm_toCharArray_0(l_LEVEL))
    If (jexc <> 0) Then
        Return 0
    EndIf
    LevelHudWidget__uset_maxlevel(this, l_maxlevel)
    LevelHudWidget__uset_level(this, l_maxlevel)
    jm_update_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    LevelHudWidget__uset_updateMaxHeight(this, 14)
    Return 0
    Return 0
End Function
Function LevelHudWidget__new_3%(p_maxlevel%, p_location%, p_direction%)
    Local this%
    LevelHudWidget__clinit()
    this = jnew(jcid_LevelHudWidget, jsize_LevelHudWidget)
    LevelHudWidget__init_3(this, p_maxlevel, p_location, p_direction)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function LevelHudWidget__m_updateMeasurement_1__pO%(this%, p_graphics%)
    Local l_graphics%, l_font%
    l_graphics = p_graphics
    l_font = jm_getFont_0(l_graphics)
    If (jexc <> 0) Then
        Return 0
    EndIf
    LevelHudWidget__uset_updateMaxWidth(this, (jm_getSize_0(l_font) * 4))
    If (jexc <> 0) Then
        Return 0
    EndIf
    LevelHudWidget__uset_offset(this, (jm_charsWidth_3__hAII(l_font, LevelHudWidget__uget_levelString(this), 0, jr_alen(LevelHudWidget__uget_levelString(this))) + jm_getSize_0(l_font)))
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
Function LevelHudWidget__m_update_0%(this%)
    LevelHudWidget__uset_levelNumberCharArray(this, jm_getCharArray_1__hI(LevelHudWidget__uget_primitiveLongUtil(this), LevelHudWidget__uget_level(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    LevelHudWidget__uset_levelNumberTotalDigits(this, jm_getCurrentTotalDigits_0(LevelHudWidget__uget_primitiveLongUtil(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function LevelHudWidget__m_setLevel_1__pI%(this%, p_level%)
    Local l_level%
    l_level = p_level
    LevelHudWidget__uset_level(this, l_level)
    jm_update_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function LevelHudWidget__m_nextLevel_0%(this%)
    LevelHudWidget__uset_level(this, (LevelHudWidget__uget_level(this) + 1))
    jm_update_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function LevelHudWidget__m_previousLevel_0%(this%)
    LevelHudWidget__uset_level(this, (LevelHudWidget__uget_level(this) - 1))
    If (LevelHudWidget__uget_level(this) < 0) Then
        LevelHudWidget__uset_level(this, 0)
    EndIf
    jm_update_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function LevelHudWidget__m_isComplete_0%(this%)
    If (LevelHudWidget__uget_level(this) <= LevelHudWidget__uget_maxlevel(this)) Then
        Return 0
    Else
        Return 1
    EndIf
    Return 0
    Return 0
End Function
Function LevelHudWidget__m_paint_1__pO%(this%, p_graphics%)
    Local l_graphics%
    l_graphics = p_graphics
    BasicHud__m_paintDX_8__hOAIIAIII(this, l_graphics, LevelHudWidget__uget_levelString(this), 0, jr_alen(LevelHudWidget__uget_levelString(this)), LevelHudWidget__uget_levelNumberCharArray(this), 0, LevelHudWidget__uget_levelNumberTotalDigits(this), LevelHudWidget__uget_offset(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function LevelHudWidget__m_paintThreed_1__pO%(this%, p_graphics%)
    Local l_graphics%
    l_graphics = p_graphics
    Return 0
    Return 0
End Function
; jstr jls_b5481d1e8878b15c "Lv "

