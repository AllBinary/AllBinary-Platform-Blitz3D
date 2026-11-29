; jpackage org.allbinary.animation.image.sprite
; jclass ImageCaptionIndexedAnimationFactory extends Object implements AnimationInterfaceFactoryInterface
; jfield ImageCaptionIndexedAnimationFactory animationFactoryImageScaleUtil animationFactorySpriteScaleUtil captionImage spriteMovieImage frameWidth frameHeight captionDx captionDy dx dy time soundInterface scaleProperties animationBehaviorFactory
Global ImageCaptionIndexedAnimationFactory__sinit% = 0
Function ImageCaptionIndexedAnimationFactory__clinit%()
    If (ImageCaptionIndexedAnimationFactory__sinit <> 0) Then
        Return 0
    EndIf
    ImageCaptionIndexedAnimationFactory__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function ImageCaptionIndexedAnimationFactory__initFields%(this%)
    ImageCaptionIndexedAnimationFactory__uset_animationFactoryImageScaleUtil(this, AnimationFactoryImageScaleUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageCaptionIndexedAnimationFactory__uset_animationFactorySpriteScaleUtil(this, AnimationFactorySpriteScaleUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageCaptionIndexedAnimationFactory__uset_scaleProperties(this, ScaleProperties__sget_instance())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ImageCaptionIndexedAnimationFactory__init_11%(this%, p_captionImage%, p_spriteMovieImage%, p_soundInterface%, p_frameWidth%, p_frameHeight%, p_captionDx%, p_captionDy%, p_dx%, p_dy%, p_time%, p_animationBehaviorFactory%)
    Local l_captionImage%, l_spriteMovieImage%, l_soundInterface%, l_frameWidth%, l_frameHeight%
    Local l_captionDx%, l_captionDy%, l_dx%, l_dy%, l_time%, l_animationBehaviorFactory%
    l_captionImage = p_captionImage
    l_spriteMovieImage = p_spriteMovieImage
    l_soundInterface = p_soundInterface
    l_frameWidth = p_frameWidth
    l_frameHeight = p_frameHeight
    l_captionDx = p_captionDx
    l_captionDy = p_captionDy
    l_dx = p_dx
    l_dy = p_dy
    l_time = p_time
    l_animationBehaviorFactory = p_animationBehaviorFactory
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageCaptionIndexedAnimationFactory__initFields(this)
    If (l_animationBehaviorFactory = AnimationBehaviorFactory__s_getInstance_0()) Then
        ForcedLogUtil__s_log_2__hSO(jr_str(jls_2ee170a416f13c69), this)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    ImageCaptionIndexedAnimationFactory__uset_captionImage(this, l_captionImage)
    ImageCaptionIndexedAnimationFactory__uset_spriteMovieImage(this, l_spriteMovieImage)
    ImageCaptionIndexedAnimationFactory__uset_frameWidth(this, l_frameWidth)
    ImageCaptionIndexedAnimationFactory__uset_frameHeight(this, l_frameHeight)
    ImageCaptionIndexedAnimationFactory__uset_captionDx(this, l_captionDx)
    ImageCaptionIndexedAnimationFactory__uset_captionDy(this, l_captionDy)
    ImageCaptionIndexedAnimationFactory__uset_dx(this, l_dx)
    ImageCaptionIndexedAnimationFactory__uset_dy(this, l_dy)
    ImageCaptionIndexedAnimationFactory__uset_time(this, l_time)
    ImageCaptionIndexedAnimationFactory__uset_soundInterface(this, l_soundInterface)
    ImageCaptionIndexedAnimationFactory__uset_animationBehaviorFactory(this, l_animationBehaviorFactory)
    Return 0
    Return 0
End Function
Function ImageCaptionIndexedAnimationFactory__new_11%(p_captionImage%, p_spriteMovieImage%, p_soundInterface%, p_frameWidth%, p_frameHeight%, p_captionDx%, p_captionDy%, p_dx%, p_dy%, p_time%, p_animationBehaviorFactory%)
    Local this%
    ImageCaptionIndexedAnimationFactory__clinit()
    this = jnew(jcid_ImageCaptionIndexedAnimationFactory, jsize_ImageCaptionIndexedAnimationFactory)
    ImageCaptionIndexedAnimationFactory__init_11(this, p_captionImage, p_spriteMovieImage, p_soundInterface, p_frameWidth, p_frameHeight, p_captionDx, p_captionDy, p_dx, p_dy, p_time, p_animationBehaviorFactory)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ImageCaptionIndexedAnimationFactory__m_getInstance_1__pI%(this%, p_instanceId%)
    Local l_instanceId%, l_scaledImage%, l_animationInterface%, l_sprite%, l_movieIndexedAnimationInterface%
    Local l_player%
    l_instanceId = p_instanceId
    l_scaledImage = jm_createImage_5__hOIIII(ImageCaptionIndexedAnimationFactory__uget_animationFactoryImageScaleUtil(this), ImageCaptionIndexedAnimationFactory__uget_captionImage(this), jm_getWidth_0(ImageCaptionIndexedAnimationFactory__uget_captionImage(this)), jm_getHeight_0(ImageCaptionIndexedAnimationFactory__uget_captionImage(this)), jgetf_scaleWidth(ImageCaptionIndexedAnimationFactory__uget_scaleProperties(this)), jgetf_scaleHeight(ImageCaptionIndexedAnimationFactory__uget_scaleProperties(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_animationInterface = ImageAnimation__new_2(l_scaledImage, jm_getOrCreateInstance_0(ImageCaptionIndexedAnimationFactory__uget_animationBehaviorFactory(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_sprite = jm_createImage_5__hOIIII(ImageCaptionIndexedAnimationFactory__uget_animationFactorySpriteScaleUtil(this), ImageCaptionIndexedAnimationFactory__uget_spriteMovieImage(this), ImageCaptionIndexedAnimationFactory__uget_frameWidth(this), ImageCaptionIndexedAnimationFactory__uget_frameHeight(this), jgetf_scaleWidth(ImageCaptionIndexedAnimationFactory__uget_scaleProperties(this)), jgetf_scaleHeight(ImageCaptionIndexedAnimationFactory__uget_scaleProperties(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_movieIndexedAnimationInterface = SpriteIndexedAnimation__new_4(l_sprite, ImageCaptionIndexedAnimationFactory__uget_spriteMovieImage(this), jgetf_ZERO_ARRAY(BasicColorUtil__s_getInstance_0()), jm_getOrCreateInstance_0(ImageCaptionIndexedAnimationFactory__uget_animationBehaviorFactory(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_player = jm_getPlayerP_0(ImageCaptionIndexedAnimationFactory__uget_soundInterface(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_player = 0) Then
        jthrow(Exception__new_1(jr_str(jls_6533e7c9a91f6daf)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return CaptionIndexedAnimation__new_9(l_animationInterface, l_movieIndexedAnimationInterface, l_player, ImageCaptionIndexedAnimationFactory__uget_captionDx(this), ImageCaptionIndexedAnimationFactory__uget_captionDy(this), ImageCaptionIndexedAnimationFactory__uget_dx(this), ImageCaptionIndexedAnimationFactory__uget_dy(this), ImageCaptionIndexedAnimationFactory__uget_time(this), jm_getOrCreateInstance_0(ImageCaptionIndexedAnimationFactory__uget_animationBehaviorFactory(this)))
    Return 0
    Return 0
End Function
Function ImageCaptionIndexedAnimationFactory__m_setInitialScale_1__pO%(this%, p_scaleProperties%)
    Local l_scaleProperties%
    l_scaleProperties = p_scaleProperties
    ImageCaptionIndexedAnimationFactory__uset_scaleProperties(this, l_scaleProperties)
    Return 0
    Return 0
End Function
; jstr jls_2ee170a416f13c69 "Using default AnimationBehaviorFactory with IndexedAnimationFactory"
; jstr jls_6533e7c9a91f6daf "Sound Was not Initialized"

