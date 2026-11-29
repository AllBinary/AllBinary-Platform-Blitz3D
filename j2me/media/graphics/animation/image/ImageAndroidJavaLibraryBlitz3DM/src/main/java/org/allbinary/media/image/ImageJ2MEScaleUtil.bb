; jpackage org.allbinary.media.image
; jclass ImageJ2MEScaleUtil extends Object
Global ImageJ2MEScaleUtil__sinit% = 0
Global ImageJ2MEScaleUtil__sv_instance% = 0
Function ImageJ2MEScaleUtil__sget_instance%()
    ImageJ2MEScaleUtil__clinit()
    Return ImageJ2MEScaleUtil__sv_instance
    Return 0
End Function
Function ImageJ2MEScaleUtil__sset_instance%(v%)
    ImageJ2MEScaleUtil__clinit()
    ImageJ2MEScaleUtil__sv_instance = v
    Return v
    Return 0
End Function
Function ImageJ2MEScaleUtil__clinit%()
    If (ImageJ2MEScaleUtil__sinit <> 0) Then
        Return 0
    EndIf
    ImageJ2MEScaleUtil__sinit = 1
    Object__clinit()
    ImageJ2MEScaleUtil__sv_instance = ImageJ2MEScaleUtil__new_0()
    Return 0
    Return 0
End Function
Function ImageJ2MEScaleUtil__initFields%(this%)
    Return 0
    Return 0
End Function
Function ImageJ2MEScaleUtil__s_getInstance_0%()
    ImageJ2MEScaleUtil__clinit()
    Return ImageJ2MEScaleUtil__sget_instance()
    Return 0
    Return 0
End Function
Function ImageJ2MEScaleUtil__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageJ2MEScaleUtil__initFields(this)
    Return 0
    Return 0
End Function
Function ImageJ2MEScaleUtil__new_0%()
    Local this%
    ImageJ2MEScaleUtil__clinit()
    this = jnew(jcid_ImageJ2MEScaleUtil, jsize_ImageJ2MEScaleUtil)
    ImageJ2MEScaleUtil__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ImageJ2MEScaleUtil__m_scaleArray_3__pAII%(this%, p_images%, p_width%, p_height%)
    Local l_images%, l_width%, l_height%, l_index%, jfirst_N71834%, l_image%
    l_images = p_images
    l_width = p_width
    l_height = p_height
    l_index = 0
    jfirst_N71834 = 1
    Repeat
        If (Not jfirst_N71834) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N71834 = 0
        If (Not (l_index < jr_alen(l_images))) Then
            Exit
        EndIf
        l_image = jr_aget(l_images, l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        jr_aset(l_images, l_index, jm_createImage2_7__hUODDDDZ(ImageScaleUtil__s_getInstance_0(), GameFeatureImageCacheFactory__s_getInstance_0(), l_image, jd((jf(jl2d(l_width)) / jf(1073741824))), jl2d(jm_getWidth_0(l_image)), jl2d(l_height), jl2d(jm_getHeight_0(l_image)), 0))
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_images
    Return 0
    Return 0
End Function
Function ImageJ2MEScaleUtil__m_scale_3__pOII%(this%, p_image%, p_width%, p_height%)
    Local l_image%, l_width%, l_height%
    l_image = p_image
    l_width = p_width
    l_height = p_height
    Return jm_createImage2_7__hUODDDDZ(ImageScaleUtil__s_getInstance_0(), GameFeatureImageCacheFactory__s_getInstance_0(), l_image, jl2d(l_width), jl2d(jm_getWidth_0(l_image)), jl2d(l_height), jl2d(jm_getHeight_0(l_image)), 0)
    Return 0
    Return 0
End Function

