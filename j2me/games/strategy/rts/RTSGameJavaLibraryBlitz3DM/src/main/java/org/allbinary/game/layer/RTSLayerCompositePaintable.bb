; jpackage org.allbinary.game.layer
; jclass RTSLayerCompositePaintable extends Paintable
; jfield RTSLayerCompositePaintable upgradeCost downGradeCost UPGRADE DOWNGRADE upgradableRTSLayerHudPaintable
Global RTSLayerCompositePaintable__sinit% = 0
Function RTSLayerCompositePaintable__clinit%()
    If (RTSLayerCompositePaintable__sinit <> 0) Then
        Return 0
    EndIf
    RTSLayerCompositePaintable__sinit = 1
    Paintable__clinit()
    Return 0
    Return 0
End Function
Function RTSLayerCompositePaintable__initFields%(this%)
    RTSLayerCompositePaintable__uset_upgradeCost(this, jgetf_EMPTY_STRING(StringUtil__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    RTSLayerCompositePaintable__uset_downGradeCost(this, jgetf_EMPTY_STRING(StringUtil__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    RTSLayerCompositePaintable__uset_UPGRADE(this, jr_str(jls_543a5e7b8058800d))
    If (jexc <> 0) Then
        Return 0
    EndIf
    RTSLayerCompositePaintable__uset_DOWNGRADE(this, jr_str(jls_cc4a60f55979e525))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function RTSLayerCompositePaintable__init_1%(this%, p_upgradableRTSLayerHudPaintable%)
    Local l_upgradableRTSLayerHudPaintable%
    l_upgradableRTSLayerHudPaintable = p_upgradableRTSLayerHudPaintable
    Paintable__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    RTSLayerCompositePaintable__initFields(this)
    RTSLayerCompositePaintable__uset_upgradableRTSLayerHudPaintable(this, l_upgradableRTSLayerHudPaintable)
    Return 0
    Return 0
End Function
Function RTSLayerCompositePaintable__new_1%(p_upgradableRTSLayerHudPaintable%)
    Local this%
    RTSLayerCompositePaintable__clinit()
    this = jnew(jcid_RTSLayerCompositePaintable, jsize_RTSLayerCompositePaintable)
    RTSLayerCompositePaintable__init_1(this, p_upgradableRTSLayerHudPaintable)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function RTSLayerCompositePaintable__m_update_1__pO%(this%, p_rtsLayer%)
    Local l_rtsLayer%
    l_rtsLayer = p_rtsLayer
    If (jm_isUpgradeable_0(l_rtsLayer) <> 0) Then
        jm_setUpgradeCost_1__hS(this, jm_toString_0(jm_appendint_1__hU(jm_append_1__hS(StringMaker__new_0(), RTSLayerCompositePaintable__uget_UPGRADE(this)), jm_getUpgradeCost_0(l_rtsLayer))))
        If (jexc <> 0) Then
            Return 0
        EndIf
    Else
        jm_setUpgradeCost_1__hS(this, jgetf_EMPTY_STRING(StringUtil__s_getInstance_0()))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    If (jm_isDowngradeable_0(l_rtsLayer) <> 0) Then
        jm_setDownGradeCost_1__hS(this, jm_toString_0(jm_appendint_1__hI(jm_append_1__hS(StringMaker__new_0(), RTSLayerCompositePaintable__uget_DOWNGRADE(this)), jm_getDowngradeCost_0(l_rtsLayer))))
        If (jexc <> 0) Then
            Return 0
        EndIf
    Else
        jm_setDownGradeCost_1__hS(this, jgetf_EMPTY_STRING(StringUtil__s_getInstance_0()))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function RTSLayerCompositePaintable__m_paint_1__pO%(this%, p_graphics%)
    Local l_graphics%
    l_graphics = p_graphics
    jm_drawString_4__hOIII(l_graphics, jm_getDownGradeCost_0(this), jgetf_textX(RTSLayerCompositePaintable__uget_upgradableRTSLayerHudPaintable(this)), jgetf_costY1(RTSLayerCompositePaintable__uget_upgradableRTSLayerHudPaintable(this)), 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_drawString_4__hOIII(l_graphics, jm_getUpgradeCost_0(this), jgetf_textX(RTSLayerCompositePaintable__uget_upgradableRTSLayerHudPaintable(this)), jgetf_costY(RTSLayerCompositePaintable__uget_upgradableRTSLayerHudPaintable(this)), 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function RTSLayerCompositePaintable__m_setUpgradeCost_1__pS%(this%, p_upgradeCost%)
    Local l_upgradeCost%
    l_upgradeCost = p_upgradeCost
    RTSLayerCompositePaintable__uset_upgradeCost(this, l_upgradeCost)
    Return 0
    Return 0
End Function
Function RTSLayerCompositePaintable__m_getUpgradeCost_0%(this%)
    Return RTSLayerCompositePaintable__uget_upgradeCost(this)
    Return 0
    Return 0
End Function
Function RTSLayerCompositePaintable__m_setDownGradeCost_1__pS%(this%, p_downGradeCost%)
    Local l_downGradeCost%
    l_downGradeCost = p_downGradeCost
    RTSLayerCompositePaintable__uset_downGradeCost(this, l_downGradeCost)
    Return 0
    Return 0
End Function
Function RTSLayerCompositePaintable__m_getDownGradeCost_0%(this%)
    Return RTSLayerCompositePaintable__uget_downGradeCost(this)
    Return 0
    Return 0
End Function
; jstr jls_543a5e7b8058800d "Up: $"
; jstr jls_cc4a60f55979e525 "Down: $-"

