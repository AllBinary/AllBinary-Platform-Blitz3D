; jpackage org.allbinary.media.image
; jclass ImageModifierUtil extends Object
; jfield ImageModifierUtil imageUtil colorArray
Global ImageModifierUtil__sinit% = 0
Global ImageModifierUtil__sv_instance% = 0
Function ImageModifierUtil__sget_instance%()
    ImageModifierUtil__clinit()
    Return ImageModifierUtil__sv_instance
    Return 0
End Function
Function ImageModifierUtil__sset_instance%(v%)
    ImageModifierUtil__clinit()
    ImageModifierUtil__sv_instance = v
    Return v
    Return 0
End Function
Function ImageModifierUtil__clinit%()
    If (ImageModifierUtil__sinit <> 0) Then
        Return 0
    EndIf
    ImageModifierUtil__sinit = 1
    Object__clinit()
    ImageModifierUtil__sv_instance = ImageModifierUtil__new_0()
    Return 0
    Return 0
End Function
Function ImageModifierUtil__initFields%(this%)
    ImageModifierUtil__uset_imageUtil(this, ImageUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageModifierUtil__uset_colorArray(this, jr_newArray(1))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ImageModifierUtil__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return ImageModifierUtil__initFields(this)
    Return 0
End Function
Function ImageModifierUtil__new_0%()
    Local this%
    ImageModifierUtil__clinit()
    this = jnew(jcid_ImageModifierUtil, jsize_ImageModifierUtil)
    ImageModifierUtil__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ImageModifierUtil__s_getInstanceOrCreate_0%()
    ImageModifierUtil__clinit()
    Return ImageModifierUtil__sget_instance()
    Return 0
    Return 0
End Function
Function ImageModifierUtil__m_setBasicColorP_1__pO%(this%, p_basicColor%)
    Local l_basicColor%
    l_basicColor = p_basicColor
    Return 0
    Return 0
End Function
Function ImageModifierUtil__m_setColor_4__pOOIO%(this%, p_unusedOriginalImage%, p_image%, p_imageIndex%, p_basicColor%)
    Local l_unusedOriginalImage%, l_image%, l_imageIndex%, l_basicColor%, l_newBufferedImage%
    Local l_r%, l_g%, l_b%, l_width%, l_height%, l_colorModel%, l_dataElements%, l_ax%, l_rx%
    Local l_gx%, l_bx%, l_index%, jfirst_N72282%, l_index2%, jfirst_N72290%
    l_unusedOriginalImage = p_unusedOriginalImage
    l_image = p_image
    l_imageIndex = p_imageIndex
    l_basicColor = p_basicColor
    l_newBufferedImage = jm_getBufferedImage_1__hO(ImageModifierUtil__uget_imageUtil(this), l_image)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_r = jgetf_red(l_basicColor)
    l_g = jgetf_green(l_basicColor)
    l_b = jgetf_blue(l_basicColor)
    l_width = jm_getWidth_0(l_image)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_height = jm_getHeight_0(l_image)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_colorModel = 0
    l_dataElements = 0
    l_ax = 0
    l_rx = 0
    l_gx = 0
    l_bx = 0
    l_index = 0
    jfirst_N72282 = 1
    Repeat
        If (Not jfirst_N72282) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N72282 = 0
        If (Not (l_index < l_width)) Then
            Exit
        EndIf
        l_index2 = 0
        jfirst_N72290 = 1
        Repeat
            If (Not jfirst_N72290) Then
                l_index2 = (l_index2 + 1)
            EndIf
            jfirst_N72290 = 0
            If (Not (l_index2 < l_height)) Then
                Exit
            EndIf
            l_colorModel = jm_getColorModel_0(l_newBufferedImage)
            If (jexc <> 0) Then
                Exit
            EndIf
            l_dataElements = jm_getDataElements_3__hIIN(jm_getRaster_0(l_newBufferedImage), l_index, l_index2, 0)
            If (jexc <> 0) Then
                Exit
            EndIf
            l_ax = jm_getAlpha_1__hO(l_colorModel, l_dataElements)
            If (jexc <> 0) Then
                Exit
            EndIf
            l_rx = jm_getRed_1__hO(l_colorModel, l_dataElements)
            If (jexc <> 0) Then
                Exit
            EndIf
            l_gx = jm_getGreen_1__hO(l_colorModel, l_dataElements)
            If (jexc <> 0) Then
                Exit
            EndIf
            l_bx = jm_getBlue_1__hO(l_colorModel, l_dataElements)
            If (jexc <> 0) Then
                Exit
            EndIf
            If (((l_rx <> 0) Or (l_gx <> 0)) Or (l_bx <> 0)) Then
                jm_setRGB_3__hIII(l_newBufferedImage, l_index, l_index2, (((((((jishl(l_ax, 24)) Or (jishl(l_r, 16)))) Or (jishl(l_g, 8)))) Or (l_b))))
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
        Forever
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ImageModifierUtil__m_changeColor_4__pOOIO%(this%, p_unusedOriginalImage%, p_image%, p_imageIndex%, p_basicColor%)
    Local l_unusedOriginalImage%, l_image%, l_imageIndex%, l_basicColor%, l_newBufferedImage%
    Local l_MAX%, l_r%, l_g%, l_b%, l_width%, l_height%, l_colorModel%, l_dataElements%, l_ax%
    Local l_rx%, l_gx%, l_bx%, l_index%, jfirst_N73576%, l_index2%, jfirst_N73584%
    l_unusedOriginalImage = p_unusedOriginalImage
    l_image = p_image
    l_imageIndex = p_imageIndex
    l_basicColor = p_basicColor
    l_newBufferedImage = jm_getBufferedImage_1__hO(ImageModifierUtil__uget_imageUtil(this), l_image)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_MAX = 1132396544
    l_r = jd((jf((jl2d(jgetf_red(l_basicColor)))) / jf(l_MAX)))
    l_g = jd((jf((jl2d(jgetf_green(l_basicColor)))) / jf(l_MAX)))
    l_b = jd((jf((jl2d(jgetf_blue(l_basicColor)))) / jf(l_MAX)))
    l_width = jm_getWidth_0(l_image)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_height = jm_getHeight_0(l_image)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_colorModel = 0
    l_dataElements = 0
    l_ax = 0
    l_rx = 0
    l_gx = 0
    l_bx = 0
    l_index = 0
    jfirst_N73576 = 1
    Repeat
        If (Not jfirst_N73576) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N73576 = 0
        If (Not (l_index < l_width)) Then
            Exit
        EndIf
        l_index2 = 0
        jfirst_N73584 = 1
        Repeat
            If (Not jfirst_N73584) Then
                l_index2 = (l_index2 + 1)
            EndIf
            jfirst_N73584 = 0
            If (Not (l_index2 < l_height)) Then
                Exit
            EndIf
            l_colorModel = jm_getColorModel_0(l_newBufferedImage)
            If (jexc <> 0) Then
                Exit
            EndIf
            l_dataElements = jm_getDataElements_3__hIIN(jm_getRaster_0(l_newBufferedImage), l_index, l_index2, 0)
            If (jexc <> 0) Then
                Exit
            EndIf
            l_ax = jm_getAlpha_1__hO(l_colorModel, l_dataElements)
            If (jexc <> 0) Then
                Exit
            EndIf
            l_rx = jm_getRed_1__hO(l_colorModel, l_dataElements)
            If (jexc <> 0) Then
                Exit
            EndIf
            l_gx = jm_getGreen_1__hO(l_colorModel, l_dataElements)
            If (jexc <> 0) Then
                Exit
            EndIf
            l_bx = jm_getBlue_1__hO(l_colorModel, l_dataElements)
            If (jexc <> 0) Then
                Exit
            EndIf
            l_rx = jr_d2i(jd((jf(l_rx) * jf(l_r))))
            l_gx = jr_d2i(jd((jf(l_gx) * jf(l_g))))
            l_bx = jr_d2i(jd((jf(l_bx) * jf(l_b))))
            jm_setRGB_3__hIII(l_newBufferedImage, l_index, l_index2, (((((((jishl(l_ax, 24)) Or (jishl(l_rx, 16)))) Or (jishl(l_gx, 8)))) Or (l_bx))))
            If (jexc <> 0) Then
                Exit
            EndIf
        Forever
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ImageModifierUtil__m_setAlpha_4__pOOII%(this%, p_unusedOriginalImage%, p_image%, p_imageIndex%, p_alphaInt%)
    Local l_unusedOriginalImage%, l_image%, l_imageIndex%, l_alphaInt%, l_alpha%, l_newBufferedImage%
    Local l_width%, l_height%, l_raster%, l_index%, jfirst_N74573%, l_index2%, jfirst_N74581%
    l_unusedOriginalImage = p_unusedOriginalImage
    l_image = p_image
    l_imageIndex = p_imageIndex
    l_alphaInt = p_alphaInt
    l_alpha = jr_i8(l_alphaInt)
    l_newBufferedImage = jm_getBufferedImage_1__hO(ImageModifierUtil__uget_imageUtil(this), l_image)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_width = jm_getWidth_0(l_image)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_height = jm_getHeight_0(l_image)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_raster = jm_getAlphaRaster_0(l_newBufferedImage)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = 0
    jfirst_N74573 = 1
    Repeat
        If (Not jfirst_N74573) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N74573 = 0
        If (Not (l_index < l_width)) Then
            Exit
        EndIf
        l_index2 = 0
        jfirst_N74581 = 1
        Repeat
            If (Not jfirst_N74581) Then
                l_index2 = (l_index2 + 1)
            EndIf
            jfirst_N74581 = 0
            If (Not (l_index2 < l_height)) Then
                Exit
            EndIf
            jm_getPixel_3__hIIA(l_raster, l_index, l_index2, ImageModifierUtil__uget_colorArray(this))
            If (jexc <> 0) Then
                Exit
            EndIf
            jr_aset(ImageModifierUtil__uget_colorArray(this), 0, ((l_alpha And jr_aget(ImageModifierUtil__uget_colorArray(this), 0))))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_setPixel_3__hIIA(l_raster, l_index, l_index2, ImageModifierUtil__uget_colorArray(this))
            If (jexc <> 0) Then
                Exit
            EndIf
        Forever
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ImageModifierUtil__m_getImageArray_1__pA%(this%, p_originalImageArray%)
    Local l_originalImageArray%, l_newImageArray%, l_size%, l_originalImage%, l_index%, jfirst_N75156%
    Local l_image%, jt_0%, l_e%, l_commonStrings%
    l_originalImageArray = p_originalImageArray
    Repeat
        l_newImageArray = jr_newArray(jr_alen(l_originalImageArray))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_size = jr_alen(l_newImageArray)
        l_originalImage = 0
        l_index = 0
        jfirst_N75156 = 1
        Repeat
            If (Not jfirst_N75156) Then
                l_index = (l_index + 1)
            EndIf
            jfirst_N75156 = 0
            If (Not (l_index < l_size)) Then
                Exit
            EndIf
            l_originalImage = jr_aget(l_originalImageArray, l_index)
            If (jexc <> 0) Then
                Exit
            EndIf
            l_image = jm_createImageWH_2__hII(ImageCreationUtil__s_getInstance_0(), jm_getWidth_0(l_originalImage), jm_getHeight_0(l_originalImage))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_drawImage_4__hOIII(jm_getGraphics_0(l_image), l_originalImage, 0, 0, Anchor__sget_TOP_LEFT())
            If (jexc <> 0) Then
                Exit
            EndIf
            jr_aset(l_newImageArray, l_index, l_image)
            If (jexc <> 0) Then
                Exit
            EndIf
        Forever
        If (jexc <> 0) Then
            Exit
        EndIf
        Return l_newImageArray
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        l_commonStrings = CommonStrings__s_getInstance_0()
        If (jexc <> 0) Then
            Return 0
        EndIf
        PreLogUtil__s_putOE_4__hSOSU(jgetf_EXCEPTION(l_commonStrings), this, jr_str(jls_6bb88edb072ba070), l_e)
        If (jexc <> 0) Then
            Return 0
        EndIf
        Return l_originalImageArray
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ImageModifierUtil__m_handleImage_3__pAIO%(this%, p_imageArray%, p_index%, p_image%)
    Local l_imageArray%, l_index%, l_image%
    l_imageArray = p_imageArray
    l_index = p_index
    l_image = p_image
    Return 0
    Return 0
End Function
Function ImageModifierUtil__m_reset_0%(this%)
    Return 0
    Return 0
End Function
; jstr jls_6bb88edb072ba070 "getImageArray"

