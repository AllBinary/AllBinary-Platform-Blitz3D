; jpackage org.allbinary.game.layer
; jclass TiledLayerUtil extends Object
Global TiledLayerUtil__sinit% = 0
Global TiledLayerUtil__sv_instance% = 0
Function TiledLayerUtil__sget_instance%()
    TiledLayerUtil__clinit()
    Return TiledLayerUtil__sv_instance
    Return 0
End Function
Function TiledLayerUtil__sset_instance%(v%)
    TiledLayerUtil__clinit()
    TiledLayerUtil__sv_instance = v
    Return v
    Return 0
End Function
Function TiledLayerUtil__clinit%()
    If (TiledLayerUtil__sinit <> 0) Then
        Return 0
    EndIf
    TiledLayerUtil__sinit = 1
    Object__clinit()
    TiledLayerUtil__sv_instance = TiledLayerUtil__new_0()
    Return 0
    Return 0
End Function
Function TiledLayerUtil__initFields%(this%)
    Return 0
    Return 0
End Function
Function TiledLayerUtil__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return TiledLayerUtil__initFields(this)
    Return 0
End Function
Function TiledLayerUtil__new_0%()
    Local this%
    TiledLayerUtil__clinit()
    this = jnew(jcid_TiledLayerUtil, jsize_TiledLayerUtil)
    TiledLayerUtil__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function TiledLayerUtil__s_getInstance_0%()
    TiledLayerUtil__clinit()
    Return TiledLayerUtil__sget_instance()
    Return 0
    Return 0
End Function
Function TiledLayerUtil__m_keepOnBorderdMapX_4__pOIII%(this%, p_terrainTiledLayer%, p_x%, p_width%, p_mapBorderBufferWidth%)
    Local l_terrainTiledLayer%, l_x%, l_width%, l_mapBorderBufferWidth%, l_newX%, l_maxRight%
    l_terrainTiledLayer = p_terrainTiledLayer
    l_x = p_x
    l_width = p_width
    l_mapBorderBufferWidth = p_mapBorderBufferWidth
    l_newX = l_x
    l_maxRight = ((jm_getWidth_0(l_terrainTiledLayer) - l_width) - l_mapBorderBufferWidth)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If ((l_x + l_width) > l_maxRight) Then
        l_newX = l_maxRight
    EndIf
    If (l_x < l_mapBorderBufferWidth) Then
        l_newX = l_mapBorderBufferWidth
    EndIf
    Return l_newX
    Return 0
    Return 0
End Function
Function TiledLayerUtil__m_keepOnBorderdMapY_4__pOIII%(this%, p_terrainTiledLayer%, p_y%, p_height%, p_mapBorderBufferHeight%)
    Local l_terrainTiledLayer%, l_y%, l_height%, l_mapBorderBufferHeight%, l_newY%, l_maxBottom%
    l_terrainTiledLayer = p_terrainTiledLayer
    l_y = p_y
    l_height = p_height
    l_mapBorderBufferHeight = p_mapBorderBufferHeight
    l_newY = l_y
    l_maxBottom = ((jm_getHeight_0(l_terrainTiledLayer) - l_height) - l_mapBorderBufferHeight)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If ((l_y + l_height) > l_maxBottom) Then
        l_newY = l_maxBottom
    EndIf
    If (l_y < l_mapBorderBufferHeight) Then
        l_newY = l_mapBorderBufferHeight
    EndIf
    Return l_newY
    Return 0
    Return 0
End Function
Function TiledLayerUtil__m_keepOnMapX_3__pOII%(this%, p_terrainTiledLayer%, p_x%, p_width%)
    Local l_terrainTiledLayer%, l_x%, l_width%, l_newX%, l_maxRight%
    l_terrainTiledLayer = p_terrainTiledLayer
    l_x = p_x
    l_width = p_width
    l_newX = l_x
    l_maxRight = (jm_getWidth_0(l_terrainTiledLayer) - l_width)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_x >= l_maxRight) Then
        l_newX = l_maxRight
    EndIf
    If (l_x < 0) Then
        l_newX = 0
    EndIf
    Return l_newX
    Return 0
    Return 0
End Function
Function TiledLayerUtil__m_keepOnMapY_3__pOII%(this%, p_terrainTiledLayer%, p_y%, p_height%)
    Local l_terrainTiledLayer%, l_y%, l_height%, l_newY%, l_maxBottom%
    l_terrainTiledLayer = p_terrainTiledLayer
    l_y = p_y
    l_height = p_height
    l_newY = l_y
    l_maxBottom = (jm_getHeight_0(l_terrainTiledLayer) - l_height)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_y >= l_maxBottom) Then
        l_newY = l_maxBottom
    EndIf
    If (l_y < 0) Then
        l_newY = 0
    EndIf
    Return l_newY
    Return 0
    Return 0
End Function

