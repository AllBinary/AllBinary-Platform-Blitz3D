; jpackage org.allbinary.graphics
; jclass OpenGLBitmap extends PlatformBitmapBase
; jfield OpenGLBitmap image
Global OpenGLBitmap__sinit% = 0
Function OpenGLBitmap__clinit%()
    If (OpenGLBitmap__sinit <> 0) Then
        Return 0
    EndIf
    OpenGLBitmap__sinit = 1
    PlatformBitmapBase__clinit()
    Return 0
    Return 0
End Function
Function OpenGLBitmap__initFields%(this%)
    Return 0
    Return 0
End Function
Function OpenGLBitmap__init_1%(this%, p_bitmap%)
    Local l_bitmap%
    l_bitmap = p_bitmap
    PlatformBitmapBase__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    OpenGLBitmap__initFields(this)
    OpenGLBitmap__uset_image(this, l_bitmap)
    Return 0
    Return 0
End Function
Function OpenGLBitmap__new_1%(p_bitmap%)
    Local this%
    OpenGLBitmap__clinit()
    this = jnew(jcid_OpenGLBitmap, jsize_OpenGLBitmap)
    OpenGLBitmap__init_1(this, p_bitmap)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function OpenGLBitmap__m_getImage_0%(this%)
    Return OpenGLBitmap__uget_image(this)
    Return 0
    Return 0
End Function
Function OpenGLBitmap__m_getDepth_0%(this%)
    Local l_mutableImage%, l_immutableImage%
    If (jm_isMutable_0(OpenGLBitmap__uget_image(this)) <> 0) Then
        l_mutableImage = OpenGLBitmap__uget_image(this)
        Return jm_getDepth_0(l_mutableImage)
    Else
        l_immutableImage = OpenGLBitmap__uget_image(this)
        Return jm_getDepth_0(l_immutableImage)
    EndIf
    Return 0
    Return 0
End Function
Function OpenGLBitmap__m_getPixels_7__pAIIIIII%(this%, p_pixels%, p_offset%, p_stride%, p_x%, p_y%, p_width%, p_height%)
    Local l_pixels%, l_offset%, l_stride%, l_x%, l_y%, l_width%, l_height%, l_mutableImage%
    Local l_immutableImage%
    l_pixels = p_pixels
    l_offset = p_offset
    l_stride = p_stride
    l_x = p_x
    l_y = p_y
    l_width = p_width
    l_height = p_height
    If (jm_isMutable_0(OpenGLBitmap__uget_image(this)) <> 0) Then
        l_mutableImage = OpenGLBitmap__uget_image(this)
        jm_getRGB_7__hAIIIIII(l_mutableImage, l_pixels, l_offset, l_stride, l_x, l_y, l_width, l_height)
        If (jexc <> 0) Then
            Return 0
        EndIf
    Else
        l_immutableImage = OpenGLBitmap__uget_image(this)
        jm_getRGB_7__hAIIIIII(l_immutableImage, l_pixels, l_offset, l_stride, l_x, l_y, l_width, l_height)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function OpenGLBitmap__m_setPixels_7__pAIIIIII%(this%, p_pixels%, p_offset%, p_stride%, p_x%, p_y%, p_width%, p_height%)
    Local l_pixels%, l_offset%, l_stride%, l_x%, l_y%, l_width%, l_height%
    l_pixels = p_pixels
    l_offset = p_offset
    l_stride = p_stride
    l_x = p_x
    l_y = p_y
    l_width = p_width
    l_height = p_height
    jm_setRGB2_7__hAIIIIII(OpenGLBitmap__uget_image(this), l_pixels, l_offset, l_height, l_x, l_y, l_width, l_height)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function OpenGLBitmap__m_getWidth_0%(this%)
    Return jm_getWidth_0(OpenGLBitmap__uget_image(this))
    Return 0
    Return 0
End Function
Function OpenGLBitmap__m_getHeight_0%(this%)
    Return jm_getHeight_0(OpenGLBitmap__uget_image(this))
    Return 0
    Return 0
End Function
Function OpenGLBitmap__m_recycle_0%(this%)
    jm_disposeImage_1__hO(DisposalUtil__s_getInstance_0(), OpenGLBitmap__uget_image(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

