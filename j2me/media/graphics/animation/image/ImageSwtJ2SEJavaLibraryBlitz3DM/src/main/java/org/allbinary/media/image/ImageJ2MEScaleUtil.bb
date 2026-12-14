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
    Local l_images%, l_width%, l_height%, l_scaledImages%, l_index%, jfirst_N71433%
    l_images = p_images
    l_width = p_width
    l_height = p_height
    l_scaledImages = jr_newArray(jr_alen(l_images))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = jr_alen(l_images)
    jfirst_N71433 = 1
    Repeat
        jfirst_N71433 = 0
        l_index = l_index - 1
        If (Not (l_index >= 0)) Then
            Exit
        EndIf
        jr_aset(l_scaledImages, l_index, jm_scale_3__hOII(this, jr_aget(l_images, l_index), l_width, l_height))
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_scaledImages
    Return 0
    Return 0
End Function
Function ImageJ2MEScaleUtil__m_scale_3__pOII%(this%, p_image%, p_width%, p_height%)
    Local l_image%, l_width%, l_height%, l_scaledImage%
    l_image = p_image
    l_width = p_width
    l_height = p_height
    l_scaledImage = jm_createImageWH_4__hOIIZ__xImage_int_int_boolean(ImageCopyUtil__s_getInstance_0(), l_image, l_width, l_height, 1)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_scaledImage
    Return 0
    Return 0
End Function

