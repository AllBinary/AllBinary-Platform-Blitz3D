; jpackage org.allbinary.image.opengles
; jclass OpenGLESImage extends Image implements OpenGLSurfaceChangedInterface
; jfield OpenGLESImage commonStrings textureFactory openGLBitmap openGLESImageProperties imageProcessor openGLESImageTranslate
Global OpenGLESImage__sinit% = 0
Global OpenGLESImage__sv_NULL_OPENGL_IMAGE% = 0
Function OpenGLESImage__sget_NULL_OPENGL_IMAGE%()
    OpenGLESImage__clinit()
    Return OpenGLESImage__sv_NULL_OPENGL_IMAGE
    Return 0
End Function
Function OpenGLESImage__sset_NULL_OPENGL_IMAGE%(v%)
    OpenGLESImage__clinit()
    OpenGLESImage__sv_NULL_OPENGL_IMAGE = v
    Return v
    Return 0
End Function
Global OpenGLESImage__sv_texture2dList% = 0
Function OpenGLESImage__sget_texture2dList%()
    OpenGLESImage__clinit()
    Return OpenGLESImage__sv_texture2dList
    Return 0
End Function
Function OpenGLESImage__sset_texture2dList%(v%)
    OpenGLESImage__clinit()
    OpenGLESImage__sv_texture2dList = v
    Return v
    Return 0
End Function
Global OpenGLESImage__sv_TYPE% = 0
Function OpenGLESImage__sget_TYPE%()
    OpenGLESImage__clinit()
    Return OpenGLESImage__sv_TYPE
    Return 0
End Function
Function OpenGLESImage__sset_TYPE%(v%)
    OpenGLESImage__clinit()
    OpenGLESImage__sv_TYPE = v
    Return v
    Return 0
End Function
Function OpenGLESImage__clinit%()
    If (OpenGLESImage__sinit <> 0) Then
        Return 0
    EndIf
    OpenGLESImage__sinit = 1
    Image__clinit()
    OpenGLESImage__sv_NULL_OPENGL_IMAGE = OpenGLESImage__new_3(NullImage__sget_NULL_IMAGE(), PlatformBitmapBaseFactory__sget_NULL_PLATFORM_BITMAP_BASE_FACTORY(), PlatformTextureBaseFactory__sget_NULL_PLATFORM_TEXTURE_BASE_FACTORY())
    OpenGLESImage__sv_texture2dList = BasicArrayListD__new_0()
    OpenGLESImage__sv_TYPE = 4
    Return 0
    Return 0
End Function
Function OpenGLESImage__initFields%(this%)
    OpenGLESImage__uset_commonStrings(this, CommonStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    OpenGLESImage__uset_openGLESImageProperties(this, OpenGLESImageProperties__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    OpenGLESImage__uset_imageProcessor(this, OpenGLESImageProcessor__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    OpenGLESImage__uset_openGLESImageTranslate(this, OpenGLESImageTranslate__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function OpenGLESImage__init_3%(this%, p_image%, p_bitmapFactory%, p_textureFactory%)
    Local l_image%, l_bitmapFactory%, l_textureFactory%
    l_image = p_image
    l_bitmapFactory = p_bitmapFactory
    l_textureFactory = p_textureFactory
    Image__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    OpenGLESImage__initFields(this)
    OpenGLESImage__uset_openGLBitmap(this, jm_createBitmap_1__hO__xImage(l_bitmapFactory, l_image))
    If (jexc <> 0) Then
        Return 0
    EndIf
    OpenGLESImage__uset_textureFactory(this, l_textureFactory)
    Return 0
    Return 0
End Function
Function OpenGLESImage__new_3%(p_image%, p_bitmapFactory%, p_textureFactory%)
    Local this%
    OpenGLESImage__clinit()
    this = jnew(jcid_OpenGLESImage, jsize_OpenGLESImage)
    OpenGLESImage__init_3(this, p_image, p_bitmapFactory, p_textureFactory)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function OpenGLESImage__m_set_1__pO%(this%, p_gl%)
    Local l_gl%
    l_gl = p_gl
    jthrow(Exception__new_1(jgetf_NOT_IMPLEMENTED(OpenGLESImage__uget_commonStrings(this))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function OpenGLESImage__m_initTexture_1__pO%(this%, p_gl%)
    Local l_gl%
    l_gl = p_gl
    Return 0
    Return 0
    Return 0
End Function
Function OpenGLESImage__m_drawRegion_9__pOIDDDDIII%(this%, p_gl%, p_viewHeight%, p_x_src%, p_y_src%, p_width%, p_height%, p_x%, p_y%, p_z%)
    Local l_gl%, l_viewHeight%, l_x_src%, l_y_src%, l_width%, l_height%, l_x%, l_y%, l_z%
    l_gl = p_gl
    l_viewHeight = p_viewHeight
    l_x_src = p_x_src
    l_y_src = p_y_src
    l_width = p_width
    l_height = p_height
    l_x = p_x
    l_y = p_y
    l_z = p_z
    Return 0
    Return 0
End Function
Function OpenGLESImage__m_draw_4__pOIII%(this%, p_gl%, p_x%, p_y%, p_z%)
    Local l_gl%, l_x%, l_y%, l_z%
    l_gl = p_gl
    l_x = p_x
    l_y = p_y
    l_z = p_z
    Return 0
    Return 0
End Function
Function OpenGLESImage__m_getType_0%(this%)
    Return OpenGLESImage__sget_TYPE()
    Return 0
    Return 0
End Function

