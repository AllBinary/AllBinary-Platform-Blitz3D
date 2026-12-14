; jpackage org.allbinary.game.layer
; jclass TechnologyRTSInterfaceImageItem extends ABCustomImageItem implements UpdateMyFontInterface
; jfield TechnologyRTSInterfaceImageItem rtsInterface primitiveLongUtil LEVEL COST DOLLAR myFontProcessor costString costLength levelString levelLength adjustedCostLabelY adjustedCostX adjustedCostY adjustedLevelX adjustedLevelY
Global TechnologyRTSInterfaceImageItem__sinit% = 0
Function TechnologyRTSInterfaceImageItem__clinit%()
    If (TechnologyRTSInterfaceImageItem__sinit <> 0) Then
        Return 0
    EndIf
    TechnologyRTSInterfaceImageItem__sinit = 1
    ABCustomImageItem__clinit()
    Return 0
    Return 0
End Function
Function TechnologyRTSInterfaceImageItem__initFields%(this%)
    TechnologyRTSInterfaceImageItem__uset_primitiveLongUtil(this, PrimitiveLongUtil__s_createPowerOfTen_1__hI(10000))
    If (jexc <> 0) Then
        Return 0
    EndIf
    TechnologyRTSInterfaceImageItem__uset_LEVEL(this, jr_str(jls_a0db49ba470c1c9a))
    If (jexc <> 0) Then
        Return 0
    EndIf
    TechnologyRTSInterfaceImageItem__uset_COST(this, jr_str(jls_20b4f77bd00b4f63))
    If (jexc <> 0) Then
        Return 0
    EndIf
    TechnologyRTSInterfaceImageItem__uset_DOLLAR(this, jr_str(jls_c3e97dd6e97fb512))
    If (jexc <> 0) Then
        Return 0
    EndIf
    TechnologyRTSInterfaceImageItem__uset_myFontProcessor(this, UpdateMyFontProcessor__new_1(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    TechnologyRTSInterfaceImageItem__uset_costString(this, jm_getZeroCharArray_0(CharArrayFactory__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    TechnologyRTSInterfaceImageItem__uset_levelString(this, jm_getZeroCharArray_0(CharArrayFactory__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function TechnologyRTSInterfaceImageItem__init_6%(this%, p_label%, p_img%, p_layout%, p_altText%, p_basicColor%, p_rtsInterface%)
    Local l_label%, l_img%, l_layout%, l_altText%, l_basicColor%, l_rtsInterface%
    l_label = p_label
    l_img = p_img
    l_layout = p_layout
    l_altText = p_altText
    l_basicColor = p_basicColor
    l_rtsInterface = p_rtsInterface
    ABCustomImageItem__init_6(this, l_label, l_img, l_layout, l_altText, l_basicColor, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    TechnologyRTSInterfaceImageItem__initFields(this)
    TechnologyRTSInterfaceImageItem__uset_rtsInterface(this, l_rtsInterface)
    jm_update_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function TechnologyRTSInterfaceImageItem__new_6%(p_label%, p_img%, p_layout%, p_altText%, p_basicColor%, p_rtsInterface%)
    Local this%
    TechnologyRTSInterfaceImageItem__clinit()
    this = jnew(jcid_TechnologyRTSInterfaceImageItem, jsize_TechnologyRTSInterfaceImageItem)
    TechnologyRTSInterfaceImageItem__init_6(this, p_label, p_img, p_layout, p_altText, p_basicColor, p_rtsInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function TechnologyRTSInterfaceImageItem__m_updateMeasurement_1__pO%(this%, p_graphics%)
    Local l_graphics%, l_font%, l_fontHeight%, l_imageHeight%, l_image%
    l_graphics = p_graphics
    l_font = jm_getFont_0(l_graphics)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_fontHeight = jm_getHeight_0(l_font)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_imageHeight = 0
    l_image = jm_getImage_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_image <> NullImage__sget_NULL_IMAGE()) Then
        l_imageHeight = jm_getHeight_0(l_image)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    TechnologyRTSInterfaceImageItem__uset_adjustedCostLabelY(this, (((0 - TechnologyRTSInterfaceImageItem__uget_yOffset(this)) + l_imageHeight) - ((3 * l_fontHeight))))
    TechnologyRTSInterfaceImageItem__uset_adjustedCostY(this, (((0 - TechnologyRTSInterfaceImageItem__uget_yOffset(this)) + l_imageHeight) - ((2 * l_fontHeight))))
    TechnologyRTSInterfaceImageItem__uset_adjustedCostX(this, (2 + ((jm_length_0(TechnologyRTSInterfaceImageItem__uget_DOLLAR(this)) * ((l_fontHeight - 1))))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    TechnologyRTSInterfaceImageItem__uset_adjustedLevelY(this, (((0 - TechnologyRTSInterfaceImageItem__uget_yOffset(this)) + l_imageHeight) - l_fontHeight))
    TechnologyRTSInterfaceImageItem__uset_adjustedLevelX(this, (2 + ((jm_length_0(TechnologyRTSInterfaceImageItem__uget_LEVEL(this)) * ((l_fontHeight - 1))))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    TechnologyRTSInterfaceImageItem__uset_myFontProcessor(this, MyFontProcessor__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function TechnologyRTSInterfaceImageItem__m_getRtsInterface_0%(this%)
    Return TechnologyRTSInterfaceImageItem__uget_rtsInterface(this)
    Return 0
    Return 0
End Function
Function TechnologyRTSInterfaceImageItem__m_update_0%(this%)
    TechnologyRTSInterfaceImageItem__uset_costString(this, jm_getCharArray_1__hI(TechnologyRTSInterfaceImageItem__uget_primitiveLongUtil(this), jm_getUpgradeCost_0(jm_getRtsInterface_0(this))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    TechnologyRTSInterfaceImageItem__uset_levelString(this, jm_getCharArray_1__hI(TechnologyRTSInterfaceImageItem__uget_primitiveLongUtil(this), jm_getLevel_0(jm_getRtsInterface_0(this))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function TechnologyRTSInterfaceImageItem__m_paintXY_3__pOII%(this%, p_graphics%, p_x%, p_y%)
    Local l_graphics%, l_x%, l_y%, l_xa%
    l_graphics = p_graphics
    l_x = p_x
    l_y = p_y
    jm_process_1__hO__xGraphics(TechnologyRTSInterfaceImageItem__uget_myFontProcessor(this), l_graphics)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ABCustomImageItem__m_paintXY_3__hOII__xGraphics_int_int(this, l_graphics, l_x, l_y)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_xa = (l_x + 2)
    jm_drawString_4__hSIII(l_graphics, TechnologyRTSInterfaceImageItem__uget_COST(this), l_xa, (l_y + TechnologyRTSInterfaceImageItem__uget_adjustedCostLabelY(this)), 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_drawString_4__hSIII(l_graphics, TechnologyRTSInterfaceImageItem__uget_DOLLAR(this), l_xa, (l_y + TechnologyRTSInterfaceImageItem__uget_adjustedCostY(this)), 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_drawChars_6__hAIIIII(l_graphics, TechnologyRTSInterfaceImageItem__uget_costString(this), 0, TechnologyRTSInterfaceImageItem__uget_costLength(this), (l_x + TechnologyRTSInterfaceImageItem__uget_adjustedCostX(this)), (l_y + TechnologyRTSInterfaceImageItem__uget_adjustedCostY(this)), 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_drawString_4__hSIII(l_graphics, TechnologyRTSInterfaceImageItem__uget_LEVEL(this), l_xa, (l_y + TechnologyRTSInterfaceImageItem__uget_adjustedLevelY(this)), 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_drawChars_6__hAIIIII(l_graphics, TechnologyRTSInterfaceImageItem__uget_levelString(this), 0, TechnologyRTSInterfaceImageItem__uget_levelLength(this), (l_x + TechnologyRTSInterfaceImageItem__uget_adjustedLevelX(this)), (l_y + TechnologyRTSInterfaceImageItem__uget_adjustedLevelY(this)), 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_20b4f77bd00b4f63 "Cost"
; jstr jls_a0db49ba470c1c9a "Level"
; jstr jls_c3e97dd6e97fb512 "$"

