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
    Local l_images%, l_width%, l_height%, l_scaledImages%, l_index%, jfirst_N70315%
    l_images = p_images
    l_width = p_width
    l_height = p_height
    l_scaledImages = jr_newArray(jr_alen(l_images))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = jr_alen(l_images)
    jfirst_N70315 = 1
    Repeat
        jfirst_N70315 = 0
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
    Local l_image%, l_width%, l_height%, l_sourceWidth%, l_sourceHeight%, l_originalData%, l_scaledData%
    Local l_heightRatioFactor%, l_widthRatioFactor%, l_scaledIndex%, l_dx%, l_dy%, l_index%
    Local jfirst_N71158%, l_index2%, jfirst_N71217%, jt_0%, jt_1%, l_scaledImage%
    l_image = p_image
    l_width = p_width
    l_height = p_height
    l_sourceWidth = jm_getWidth_0(l_image)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_sourceHeight = jm_getHeight_0(l_image)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_originalData = jr_newArray((jm_getWidth_0(l_image) * jm_getHeight_0(l_image)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_getRGB_7__hAIIIIII(l_image, l_originalData, 0, jm_getWidth_0(l_image), 0, 0, jm_getWidth_0(l_image), jm_getHeight_0(l_image))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_scaledData = jr_newArray((l_width * l_height))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_heightRatioFactor = jidiv(((8 * l_sourceHeight)), l_height)
    l_widthRatioFactor = jidiv(((8 * l_sourceWidth)), l_width)
    l_scaledIndex = (jr_alen(l_scaledData) - 1)
    l_dx = 0
    l_dy = 0
    l_index = l_height
    jfirst_N71158 = 1
    Repeat
        jfirst_N71158 = 0
        l_index = l_index - 1
        If (Not (l_index >= 0)) Then
            Exit
        EndIf
        l_dy = jishr(((l_index * l_heightRatioFactor)), 3)
        l_index2 = l_width
        jfirst_N71217 = 1
        Repeat
            jfirst_N71217 = 0
            l_index2 = l_index2 - 1
            If (Not (l_index2 >= 0)) Then
                Exit
            EndIf
            l_dx = jishr(((l_index2 * l_widthRatioFactor)), 3)
            jt_1 = l_scaledData
            jt_0 = l_scaledIndex
            l_scaledIndex = l_scaledIndex - 1
            jr_aset(jt_1, jt_0, jr_aget(l_originalData, (((l_sourceWidth * l_dy)) + l_dx)))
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
    l_scaledImage = Image__s_createRGBImage_4__hAIIZ(l_scaledData, l_width, l_height, 1)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_scaledImage
    Return 0
    Return 0
End Function

