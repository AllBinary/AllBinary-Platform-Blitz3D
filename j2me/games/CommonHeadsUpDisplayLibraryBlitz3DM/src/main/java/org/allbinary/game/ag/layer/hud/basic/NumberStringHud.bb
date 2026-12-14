; jpackage org.allbinary.game.ag.layer.hud.basic
; jclass NumberStringHud extends BasicHud implements PaintableInterface
; jfield NumberStringHud primitiveLongUtil prependString PREPEND_STRING value max offset valueString valueTotalDigits
Global NumberStringHud__sinit% = 0
Function NumberStringHud__clinit%()
    If (NumberStringHud__sinit <> 0) Then
        Return 0
    EndIf
    NumberStringHud__sinit = 1
    BasicHud__clinit()
    Return 0
    Return 0
End Function
Function NumberStringHud__initFields%(this%)
    Return 0
    Return 0
End Function
Function NumberStringHud__init_6%(this%, p_prependString%, p_max%, p_location%, p_direction%, p_bufferZone%, p_basicColor%)
    Local l_prependString%, l_max%, l_location%, l_direction%, l_bufferZone%, l_basicColor%
    l_prependString = p_prependString
    l_max = p_max
    l_location = p_location
    l_direction = p_direction
    l_bufferZone = p_bufferZone
    l_basicColor = p_basicColor
    BasicHud__init_4(this, l_location, l_direction, l_bufferZone, l_basicColor)
    If (jexc <> 0) Then
        Return 0
    EndIf
    NumberStringHud__initFields(this)
    NumberStringHud__uset_prependString(this, l_prependString)
    NumberStringHud__uset_PREPEND_STRING(this, jm_toCharArray_0(l_prependString))
    If (jexc <> 0) Then
        Return 0
    EndIf
    NumberStringHud__uset_valueString(this, jr_aget(jgetf_NUMBER_CHAR_ARRAYS(PrimitiveLongSingleton__s_getInstance_0()), 0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    NumberStringHud__uset_primitiveLongUtil(this, PrimitiveLongUtil__s_createPowerOfTen_1__hI((l_max + 1)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    NumberStringHud__uset_max(this, l_max)
    NumberStringHud__uset_value(this, 0)
    If (l_direction = 0) Then
        jthrow(RuntimeException__new_1(jgetf_DIRECTION_EXCEPTION(BasicHudFactory__s_getInstance_0())))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function NumberStringHud__new_6%(p_prependString%, p_max%, p_location%, p_direction%, p_bufferZone%, p_basicColor%)
    Local this%
    NumberStringHud__clinit()
    this = jnew(jcid_NumberStringHud, jsize_NumberStringHud)
    NumberStringHud__init_6(this, p_prependString, p_max, p_location, p_direction, p_bufferZone, p_basicColor)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function NumberStringHud__m_updateMeasurement_1__pO%(this%, p_graphics%)
    Local l_graphics%, l_font%
    l_graphics = p_graphics
    l_font = jm_getFont_0(l_graphics)
    If (jexc <> 0) Then
        Return 0
    EndIf
    NumberStringHud__uset_offset(this, (jm_stringWidth_1__hS(l_font, NumberStringHud__uget_prependString(this)) + MyFontProcessor__s_defaultCharWidth_1__hO__xFont(l_font)))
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
Function NumberStringHud__m_get_0%(this%)
    Return NumberStringHud__uget_value(this)
    Return 0
    Return 0
End Function
Function NumberStringHud__m_add_1__pI%(this%, p_value%)
    Local l_value%
    l_value = p_value
    jm_set_1__hI(this, (NumberStringHud__uget_value(this) + l_value))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function NumberStringHud__m_set_1__pI%(this%, p_value%)
    Local l_value%
    l_value = p_value
    NumberStringHud__uset_value(this, l_value)
    If (NumberStringHud__uget_value(this) > NumberStringHud__uget_max(this)) Then
        NumberStringHud__uset_value(this, 0)
    EndIf
    NumberStringHud__uset_valueString(this, jm_getCharArray_1__hI(NumberStringHud__uget_primitiveLongUtil(this), NumberStringHud__uget_value(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    NumberStringHud__uset_valueTotalDigits(this, jm_getCurrentTotalDigits_0(NumberStringHud__uget_primitiveLongUtil(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function NumberStringHud__m_reduce_1__pI%(this%, p_value%)
    Local l_value%
    l_value = p_value
    jm_set_1__hI(this, (NumberStringHud__uget_value(this) - l_value))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function NumberStringHud__m_paint_1__pO%(this%, p_graphics%)
    Local l_graphics%
    l_graphics = p_graphics
    BasicHud__m_paintDX_8__hOAIIAIII(this, l_graphics, NumberStringHud__uget_PREPEND_STRING(this), 0, jr_alen(NumberStringHud__uget_PREPEND_STRING(this)), NumberStringHud__uget_valueString(this), 0, NumberStringHud__uget_valueTotalDigits(this), NumberStringHud__uget_offset(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function NumberStringHud__m_paintXY_3__pOII%(this%, p_graphics%, p_x%, p_y%)
    Local l_graphics%, l_x%, l_y%, l_charArray%, l_len%, l_charArray2%, l_len2%
    l_graphics = p_graphics
    l_x = p_x
    l_y = p_y
    jm_process_1__hO__xGraphics(NumberStringHud__uget_myFontProcessor(this), l_graphics)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_charArray = NumberStringHud__uget_PREPEND_STRING(this)
    l_len = jr_alen(NumberStringHud__uget_PREPEND_STRING(this))
    l_charArray2 = NumberStringHud__uget_valueString(this)
    l_len2 = NumberStringHud__uget_valueTotalDigits(this)
    jm_setBasicColorP_2__hOU(NumberStringHud__uget_basicSetColorUtil(this), l_graphics, jm_getBasicColorP_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_drawChars_6__hAIIIII(l_graphics, l_charArray, 0, l_len, l_x, l_y, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_drawChars_6__hAIIIII(l_graphics, l_charArray2, 0, l_len2, (l_x - NumberStringHud__uget_offset(this)), l_y, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function NumberStringHud__m_paintThreed_1__pO%(this%, p_graphics%)
    Local l_graphics%
    l_graphics = p_graphics
    Return 0
    Return 0
End Function

