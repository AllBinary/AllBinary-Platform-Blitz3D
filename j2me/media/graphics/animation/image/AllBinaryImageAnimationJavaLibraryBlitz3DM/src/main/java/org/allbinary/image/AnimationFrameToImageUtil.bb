; jpackage org.allbinary.image
; jclass AnimationFrameToImageUtil extends Object
Global AnimationFrameToImageUtil__sinit% = 0
Global AnimationFrameToImageUtil__sv_instance% = 0
Function AnimationFrameToImageUtil__sget_instance%()
    AnimationFrameToImageUtil__clinit()
    Return AnimationFrameToImageUtil__sv_instance
    Return 0
End Function
Function AnimationFrameToImageUtil__sset_instance%(v%)
    AnimationFrameToImageUtil__clinit()
    AnimationFrameToImageUtil__sv_instance = v
    Return v
    Return 0
End Function
Function AnimationFrameToImageUtil__clinit%()
    If (AnimationFrameToImageUtil__sinit <> 0) Then
        Return 0
    EndIf
    AnimationFrameToImageUtil__sinit = 1
    Object__clinit()
    AnimationFrameToImageUtil__sv_instance = AnimationFrameToImageUtil__new_0()
    Return 0
    Return 0
End Function
Function AnimationFrameToImageUtil__initFields%(this%)
    Return 0
    Return 0
End Function
Function AnimationFrameToImageUtil__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return AnimationFrameToImageUtil__initFields(this)
    Return 0
End Function
Function AnimationFrameToImageUtil__new_0%()
    Local this%
    AnimationFrameToImageUtil__clinit()
    this = jnew(jcid_AnimationFrameToImageUtil, jsize_AnimationFrameToImageUtil)
    AnimationFrameToImageUtil__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function AnimationFrameToImageUtil__s_getInstance_0%()
    AnimationFrameToImageUtil__clinit()
    Return AnimationFrameToImageUtil__sget_instance()
    Return 0
    Return 0
End Function
Function AnimationFrameToImageUtil__m_getInstanceTranslate_3__pIIO__xint_int_Animation%(this%, p_width%, p_height%, p_animationInterface%)
    Local l_width%, l_height%, l_animationInterface%, l_image%, l_graphics%, l_tranlateX%, l_tranlateY%
    l_width = p_width
    l_height = p_height
    l_animationInterface = p_animationInterface
    l_image = jm_get_3__hSII(GameFeatureImageCacheFactory__s_getInstance_0(), jm_getName_0(jr_classOfObject(AnimationFrameToImageUtil__sget_instance())), (jishr(((l_width * 3)), 1)), (jishr(((l_height * 3)), 1)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_graphics = jm_getGraphics_0(l_image)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_tranlateX = (jishr(l_width, 2))
    l_tranlateY = (jishr(l_height, 2))
    jm_translate_2__hII(l_graphics, l_tranlateX, l_tranlateY)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_paintXY_3__hOII__xGraphics_int_int(l_animationInterface, l_graphics, 0, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_translate_2__hII(l_graphics, (0 - l_tranlateX), (0 - l_tranlateY))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_image
    Return 0
    Return 0
End Function
Function AnimationFrameToImageUtil__m_getInstanceWH_3__pIIO__xint_int_Animation%(this%, p_width%, p_height%, p_animationInterface%)
    Local l_width%, l_height%, l_animationInterface%, l_image%, l_graphics%
    l_width = p_width
    l_height = p_height
    l_animationInterface = p_animationInterface
    l_image = jm_get_3__hSII(GameFeatureImageCacheFactory__s_getInstance_0(), jm_getName_0(jr_classOfObject(AnimationFrameToImageUtil__sget_instance())), l_width, l_height)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_graphics = jm_getGraphics_0(l_image)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_paintXY_3__hOII__xGraphics_int_int(l_animationInterface, l_graphics, 0, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_image
    Return 0
    Return 0
End Function

