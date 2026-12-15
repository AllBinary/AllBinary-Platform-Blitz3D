; jpackage org.allbinary.media.image
; jclass ImageCreationUtil extends Object
Global ImageCreationUtil__sinit% = 0
Global ImageCreationUtil__sv_instance% = 0
Function ImageCreationUtil__sget_instance%()
    ImageCreationUtil__clinit()
    Return ImageCreationUtil__sv_instance
    Return 0
End Function
Function ImageCreationUtil__sset_instance%(v%)
    ImageCreationUtil__clinit()
    ImageCreationUtil__sv_instance = v
    Return v
    Return 0
End Function
Function ImageCreationUtil__clinit%()
    If (ImageCreationUtil__sinit <> 0) Then
        Return 0
    EndIf
    ImageCreationUtil__sinit = 1
    Object__clinit()
    ImageCreationUtil__sv_instance = ImageCreationUtil__new_0()
    Return 0
    Return 0
End Function
Function ImageCreationUtil__initFields%(this%)
    Return 0
    Return 0
End Function
Function ImageCreationUtil__s_getInstance_0%()
    ImageCreationUtil__clinit()
    Return ImageCreationUtil__sget_instance()
    Return 0
    Return 0
End Function
Function ImageCreationUtil__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageCreationUtil__initFields(this)
    Return 0
    Return 0
End Function
Function ImageCreationUtil__new_0%()
    Local this%
    ImageCreationUtil__clinit()
    this = jnew(jcid_ImageCreationUtil, jsize_ImageCreationUtil)
    ImageCreationUtil__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ImageCreationUtil__m_createImageWH_2__pII%(this%, p_width%, p_height%)
    Local l_width%, l_height%, l_image%
    l_width = p_width
    l_height = p_height
    l_image = jm_get_3__hSII(GameFeatureImageCacheFactory__s_getInstance_0(), jm_getName_0(jr_classOfObject(this)), l_width, l_height)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_image
    Return 0
    Return 0
End Function
Function ImageCreationUtil__m_createImage_4__pIIDD%(this%, p_width%, p_height%, p_maxScaleX%, p_maxScaleY%)
    Local l_width%, l_height%, l_maxScaleX%, l_maxScaleY%, l_image%
    l_width = p_width
    l_height = p_height
    l_maxScaleX = p_maxScaleX
    l_maxScaleY = p_maxScaleY
    l_image = jm_get_3__hSII(GameFeatureImageCacheFactory__s_getInstance_0(), jm_getName_0(jr_classOfObject(this)), (jr_d2i((jd((jf(jl2d(l_width)) * jf(l_maxScaleX))))) + 1), (jr_d2i((jd((jf(jl2d(l_height)) * jf(l_maxScaleY))))) + 1))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_image
    Return 0
    Return 0
End Function

