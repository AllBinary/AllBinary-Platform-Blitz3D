; jpackage org.allbinary.game.layer.geographic.map
; jclass ImageMiniMapLayer extends MiniMapLayer
; jfield ImageMiniMapLayer image anchor
Global ImageMiniMapLayer__sinit% = 0
Function ImageMiniMapLayer__clinit%()
    If (ImageMiniMapLayer__sinit <> 0) Then
        Return 0
    EndIf
    ImageMiniMapLayer__sinit = 1
    MiniMapLayer__clinit()
    Return 0
    Return 0
End Function
Function ImageMiniMapLayer__initFields%(this%)
    ImageMiniMapLayer__uset_image(this, NullImage__sget_NULL_IMAGE())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageMiniMapLayer__uset_anchor(this, Anchor__sget_TOP_LEFT())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ImageMiniMapLayer__init_2%(this%, p_geographicMapInterface%, p_viewPosition%)
    Local l_geographicMapInterface%, l_viewPosition%
    l_geographicMapInterface = p_geographicMapInterface
    l_viewPosition = p_viewPosition
    MiniMapLayer__init_2(this, l_geographicMapInterface, l_viewPosition)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageMiniMapLayer__initFields(this)
    Return 0
    Return 0
End Function
Function ImageMiniMapLayer__new_2%(p_geographicMapInterface%, p_viewPosition%)
    Local this%
    ImageMiniMapLayer__clinit()
    this = jnew(jcid_ImageMiniMapLayer, jsize_ImageMiniMapLayer)
    ImageMiniMapLayer__init_2(this, p_geographicMapInterface, p_viewPosition)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ImageMiniMapLayer__m_init_0%(this%)
    Local l_aWidth%, l_aHeight%
    l_aWidth = jm_getWidth_0(ImageMiniMapLayer__uget_allBinaryTiledLayer(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_aHeight = jm_getHeight_0(ImageMiniMapLayer__uget_allBinaryTiledLayer(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageMiniMapLayer__uset_image(this, PaintableToImageUtil__s_getImage_3__hUII(ImageMiniMapLayer__uget_allBinaryTiledLayer(this), l_aWidth, l_aHeight))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ImageMiniMapLayer__m_paint_1__pO%(this%, p_graphics%)
    Local l_graphics%
    l_graphics = p_graphics
    jm_drawImage_4__hOUUI(l_graphics, ImageMiniMapLayer__uget_image(this), ImageMiniMapLayer__uget_x(this), ImageMiniMapLayer__uget_y(this), ImageMiniMapLayer__uget_anchor(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_paintDots_1__hO__xGraphics(this, l_graphics)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

