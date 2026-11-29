; jpackage org.allbinary.game.layer
; jclass GameLayerUtil extends Object
Global GameLayerUtil__sinit% = 0
Function GameLayerUtil__clinit%()
    If (GameLayerUtil__sinit <> 0) Then
        Return 0
    EndIf
    GameLayerUtil__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function GameLayerUtil__initFields%(this%)
    Return 0
    Return 0
End Function
Function GameLayerUtil__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameLayerUtil__initFields(this)
    Return 0
    Return 0
End Function
Function GameLayerUtil__new_0%()
    Local this%
    GameLayerUtil__clinit()
    this = jnew(jcid_GameLayerUtil, jsize_GameLayerUtil)
    GameLayerUtil__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function GameLayerUtil__s_isOnScreen_1__pO%(p_layer%)
    Local l_layer%, l_displayInfo%, l_viewPosition%
    GameLayerUtil__clinit()
    l_layer = p_layer
    l_displayInfo = DisplayInfoSingleton__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_viewPosition = jm_getViewPosition_0(l_layer)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return GameLayerUtil__s_isInside_8__hIIIIIIII(jm_getX_0(l_viewPosition), jm_getY_0(l_viewPosition), jm_getX2_0(l_viewPosition), jm_getY2_0(l_viewPosition), 0, 0, jm_getLastWidth_0(l_displayInfo), jm_getLastHeight_0(l_displayInfo))
    Return 0
    Return 0
End Function
Function GameLayerUtil__s_isInside_8__pIIIIIIII%(p_rectX1%, p_rectY1%, p_rectX2%, p_rectY2%, p_rect2X1%, p_rect2Y1%, p_rect2X2%, p_rect2Y2%)
    Local l_rectX1%, l_rectY1%, l_rectX2%, l_rectY2%, l_rect2X1%, l_rect2Y1%, l_rect2X2%, l_rect2Y2%
    GameLayerUtil__clinit()
    l_rectX1 = p_rectX1
    l_rectY1 = p_rectY1
    l_rectX2 = p_rectX2
    l_rectY2 = p_rectY2
    l_rect2X1 = p_rect2X1
    l_rect2Y1 = p_rect2Y1
    l_rect2X2 = p_rect2X2
    l_rect2Y2 = p_rect2Y2
    If ((((l_rectX1 > l_rect2X1) And (l_rectX2 < l_rect2X2)) And (l_rectY1 > l_rect2Y1)) And (l_rectY2 < l_rect2Y2)) Then
        Return 1
    Else
        Return 0
    EndIf
    Return 0
    Return 0
End Function

