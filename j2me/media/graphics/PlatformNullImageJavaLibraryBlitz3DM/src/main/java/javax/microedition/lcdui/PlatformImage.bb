; jpackage javax.microedition.lcdui
; jclass PlatformImage extends Object
Global PlatformImage__sinit% = 0
Function PlatformImage__clinit%()
    If (PlatformImage__sinit <> 0) Then
        Return 0
    EndIf
    PlatformImage__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function PlatformImage__initFields%(this%)
    Return 0
    Return 0
End Function
Function PlatformImage__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return PlatformImage__initFields(this)
    Return 0
End Function
Function PlatformImage__new_0%()
    Local this%
    PlatformImage__clinit()
    this = jnew(jcid_PlatformImage, jsize_PlatformImage)
    PlatformImage__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function PlatformImage__m_getImage_1__pO%(this%, p_graphicsSurface2%)
    Local l_graphicsSurface2%
    l_graphicsSurface2 = p_graphicsSurface2
    Return NullImage__sget_NULL_IMAGE()
    Return 0
    Return 0
End Function
Function PlatformImage__m_getSurfaceWidth_2__pOI%(this%, p_graphicsSurface2%, p_width%)
    Local l_graphicsSurface2%, l_width%
    l_graphicsSurface2 = p_graphicsSurface2
    l_width = p_width
    Return l_width
    Return 0
    Return 0
End Function
Function PlatformImage__m_getSurfaceHeight_2__pOI%(this%, p_graphicsSurface2%, p_height%)
    Local l_graphicsSurface2%, l_height%
    l_graphicsSurface2 = p_graphicsSurface2
    l_height = p_height
    Return l_height
    Return 0
    Return 0
End Function
Function PlatformImage__m_getWidth_2__pOI%(this%, p_image%, p_width%)
    Local l_image%, l_width%
    l_image = p_image
    l_width = p_width
    Return l_width
    Return 0
    Return 0
End Function
Function PlatformImage__m_getHeight_2__pOI%(this%, p_image%, p_height%)
    Local l_image%, l_height%
    l_image = p_image
    l_height = p_height
    Return l_height
    Return 0
    Return 0
End Function
Function PlatformImage__m_getGraphics_4__pOIIO%(this%, p_graphicsSurface%, p_width%, p_height%, p_image%)
    Local l_graphicsSurface%, l_width%, l_height%, l_image%
    l_graphicsSurface = p_graphicsSurface
    l_width = p_width
    l_height = p_height
    l_image = p_image
    jthrow(RuntimeException__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function PlatformImage__m_drawImage_6__pOIIIOO%(this%, p_image%, p_x%, p_y%, p_anchor%, p_g2%, p_g%)
    Local l_image%, l_x%, l_y%, l_anchor%, l_g2%, l_g%
    l_image = p_image
    l_x = p_x
    l_y = p_y
    l_anchor = p_anchor
    l_g2 = p_g2
    l_g = p_g
    Return 0
    Return 0
End Function
Function PlatformImage__m_drawRegion_10__pOIIIIIIIIO%(this%, p_image%, p_x_src%, p_y_src%, p_width%, p_height%, p_transform%, p_x_dst%, p_y_dst%, p_anchor%, p_g%)
    Local l_image%, l_x_src%, l_y_src%, l_width%, l_height%, l_transform%, l_x_dst%, l_y_dst%
    Local l_anchor%, l_g%
    l_image = p_image
    l_x_src = p_x_src
    l_y_src = p_y_src
    l_width = p_width
    l_height = p_height
    l_transform = p_transform
    l_x_dst = p_x_dst
    l_y_dst = p_y_dst
    l_anchor = p_anchor
    l_g = p_g
    Return 0
    Return 0
End Function
Function PlatformImage__m_getRGB_8__pAIIIIIIO%(this%, p_argb%, p_offset%, p_scanlength%, p_x%, p_y%, p_width%, p_height%, p_image%)
    Local l_argb%, l_offset%, l_scanlength%, l_x%, l_y%, l_width%, l_height%, l_image%
    l_argb = p_argb
    l_offset = p_offset
    l_scanlength = p_scanlength
    l_x = p_x
    l_y = p_y
    l_width = p_width
    l_height = p_height
    l_image = p_image
    Return 0
    Return 0
End Function
Function PlatformImage__m_setRGB_8__pAIIIIIIO%(this%, p_argb%, p_offset%, p_scanlength%, p_x%, p_y%, p_width%, p_height%, p_image%)
    Local l_argb%, l_offset%, l_scanlength%, l_x%, l_y%, l_width%, l_height%, l_image%
    l_argb = p_argb
    l_offset = p_offset
    l_scanlength = p_scanlength
    l_x = p_x
    l_y = p_y
    l_width = p_width
    l_height = p_height
    l_image = p_image
    Return 0
    Return 0
End Function
Function PlatformImage__m_getData_1__pO%(this%, p_image%)
    Local l_image%
    l_image = p_image
    Return jgetf_NULL_INT_ARRAY(NullUtil__s_getInstance_0())
    Return 0
    Return 0
End Function

