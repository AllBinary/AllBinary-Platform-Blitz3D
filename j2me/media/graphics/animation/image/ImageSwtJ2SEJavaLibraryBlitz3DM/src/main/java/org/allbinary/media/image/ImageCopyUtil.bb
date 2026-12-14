; jpackage org.allbinary.media.image
; jclass ImageCopyUtil extends Object
; jfield ImageCopyUtil logUtil commonStrings gameFeatureFactory features openGLFeatureFactory openGLUtil openGLESImageExclusionUtil NO_COPY UNABLE INFORMATION LEADERBOARD
Global ImageCopyUtil__sinit% = 0
Global ImageCopyUtil__sv_instance% = 0
Function ImageCopyUtil__sget_instance%()
    ImageCopyUtil__clinit()
    Return ImageCopyUtil__sv_instance
    Return 0
End Function
Function ImageCopyUtil__sset_instance%(v%)
    ImageCopyUtil__clinit()
    ImageCopyUtil__sv_instance = v
    Return v
    Return 0
End Function
Function ImageCopyUtil__clinit%()
    If (ImageCopyUtil__sinit <> 0) Then
        Return 0
    EndIf
    ImageCopyUtil__sinit = 1
    Object__clinit()
    ImageCopyUtil__sv_instance = ImageCopyUtil__new_0()
    Return 0
    Return 0
End Function
Function ImageCopyUtil__initFields%(this%)
    ImageCopyUtil__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageCopyUtil__uset_commonStrings(this, CommonStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageCopyUtil__uset_gameFeatureFactory(this, GameFeatureFactory__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageCopyUtil__uset_features(this, Features__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageCopyUtil__uset_openGLFeatureFactory(this, OpenGLFeatureFactory__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageCopyUtil__uset_openGLUtil(this, OpenGLUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageCopyUtil__uset_openGLESImageExclusionUtil(this, OpenGLESImageExclusionUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageCopyUtil__uset_NO_COPY(this, jr_str(jls_a41b5608ca335377))
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageCopyUtil__uset_UNABLE(this, jr_str(jls_bef2e53ec13a7f72))
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageCopyUtil__uset_INFORMATION(this, jr_str(jls_ec97a64021d52f9a))
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageCopyUtil__uset_LEADERBOARD(this, jr_str(jls_58317cd236f36059))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ImageCopyUtil__s_getInstance_0%()
    ImageCopyUtil__clinit()
    Return ImageCopyUtil__sget_instance()
    Return 0
    Return 0
End Function
Function ImageCopyUtil__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageCopyUtil__initFields(this)
    Return 0
    Return 0
End Function
Function ImageCopyUtil__new_0%()
    Local this%
    ImageCopyUtil__clinit()
    this = jnew(jcid_ImageCopyUtil, jsize_ImageCopyUtil)
    ImageCopyUtil__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ImageCopyUtil__m_createImageForRotation_1__pO%(this%, p_originalImage%)
    Local l_originalImage%, l_image%
    l_originalImage = p_originalImage
    If (jm_isFeature_1__hU(ImageCopyUtil__uget_features(this), jgetf_OPENGL(ImageCopyUtil__uget_openGLFeatureFactory(this))) <> 0) Then
        l_image = l_originalImage
        l_image = SwtOpenGLESImageBridge__s_addImage_2__hOO(ImageCopyUtil__uget_openGLUtil(this), l_image)
        If (jexc <> 0) Then
            Return 0
        EndIf
        Return l_image
    Else
        Return jm_createImage_1__hO__xImage(this, l_originalImage)
    EndIf
    Return 0
    Return 0
End Function
Function ImageCopyUtil__m_createImage_1__pO%(this%, p_originalImage%)
    Local l_originalImage%, l_originalImage2%, l_openGLESImage%, l_image%, l_originalMutableImage%
    Local l_originalImmutableImage%
    l_originalImage = p_originalImage
    If (jm_isFeature_1__hU(ImageCopyUtil__uget_features(this), jgetf_POST_IMAGE_LOADING_MODIFICATION(ImageCopyUtil__uget_gameFeatureFactory(this))) = 0) Then
        jm_putF_3__hSOS(ImageCopyUtil__uget_logUtil(this), ImageCopyUtil__uget_NO_COPY(this), this, jgetf_CONSTRUCTOR(ImageCopyUtil__uget_commonStrings(this)))
        If (jexc <> 0) Then
            Return 0
        EndIf
        Return l_originalImage
    EndIf
    l_originalImage2 = l_originalImage
    If (jm_isFeature_1__hU(ImageCopyUtil__uget_features(this), jgetf_OPENGL(ImageCopyUtil__uget_openGLFeatureFactory(this))) <> 0) Then
        If (jm_getType_0(l_originalImage) >= OpenGLESImage__sget_TYPE()) Then
            l_openGLESImage = SwtOpenGLESImageBridge__s_getOpenGLESImage_1__hO__xImage(l_originalImage)
            If (jexc <> 0) Then
                Return 0
            EndIf
            l_originalImage2 = SwtOpenGLESImageBridge__s_getBitmapImage_1__hO__xOpenGLESImage(l_openGLESImage)
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
    EndIf
    l_image = 0
    If (jm_isMutable_0(l_originalImage2) <> 0) Then
        l_originalMutableImage = l_originalImage2
        l_image = SwtMutableImage__new_1(SwtDeviceComponent__s_createImage_1__hU(jm_getImageData_0(jgetf_image(l_originalMutableImage))))
        If (jexc <> 0) Then
            Return 0
        EndIf
    Else
        l_originalImmutableImage = l_originalImage2
        l_image = SwtMutableImage__new_1(SwtDeviceComponent__s_createImage_1__hU(jm_getImageData_0(jgetf_image(l_originalImmutableImage))))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    l_image = SwtOpenGLESImageBridge__s_addImage_2__hOO(ImageCopyUtil__uget_openGLUtil(this), l_image)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_image
    Return 0
    Return 0
End Function
Function ImageCopyUtil__m_createImageWH_4__pOIIZ%(this%, p_originalImage%, p_width%, p_height%, p_mutable%)
    Local l_originalImage%, l_width%, l_height%, l_mutable%, l_originalImage2%, l_openGLESImage%
    Local l_image%, l_originalMutableImage%, l_imageData2%, l_imageData%, l_originalImmutableImage%
    l_originalImage = p_originalImage
    l_width = p_width
    l_height = p_height
    l_mutable = p_mutable
    l_originalImage2 = l_originalImage
    If (jm_isFeature_1__hU(ImageCopyUtil__uget_features(this), jgetf_POST_IMAGE_LOADING_MODIFICATION(ImageCopyUtil__uget_gameFeatureFactory(this))) = 0) Then
        jm_putF_3__hSOS(ImageCopyUtil__uget_logUtil(this), ImageCopyUtil__uget_NO_COPY(this), this, jgetf_CONSTRUCTOR(ImageCopyUtil__uget_commonStrings(this)))
        If (jexc <> 0) Then
            Return 0
        EndIf
        Return l_originalImage
    EndIf
    If (jm_isFeature_1__hU(ImageCopyUtil__uget_features(this), jgetf_OPENGL(ImageCopyUtil__uget_openGLFeatureFactory(this))) <> 0) Then
        If (SwtOpenGLESImageBridge__s_isCustomScaling_2__hOO(ImageCopyUtil__uget_openGLESImageExclusionUtil(this), l_originalImage) <> 0) Then
            Return jm_createImage2_4__hOIIZ__xImage_int_int_boolean(this, l_originalImage, l_width, l_height, l_mutable)
        EndIf
        If (jm_getType_0(l_originalImage) >= OpenGLESImage__sget_TYPE()) Then
            l_openGLESImage = SwtOpenGLESImageBridge__s_getOpenGLESImage_1__hO__xImage(l_originalImage)
            If (jexc <> 0) Then
                Return 0
            EndIf
            l_originalImage2 = SwtOpenGLESImageBridge__s_getBitmapImage_1__hO__xOpenGLESImage(l_openGLESImage)
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
    EndIf
    l_image = 0
    If ((jm_isMutable_0(l_originalImage2) <> 0) And (l_mutable <> 0)) Then
        l_originalMutableImage = l_originalImage2
        If (jm_getImage_0(l_originalMutableImage) <> 0) Then
            l_imageData2 = jm_getImageData_0(jgetf_image(l_originalMutableImage))
            If (jexc <> 0) Then
                Return 0
            EndIf
            l_imageData = jm_scaledTo_2__hII(l_imageData2, l_width, l_height)
            If (jexc <> 0) Then
                Return 0
            EndIf
            l_image = SwtMutableImage__new_1(SwtDeviceComponent__s_createImage_1__hO__xImageData(l_imageData))
            If (jexc <> 0) Then
                Return 0
            EndIf
        Else
            l_image = SwtMutableImage__new_2(jm_getName_0(l_originalMutableImage), PostLoadSwtMutableImageProcessor__new_1(l_originalMutableImage))
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
    Else
        l_originalImmutableImage = l_originalImage2
        If (jm_getImage_0(l_originalImmutableImage) <> 0) Then
            l_imageData2 = jm_getImageData_0(jgetf_image(l_originalImmutableImage))
            If (jexc <> 0) Then
                Return 0
            EndIf
            If ((l_width > 0) And (l_height > 0)) Then
                l_imageData = jm_scaledTo_2__hII(l_imageData2, l_width, l_height)
                If (jexc <> 0) Then
                    Return 0
                EndIf
                l_image = SwtImmutableImage__new_2(jm_getName_0(l_originalImage), SwtDeviceComponent__s_createImage_1__hO__xImageData(l_imageData))
                If (jexc <> 0) Then
                    Return 0
                EndIf
            Else
                jm_putF_3__hSOS(ImageCopyUtil__uget_logUtil(this), ImageCopyUtil__uget_UNABLE(this), this, jgetf_CONSTRUCTOR(ImageCopyUtil__uget_commonStrings(this)))
                If (jexc <> 0) Then
                    Return 0
                EndIf
                l_image = SwtImmutableImage__new_2(jm_getName_0(l_originalImmutableImage), PostLoadSwtImmutableImageProcessor__new_1(l_originalImmutableImage))
                If (jexc <> 0) Then
                    Return 0
                EndIf
            EndIf
        Else
            l_image = SwtImmutableImage__new_2(jm_getName_0(l_originalImmutableImage), PostLoadSwtImmutableImageProcessor__new_1(l_originalImmutableImage))
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
    EndIf
    l_image = SwtOpenGLESImageBridge__s_addImage_2__hOO(ImageCopyUtil__uget_openGLUtil(this), l_image)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_image
    Return 0
    Return 0
End Function
Function ImageCopyUtil__m_createImage2_4__pOIIZ%(this%, p_originalImage%, p_width%, p_height%, p_mutable%)
    Local l_originalImage%, l_width%, l_height%, l_mutable%, l_originalImage2%, l_image%, l_displayInfoSingleton%
    Local l_openGLESImage%, l_openGLESImageProperties%, l_openGLWidth%, l_openGLHeight%, l_openGLESDeviceImageTranslate%
    Local l_originalMutableImage%, l_imageData2%, l_imageData%, l_originalImmutableImage%
    l_originalImage = p_originalImage
    l_width = p_width
    l_height = p_height
    l_mutable = p_mutable
    l_originalImage2 = l_originalImage
    If (jm_isFeature_1__hU(ImageCopyUtil__uget_features(this), jgetf_POST_IMAGE_LOADING_MODIFICATION(ImageCopyUtil__uget_gameFeatureFactory(this))) = 0) Then
        jm_putF_3__hSOS(ImageCopyUtil__uget_logUtil(this), ImageCopyUtil__uget_NO_COPY(this), this, jgetf_CONSTRUCTOR(ImageCopyUtil__uget_commonStrings(this)))
        If (jexc <> 0) Then
            Return 0
        EndIf
        Return l_originalImage
    EndIf
    l_image = 0
    If (jm_isFeature_1__hU(ImageCopyUtil__uget_features(this), jgetf_OPENGL(ImageCopyUtil__uget_openGLFeatureFactory(this))) <> 0) Then
        l_displayInfoSingleton = DisplayInfoSingleton__s_getInstance_0()
        If (jexc <> 0) Then
            Return 0
        EndIf
        If (jm_getType_0(l_originalImage) >= OpenGLESImage__sget_TYPE()) Then
            l_openGLESImage = SwtOpenGLESImageBridge__s_getOpenGLESImage_1__hO__xImage(l_originalImage)
            If (jexc <> 0) Then
                Return 0
            EndIf
            l_openGLESImageProperties = jgetf_openGLESImageProperties(l_openGLESImage)
            l_openGLWidth = jm_getWidth_0(jgetf_openGLBitmap(l_openGLESImage))
            If (jexc <> 0) Then
                Return 0
            EndIf
            l_openGLHeight = jm_getHeight_0(jgetf_openGLBitmap(l_openGLESImage))
            If (jexc <> 0) Then
                Return 0
            EndIf
            jsetf_scaleX2(l_openGLESImageProperties, (jd((jf((jl2d(l_width))) / jf(jl2d(l_openGLWidth))))))
            jsetf_scaleX(l_openGLESImageProperties, jgetf_scaleX2(l_openGLESImageProperties))
            jsetf_scaleY2(l_openGLESImageProperties, (jd((jf((jl2d(l_height))) / jf(jl2d(l_openGLHeight))))))
            jsetf_scaleY(l_openGLESImageProperties, jgetf_scaleY2(l_openGLESImageProperties))
            jsetf_scaleX(l_openGLESImageProperties, jd((jf(jgetf_scaleX(l_openGLESImageProperties)) * jf(1061158912))))
            jsetf_scaleY(l_openGLESImageProperties, jd((jf(jgetf_scaleY(l_openGLESImageProperties)) * jf(1061158912))))
            If (jirem(jm_getHeight_0(l_originalImage), 2) <> 0) Then
                jsetf_scaleX2(l_openGLESImageProperties, jd((jf(jgetf_scaleX2(l_openGLESImageProperties)) + jf(jd((jf(1065353216) / jf(jl2d(l_openGLWidth))))))))
                jsetf_scaleY2(l_openGLESImageProperties, jd((jf(jgetf_scaleY2(l_openGLESImageProperties)) + jf(jd((jf(1065353216) / jf(jl2d(l_openGLHeight))))))))
            EndIf
            l_image = SwtOpenGLESImageBridge__s_asImage_1__hO__xOpenGLESImage(l_openGLESImage)
            If (jexc <> 0) Then
                Return 0
            EndIf
        Else
            l_image = l_originalImage
            l_openGLESImage = SwtOpenGLESImageBridge__s_getOpenGLESImage_1__hU(SwtOpenGLESImageBridge__s_addImage_2__hOO(ImageCopyUtil__uget_openGLUtil(this), l_image))
            If (jexc <> 0) Then
                Return 0
            EndIf
            l_openGLESImageProperties = jgetf_openGLESImageProperties(l_openGLESImage)
            jsetf_scaleX2(l_openGLESImageProperties, (jd((jf((jl2d(l_width))) / jf(jl2d(jm_getWidth_0(l_openGLESImage)))))))
            jsetf_scaleX(l_openGLESImageProperties, jgetf_scaleX2(l_openGLESImageProperties))
            If (jexc <> 0) Then
                Return 0
            EndIf
            jsetf_scaleY2(l_openGLESImageProperties, (jd((jf((jl2d(l_height))) / jf(jl2d(jm_getHeight_0(l_openGLESImage)))))))
            jsetf_scaleY(l_openGLESImageProperties, jgetf_scaleY2(l_openGLESImageProperties))
            If (jexc <> 0) Then
                Return 0
            EndIf
            If (jm_startsWith_1__hS(jm_getName_0(l_image), ImageCopyUtil__uget_INFORMATION(this)) <> 0) Then
                jsetf_openGLESImageTranslate(l_openGLESImage, OpenGLESDeviceImageTranslate__new_0())
                If (jexc <> 0) Then
                    Return 0
                EndIf
                l_openGLESDeviceImageTranslate = jgetf_openGLESImageTranslate(l_openGLESImage)
                jsetf_translateX(l_openGLESDeviceImageTranslate, jd((jf(jd((jf(jl2d(jm_getLastWidth_0(l_displayInfoSingleton))) / jf(1068708659)))) / jf(jgetf_scaleX(l_openGLESImageProperties)))))
                If (jexc <> 0) Then
                    Return 0
                EndIf
                jsetf_translateY(l_openGLESDeviceImageTranslate, jd((jf(jl2d(jidiv(jm_getLastHeight_0(l_displayInfoSingleton), 4))) / jf(jgetf_scaleY(l_openGLESImageProperties)))))
                If (jexc <> 0) Then
                    Return 0
                EndIf
                jsetf_scaleX(l_openGLESImageProperties, jd((jf(jgetf_scaleX(l_openGLESImageProperties)) * jf(1048576000))))
                jsetf_scaleY(l_openGLESImageProperties, jd((jf(jgetf_scaleY(l_openGLESImageProperties)) * jf(1048576000))))
            Else
                jsetf_scaleX(l_openGLESImageProperties, jd((jf(jgetf_scaleX(l_openGLESImageProperties)) * jf(1061158912))))
                jsetf_scaleY(l_openGLESImageProperties, jd((jf(jgetf_scaleY(l_openGLESImageProperties)) * jf(1061158912))))
                If (jm_startsWith_1__hS(jm_getName_0(l_image), ImageCopyUtil__uget_LEADERBOARD(this)) <> 0) Then
                    jsetf_openGLESImageTranslate(l_openGLESImage, OpenGLESDeviceImageTranslate__new_0())
                    If (jexc <> 0) Then
                        Return 0
                    EndIf
                    l_openGLESDeviceImageTranslate = jgetf_openGLESImageTranslate(l_openGLESImage)
                    jsetf_translateX(l_openGLESDeviceImageTranslate, jd((jf(jl2d(jidiv((0 - jm_getLastWidth_0(l_displayInfoSingleton)), 40))) / jf(jgetf_scaleX(l_openGLESImageProperties)))))
                    If (jexc <> 0) Then
                        Return 0
                    EndIf
                EndIf
                If (jm_startsWith_1__hS(jm_getName_0(l_image), ImageCopyUtil__uget_LEADERBOARD(this)) <> 0) Then
                Else
                    jsetf_scaleX(l_openGLESImageProperties, 1065353216)
                    jsetf_scaleY(l_openGLESImageProperties, 1065353216)
                EndIf
            EndIf
            l_image = SwtOpenGLESImageBridge__s_asImage_1__hO__xOpenGLESImage(l_openGLESImage)
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
    Else
        If ((jm_isMutable_0(l_originalImage2) <> 0) And (l_mutable <> 0)) Then
            l_originalMutableImage = l_originalImage2
            If (jm_getImage_0(l_originalMutableImage) <> 0) Then
                l_imageData2 = jm_getImageData_0(jgetf_image(l_originalMutableImage))
                If (jexc <> 0) Then
                    Return 0
                EndIf
                l_imageData = jm_scaledTo_2__hII(l_imageData2, l_width, l_height)
                If (jexc <> 0) Then
                    Return 0
                EndIf
                l_image = SwtMutableImage__new_1(SwtDeviceComponent__s_createImage_1__hO__xImageData(l_imageData))
                If (jexc <> 0) Then
                    Return 0
                EndIf
            Else
                l_image = SwtMutableImage__new_2(jm_getName_0(l_originalMutableImage), PostLoadSwtMutableImageProcessor__new_1(l_originalMutableImage))
                If (jexc <> 0) Then
                    Return 0
                EndIf
            EndIf
        Else
            l_originalImmutableImage = l_originalImage2
            If (jm_getImage_0(l_originalImmutableImage) <> 0) Then
                l_imageData2 = jm_getImageData_0(jgetf_image(l_originalImmutableImage))
                If (jexc <> 0) Then
                    Return 0
                EndIf
                l_imageData = jm_scaledTo_2__hII(l_imageData2, l_width, l_height)
                If (jexc <> 0) Then
                    Return 0
                EndIf
                l_image = SwtImmutableImage__new_2(jm_getName_0(l_originalImage), SwtDeviceComponent__s_createImage_1__hO__xImageData(l_imageData))
                If (jexc <> 0) Then
                    Return 0
                EndIf
            Else
                l_image = SwtImmutableImage__new_2(jm_getName_0(l_originalImmutableImage), PostLoadSwtImmutableImageProcessor__new_1(l_originalImmutableImage))
                If (jexc <> 0) Then
                    Return 0
                EndIf
            EndIf
        EndIf
        l_image = SwtOpenGLESImageBridge__s_addImage_2__hOO(ImageCopyUtil__uget_openGLUtil(this), l_image)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return l_image
    Return 0
    Return 0
End Function
Function ImageCopyUtil__m_createImageScale_3__pODZ%(this%, p_originalImage%, p_canvasScale%, p_resize%)
    Local l_originalImage%, l_canvasScale%, l_resize%, l_newWidth%, l_newHeight%, l_image%, l_originalImageData%
    Local l_mutableImage2%, l_halfWidthDelta%, l_halfHeightDelta%, l_originalPixelArray%, l_newPixelArray%
    Local l_width%, l_height%, l_i%, jfirst_N91888%, l_index%, jfirst_N92038%, l_index2%, jfirst_N92046%
    Local l_originalImmutableImage%, jfirst_N90734%, jfirst_N90884%, jfirst_N90892%
    l_originalImage = p_originalImage
    l_canvasScale = p_canvasScale
    l_resize = p_resize
    If (jm_isFeature_1__hU(ImageCopyUtil__uget_features(this), jgetf_POST_IMAGE_LOADING_MODIFICATION(ImageCopyUtil__uget_gameFeatureFactory(this))) = 0) Then
        jm_putF_3__hSOS(ImageCopyUtil__uget_logUtil(this), ImageCopyUtil__uget_NO_COPY(this), this, jgetf_CONSTRUCTOR(ImageCopyUtil__uget_commonStrings(this)))
        If (jexc <> 0) Then
            Return 0
        EndIf
        Return l_originalImage
    EndIf
    l_newWidth = jr_d2i((jd((jf(jl2d(jm_getWidth_0(l_originalImage))) * jf(l_canvasScale)))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_newHeight = jr_d2i((jd((jf(jl2d(jm_getHeight_0(l_originalImage))) * jf(l_canvasScale)))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_resize <> 0) Then
        If (l_newWidth < l_newHeight) Then
            l_newWidth = l_newHeight
        EndIf
        If (l_newHeight < l_newWidth) Then
            l_newHeight = l_newWidth
        EndIf
    EndIf
    l_image = jm_createImageWH_4__hOIIZ__xImage_int_int_boolean(this, l_originalImage, l_newWidth, l_newHeight, 1)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_isMutable_0(l_image) <> 0) Then
        l_originalImageData = jm_getImageData_0((jm_getImage_0(l_originalImage)))
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_mutableImage2 = l_image
        l_halfWidthDelta = jidiv(((l_newWidth - jm_getWidth_0(l_originalImage))), 2)
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_halfHeightDelta = jidiv(((l_newHeight - jm_getHeight_0(l_originalImage))), 2)
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_originalPixelArray = jr_newArray((jm_getWidth_0(l_originalImage) * jm_getHeight_0(l_originalImage)))
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_newPixelArray = jr_newArray((jm_getWidth_0(l_image) * jm_getHeight_0(l_image)))
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_width = jm_getWidth_0(l_originalImage)
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_height = jm_getHeight_0(l_originalImage)
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_i = 0
        jfirst_N91888 = 1
        Repeat
            If (Not jfirst_N91888) Then
                l_i = (l_i + 1)
            EndIf
            jfirst_N91888 = 0
            If (Not (l_i < l_height)) Then
                Exit
            EndIf
            jm_getPixels_5__hIIIAI(l_originalImageData, 0, l_i, l_width, l_originalPixelArray, ((l_i * l_width)))
            If (jexc <> 0) Then
                Exit
            EndIf
        Forever
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_index = l_halfWidthDelta
        jfirst_N92038 = 1
        Repeat
            If (Not jfirst_N92038) Then
                l_index = (l_index + 1)
            EndIf
            jfirst_N92038 = 0
            If (Not (l_index < l_width)) Then
                Exit
            EndIf
            l_index2 = l_halfHeightDelta
            jfirst_N92046 = 1
            Repeat
                If (Not jfirst_N92046) Then
                    l_index2 = (l_index2 + 1)
                EndIf
                jfirst_N92046 = 0
                If (Not (l_index2 < l_height)) Then
                    Exit
                EndIf
                jr_aset(l_newPixelArray, (l_index + ((l_index2 * l_width))), jr_aget(l_originalPixelArray, (((l_index - l_halfWidthDelta)) + ((((l_index2 - l_halfHeightDelta)) * l_width)))))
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
        jm_setPixels_5__hIIIAI(jm_getImageData_0((jm_getImage_0(l_mutableImage2))), 0, 0, jm_getWidth_0(l_image), l_newPixelArray, 0)
        If (jexc <> 0) Then
            Return 0
        EndIf
        Return l_image
    Else
        l_originalImmutableImage = l_image
        l_originalImageData = jm_getImageData_0((jm_getImage_0(l_originalImage)))
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_halfWidthDelta = jidiv(((l_newWidth - jm_getWidth_0(l_originalImage))), 2)
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_halfHeightDelta = jidiv(((l_newHeight - jm_getHeight_0(l_originalImage))), 2)
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_originalPixelArray = jr_newArray((jm_getWidth_0(l_originalImage) * jm_getHeight_0(l_originalImage)))
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_newPixelArray = jr_newArray((jm_getWidth_0(l_image) * jm_getHeight_0(l_image)))
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_width = jm_getWidth_0(l_originalImage)
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_height = jm_getHeight_0(l_originalImage)
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_i = 0
        jfirst_N90734 = 1
        Repeat
            If (Not jfirst_N90734) Then
                l_i = (l_i + 1)
            EndIf
            jfirst_N90734 = 0
            If (Not (l_i < l_height)) Then
                Exit
            EndIf
            jm_getPixels_5__hIIIAI(l_originalImageData, 0, l_i, l_width, l_originalPixelArray, ((l_i * l_width)))
            If (jexc <> 0) Then
                Exit
            EndIf
        Forever
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_index = l_halfWidthDelta
        jfirst_N90884 = 1
        Repeat
            If (Not jfirst_N90884) Then
                l_index = (l_index + 1)
            EndIf
            jfirst_N90884 = 0
            If (Not (l_index < l_width)) Then
                Exit
            EndIf
            l_index2 = l_halfHeightDelta
            jfirst_N90892 = 1
            Repeat
                If (Not jfirst_N90892) Then
                    l_index2 = (l_index2 + 1)
                EndIf
                jfirst_N90892 = 0
                If (Not (l_index2 < l_height)) Then
                    Exit
                EndIf
                jr_aset(l_newPixelArray, (l_index + ((l_index2 * l_width))), jr_aget(l_originalPixelArray, (((l_index - l_halfWidthDelta)) + ((((l_index2 - l_halfHeightDelta)) * l_width)))))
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
        jm_setPixels_5__hIIIAI(jm_getImageData_0((jm_getImage_0(l_originalImmutableImage))), 0, 0, jm_getWidth_0(l_image), l_newPixelArray, 0)
        If (jexc <> 0) Then
            Return 0
        EndIf
        Return l_image
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_58317cd236f36059 "leaderboard"
; jstr jls_a41b5608ca335377 "SWT should not copy images after initial loading as the alpha is not honored"
; jstr jls_bef2e53ec13a7f72 "Unable to scale image without dimensions"
; jstr jls_ec97a64021d52f9a "about_"

