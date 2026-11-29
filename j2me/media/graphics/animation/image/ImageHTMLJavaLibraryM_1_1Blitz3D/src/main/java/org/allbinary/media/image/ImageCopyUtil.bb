; jpackage org.allbinary.media.image
; jclass ImageCopyUtil extends Object
; jfield ImageCopyUtil logUtil imageCreationUtil anchor
Global ImageCopyUtil__sinit% = 0
Global ImageCopyUtil__sv_instance% = 0
Function ImageCopyUtil__sget_instance%()
    ImageCopyUtil__clinit()
    Return ImageCopyUtil__sv_instance
    Return 0
End Function
Function ImageCopyUtil__sset_instance%(v%)
    ImageCopyUtil__clinit()
    ImageCopyUtil__sv_instance = v
    Return v
    Return 0
End Function
Function ImageCopyUtil__clinit%()
    If (ImageCopyUtil__sinit <> 0) Then
        Return 0
    EndIf
    ImageCopyUtil__sinit = 1
    Object__clinit()
    ImageCopyUtil__sv_instance = ImageCopyUtil__new_0()
    Return 0
    Return 0
End Function
Function ImageCopyUtil__initFields%(this%)
    ImageCopyUtil__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageCopyUtil__uset_imageCreationUtil(this, ImageCreationUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageCopyUtil__uset_anchor(this, Anchor__sget_TOP_LEFT())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ImageCopyUtil__s_getInstance_0%()
    ImageCopyUtil__clinit()
    Return ImageCopyUtil__sget_instance()
    Return 0
    Return 0
End Function
Function ImageCopyUtil__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageCopyUtil__initFields(this)
    Return 0
    Return 0
End Function
Function ImageCopyUtil__new_0%()
    Local this%
    ImageCopyUtil__clinit()
    this = jnew(jcid_ImageCopyUtil, jsize_ImageCopyUtil)
    ImageCopyUtil__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ImageCopyUtil__m_createImageForRotation_1__pO%(this%, p_originalImage%)
    Local l_originalImage%
    l_originalImage = p_originalImage
    Return jm_createImage_1__hO(this, l_originalImage)
    Return 0
    Return 0
End Function
Function ImageCopyUtil__m_createImage_1__pO%(this%, p_originalImage%)
    Local l_originalImage%, l_image%
    l_originalImage = p_originalImage
    l_image = jm_createImageWH_2__hII(ImageCopyUtil__uget_imageCreationUtil(this), jm_getWidth_0(l_originalImage), jm_getHeight_0(l_originalImage))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_isMutable_0(l_image) <> 0) Then
        jm_drawImage_4__hOIII(jm_getGraphics_0(l_image), l_originalImage, 0, 0, ImageCopyUtil__uget_anchor(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
        Return l_image
    Else
        jthrow(Exception__new_1(jr_str(jls_5254bde1f0a29e13)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function ImageCopyUtil__m_createImageScale_3__pODZ%(this%, p_originalImage%, p_canvasScale%, p_resize%)
    Local l_originalImage%, l_canvasScale%, l_resize%, l_newWidth%, l_newHeight%, l_image%, l_halfWidthDelta%
    Local l_halfHeightDelta%, l_graphics%
    l_originalImage = p_originalImage
    l_canvasScale = p_canvasScale
    l_resize = p_resize
    l_newWidth = jr_d2i((jd((jf(jl2d(jm_getWidth_0(l_originalImage))) * jf(l_canvasScale)))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_newHeight = jr_d2i((jd((jf(jl2d(jm_getHeight_0(l_originalImage))) * jf(l_canvasScale)))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_resize <> 0) Then
        If (l_newWidth < l_newHeight) Then
            l_newWidth = l_newHeight
        EndIf
        If (l_newHeight < l_newWidth) Then
            l_newHeight = l_newWidth
        EndIf
    EndIf
    l_image = jm_createImageWH_2__hII(ImageCopyUtil__uget_imageCreationUtil(this), l_newWidth, l_newHeight)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_isMutable_0(l_image) <> 0) Then
        l_halfWidthDelta = jidiv(((l_newWidth - jm_getWidth_0(l_originalImage))), 2)
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_halfHeightDelta = jidiv(((l_newHeight - jm_getHeight_0(l_originalImage))), 2)
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_graphics = jm_getGraphics_0(l_image)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_drawImage_4__hOIII(l_graphics, l_originalImage, l_halfWidthDelta, l_halfHeightDelta, ImageCopyUtil__uget_anchor(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
        Return l_image
    Else
        jthrow(Exception__new_1(jr_str(jls_5254bde1f0a29e13)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_5254bde1f0a29e13 "Not Mutable"

