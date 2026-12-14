; jpackage org.allbinary.game.layer.hud.basic
; jclass VelocityWidget extends BasicHud
; jfield VelocityWidget KILOMETERS_PER_HOUR_STR totalChars velocity maxVelocity string totalDigits powerOfTenVelocity primitiveLongUtil offset offset2
Global VelocityWidget__sinit% = 0
Function VelocityWidget__clinit%()
    If (VelocityWidget__sinit <> 0) Then
        Return 0
    EndIf
    VelocityWidget__sinit = 1
    BasicHud__clinit()
    Return 0
    Return 0
End Function
Function VelocityWidget__initFields%(this%)
    Local jt_0%, jt_1%
    jt_1 = this
    jt_0 = jr_newArray(5)
    jr_aput(jt_0, 0, 32)
    jr_aput(jt_0, 1, 107)
    jr_aput(jt_0, 2, 109)
    jr_aput(jt_0, 3, 47)
    jr_aput(jt_0, 4, 104)
    VelocityWidget__uset_KILOMETERS_PER_HOUR_STR(jt_1, jt_0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    VelocityWidget__uset_totalChars(this, jr_alen(VelocityWidget__uget_KILOMETERS_PER_HOUR_STR(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    VelocityWidget__uset_string(this, jgetf_ZERO(PrimitiveLongSingleton__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    VelocityWidget__uset_totalDigits(this, 1)
    If (jexc <> 0) Then
        Return 0
    EndIf
    VelocityWidget__uset_offset(this, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    VelocityWidget__uset_offset2(this, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function VelocityWidget__init_4%(this%, p_powerOfTenVelocity%, p_location%, p_direction%, p_basicColor%)
    Local l_powerOfTenVelocity%, l_location%, l_direction%, l_basicColor%
    l_powerOfTenVelocity = p_powerOfTenVelocity
    l_location = p_location
    l_direction = p_direction
    l_basicColor = p_basicColor
    BasicHud__init_4(this, l_location, l_direction, 2, l_basicColor)
    If (jexc <> 0) Then
        Return 0
    EndIf
    VelocityWidget__initFields(this)
    VelocityWidget__uset_powerOfTenVelocity(this, l_powerOfTenVelocity)
    VelocityWidget__uset_maxVelocity(this, l_powerOfTenVelocity)
    VelocityWidget__uset_velocity(this, 0)
    VelocityWidget__uset_primitiveLongUtil(this, PrimitiveLongUtil__s_createPowerOfTen_1__hI(l_powerOfTenVelocity))
    If (jexc <> 0) Then
        Return 0
    EndIf
    VelocityWidget__uset_updateMaxHeight(this, 14)
    Return 0
    Return 0
End Function
Function VelocityWidget__new_4%(p_powerOfTenVelocity%, p_location%, p_direction%, p_basicColor%)
    Local this%
    VelocityWidget__clinit()
    this = jnew(jcid_VelocityWidget, jsize_VelocityWidget)
    VelocityWidget__init_4(this, p_powerOfTenVelocity, p_location, p_direction, p_basicColor)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function VelocityWidget__m_updateMeasurement_1__pO%(this%, p_graphics%)
    Local l_graphics%, l_font%
    l_graphics = p_graphics
    l_font = jm_getFont_0(l_graphics)
    If (jexc <> 0) Then
        Return 0
    EndIf
    VelocityWidget__uset_updateMaxWidth(this, (jm_getSize_0(l_font) * (((5 + jm_getTotalDigits_1__hI(MathUtil__s_getInstance_0(), VelocityWidget__uget_powerOfTenVelocity(this))) + 1))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicHud__m_updateMeasurement_1__hO__xGraphics(this, l_graphics)
    If (jexc <> 0) Then
        Return 0
    EndIf
    VelocityWidget__uset_offset(this, (MyFontProcessor__s_defaultStringWidth_2__hOI__xFont_int(l_font, jm_getMaxDigits_0(VelocityWidget__uget_primitiveLongUtil(this))) + MyFontProcessor__s_defaultStringWidth_2__hOI__xFont_int(l_font, 2)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    VelocityWidget__uset_offset2(this, ((VelocityWidget__uget_offset(this) - MyFontProcessor__s_defaultStringWidth_2__hOI__xFont_int(l_font, VelocityWidget__uget_totalDigits(this))) - MyFontProcessor__s_defaultStringWidth_2__hOI__xFont_int(l_font, 2)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function VelocityWidget__m_get_0%(this%)
    Return VelocityWidget__uget_velocity(this)
    Return 0
    Return 0
End Function
Function VelocityWidget__m_add_1__pI%(this%, p_value%)
    Local l_value%
    l_value = p_value
    jm_set_1__hI(this, (VelocityWidget__uget_velocity(this) + l_value))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function VelocityWidget__m_set_1__pI%(this%, p_value%)
    Local l_value%, l_lastVelocity%
    l_value = p_value
    l_lastVelocity = VelocityWidget__uget_velocity(this)
    VelocityWidget__uset_velocity(this, l_value)
    If (VelocityWidget__uget_velocity(this) > VelocityWidget__uget_maxVelocity(this)) Then
        VelocityWidget__uset_velocity(this, 0)
    EndIf
    If (l_lastVelocity <> VelocityWidget__uget_velocity(this)) Then
        VelocityWidget__uset_string(this, jm_getCharArray_1__hI(VelocityWidget__uget_primitiveLongUtil(this), (VelocityWidget__uget_velocity(this) * 18)))
        If (jexc <> 0) Then
            Return 0
        EndIf
        If (jm_isAnyThreed_0(OpenGLFeatureUtil__s_getInstance_0()) <> 0) Then
            VelocityWidget__uset_totalDigits(this, (jm_getCurrentTotalDigits_0(VelocityWidget__uget_primitiveLongUtil(this)) + 1))
            If (jexc <> 0) Then
                Return 0
            EndIf
        Else
            VelocityWidget__uset_totalDigits(this, jm_getCurrentTotalDigits_0(VelocityWidget__uget_primitiveLongUtil(this)))
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        VelocityWidget__uset_myFontProcessor(this, VelocityWidget__uget_updateMyFontProcessor(this))
    EndIf
    Return 0
    Return 0
End Function
Function VelocityWidget__m_reduce_1__pI%(this%, p_value%)
    Local l_value%
    l_value = p_value
    jm_set_1__hI(this, (VelocityWidget__uget_velocity(this) - l_value))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function VelocityWidget__m_paint_1__pO%(this%, p_graphics%)
    Local l_graphics%
    l_graphics = p_graphics
    BasicHud__m_paintDXY_9__hOAIIAIIII(this, l_graphics, VelocityWidget__uget_string(this), 0, VelocityWidget__uget_totalDigits(this), VelocityWidget__uget_KILOMETERS_PER_HOUR_STR(this), 0, VelocityWidget__uget_totalChars(this), VelocityWidget__uget_offset2(this), VelocityWidget__uget_offset(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

