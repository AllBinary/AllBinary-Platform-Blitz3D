; jpackage org.allbinary.image.opengles
; jclass OpenGLESGL10Image extends OpenGLESImage
; jfield OpenGLESGL10Image textureVertexFloatBuffer realOpenGLESImageDraw openGLESImageDraw
Global OpenGLESGL10Image__sinit% = 0
Function OpenGLESGL10Image__clinit%()
    If (OpenGLESGL10Image__sinit <> 0) Then
        Return 0
    EndIf
    OpenGLESGL10Image__sinit = 1
    OpenGLESImage__clinit()
    Return 0
    Return 0
End Function
Function OpenGLESGL10Image__initFields%(this%)
    OpenGLESGL10Image__uset_textureVertexFloatBuffer(this, jm_asFloatBuffer_0(jm_order_1__hU(ByteBuffer__s_allocateDirect_1__hI(((4 * 4) * 2)), ByteOrder__s_nativeOrder_0())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    OpenGLESGL10Image__uset_realOpenGLESImageDraw(this, OpenGLESGL10Image_1__new_1(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    OpenGLESGL10Image__uset_openGLESImageDraw(this, OpenGLESImageDraw__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function OpenGLESGL10Image__init_3%(this%, p_image%, p_bitmapFactory%, p_textureFactory%)
    Local l_image%, l_bitmapFactory%, l_textureFactory%
    l_image = p_image
    l_bitmapFactory = p_bitmapFactory
    l_textureFactory = p_textureFactory
    OpenGLESImage__init_3(this, l_image, l_bitmapFactory, l_textureFactory)
    If (jexc <> 0) Then
        Return 0
    EndIf
    OpenGLESGL10Image__initFields(this)
    jm_initVertices_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function OpenGLESGL10Image__new_3%(p_image%, p_bitmapFactory%, p_textureFactory%)
    Local this%
    OpenGLESGL10Image__clinit()
    this = jnew(jcid_OpenGLESGL10Image, jsize_OpenGLESGL10Image)
    OpenGLESGL10Image__init_3(this, p_image, p_bitmapFactory, p_textureFactory)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function OpenGLESGL10Image__m_initVertices_0%(this%)
    jm_put_1__hD(OpenGLESGL10Image__uget_textureVertexFloatBuffer(this), 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_1__hD(OpenGLESGL10Image__uget_textureVertexFloatBuffer(this), 1065353216)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_1__hD(OpenGLESGL10Image__uget_textureVertexFloatBuffer(this), 1065353216)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_1__hD(OpenGLESGL10Image__uget_textureVertexFloatBuffer(this), 1065353216)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_1__hD(OpenGLESGL10Image__uget_textureVertexFloatBuffer(this), 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_1__hD(OpenGLESGL10Image__uget_textureVertexFloatBuffer(this), 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_1__hD(OpenGLESGL10Image__uget_textureVertexFloatBuffer(this), 1065353216)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_1__hD(OpenGLESGL10Image__uget_textureVertexFloatBuffer(this), 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_rewind_0(OpenGLESGL10Image__uget_textureVertexFloatBuffer(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function OpenGLESGL10Image__m_set_1__pO%(this%, p_gl%)
    Local l_gl%, l_gl10%
    l_gl = p_gl
    l_gl10 = l_gl
    If (OpenGLESImage__m_initTexture_1__hO__xGL10(this, l_gl10) <> 0) Then
        jm_load_6__hOIIOIZ(OpenGLESGL10Image__uget_textureFactory(this), l_gl10, GL10__sget_GL_TEXTURE_2D(), 0, this, 0, 1)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_glDisable_1__hI(l_gl10, GL10__sget_GL_TEXTURE_2D())
        If (jexc <> 0) Then
            Return 0
        EndIf
        OpenGLESGL10Image__uset_openGLESImageDraw(this, OpenGLESGL10Image__uget_realOpenGLESImageDraw(this))
        jm_logError_2__hOO(OpenGLLogUtil__s_getInstance_0(), l_gl10, this)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function OpenGLESGL10Image__m_drawRegion_9__pOIDDDDIII%(this%, p_gl%, p_viewHeight%, p_x_src%, p_y_src%, p_width%, p_height%, p_x%, p_y%, p_z%)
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
    jm_drawRegion_9__hOIDDDDIII__xGL10_int_float_float_float_float_int_int_int(OpenGLESGL10Image__uget_openGLESImageDraw(this), l_gl, l_viewHeight, l_x_src, l_y_src, l_width, l_height, l_x, l_y, l_z)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function OpenGLESGL10Image__m_draw_4__pOIII%(this%, p_gl%, p_x%, p_y%, p_z%)
    Local l_gl%, l_x%, l_y%, l_z%
    l_gl = p_gl
    l_x = p_x
    l_y = p_y
    l_z = p_z
    jm_draw_4__hOIII__xGL10_int_int_int(OpenGLESGL10Image__uget_openGLESImageDraw(this), l_gl, l_x, l_y, l_z)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jclass OpenGLESGL10Image_1 extends OpenGLESImageDraw
; jfield OpenGLESGL10Image_1 jouter glUtil displayInfoSingleton textureVertexFloatBuffer regionTextureRectangleFloatArray regionTextureVertexFloatBuffer regionRectangleFloatArray regionRectangleVertexFloatBuffer openGLESImageProperties
; jouter OpenGLESGL10Image_1 OpenGLESGL10Image
Function OpenGLESGL10Image_1__clinit%()
    Return 0
    Return 0
End Function
Function OpenGLESGL10Image_1__initFields%(this%)
    Local jt_0%, jt_1%
    OpenGLESGL10Image_1__uset_glUtil(this, GLUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    OpenGLESGL10Image_1__uset_displayInfoSingleton(this, DisplayInfoSingleton__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    OpenGLESGL10Image_1__uset_textureVertexFloatBuffer(this, OpenGLESGL10Image_1__uget_textureVertexFloatBuffer(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    OpenGLESGL10Image_1__uset_regionTextureRectangleFloatArray(this, jr_newArray(8))
    If (jexc <> 0) Then
        Return 0
    EndIf
    OpenGLESGL10Image_1__uset_regionTextureVertexFloatBuffer(this, jm_asFloatBuffer_0(jm_order_1__hU(ByteBuffer__s_allocateDirect_1__hI(((4 * 4) * 2)), ByteOrder__s_nativeOrder_0())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jt_1 = this
    jt_0 = jr_newArray(12)
    jr_aput(jt_0, 0, 0)
    jr_aput(jt_0, 1, 0)
    jr_aput(jt_0, 2, 0)
    jr_aput(jt_0, 3, 0)
    jr_aput(jt_0, 4, 0)
    jr_aput(jt_0, 5, 0)
    jr_aput(jt_0, 6, 0)
    jr_aput(jt_0, 7, 0)
    jr_aput(jt_0, 8, 0)
    jr_aput(jt_0, 9, 0)
    jr_aput(jt_0, 10, 0)
    jr_aput(jt_0, 11, 0)
    OpenGLESGL10Image_1__uset_regionRectangleFloatArray(jt_1, jt_0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    OpenGLESGL10Image_1__uset_regionRectangleVertexFloatBuffer(this, jm_asFloatBuffer_0(jm_order_1__hU(ByteBuffer__s_allocateDirect_1__hI(((4 * 4) * 3)), ByteOrder__s_nativeOrder_0())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    OpenGLESGL10Image_1__uset_openGLESImageProperties(this, OpenGLESGL10Image_1__uget_openGLESImageProperties(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function OpenGLESGL10Image_1__new_1%(p_jouter%)
    Local this%
    this = jnew(jcid_OpenGLESGL10Image_1, jsize_OpenGLESGL10Image_1)
    OpenGLESGL10Image_1__uset_jouter(this, p_jouter)
    OpenGLESImageDraw__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    OpenGLESGL10Image_1__initFields(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function OpenGLESGL10Image_1__m_drawRegion_9__pOIDDDDIII%(this%, p_gl%, p_viewHeight%, p_x_src%, p_y_src%, p_width%, p_height%, p_x%, p_y%, p_z%)
    Local l_gl%, l_viewHeight%, l_x_src%, l_y_src%, l_width%, l_height%, l_x%, l_y%, l_z%, l_imageWidth%
    Local l_imageHeight%, l_u_center%, l_v_center%, l_imageProcessor%
    l_gl = p_gl
    l_viewHeight = p_viewHeight
    l_x_src = p_x_src
    l_y_src = p_y_src
    l_width = p_width
    l_height = p_height
    l_x = p_x
    l_y = p_y
    l_z = p_z
    l_imageWidth = jm_getWidth_0(OpenGLESGL10Image_1__uget_jouter(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_imageHeight = jm_getHeight_0(OpenGLESGL10Image_1__uget_jouter(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jr_aset(OpenGLESGL10Image_1__uget_regionRectangleFloatArray(this), 7, jl2d(l_viewHeight))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jr_aset(OpenGLESGL10Image_1__uget_regionRectangleFloatArray(this), 1, (jr_aget(OpenGLESGL10Image_1__uget_regionRectangleFloatArray(this), 7) - l_height))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jr_aset(OpenGLESGL10Image_1__uget_regionRectangleFloatArray(this), 3, l_width)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jr_aset(OpenGLESGL10Image_1__uget_regionRectangleFloatArray(this), 4, jr_aget(OpenGLESGL10Image_1__uget_regionRectangleFloatArray(this), 1))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jr_aset(OpenGLESGL10Image_1__uget_regionRectangleFloatArray(this), 9, jr_aget(OpenGLESGL10Image_1__uget_regionRectangleFloatArray(this), 3))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jr_aset(OpenGLESGL10Image_1__uget_regionRectangleFloatArray(this), 10, jr_aget(OpenGLESGL10Image_1__uget_regionRectangleFloatArray(this), 7))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jr_aset(OpenGLESGL10Image_1__uget_regionTextureRectangleFloatArray(this), 0, jidiv(l_x_src, l_imageWidth))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jr_aset(OpenGLESGL10Image_1__uget_regionTextureRectangleFloatArray(this), 1, jidiv(((l_y_src + l_height)), l_imageHeight))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jr_aset(OpenGLESGL10Image_1__uget_regionTextureRectangleFloatArray(this), 2, jidiv(((l_x_src + l_width)), l_imageWidth))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jr_aset(OpenGLESGL10Image_1__uget_regionTextureRectangleFloatArray(this), 3, jr_aget(OpenGLESGL10Image_1__uget_regionTextureRectangleFloatArray(this), 1))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jr_aset(OpenGLESGL10Image_1__uget_regionTextureRectangleFloatArray(this), 4, jr_aget(OpenGLESGL10Image_1__uget_regionTextureRectangleFloatArray(this), 0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jr_aset(OpenGLESGL10Image_1__uget_regionTextureRectangleFloatArray(this), 5, jidiv(l_y_src, l_imageHeight))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jr_aset(OpenGLESGL10Image_1__uget_regionTextureRectangleFloatArray(this), 6, jr_aget(OpenGLESGL10Image_1__uget_regionTextureRectangleFloatArray(this), 2))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jr_aset(OpenGLESGL10Image_1__uget_regionTextureRectangleFloatArray(this), 7, jr_aget(OpenGLESGL10Image_1__uget_regionTextureRectangleFloatArray(this), 5))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_u_center = jd((jf(((jr_aget(OpenGLESGL10Image_1__uget_regionTextureRectangleFloatArray(this), 0) + jr_aget(OpenGLESGL10Image_1__uget_regionTextureRectangleFloatArray(this), 2)))) / jf(1073741824)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_v_center = jd((jf(((jr_aget(OpenGLESGL10Image_1__uget_regionTextureRectangleFloatArray(this), 5) + jr_aget(OpenGLESGL10Image_1__uget_regionTextureRectangleFloatArray(this), 1)))) / jf(1073741824)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_rotateUVs_4__hUDDD(OpenGLESGL10Image_1__uget_glUtil(this), OpenGLESGL10Image_1__uget_regionTextureRectangleFloatArray(this), jl2d((0 - jgetf_angle(OpenGLESGL10Image_1__uget_openGLESImageProperties(this)))), l_u_center, l_v_center)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_glPushMatrix_0(l_gl)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_imageProcessor = OpenGLESGL10Image_1__uget_imageProcessor(this)
    jm_translate_4__hUODD(OpenGLESGL10Image_1__uget_openGLESImageTranslate(this), l_gl, OpenGLESGL10Image_1__uget_jouter(this), jl2d(l_x), jl2d((0 - l_y)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_scale_3__hUDD__xGL10_float_float(l_imageProcessor, l_gl, jgetf_scaleX(OpenGLESGL10Image_1__uget_openGLESImageProperties(this)), jgetf_scaleY(OpenGLESGL10Image_1__uget_openGLESImageProperties(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_colorMask_5__hUDDDD__xGL10_float_float_float_float(l_imageProcessor, l_gl, jgetf_redf(OpenGLESGL10Image_1__uget_openGLESImageProperties(this)), jgetf_greenf(OpenGLESGL10Image_1__uget_openGLESImageProperties(this)), jgetf_bluef(OpenGLESGL10Image_1__uget_openGLESImageProperties(this)), jgetf_alphaf(OpenGLESGL10Image_1__uget_openGLESImageProperties(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_translate2_2__hUO(OpenGLESGL10Image_1__uget_openGLESImageTranslate(this), l_gl, OpenGLESGL10Image_1__uget_jouter(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_1__hU(OpenGLESGL10Image_1__uget_regionRectangleVertexFloatBuffer(this), OpenGLESGL10Image_1__uget_regionRectangleFloatArray(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_position_2__hUI(OpenGLESGL10Image_1__uget_glUtil(this), OpenGLESGL10Image_1__uget_regionRectangleVertexFloatBuffer(this), 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_glVertexPointer_4__hIIIU(l_gl, 3, GL10__sget_GL_FLOAT(), 0, OpenGLESGL10Image_1__uget_regionRectangleVertexFloatBuffer(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_glEnableClientState_1__hI(l_gl, GL10__sget_GL_VERTEX_ARRAY())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_glEnable_1__hI(l_gl, GL10__sget_GL_TEXTURE_2D())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_glBindTexture_2__hII(l_gl, GL10__sget_GL_TEXTURE_2D(), jgetf_textureID(OpenGLESGL10Image_1__uget_openGLESImageProperties(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_glEnableClientState_1__hI(l_gl, GL10__sget_GL_TEXTURE_COORD_ARRAY())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_1__hU(OpenGLESGL10Image_1__uget_regionTextureVertexFloatBuffer(this), OpenGLESGL10Image_1__uget_regionTextureRectangleFloatArray(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_position_2__hUI(OpenGLESGL10Image_1__uget_glUtil(this), OpenGLESGL10Image_1__uget_regionTextureVertexFloatBuffer(this), 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_glTexCoordPointer_4__hIIIU(l_gl, 2, GL10__sget_GL_FLOAT(), 0, OpenGLESGL10Image_1__uget_regionTextureVertexFloatBuffer(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_glDrawArrays_3__hIII(l_gl, GL10__sget_GL_TRIANGLE_STRIP(), 0, 4)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_glDisableClientState_1__hI(l_gl, GL10__sget_GL_VERTEX_ARRAY())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_glDisableClientState_1__hI(l_gl, GL10__sget_GL_TEXTURE_COORD_ARRAY())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_glDisable_1__hI(l_gl, GL10__sget_GL_TEXTURE_2D())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_glPopMatrix_0(l_gl)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function OpenGLESGL10Image_1__m_draw_4__pOIII%(this%, p_gl%, p_x%, p_y%, p_z%)
    Local l_gl%, l_x%, l_y%, l_z%, l_width%, l_height%, l_imageProcessor%
    l_gl = p_gl
    l_x = p_x
    l_y = p_y
    l_z = p_z
    l_width = jm_getWidth_0(OpenGLESGL10Image_1__uget_jouter(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_height = jm_getHeight_0(OpenGLESGL10Image_1__uget_jouter(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jr_aset(OpenGLESGL10Image_1__uget_regionRectangleFloatArray(this), 7, jl2d(jm_getLastHeight_0(OpenGLESGL10Image_1__uget_displayInfoSingleton(this))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jr_aset(OpenGLESGL10Image_1__uget_regionRectangleFloatArray(this), 1, (jr_aget(OpenGLESGL10Image_1__uget_regionRectangleFloatArray(this), 7) - l_height))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jr_aset(OpenGLESGL10Image_1__uget_regionRectangleFloatArray(this), 3, jl2d(l_width))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jr_aset(OpenGLESGL10Image_1__uget_regionRectangleFloatArray(this), 4, jr_aget(OpenGLESGL10Image_1__uget_regionRectangleFloatArray(this), 1))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jr_aset(OpenGLESGL10Image_1__uget_regionRectangleFloatArray(this), 9, jr_aget(OpenGLESGL10Image_1__uget_regionRectangleFloatArray(this), 3))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jr_aset(OpenGLESGL10Image_1__uget_regionRectangleFloatArray(this), 10, jr_aget(OpenGLESGL10Image_1__uget_regionRectangleFloatArray(this), 7))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jr_aset(OpenGLESGL10Image_1__uget_regionTextureRectangleFloatArray(this), 0, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jr_aset(OpenGLESGL10Image_1__uget_regionTextureRectangleFloatArray(this), 1, 1065353216)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jr_aset(OpenGLESGL10Image_1__uget_regionTextureRectangleFloatArray(this), 2, 1065353216)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jr_aset(OpenGLESGL10Image_1__uget_regionTextureRectangleFloatArray(this), 3, 1065353216)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jr_aset(OpenGLESGL10Image_1__uget_regionTextureRectangleFloatArray(this), 4, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jr_aset(OpenGLESGL10Image_1__uget_regionTextureRectangleFloatArray(this), 5, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jr_aset(OpenGLESGL10Image_1__uget_regionTextureRectangleFloatArray(this), 6, 1065353216)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jr_aset(OpenGLESGL10Image_1__uget_regionTextureRectangleFloatArray(this), 7, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_glPushMatrix_0(l_gl)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_translate_4__hUODD(OpenGLESGL10Image_1__uget_openGLESImageTranslate(this), l_gl, OpenGLESGL10Image_1__uget_jouter(this), jl2d(l_x), jl2d((0 - l_y)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_imageProcessor = OpenGLESGL10Image_1__uget_imageProcessor(this)
    jm_scale_3__hUDD__xGL10_float_float(l_imageProcessor, l_gl, jgetf_scaleX(OpenGLESGL10Image_1__uget_openGLESImageProperties(this)), jgetf_scaleY(OpenGLESGL10Image_1__uget_openGLESImageProperties(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_colorMask_5__hUDDDD__xGL10_float_float_float_float(l_imageProcessor, l_gl, jgetf_redf(OpenGLESGL10Image_1__uget_openGLESImageProperties(this)), jgetf_greenf(OpenGLESGL10Image_1__uget_openGLESImageProperties(this)), jgetf_bluef(OpenGLESGL10Image_1__uget_openGLESImageProperties(this)), jgetf_alphaf(OpenGLESGL10Image_1__uget_openGLESImageProperties(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_translate2_2__hUO(OpenGLESGL10Image_1__uget_openGLESImageTranslate(this), l_gl, OpenGLESGL10Image_1__uget_jouter(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_1__hU(OpenGLESGL10Image_1__uget_regionRectangleVertexFloatBuffer(this), OpenGLESGL10Image_1__uget_regionRectangleFloatArray(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_position_2__hUI(OpenGLESGL10Image_1__uget_glUtil(this), OpenGLESGL10Image_1__uget_regionRectangleVertexFloatBuffer(this), 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_glVertexPointer_4__hIIIU(l_gl, 3, GL10__sget_GL_FLOAT(), 0, OpenGLESGL10Image_1__uget_regionRectangleVertexFloatBuffer(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_glEnableClientState_1__hI(l_gl, GL10__sget_GL_VERTEX_ARRAY())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_glEnable_1__hI(l_gl, GL10__sget_GL_TEXTURE_2D())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_glBindTexture_2__hII(l_gl, GL10__sget_GL_TEXTURE_2D(), jgetf_textureID(OpenGLESGL10Image_1__uget_openGLESImageProperties(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_glEnableClientState_1__hI(l_gl, GL10__sget_GL_TEXTURE_COORD_ARRAY())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_rotateUVs_4__hUDDD(OpenGLESGL10Image_1__uget_glUtil(this), OpenGLESGL10Image_1__uget_regionTextureRectangleFloatArray(this), jl2d((0 - jgetf_angle(OpenGLESGL10Image_1__uget_openGLESImageProperties(this)))), 1056964608, 1056964608)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_position_2__hOI(OpenGLESGL10Image_1__uget_glUtil(this), OpenGLESGL10Image_1__uget_textureVertexFloatBuffer(this), 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_1__hU(OpenGLESGL10Image_1__uget_textureVertexFloatBuffer(this), OpenGLESGL10Image_1__uget_regionTextureRectangleFloatArray(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_position_2__hOI(OpenGLESGL10Image_1__uget_glUtil(this), OpenGLESGL10Image_1__uget_textureVertexFloatBuffer(this), 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_glTexCoordPointer_4__hIIIO(l_gl, 2, GL10__sget_GL_FLOAT(), 0, OpenGLESGL10Image_1__uget_textureVertexFloatBuffer(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_glDrawArrays_3__hIII(l_gl, GL10__sget_GL_TRIANGLE_STRIP(), 0, 4)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_glDisableClientState_1__hI(l_gl, GL10__sget_GL_VERTEX_ARRAY())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_glDisableClientState_1__hI(l_gl, GL10__sget_GL_TEXTURE_COORD_ARRAY())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_glDisable_1__hI(l_gl, GL10__sget_GL_TEXTURE_2D())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_glPopMatrix_0(l_gl)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

