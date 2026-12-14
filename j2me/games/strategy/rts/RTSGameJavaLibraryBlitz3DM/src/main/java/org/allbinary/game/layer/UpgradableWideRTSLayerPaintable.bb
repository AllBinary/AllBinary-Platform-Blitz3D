; jpackage org.allbinary.game.layer
; jclass UpgradableWideRTSLayerPaintable extends RTSLayerCompositePaintable
; jfield UpgradableWideRTSLayerPaintable cost
Global UpgradableWideRTSLayerPaintable__sinit% = 0
Function UpgradableWideRTSLayerPaintable__clinit%()
    If (UpgradableWideRTSLayerPaintable__sinit <> 0) Then
        Return 0
    EndIf
    UpgradableWideRTSLayerPaintable__sinit = 1
    RTSLayerCompositePaintable__clinit()
    Return 0
    Return 0
End Function
Function UpgradableWideRTSLayerPaintable__initFields%(this%)
    UpgradableWideRTSLayerPaintable__uset_cost(this, jgetf_EMPTY_STRING(StringUtil__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function UpgradableWideRTSLayerPaintable__init_1%(this%, p_upgradableRTSLayerHudPaintable%)
    Local l_upgradableRTSLayerHudPaintable%
    l_upgradableRTSLayerHudPaintable = p_upgradableRTSLayerHudPaintable
    RTSLayerCompositePaintable__init_1(this, l_upgradableRTSLayerHudPaintable)
    If (jexc <> 0) Then
        Return 0
    EndIf
    UpgradableWideRTSLayerPaintable__initFields(this)
    Return 0
    Return 0
End Function
Function UpgradableWideRTSLayerPaintable__new_1%(p_upgradableRTSLayerHudPaintable%)
    Local this%
    UpgradableWideRTSLayerPaintable__clinit()
    this = jnew(jcid_UpgradableWideRTSLayerPaintable, jsize_UpgradableWideRTSLayerPaintable)
    UpgradableWideRTSLayerPaintable__init_1(this, p_upgradableRTSLayerHudPaintable)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function UpgradableWideRTSLayerPaintable__m_update_1__pO%(this%, p_rtsLayer%)
    Local l_rtsLayer%
    l_rtsLayer = p_rtsLayer
    RTSLayerCompositePaintable__m_update_1__hO__xRTSLayer(this, l_rtsLayer)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setCost_1__hS(this, jm_toString_0(jm_append_1__hU(jm_append_1__hS(jm_append_1__hU(StringMaker__new_0(), jm_getUpgradeCost_0(this)), jgetf_SPACE(CommonSeps__s_getInstance_0())), jm_getDownGradeCost_0(this))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function UpgradableWideRTSLayerPaintable__m_paint_1__pO%(this%, p_graphics%)
    Local l_graphics%
    l_graphics = p_graphics
    jm_drawString_4__hOIII(l_graphics, jm_getCost_0(this), jgetf_textX(UpgradableWideRTSLayerPaintable__uget_upgradableRTSLayerHudPaintable(this)), jgetf_costY(UpgradableWideRTSLayerPaintable__uget_upgradableRTSLayerHudPaintable(this)), 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function UpgradableWideRTSLayerPaintable__m_setCost_1__pS%(this%, p_cost%)
    Local l_cost%
    l_cost = p_cost
    UpgradableWideRTSLayerPaintable__uset_cost(this, l_cost)
    Return 0
    Return 0
End Function
Function UpgradableWideRTSLayerPaintable__m_getCost_0%(this%)
    Return UpgradableWideRTSLayerPaintable__uget_cost(this)
    Return 0
    Return 0
End Function

