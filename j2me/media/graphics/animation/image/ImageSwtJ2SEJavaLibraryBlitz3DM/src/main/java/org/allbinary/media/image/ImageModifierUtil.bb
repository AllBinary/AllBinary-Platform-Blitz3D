; jpackage org.allbinary.media.image
; jclass ImageModifierUtil extends Object
; jfield ImageModifierUtil logUtil imageCopyUtil features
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
    ImageModifierUtil__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageModifierUtil__uset_imageCopyUtil(this, ImageCopyUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageModifierUtil__uset_features(this, Features__s_getInstance_0())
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
    Local l_swtImage%, l_r%, l_g%, l_b%, l_width%, l_height%, l_imageData%, l_rx%, l_gx%, l_bx%
    Local l_index3%, l_index%, jfirst_N75051%, l_index2%, jfirst_N75059%
    l_unusedOriginalImage = p_unusedOriginalImage
    l_image = p_image
    l_imageIndex = p_imageIndex
    l_basicColor = p_basicColor
    l_newBufferedImage = 0
    If (jm_isMutable_0(l_image) <> 0) Then
        l_swtImage = l_image
        l_newBufferedImage = jm_getImage_0(l_swtImage)
        If (jexc <> 0) Then
            Return 0
        EndIf
    Else
        l_swtImage = l_image
        l_newBufferedImage = jm_getImage_0(l_swtImage)
        If (jexc <> 0) Then
            Return 0
        EndIf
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
    l_imageData = jm_getImageData_0(l_newBufferedImage)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jgetf_depth(l_imageData) = 24) Then
        l_rx = 0
        l_gx = 0
        l_bx = 0
        l_index3 = 0
        l_index = 0
        jfirst_N75051 = 1
        Repeat
            If (Not jfirst_N75051) Then
                l_index = (l_index + 1)
            EndIf
            jfirst_N75051 = 0
            If (Not (l_index < l_width)) Then
                Exit
            EndIf
            l_index2 = 0
            jfirst_N75059 = 1
            Repeat
                If (Not jfirst_N75059) Then
                    l_index2 = (l_index2 + 1)
                EndIf
                jfirst_N75059 = 0
                If (Not (l_index2 < l_height)) Then
                    Exit
                EndIf
                l_index3 = (((l_index2 * jgetf_bytesPerLine(l_imageData))) + ((l_index * 4)))
                l_rx = jishl((((jr_aget(jgetf_data(l_imageData), l_index3) And 255))), 16)
                If (jexc <> 0) Then
                    Exit
                EndIf
                l_gx = jishl((((jr_aget(jgetf_data(l_imageData), (l_index3 + 1)) And 255))), 8)
                If (jexc <> 0) Then
                    Exit
                EndIf
                l_bx = (((jr_aget(jgetf_data(l_imageData), (l_index3 + 2)) And 255)))
                If (jexc <> 0) Then
                    Exit
                EndIf
                If (((l_rx <> 0) Or (l_gx <> 0)) Or (l_bx <> 0)) Then
                    jr_aset(jgetf_data(l_imageData), l_index3, jr_i8(l_r))
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                    jr_aset(jgetf_data(l_imageData), (l_index3 + 1), jr_i8(l_g))
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                    jr_aset(jgetf_data(l_imageData), (l_index3 + 2), jr_i8(l_b))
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
    EndIf
    Return 0
    Return 0
End Function
Function ImageModifierUtil__m_changeColor_4__pOOIO%(this%, p_unusedOriginalImage%, p_image%, p_imageIndex%, p_basicColor%)
    Local l_unusedOriginalImage%, l_image%, l_imageIndex%, l_basicColor%, l_openGLESImage%, l_newBufferedImage%
    Local l_swtImage%, l_MAX%, l_r%, l_g%, l_b%, l_rx%, l_gx%, l_bx%, l_imageData%, l_size%
    Local l_index%, jfirst_N77046%
    l_unusedOriginalImage = p_unusedOriginalImage
    l_image = p_image
    l_imageIndex = p_imageIndex
    l_basicColor = p_basicColor
    If (jm_isFeature_1__hU(ImageModifierUtil__uget_features(this), jgetf_OPENGL(OpenGLFeatureFactory__s_getInstance_0())) <> 0) Then
        If (jm_getType_0(l_image) >= OpenGLESImage__sget_TYPE()) Then
            l_openGLESImage = SwtOpenGLESImageBridge__s_getOpenGLESImage_1__hO__xImage(l_image)
            If (jexc <> 0) Then
                Return 0
            EndIf
            jsetf_imageProcessor(l_openGLESImage, ModifierOpenGLESImageProcessor__s_getInstance_0())
            If (jexc <> 0) Then
                Return 0
            EndIf
            jsetf_redf(jgetf_openGLESImageProperties(l_openGLESImage), jm_getRedComponent_0(l_basicColor))
            If (jexc <> 0) Then
                Return 0
            EndIf
            jsetf_greenf(jgetf_openGLESImageProperties(l_openGLESImage), jm_getGreenComponent_0(l_basicColor))
            If (jexc <> 0) Then
                Return 0
            EndIf
            jsetf_bluef(jgetf_openGLESImageProperties(l_openGLESImage), jm_getBlueComponent_0(l_basicColor))
            If (jexc <> 0) Then
                Return 0
            EndIf
            Return 0
        EndIf
    EndIf
    l_newBufferedImage = 0
    If (jm_isMutable_0(l_image) <> 0) Then
        l_swtImage = l_image
        l_newBufferedImage = jm_getImage_0(l_swtImage)
        If (jexc <> 0) Then
            Return 0
        EndIf
    Else
        l_swtImage = l_image
        l_newBufferedImage = jm_getImage_0(l_swtImage)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    l_MAX = 1132396544
    l_r = jd((jf((jl2d(jgetf_red(l_basicColor)))) / jf(l_MAX)))
    l_g = jd((jf((jl2d(jgetf_green(l_basicColor)))) / jf(l_MAX)))
    l_b = jd((jf((jl2d(jgetf_blue(l_basicColor)))) / jf(l_MAX)))
    l_rx = 0
    l_gx = 0
    l_bx = 0
    l_imageData = jm_getImageData_0(l_newBufferedImage)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jgetf_depth(l_imageData) = 24) Then
        l_size = jr_alen(jgetf_data(l_imageData))
        l_index = 0
        jfirst_N77046 = 1
        Repeat
            If (Not jfirst_N77046) Then
                l_index = (l_index + 4)
            EndIf
            jfirst_N77046 = 0
            If (Not (l_index < l_size)) Then
                Exit
            EndIf
            l_rx = jishl((((jr_aget(jgetf_data(l_imageData), l_index) And 255))), 16)
            If (jexc <> 0) Then
                Exit
            EndIf
            l_gx = jishl((((jr_aget(jgetf_data(l_imageData), (l_index + 1)) And 255))), 8)
            If (jexc <> 0) Then
                Exit
            EndIf
            l_bx = (((jr_aget(jgetf_data(l_imageData), (l_index + 2)) And 255)))
            If (jexc <> 0) Then
                Exit
            EndIf
            l_rx = jr_d2i(jd((jf(l_rx) * jf(l_r))))
            l_gx = jr_d2i(jd((jf(l_gx) * jf(l_g))))
            l_bx = jr_d2i(jd((jf(l_bx) * jf(l_b))))
            jr_aset(jgetf_data(l_imageData), l_index, jr_i8(l_rx))
            If (jexc <> 0) Then
                Exit
            EndIf
            jr_aset(jgetf_data(l_imageData), (l_index + 1), jr_i8(l_gx))
            If (jexc <> 0) Then
                Exit
            EndIf
            jr_aset(jgetf_data(l_imageData), (l_index + 2), jr_i8(l_bx))
            If (jexc <> 0) Then
                Exit
            EndIf
        Forever
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function ImageModifierUtil__m_setAlpha_4__pOOII%(this%, p_unusedOriginalImage%, p_image%, p_imageIndex%, p_alphaInt%)
    Local l_unusedOriginalImage%, l_image%, l_imageIndex%, l_alphaInt%, l_openGLESImage%
    l_unusedOriginalImage = p_unusedOriginalImage
    l_image = p_image
    l_imageIndex = p_imageIndex
    l_alphaInt = p_alphaInt
    If (jm_isFeature_1__hU(ImageModifierUtil__uget_features(this), jgetf_OPENGL(OpenGLFeatureFactory__s_getInstance_0())) <> 0) Then
        If (jm_getType_0(l_image) >= OpenGLESImage__sget_TYPE()) Then
            l_openGLESImage = SwtOpenGLESImageBridge__s_getOpenGLESImage_1__hO__xImage(l_image)
            If (jexc <> 0) Then
                Return 0
            EndIf
            jsetf_imageProcessor(l_openGLESImage, ModifierOpenGLESImageProcessor__s_getInstance_0())
            If (jexc <> 0) Then
                Return 0
            EndIf
            jsetf_alphaf(jgetf_openGLESImageProperties(l_openGLESImage), jd((jf((jl2d(l_alphaInt))) / jf(1132396544))))
            Return 0
        EndIf
    EndIf
    jm_setAlphaSWT_2__hOI__xImage_int(this, l_image, l_alphaInt)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ImageModifierUtil__m_setAlphaSWT_2__pOI%(this%, p_image%, p_alphaInt%)
    Local l_image%, l_alphaInt%, l_alpha%, l_newBufferedImage%, l_swtImage%
    l_image = p_image
    l_alphaInt = p_alphaInt
    l_alpha = jr_i8(l_alphaInt)
    l_newBufferedImage = 0
    If (jm_isMutable_0(l_image) <> 0) Then
        l_swtImage = l_image
        l_newBufferedImage = jm_getImage_0(l_swtImage)
        If (jexc <> 0) Then
            Return 0
        EndIf
    Else
        l_swtImage = l_image
        l_newBufferedImage = jm_getImage_0(l_swtImage)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    jsetf_alpha(jm_getImageData_0(l_newBufferedImage), l_alpha)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ImageModifierUtil__m_getImageArray_1__pA%(this%, p_originalImageArray%)
    Local l_originalImageArray%, l_newImageArray%, l_size%, l_originalImage%, l_index%, jfirst_N78809%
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
        jfirst_N78809 = 1
        Repeat
            If (Not jfirst_N78809) Then
                l_index = (l_index + 1)
            EndIf
            jfirst_N78809 = 0
            If (Not (l_index < l_size)) Then
                Exit
            EndIf
            l_originalImage = jr_aget(l_originalImageArray, l_index)
            If (jexc <> 0) Then
                Exit
            EndIf
            l_image = jm_createImage_1__hO__xImage(ImageModifierUtil__uget_imageCopyUtil(this), l_originalImage)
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

