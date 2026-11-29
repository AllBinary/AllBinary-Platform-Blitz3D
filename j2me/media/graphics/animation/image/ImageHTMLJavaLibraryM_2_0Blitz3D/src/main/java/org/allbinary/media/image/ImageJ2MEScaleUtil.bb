; jpackage org.allbinary.media.image
; jclass ImageJ2MEScaleUtil extends Object
; jfield ImageJ2MEScaleUtil logUtil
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
    ImageJ2MEScaleUtil__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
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
    Local l_images%, l_width%, l_height%, l_scaledImages%, l_index%, jfirst_N77083%
    l_images = p_images
    l_width = p_width
    l_height = p_height
    l_scaledImages = jr_newArray(jr_alen(l_images))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = jr_alen(l_images)
    jfirst_N77083 = 1
    Repeat
        jfirst_N77083 = 0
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
    Local l_image%, l_width%, l_height%, l_originalPlayNImage%, l_originalHTMLImage%, l_scaledImage%
    Local l_htmlImage%, l_scaledPlayNImage%, l_canvas%
    l_image = p_image
    l_width = p_width
    l_height = p_height
    l_originalPlayNImage = 0
    If (jm_isMutable_0(l_image) <> 0) Then
        l_originalHTMLImage = l_image
        l_originalPlayNImage = jm_getImage_0(l_originalHTMLImage)
        If (jexc <> 0) Then
            Return 0
        EndIf
    Else
        l_originalHTMLImage = l_image
        l_originalPlayNImage = jm_getImage_0(l_originalHTMLImage)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    l_scaledImage = Image__s_createImageWH_2__hII(l_width, l_height)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_htmlImage = l_scaledImage
    l_scaledPlayNImage = jm_getImage_0(l_htmlImage)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_canvas = jm_get_1__hO((jm_graphics_0(PlayN__s_getInstance_0())), l_scaledPlayNImage)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_drawScale_9__hOIIIIIIII(l_canvas, l_originalPlayNImage, 0, 0, jm_getWidth_0(l_scaledImage), jm_getHeight_0(l_scaledImage), 0, 0, jm_getWidth_0(l_image), jm_getHeight_0(l_image))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_scaledImage
    Return 0
    Return 0
End Function

