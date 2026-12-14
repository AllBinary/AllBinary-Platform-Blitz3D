; jpackage org.allbinary.game.layer
; jclass UpgradableRTSLayerHudPaintable extends SelectionHudPaintable
; jfield UpgradableRTSLayerHudPaintable PERCENT rtsLayer costY costY1 percentCompleteX2 rtsLayerCompositePaintableLateInit charHeight charWidth percentComplete percentCompleteX percentCompleteArray currentTotalDigits
Global UpgradableRTSLayerHudPaintable__sinit% = 0
Global UpgradableRTSLayerHudPaintable__sv_instance% = 0
Function UpgradableRTSLayerHudPaintable__sget_instance%()
    UpgradableRTSLayerHudPaintable__clinit()
    Return UpgradableRTSLayerHudPaintable__sv_instance
    Return 0
End Function
Function UpgradableRTSLayerHudPaintable__sset_instance%(v%)
    UpgradableRTSLayerHudPaintable__clinit()
    UpgradableRTSLayerHudPaintable__sv_instance = v
    Return v
    Return 0
End Function
Function UpgradableRTSLayerHudPaintable__clinit%()
    If (UpgradableRTSLayerHudPaintable__sinit <> 0) Then
        Return 0
    EndIf
    UpgradableRTSLayerHudPaintable__sinit = 1
    SelectionHudPaintable__clinit()
    UpgradableRTSLayerHudPaintable__sv_instance = UpgradableRTSLayerHudPaintable__new_0()
    Return 0
    Return 0
End Function
Function UpgradableRTSLayerHudPaintable__initFields%(this%)
    UpgradableRTSLayerHudPaintable__uset_PERCENT(this, jr_str(jls_0bcef9c45bd8a48e))
    If (jexc <> 0) Then
        Return 0
    EndIf
    UpgradableRTSLayerHudPaintable__uset_rtsLayer(this, CollidableDestroyableDamageableLayer__s_getNullInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    UpgradableRTSLayerHudPaintable__uset_percentCompleteArray(this, jm_getZeroCharArray_0(CharArrayFactory__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function UpgradableRTSLayerHudPaintable__s_getInstance_0%()
    UpgradableRTSLayerHudPaintable__clinit()
    Return UpgradableRTSLayerHudPaintable__sget_instance()
    Return 0
    Return 0
End Function
Function UpgradableRTSLayerHudPaintable__init_0%(this%)
    SelectionHudPaintable__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    UpgradableRTSLayerHudPaintable__initFields(this)
    Return 0
    Return 0
End Function
Function UpgradableRTSLayerHudPaintable__new_0%()
    Local this%
    UpgradableRTSLayerHudPaintable__clinit()
    this = jnew(jcid_UpgradableRTSLayerHudPaintable, jsize_UpgradableRTSLayerHudPaintable)
    UpgradableRTSLayerHudPaintable__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function UpgradableRTSLayerHudPaintable__m_updateMeasurement_1__pO%(this%, p_graphics%)
    Local l_graphics%, l_font%
    l_graphics = p_graphics
    SelectionHudPaintable__m_updateMeasurement_1__hO__xGraphics(this, l_graphics)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_font = jm_getFont_0(l_graphics)
    If (jexc <> 0) Then
        Return 0
    EndIf
    UpgradableRTSLayerHudPaintable__uset_charHeight(this, jm_getHeight_0(l_font))
    If (jexc <> 0) Then
        Return 0
    EndIf
    UpgradableRTSLayerHudPaintable__uset_charWidth(this, MyFontProcessor__s_defaultCharWidth_1__hO__xFont(l_font))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function UpgradableRTSLayerHudPaintable__m_update_0%(this%)
    Local l_commonButtons%, l_displayInfoSingleton%
    SelectionHudPaintable__m_update_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_commonButtons = CommonButtons__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    UpgradableRTSLayerHudPaintable__uset_costY(this, ((UpgradableRTSLayerHudPaintable__uget_y(this) + jgetf_STANDARD_BUTTON_SIZE(l_commonButtons))))
    UpgradableRTSLayerHudPaintable__uset_costY1(this, (((UpgradableRTSLayerHudPaintable__uget_y(this) + jgetf_STANDARD_BUTTON_SIZE(l_commonButtons)) - UpgradableRTSLayerHudPaintable__uget_charHeight(this))))
    UpgradableRTSLayerHudPaintable__uset_percentCompleteX2(this, ((UpgradableRTSLayerHudPaintable__uget_imageX(this) + jgetf_STANDARD_BUTTON_SIZE(l_commonButtons)) - UpgradableRTSLayerHudPaintable__uget_charWidth(this)))
    l_displayInfoSingleton = DisplayInfoSingleton__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_getLastWidth_0(l_displayInfoSingleton) > 320) Then
        UpgradableRTSLayerHudPaintable__uset_rtsLayerCompositePaintableLateInit(this, UpgradableWideRTSLayerPaintable__new_1(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
    Else
        UpgradableRTSLayerHudPaintable__uset_rtsLayerCompositePaintableLateInit(this, RTSLayerCompositePaintable__new_1(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function UpgradableRTSLayerHudPaintable__m_updateSelectionInfo_0%(this%)
    Local l_rtsLayer%
    l_rtsLayer = jm_getRtsLayer_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_update_1__hO__xRTSLayer(UpgradableRTSLayerHudPaintable__uget_rtsLayerCompositePaintableLateInit(this), l_rtsLayer)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setAnimationInterface_1__hU(this, jm_getVerticleBuildAnimationInterface_0(l_rtsLayer))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setName_1__hS(this, jm_getName_0(l_rtsLayer))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function UpgradableRTSLayerHudPaintable__m_updateInfo_0%(this%)
    Local l_rtsLayer%
    l_rtsLayer = jm_getRtsLayer_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    UpgradableRTSLayerHudPaintable__uset_percentComplete(this, jm_getPercentComplete_0(l_rtsLayer))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (UpgradableRTSLayerHudPaintable__uget_percentComplete(this) < 10) Then
        UpgradableRTSLayerHudPaintable__uset_percentCompleteX(this, 32)
    ElseIf (UpgradableRTSLayerHudPaintable__uget_percentComplete(this) < 100) Then
        UpgradableRTSLayerHudPaintable__uset_percentCompleteX(this, 24)
    Else
        UpgradableRTSLayerHudPaintable__uset_percentCompleteX(this, 16)
    EndIf
    UpgradableRTSLayerHudPaintable__uset_percentCompleteArray(this, jm_getCharArray_1__hI(jm_getPrimitiveLongUtil_0(this), UpgradableRTSLayerHudPaintable__uget_percentComplete(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    UpgradableRTSLayerHudPaintable__uset_currentTotalDigits(this, jm_getCurrentTotalDigits_0(jm_getPrimitiveLongUtil_0(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function UpgradableRTSLayerHudPaintable__m_paint_1__pO%(this%, p_graphics%)
    Local l_graphics%
    l_graphics = p_graphics
    SelectionHudPaintable__m_paint_1__hO__xGraphics(this, l_graphics)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_paint_1__hO__xGraphics(UpgradableRTSLayerHudPaintable__uget_rtsLayerCompositePaintableLateInit(this), l_graphics)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_drawChars_6__hAIIUII(l_graphics, UpgradableRTSLayerHudPaintable__uget_percentCompleteArray(this), 0, UpgradableRTSLayerHudPaintable__uget_currentTotalDigits(this), (UpgradableRTSLayerHudPaintable__uget_imageX(this) + UpgradableRTSLayerHudPaintable__uget_percentCompleteX(this)), UpgradableRTSLayerHudPaintable__uget_costY(this), 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_drawString_4__hSIII(l_graphics, UpgradableRTSLayerHudPaintable__uget_PERCENT(this), UpgradableRTSLayerHudPaintable__uget_percentCompleteX2(this), UpgradableRTSLayerHudPaintable__uget_costY(this), 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_paintXY_3__hOUU(jm_getAnimationInterface_0(this), l_graphics, UpgradableRTSLayerHudPaintable__uget_imageX(this), UpgradableRTSLayerHudPaintable__uget_y(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function UpgradableRTSLayerHudPaintable__m_setRtsLayer_1__pO%(this%, p_rtsLayer%)
    Local l_rtsLayer%
    l_rtsLayer = p_rtsLayer
    UpgradableRTSLayerHudPaintable__uset_rtsLayer(this, l_rtsLayer)
    Return 0
    Return 0
End Function
Function UpgradableRTSLayerHudPaintable__m_getRtsLayer_0%(this%)
    Return UpgradableRTSLayerHudPaintable__uget_rtsLayer(this)
    Return 0
    Return 0
End Function
; jstr jls_0bcef9c45bd8a48e "%"

