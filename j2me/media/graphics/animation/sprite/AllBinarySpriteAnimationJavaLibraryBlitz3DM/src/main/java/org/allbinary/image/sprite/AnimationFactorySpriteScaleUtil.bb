; jpackage org.allbinary.image.sprite
; jclass AnimationFactorySpriteScaleUtil extends Object
; jfield AnimationFactorySpriteScaleUtil imageCache imageScaleUtil openGLUtil j2seMath openGLESImageExclusionUtil
Global AnimationFactorySpriteScaleUtil__sinit% = 0
Global AnimationFactorySpriteScaleUtil__sv_instance% = 0
Function AnimationFactorySpriteScaleUtil__sget_instance%()
    AnimationFactorySpriteScaleUtil__clinit()
    Return AnimationFactorySpriteScaleUtil__sv_instance
    Return 0
End Function
Function AnimationFactorySpriteScaleUtil__sset_instance%(v%)
    AnimationFactorySpriteScaleUtil__clinit()
    AnimationFactorySpriteScaleUtil__sv_instance = v
    Return v
    Return 0
End Function
Function AnimationFactorySpriteScaleUtil__clinit%()
    If (AnimationFactorySpriteScaleUtil__sinit <> 0) Then
        Return 0
    EndIf
    AnimationFactorySpriteScaleUtil__sinit = 1
    Object__clinit()
    AnimationFactorySpriteScaleUtil__sv_instance = AnimationFactorySpriteScaleUtil__new_0()
    Return 0
    Return 0
End Function
Function AnimationFactorySpriteScaleUtil__initFields%(this%)
    AnimationFactorySpriteScaleUtil__uset_imageCache(this, ImageCacheFactory__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    AnimationFactorySpriteScaleUtil__uset_imageScaleUtil(this, ImageScaleUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    AnimationFactorySpriteScaleUtil__uset_openGLUtil(this, OpenGLUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    AnimationFactorySpriteScaleUtil__uset_j2seMath(this, J2SEMath__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    AnimationFactorySpriteScaleUtil__uset_openGLESImageExclusionUtil(this, OpenGLESImageExclusionUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AnimationFactorySpriteScaleUtil__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return AnimationFactorySpriteScaleUtil__initFields(this)
    Return 0
End Function
Function AnimationFactorySpriteScaleUtil__new_0%()
    Local this%
    AnimationFactorySpriteScaleUtil__clinit()
    this = jnew(jcid_AnimationFactorySpriteScaleUtil, jsize_AnimationFactorySpriteScaleUtil)
    AnimationFactorySpriteScaleUtil__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function AnimationFactorySpriteScaleUtil__s_getInstance_0%()
    AnimationFactorySpriteScaleUtil__clinit()
    Return AnimationFactorySpriteScaleUtil__sget_instance()
    Return 0
    Return 0
End Function
Function AnimationFactorySpriteScaleUtil__m_createImage_5__pOIIII%(this%, p_image%, p_width%, p_height%, p_scaleWidth%, p_scaleHeight%)
    Local l_image%, l_width%, l_height%, l_scaleWidth%, l_scaleHeight%, l_spriteFactory%, l_sprite%
    Local l_scaledImage%, l_scaleX%, l_scaleY%, l_width2%, l_height2%, l_multiplesOf16Width%
    Local l_by16Width%, l_multiplesOf16Height%, l_by16Height%
    l_image = p_image
    l_width = p_width
    l_height = p_height
    l_scaleWidth = p_scaleWidth
    l_scaleHeight = p_scaleHeight
    l_spriteFactory = SpriteFactory__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_sprite = 0
    l_scaledImage = 0
    If ((l_scaleWidth <> 0) And (l_scaleHeight <> 0)) Then
        l_scaleX = jd((jf((jl2d(l_scaleWidth))) / jf((jl2d(l_width)))))
        l_scaleY = jd((jf((jl2d(l_scaleHeight))) / jf((jl2d(l_height)))))
        If ((((jf(l_scaleX) = jf(1065353216)) And (jf(l_scaleY) = jf(1065353216)))) Or (((jf(l_scaleX) = jf(0)) Or (jf(l_scaleY) = jf(0))))) Then
            l_scaledImage = jm_addImage_1__hO__xImage(AnimationFactorySpriteScaleUtil__uget_openGLUtil(this), l_image)
            If (jexc <> 0) Then
                Return 0
            EndIf
            l_sprite = jm_createSprite_3__hOII__xImage_int_int(l_spriteFactory, l_scaledImage, l_width, l_height)
            If (jexc <> 0) Then
                Return 0
            EndIf
        Else
            If (jm_isCustomScaling_1__hO__xImage(AnimationFactorySpriteScaleUtil__uget_openGLESImageExclusionUtil(this), l_image) <> 0) Then
                l_width2 = jm_round_1__hD(AnimationFactorySpriteScaleUtil__uget_j2seMath(this), jd((jf(jl2d((l_scaleWidth))) - jf(1056964608))))
                If (jexc <> 0) Then
                    Return 0
                EndIf
                l_height2 = jm_round_1__hD(AnimationFactorySpriteScaleUtil__uget_j2seMath(this), jd((jf(jl2d((l_scaleHeight))) - jf(1056964608))))
                If (jexc <> 0) Then
                    Return 0
                EndIf
                l_multiplesOf16Width = jidiv(l_width2, 16)
                l_by16Width = (l_multiplesOf16Width * 16)
                l_scaleX = jd((jf((jl2d(l_by16Width))) / jf(jl2d(l_width))))
                l_multiplesOf16Height = jidiv(l_height2, 16)
                l_by16Height = (l_multiplesOf16Height * 16)
                l_scaleY = jd((jf((jl2d(l_by16Height))) / jf(jl2d(l_height))))
                If (l_scaleWidth < l_width) Then
                    l_scaleX = jd((jf(l_scaleX) * jf(1075209830)))
                EndIf
                If (l_scaleHeight < l_height) Then
                    l_scaleY = jd((jf(l_scaleY) * jf(1075209830)))
                EndIf
            EndIf
            l_scaledImage = jm_createImage2_7__hOODDDDZ(AnimationFactorySpriteScaleUtil__uget_imageScaleUtil(this), AnimationFactorySpriteScaleUtil__uget_imageCache(this), l_image, l_scaleX, 1065353216, l_scaleY, 1065353216, 1)
            If (jexc <> 0) Then
                Return 0
            EndIf
            l_sprite = jm_createSprite_3__hOII__xImage_int_int(l_spriteFactory, l_scaledImage, jr_d2i((jd((jf(jl2d(l_width)) * jf(l_scaleX))))), jr_d2i((jd((jf(jl2d(l_height)) * jf(l_scaleY))))))
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
    Else
        l_scaledImage = jm_addImage_1__hO__xImage(AnimationFactorySpriteScaleUtil__uget_openGLUtil(this), l_image)
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_sprite = jm_createSprite_3__hOII__xImage_int_int(l_spriteFactory, l_scaledImage, l_width, l_height)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return l_sprite
    Return 0
    Return 0
End Function

