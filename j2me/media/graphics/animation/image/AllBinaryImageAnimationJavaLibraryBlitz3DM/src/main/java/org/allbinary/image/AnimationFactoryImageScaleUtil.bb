; jpackage org.allbinary.image
; jclass AnimationFactoryImageScaleUtil extends Object
; jfield AnimationFactoryImageScaleUtil imageScaleUtil
Global AnimationFactoryImageScaleUtil__sinit% = 0
Global AnimationFactoryImageScaleUtil__sv_instance% = 0
Function AnimationFactoryImageScaleUtil__sget_instance%()
    AnimationFactoryImageScaleUtil__clinit()
    Return AnimationFactoryImageScaleUtil__sv_instance
    Return 0
End Function
Function AnimationFactoryImageScaleUtil__sset_instance%(v%)
    AnimationFactoryImageScaleUtil__clinit()
    AnimationFactoryImageScaleUtil__sv_instance = v
    Return v
    Return 0
End Function
Function AnimationFactoryImageScaleUtil__clinit%()
    If (AnimationFactoryImageScaleUtil__sinit <> 0) Then
        Return 0
    EndIf
    AnimationFactoryImageScaleUtil__sinit = 1
    Object__clinit()
    AnimationFactoryImageScaleUtil__sv_instance = AnimationFactoryImageScaleUtil__new_0()
    Return 0
    Return 0
End Function
Function AnimationFactoryImageScaleUtil__initFields%(this%)
    AnimationFactoryImageScaleUtil__uset_imageScaleUtil(this, ImageJ2MEScaleUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AnimationFactoryImageScaleUtil__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return AnimationFactoryImageScaleUtil__initFields(this)
    Return 0
End Function
Function AnimationFactoryImageScaleUtil__new_0%()
    Local this%
    AnimationFactoryImageScaleUtil__clinit()
    this = jnew(jcid_AnimationFactoryImageScaleUtil, jsize_AnimationFactoryImageScaleUtil)
    AnimationFactoryImageScaleUtil__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function AnimationFactoryImageScaleUtil__s_getInstance_0%()
    AnimationFactoryImageScaleUtil__clinit()
    Return AnimationFactoryImageScaleUtil__sget_instance()
    Return 0
    Return 0
End Function
Function AnimationFactoryImageScaleUtil__m_createImage_5__pOIIII%(this%, p_image%, p_width%, p_height%, p_scaleWidth%, p_scaleHeight%)
    Local l_image%, l_width%, l_height%, l_scaleWidth%, l_scaleHeight%, l_scaledImage%, l_scaleX%
    Local l_scaleY%, l_scaledWidth%, l_scaledHeight%
    l_image = p_image
    l_width = p_width
    l_height = p_height
    l_scaleWidth = p_scaleWidth
    l_scaleHeight = p_scaleHeight
    l_scaledImage = 0
    If ((l_scaleWidth <> 0) And (l_scaleHeight <> 0)) Then
        l_scaleX = jd((jf((jl2d(l_scaleWidth))) / jf((jl2d(l_width)))))
        l_scaleY = jd((jf((jl2d(l_scaleHeight))) / jf((jl2d(l_height)))))
        If ((((jf(l_scaleX) = jf(1065353216)) And (jf(l_scaleY) = jf(1065353216)))) Or (((jf(l_scaleX) = jf(0)) Or (jf(l_scaleY) = jf(0))))) Then
            l_scaledImage = l_image
        Else
            l_scaledWidth = jr_d2i((jd((jf(l_scaleX) * jf(jl2d(l_width))))))
            l_scaledHeight = jr_d2i((jd((jf(l_scaleY) * jf(jl2d(l_height))))))
            l_scaledImage = jm_scale_3__hOII__xImage_int_int(AnimationFactoryImageScaleUtil__uget_imageScaleUtil(this), l_image, l_scaledWidth, l_scaledHeight)
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
    Else
        l_scaledImage = l_image
    EndIf
    Return l_scaledImage
    Return 0
    Return 0
End Function
Function AnimationFactoryImageScaleUtil__m_processAdjust_1__pO%(this%, p_baseImageAnimationFactory%)
    Local l_baseImageAnimationFactory%, l_scaleProperties%, jt_0%, l_animationFactoryInitializationVisitor%
    Local l_scaleX%, l_scaleY%
    l_baseImageAnimationFactory = p_baseImageAnimationFactory
    l_scaleProperties = jm_getScalePropertiesP_0(l_baseImageAnimationFactory)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jt_0 = (jgetf_scaleWidth(l_scaleProperties) <> 0)
    If jt_0 Then
        jt_0 = (jgetf_scaleHeight(l_scaleProperties) <> 0)
    EndIf
    If jt_0 Then
        l_animationFactoryInitializationVisitor = jm_getAnimationFactoryInitializationVisitorP_0(l_baseImageAnimationFactory)
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_scaleX = jd((jf((jl2d(jgetf_scaleWidth(l_scaleProperties)))) / jf((jl2d(jgetf_width(l_animationFactoryInitializationVisitor))))))
        l_scaleY = jd((jf((jl2d(jgetf_scaleHeight(l_scaleProperties)))) / jf((jl2d(jgetf_height(l_animationFactoryInitializationVisitor))))))
        If ((((jf(l_scaleX) = jf(1065353216)) And (jf(l_scaleY) = jf(1065353216)))) Or (((jf(l_scaleX) = jf(0)) Or (jf(l_scaleY) = jf(0))))) Then
        Else
            jsetf_dx(l_animationFactoryInitializationVisitor, jr_d2i((jd((jf(jl2d(jgetf_originalDx(l_animationFactoryInitializationVisitor))) * jf(l_scaleX))))))
            jsetf_dy(l_animationFactoryInitializationVisitor, jr_d2i((jd((jf(jl2d(jgetf_originalDy(l_animationFactoryInitializationVisitor))) * jf(l_scaleY))))))
        EndIf
    Else
    EndIf
    Return 0
    Return 0
End Function

