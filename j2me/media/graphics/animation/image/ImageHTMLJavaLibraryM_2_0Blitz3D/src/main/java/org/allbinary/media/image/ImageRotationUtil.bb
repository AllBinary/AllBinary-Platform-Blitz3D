; jpackage org.allbinary.media.image
; jclass ImageRotationUtil extends Object
; jfield ImageRotationUtil playnUtil
Global ImageRotationUtil__sinit% = 0
Global ImageRotationUtil__sv_instance% = 0
Function ImageRotationUtil__sget_instance%()
    ImageRotationUtil__clinit()
    Return ImageRotationUtil__sv_instance
    Return 0
End Function
Function ImageRotationUtil__sset_instance%(v%)
    ImageRotationUtil__clinit()
    ImageRotationUtil__sv_instance = v
    Return v
    Return 0
End Function
Function ImageRotationUtil__clinit%()
    If (ImageRotationUtil__sinit <> 0) Then
        Return 0
    EndIf
    ImageRotationUtil__sinit = 1
    Object__clinit()
    ImageRotationUtil__sv_instance = ImageRotationUtil__new_0()
    Return 0
    Return 0
End Function
Function ImageRotationUtil__initFields%(this%)
    ImageRotationUtil__uset_playnUtil(this, HTMLPlaynUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ImageRotationUtil__s_getInstance_0%()
    ImageRotationUtil__clinit()
    Return ImageRotationUtil__sget_instance()
    Return 0
    Return 0
End Function
Function ImageRotationUtil__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageRotationUtil__initFields(this)
    Return 0
    Return 0
End Function
Function ImageRotationUtil__new_0%()
    Local this%
    ImageRotationUtil__clinit()
    this = jnew(jcid_ImageRotationUtil, jsize_ImageRotationUtil)
    ImageRotationUtil__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ImageRotationUtil__m_rotateImage_3__pOOI%(this%, p_originalImage%, p_image%, p_totalAngle%)
    Local l_originalImage%, l_image%, l_totalAngle%, l_htmlImage%, l_canvasImage%, l_canvas%
    Local l_image2%
    l_originalImage = p_originalImage
    l_image = p_image
    l_totalAngle = p_totalAngle
    If (jm_isMutable_0(l_image) <> 0) Then
        l_htmlImage = l_image
        l_canvasImage = jm_getImage_0(l_htmlImage)
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_canvas = jm_getCanvas_1__hO(ImageRotationUtil__uget_playnUtil(this), l_canvasImage)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_save_0(l_canvas)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_clear_0(l_canvas)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_translate_2__hII(l_canvas, jidiv(jm_getWidth_0(l_originalImage), 2), jidiv(jm_getHeight_0(l_originalImage), 2))
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_image2 = jm_rotateImageCanvasSurface_4__hOOOI(this, l_originalImage, l_image, l_canvas, l_totalAngle)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_drawImage_3__hOOO(this, l_originalImage, l_image, l_canvas)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_restore_0(l_canvas)
        If (jexc <> 0) Then
            Return 0
        EndIf
        Return l_image2
    Else
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ImageRotationUtil__m_rotateImageCanvasSurfaceClear_4__pOOOI%(this%, p_originalImage%, p_image%, p_canvasSurface%, p_totalAngle%)
    Local l_originalImage%, l_image%, l_canvasSurface%, l_totalAngle%
    l_originalImage = p_originalImage
    l_image = p_image
    l_canvasSurface = p_canvasSurface
    l_totalAngle = p_totalAngle
    If (jm_isMutable_0(l_image) <> 0) Then
        jm_translate_2__hII(l_canvasSurface, jidiv((0 - jm_getWidth_0(l_originalImage)), 2), jidiv((0 - jm_getHeight_0(l_originalImage)), 2))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_clear_0(l_canvasSurface)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_translate_2__hII(l_canvasSurface, jidiv(jm_getWidth_0(l_originalImage), 2), jidiv(jm_getHeight_0(l_originalImage), 2))
        If (jexc <> 0) Then
            Return 0
        EndIf
        Return jm_rotateImageCanvasSurface_4__hOOOI(this, l_originalImage, l_image, l_canvasSurface, l_totalAngle)
    Else
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ImageRotationUtil__m_rotateImageCanvasSurface_4__pOOOI%(this%, p_originalImage%, p_image%, p_canvasSurface%, p_totalAngle%)
    Local l_originalImage%, l_image%, l_canvasSurface%, l_totalAngle%
    l_originalImage = p_originalImage
    l_image = p_image
    l_canvasSurface = p_canvasSurface
    l_totalAngle = p_totalAngle
    If (jm_isMutable_0(l_image) <> 0) Then
        jm_rotate_1__hD(l_canvasSurface, Math__s_toRadians_1(jl2d(l_totalAngle)))
        If (jexc <> 0) Then
            Return 0
        EndIf
        Return l_image
    Else
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ImageRotationUtil__m_drawImage_3__pOOO%(this%, p_originalImage%, p_image%, p_canvasSurface%)
    Local l_originalImage%, l_image%, l_canvasSurface%, l_originalPlayNImage%, l_originalHTMLImage%
    l_originalImage = p_originalImage
    l_image = p_image
    l_canvasSurface = p_canvasSurface
    l_originalPlayNImage = 0
    If (jm_isMutable_0(l_originalImage) <> 0) Then
        l_originalHTMLImage = l_originalImage
        l_originalPlayNImage = jm_getImage_0(l_originalHTMLImage)
        If (jexc <> 0) Then
            Return 0
        EndIf
    Else
        l_originalHTMLImage = l_originalImage
        l_originalPlayNImage = jm_getImage_0(l_originalHTMLImage)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    jm_draw_3__hOII(l_canvasSurface, l_originalPlayNImage, jidiv((0 - jm_getWidth_0(l_originalImage)), 2), jidiv((0 - jm_getHeight_0(l_originalImage)), 2))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ImageRotationUtil__m_createRotatedImage_2__pOI%(this%, p_originalImage%, p_rotationInDegrees%)
    Local l_originalImage%, l_rotationInDegrees%, l_image%, l_rotatedImage%
    l_originalImage = p_originalImage
    l_rotationInDegrees = p_rotationInDegrees
    l_image = jm_createImageWH_2__hII(ImageCreationUtil__s_getInstance_0(), jm_getWidth_0(l_originalImage), jm_getHeight_0(l_originalImage))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_rotatedImage = jm_rotateImage_3__hOOI(this, l_originalImage, l_image, l_rotationInDegrees)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_rotatedImage = 0) Then
        jthrow(Exception__new_1(jr_str(jls_5254bde1f0a29e13)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return l_rotatedImage
    Return 0
    Return 0
End Function
; jstr jls_5254bde1f0a29e13 "Not Mutable"

