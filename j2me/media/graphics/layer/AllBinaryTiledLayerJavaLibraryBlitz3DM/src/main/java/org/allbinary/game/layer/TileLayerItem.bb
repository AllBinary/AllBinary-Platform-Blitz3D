; jpackage org.allbinary.game.layer
; jclass TileLayerItem extends ABCustomItem implements ABCustomItemInterface
; jfield TileLayerItem tiledLayer
Global TileLayerItem__sinit% = 0
Function TileLayerItem__clinit%()
    If (TileLayerItem__sinit <> 0) Then
        Return 0
    EndIf
    TileLayerItem__sinit = 1
    ABCustomItem__clinit()
    Return 0
    Return 0
End Function
Function TileLayerItem__initFields%(this%)
    Return 0
    Return 0
End Function
Function TileLayerItem__init_6%(this%, p_label%, p_tiledLayer%, p_layout%, p_altText%, p_backgroundBasicColor%, p_foregroundBasicColor%)
    Local l_label%, l_tiledLayer%, l_layout%, l_altText%, l_backgroundBasicColor%, l_foregroundBasicColor%
    l_label = p_label
    l_tiledLayer = p_tiledLayer
    l_layout = p_layout
    l_altText = p_altText
    l_backgroundBasicColor = p_backgroundBasicColor
    l_foregroundBasicColor = p_foregroundBasicColor
    ABCustomItem__init_3(this, l_label, l_backgroundBasicColor, l_foregroundBasicColor)
    If (jexc <> 0) Then
        Return 0
    EndIf
    TileLayerItem__initFields(this)
    TileLayerItem__uset_tiledLayer(this, l_tiledLayer)
    Return 0
    Return 0
End Function
Function TileLayerItem__new_6%(p_label%, p_tiledLayer%, p_layout%, p_altText%, p_backgroundBasicColor%, p_foregroundBasicColor%)
    Local this%
    TileLayerItem__clinit()
    this = jnew(jcid_TileLayerItem, jsize_TileLayerItem)
    TileLayerItem__init_6(this, p_label, p_tiledLayer, p_layout, p_altText, p_backgroundBasicColor, p_foregroundBasicColor)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function TileLayerItem__m_setOwner_1__pO%(this%, p_owner%)
    Local l_owner%
    l_owner = p_owner
    Return 0
    Return 0
End Function
Function TileLayerItem__m_getMinimumWidth_0%(this%)
    Return jm_getWidth_0(TileLayerItem__uget_tiledLayer(this))
    Return 0
    Return 0
End Function
Function TileLayerItem__m_getMinimumHeight_0%(this%)
    Return jm_getHeight_0(TileLayerItem__uget_tiledLayer(this))
    Return 0
    Return 0
End Function
Function TileLayerItem__m_getMinContentHeight_0%(this%)
    Return jm_getHeight_0(TileLayerItem__uget_tiledLayer(this))
    Return 0
    Return 0
End Function
Function TileLayerItem__m_getMinContentWidth_0%(this%)
    Return jm_getWidth_0(TileLayerItem__uget_tiledLayer(this))
    Return 0
    Return 0
End Function
Function TileLayerItem__m_getPrefContentHeight_1__pI%(this%, p_width%)
    Local l_width%
    l_width = p_width
    Return jm_getHeight_0(TileLayerItem__uget_tiledLayer(this))
    Return 0
    Return 0
End Function
Function TileLayerItem__m_getPrefContentWidth_1__pI%(this%, p_height%)
    Local l_height%
    l_height = p_height
    Return jm_getWidth_0(TileLayerItem__uget_tiledLayer(this))
    Return 0
    Return 0
End Function
Function TileLayerItem__m_paintXY_3__pOII%(this%, p_graphics%, p_x%, p_y%)
    Local l_graphics%, l_x%, l_y%
    l_graphics = p_graphics
    l_x = p_x
    l_y = p_y
    jm_setPosition_3__hIII(TileLayerItem__uget_tiledLayer(this), l_x, l_y, jm_getZP_0(TileLayerItem__uget_tiledLayer(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_paint_1__hO__xGraphics(TileLayerItem__uget_tiledLayer(this), l_graphics)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function TileLayerItem__m_paintUnselected_3__pOII%(this%, p_graphics%, p_x%, p_y%)
    Local l_graphics%, l_x%, l_y%
    l_graphics = p_graphics
    l_x = p_x
    l_y = p_y
    Return 0
    Return 0
End Function
Function TileLayerItem__m_getLabel_0%(this%)
    Return ABCustomItem__m_getLabel_0(this)
    Return 0
    Return 0
End Function

