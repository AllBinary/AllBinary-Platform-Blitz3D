; jpackage org.allbinary.media.image
; jclass ImageUtil extends Object
; jfield ImageUtil commonStrings commonSeps IIOIMAGE_POOL_NAME CREATE_BUFFERED_IMAGE
Global ImageUtil__sinit% = 0
Global ImageUtil__sv_instance% = 0
Function ImageUtil__sget_instance%()
    ImageUtil__clinit()
    Return ImageUtil__sv_instance
    Return 0
End Function
Function ImageUtil__sset_instance%(v%)
    ImageUtil__clinit()
    ImageUtil__sv_instance = v
    Return v
    Return 0
End Function
Function ImageUtil__clinit%()
    If (ImageUtil__sinit <> 0) Then
        Return 0
    EndIf
    ImageUtil__sinit = 1
    Object__clinit()
    ImageUtil__sv_instance = ImageUtil__new_0()
    Return 0
    Return 0
End Function
Function ImageUtil__initFields%(this%)
    ImageUtil__uset_commonStrings(this, CommonStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageUtil__uset_commonSeps(this, CommonSeps__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageUtil__uset_IIOIMAGE_POOL_NAME(this, jr_str(jls_c57e399975c1b53f))
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageUtil__uset_CREATE_BUFFERED_IMAGE(this, jr_str(jls_4b1d93c1c0fb5db6))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ImageUtil__s_getInstance_0%()
    ImageUtil__clinit()
    Return ImageUtil__sget_instance()
    Return 0
    Return 0
End Function
Function ImageUtil__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageUtil__initFields(this)
    Return 0
    Return 0
End Function
Function ImageUtil__new_0%()
    Local this%
    ImageUtil__clinit()
    this = jnew(jcid_ImageUtil, jsize_ImageUtil)
    ImageUtil__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ImageUtil__m_getDefaultConfiguration_0%(this%)
    Local l_ge%, l_gd%
    l_ge = GraphicsEnvironment__s_getLocalGraphicsEnvironment_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_gd = jm_getDefaultScreenDevice_0(l_ge)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return jm_getDefaultConfiguration_0(l_gd)
    Return 0
    Return 0
End Function
Function ImageUtil__m_create_2__pII%(this%, p_width%, p_height%)
    Local l_width%, l_height%, l_graphicsConfiguration%
    l_width = p_width
    l_height = p_height
    l_graphicsConfiguration = jm_getDefaultConfiguration_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return jm_createCompatibleImage_3__hIIU(l_graphicsConfiguration, l_width, l_height, Transparency__sget_TRANSLUCENT())
    Return 0
    Return 0
End Function
Function ImageUtil__m_createBufferedImageForResize_3__pAIZ%(this%, p_bufferedImageArray%, p_percent%, p_scale%)
    Local l_bufferedImageArray%, l_percent%, l_scale%, l_size%, l_scaledBufferedImageArray%
    Local l_bufferedImage%, l_index%, jfirst_N72239%, l_newWidth%, l_newHeight%
    l_bufferedImageArray = p_bufferedImageArray
    l_percent = p_percent
    l_scale = p_scale
    l_size = jr_alen(l_bufferedImageArray)
    l_scaledBufferedImageArray = jr_newArray(l_size)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_bufferedImage = 0
    l_index = 0
    jfirst_N72239 = 1
    Repeat
        If (Not jfirst_N72239) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N72239 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        l_bufferedImage = jr_aget(l_bufferedImageArray, l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_newWidth = (jidiv((jm_getWidth_0(l_bufferedImage) * l_percent), 100))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_newHeight = (jidiv((jm_getHeight_0(l_bufferedImage) * l_percent), 100))
        If (jexc <> 0) Then
            Exit
        EndIf
        jr_aset(l_scaledBufferedImageArray, l_index, jm_createBufferedImage_4__hOIIZ(this, l_bufferedImage, l_newWidth, l_newHeight, l_scale))
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_scaledBufferedImageArray
    Return 0
    Return 0
End Function
Function ImageUtil__m_createBufferedImage2_3__pADZ%(this%, p_bufferedImageArray%, p_percent%, p_scale%)
    Local l_bufferedImageArray%, l_percent%, l_scale%, l_size%, l_scaledBufferedImageArray%
    Local l_bufferedImage%, l_index%, jfirst_N72854%, l_newWidth%, l_newHeight%
    l_bufferedImageArray = p_bufferedImageArray
    l_percent = p_percent
    l_scale = p_scale
    l_size = jr_alen(l_bufferedImageArray)
    l_scaledBufferedImageArray = jr_newArray(l_size)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_bufferedImage = 0
    l_index = 0
    jfirst_N72854 = 1
    Repeat
        If (Not jfirst_N72854) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N72854 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        l_bufferedImage = jr_aget(l_bufferedImageArray, l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_newWidth = jr_d2i((jd((jf(jl2d(jm_getWidth_0(l_bufferedImage))) * jf(l_percent)))))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_newHeight = jr_d2i((jd((jf(jl2d(jm_getHeight_0(l_bufferedImage))) * jf(l_percent)))))
        If (jexc <> 0) Then
            Exit
        EndIf
        jr_aset(l_scaledBufferedImageArray, l_index, jm_createBufferedImage_4__hOIIZ(this, l_bufferedImage, l_newWidth, l_newHeight, l_scale))
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_scaledBufferedImageArray
    Return 0
    Return 0
End Function
Function ImageUtil__m_createBufferedImage3_4__pAIIZ%(this%, p_bufferedImageArray%, p_width%, p_height%, p_scale%)
    Local l_bufferedImageArray%, l_width%, l_height%, l_scale%, l_size%, l_scaledBufferedImageArray%
    Local l_index%, jfirst_N73424%
    l_bufferedImageArray = p_bufferedImageArray
    l_width = p_width
    l_height = p_height
    l_scale = p_scale
    l_size = jr_alen(l_bufferedImageArray)
    l_scaledBufferedImageArray = jr_newArray(l_size)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = 0
    jfirst_N73424 = 1
    Repeat
        If (Not jfirst_N73424) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N73424 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        jr_aset(l_scaledBufferedImageArray, l_index, jm_createBufferedImage_4__hOIIZ(this, jr_aget(l_bufferedImageArray, l_index), l_width, l_height, l_scale))
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_scaledBufferedImageArray
    Return 0
    Return 0
End Function
Function ImageUtil__m_createBufferedImageForSave_3__pOII%(this%, p_bufferedImage%, p_newWidth%, p_newHeight%)
    Local l_bufferedImage%, l_newWidth%, l_newHeight%
    l_bufferedImage = p_bufferedImage
    l_newWidth = p_newWidth
    l_newHeight = p_newHeight
    Return jm_createBufferedImage_4__hOIIZ(this, l_bufferedImage, l_newWidth, l_newHeight, 1)
    Return 0
    Return 0
End Function
Function ImageUtil__m_createBufferedImage_4__pOIIZ%(this%, p_bufferedImage%, p_newWidth%, p_newHeight%, p_scale%)
    Local l_bufferedImage%, l_newWidth%, l_newHeight%, l_scale%
    l_bufferedImage = p_bufferedImage
    l_newWidth = p_newWidth
    l_newHeight = p_newHeight
    l_scale = p_scale
    Return jm_createBufferedImageAllowTranslate_5__hOIIZZ(this, l_bufferedImage, l_newWidth, l_newHeight, l_scale, 0)
    Return 0
    Return 0
End Function
Function ImageUtil__m_createBufferedImageAllowTranslate_5__pOIIZZ%(this%, p_bufferedImage%, p_newWidth%, p_newHeight%, p_scale%, p_allowTranslate%)
    Local l_bufferedImage%, l_newWidth%, l_newHeight%, l_scale%, l_allowTranslate%, l_width%
    Local l_height%, l_d_newWidth%, l_d_newHeight%, l_widthRatio%, l_heightRatio%, l_ratioX%
    Local l_ratioY%, l_affineTransform%, l_dx%, l_dy%, l_newBufferedImage%, l_graphics%
    l_bufferedImage = p_bufferedImage
    l_newWidth = p_newWidth
    l_newHeight = p_newHeight
    l_scale = p_scale
    l_allowTranslate = p_allowTranslate
    l_width = jl2d(jm_getWidth_0(l_bufferedImage))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_height = jl2d(jm_getHeight_0(l_bufferedImage))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_d_newWidth = jl2d(l_newWidth)
    l_d_newHeight = jl2d(l_newHeight)
    l_widthRatio = jd((jf(l_d_newWidth) / jf(l_width)))
    l_heightRatio = jd((jf(l_d_newHeight) / jf(l_height)))
    l_ratioX = 1065353216
    l_ratioY = 1065353216
    If (l_scale <> 0) Then
        l_ratioX = l_widthRatio
        l_ratioY = l_heightRatio
    EndIf
    l_affineTransform = AffineTransform__s_getScaleInstance_2__hDD(l_ratioX, l_ratioY)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If ((l_scale = 0) And (l_allowTranslate <> 0)) Then
        l_dx = jd((jf((jd((jf(jl2d(l_newWidth)) - jf(l_width))))) / jf(1073741824)))
        l_dy = jd((jf((jd((jf(jl2d(l_newHeight)) - jf(l_height))))) / jf(1073741824)))
        jm_translate_2__hDD(l_affineTransform, l_dx, l_dy)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    l_newBufferedImage = BufferedImage__new_3(l_newWidth, l_newHeight, BufferedImage__sget_TYPE_INT_ARGB_PRE())
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_graphics = jm_createGraphics_0(l_newBufferedImage)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_drawRenderedImage_2__hOO(l_graphics, l_bufferedImage, l_affineTransform)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_newBufferedImage
    Return 0
    Return 0
End Function
Function ImageUtil__m_createBufferedImageWithLargerCanvas_3__pOII%(this%, p_bufferedImage%, p_newWidth%, p_newHeight%)
    Local l_bufferedImage%, l_newWidth%, l_newHeight%, l_width%, l_height%, l_d_newWidth%, l_d_newHeight%
    Local l_widthRatio%, l_heightRatio%, l_dx2%, l_dy2%, l_dx%, l_dy%, l_dx4%, l_dy4%, l_newBufferedImage%
    Local l_graphics%
    l_bufferedImage = p_bufferedImage
    l_newWidth = p_newWidth
    l_newHeight = p_newHeight
    l_width = jl2d(jm_getWidth_0(l_bufferedImage))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_height = jl2d(jm_getHeight_0(l_bufferedImage))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_d_newWidth = jl2d(l_newWidth)
    l_d_newHeight = jl2d(l_newHeight)
    l_widthRatio = jd((jf(l_d_newWidth) / jf(l_width)))
    l_heightRatio = jd((jf(l_d_newHeight) / jf(l_height)))
    l_dx2 = jr_d2i((jd((jf(jl2d(l_newWidth)) - jf(l_width)))))
    l_dy2 = jr_d2i((jd((jf(jl2d(l_newHeight)) - jf(l_height)))))
    l_dx = jidiv(l_dx2, 2)
    l_dy = jidiv(l_dy2, 2)
    l_dx4 = jidiv(l_dx2, 4)
    l_dy4 = jidiv(l_dy2, 4)
    l_newBufferedImage = BufferedImage__new_3(l_newWidth, l_newHeight, BufferedImage__sget_TYPE_INT_ARGB_PRE())
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_graphics = jm_createGraphics_0(l_newBufferedImage)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_drawImage_4__hOIIN(l_graphics, l_bufferedImage, l_dx4, l_dy4, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_newBufferedImage
    Return 0
    Return 0
End Function
Function ImageUtil__m_convertToBufferedImage_1__pO%(this%, p_toolkitImage%)
    Local l_toolkitImage%, l_bufferedImage%, l_g2d%
    l_toolkitImage = p_toolkitImage
    If (l_toolkitImage = 0) Then
        Return 0
    EndIf
    l_bufferedImage = BufferedImage__new_3(jm_getWidth_1__hN(l_toolkitImage, 0), jm_getHeight_1__hN(l_toolkitImage, 0), BufferedImage__sget_TYPE_INT_ARGB())
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_g2d = jm_createGraphics_0(l_bufferedImage)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_drawImage_4__hOIIN(l_g2d, l_toolkitImage, 0, 0, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_dispose_0(l_g2d)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_bufferedImage
    Return 0
    Return 0
End Function
Function ImageUtil__m_getBufferedImage_1__pO%(this%, p_image%)
    Local l_image%, l_bufferedImage%, l_j2seImage%
    l_image = p_image
    l_bufferedImage = 0
    If (jm_isMutable_0(l_image) <> 0) Then
        l_j2seImage = l_image
        l_bufferedImage = jm_getImage_0(l_j2seImage)
        If (jexc <> 0) Then
            Return 0
        EndIf
    Else
        l_j2seImage = l_image
        l_bufferedImage = jm_getImage_0(l_j2seImage)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return l_bufferedImage
    Return 0
    Return 0
End Function
Function ImageUtil__m_toString_1__pO%(this%, p_bufferedImage%)
    Local l_bufferedImage%, l_commonLabels%, l_stringBuffer%
    l_bufferedImage = p_bufferedImage
    l_commonLabels = CommonLabels__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_stringBuffer = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_61a51ac01e18f52c))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_WIDTH_LABEL(l_commonLabels))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendint_1__hI(l_stringBuffer, jm_getWidth_0(l_bufferedImage))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_HEIGHT_LABEL(l_commonLabels))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendint_1__hI(l_stringBuffer, jm_getHeight_0(l_bufferedImage))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_88e2548255c473af))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendint_1__hI(l_stringBuffer, jm_getType_0(l_bufferedImage))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return jm_toString_0(l_stringBuffer)
    Return 0
    Return 0
End Function
; jstr jls_4b1d93c1c0fb5db6 "createBufferedImage"
; jstr jls_61a51ac01e18f52c " BufferedImage -"
; jstr jls_88e2548255c473af " Type: "
; jstr jls_c57e399975c1b53f "IIOIMAGE_POOL_NAME"

