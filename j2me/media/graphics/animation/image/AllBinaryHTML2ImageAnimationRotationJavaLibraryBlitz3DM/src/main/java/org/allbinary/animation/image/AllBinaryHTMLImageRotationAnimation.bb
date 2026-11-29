; jpackage org.allbinary.animation.image
; jclass AllBinaryHTMLImageRotationAnimation extends ImageBaseRotationAnimation
; jfield AllBinaryHTMLImageRotationAnimation imageRotationUtil imageModifierUtil originalImage twoImages canvasSurfaceArray imageToShow bufferedImageIndex alphaProcessor
Global AllBinaryHTMLImageRotationAnimation__sinit% = 0
Function AllBinaryHTMLImageRotationAnimation__clinit%()
    If (AllBinaryHTMLImageRotationAnimation__sinit <> 0) Then
        Return 0
    EndIf
    AllBinaryHTMLImageRotationAnimation__sinit = 1
    ImageBaseRotationAnimation__clinit()
    Return 0
    Return 0
End Function
Function AllBinaryHTMLImageRotationAnimation__initFields%(this%)
    AllBinaryHTMLImageRotationAnimation__uset_imageRotationUtil(this, ImageRotationUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    AllBinaryHTMLImageRotationAnimation__uset_imageModifierUtil(this, ImageModifierUtil__s_getInstanceOrCreate_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    AllBinaryHTMLImageRotationAnimation__uset_twoImages(this, jr_newArray(2))
    If (jexc <> 0) Then
        Return 0
    EndIf
    AllBinaryHTMLImageRotationAnimation__uset_canvasSurfaceArray(this, jr_newArray(2))
    If (jexc <> 0) Then
        Return 0
    EndIf
    AllBinaryHTMLImageRotationAnimation__uset_alphaProcessor(this, AlphaBaseProcessor__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AllBinaryHTMLImageRotationAnimation__init_5%(this%, p_originalImage%, p_image%, p_angleInfo%, p_totalAngle%, p_animationBehavior%)
    Local l_originalImage%, l_image%, l_angleInfo%, l_totalAngle%, l_animationBehavior%
    l_originalImage = p_originalImage
    l_image = p_image
    l_angleInfo = p_angleInfo
    l_totalAngle = p_totalAngle
    l_animationBehavior = p_animationBehavior
    ImageBaseRotationAnimation__init_4(this, l_image, l_angleInfo, l_totalAngle, l_animationBehavior)
    If (jexc <> 0) Then
        Return 0
    EndIf
    AllBinaryHTMLImageRotationAnimation__initFields(this)
    AllBinaryHTMLImageRotationAnimation__uset_originalImage(this, l_originalImage)
    AllBinaryHTMLImageRotationAnimation__uset_imageToShow(this, l_image)
    jr_aset(AllBinaryHTMLImageRotationAnimation__uget_twoImages(this), 0, l_image)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jr_aset(AllBinaryHTMLImageRotationAnimation__uget_twoImages(this), 1, jm_createImage_1__hO(ImageCopyUtil__s_getInstance_0(), l_image))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jr_aset(AllBinaryHTMLImageRotationAnimation__uget_canvasSurfaceArray(this), 0, jm_getCanvasSurface_1__hO(this, jr_aget(AllBinaryHTMLImageRotationAnimation__uget_twoImages(this), 0)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jr_aset(AllBinaryHTMLImageRotationAnimation__uget_canvasSurfaceArray(this), 1, jm_getCanvasSurface_1__hO(this, jr_aget(AllBinaryHTMLImageRotationAnimation__uget_twoImages(this), 1)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AllBinaryHTMLImageRotationAnimation__new_5%(p_originalImage%, p_image%, p_angleInfo%, p_totalAngle%, p_animationBehavior%)
    Local this%
    AllBinaryHTMLImageRotationAnimation__clinit()
    this = jnew(jcid_AllBinaryHTMLImageRotationAnimation, jsize_AllBinaryHTMLImageRotationAnimation)
    AllBinaryHTMLImageRotationAnimation__init_5(this, p_originalImage, p_image, p_angleInfo, p_totalAngle, p_animationBehavior)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function AllBinaryHTMLImageRotationAnimation__m_getCanvasSurface_1__pO%(this%, p_image%)
    Local l_image%, l_htmlImage%, l_canvasImage%, l_playN%, l_htmlGraphics%, l_canvas%
    l_image = p_image
    l_htmlImage = l_image
    l_canvasImage = jm_getImage_0(l_htmlImage)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_playN = PlayN__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_htmlGraphics = jm_graphics_0(l_playN)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_canvas = jm_get_1__hO(l_htmlGraphics, l_canvasImage)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_translate_2__hII(l_canvas, jidiv(jm_getWidth_0(AllBinaryHTMLImageRotationAnimation__uget_originalImage(this)), 2), jidiv(jm_getHeight_0(AllBinaryHTMLImageRotationAnimation__uget_originalImage(this)), 2))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_canvas
    Return 0
    Return 0
End Function
Function AllBinaryHTMLImageRotationAnimation__m_setBasicColorP_1__pO%(this%, p_basicColor%)
    Local l_basicColor%, l_changed%, jt_0%
    l_basicColor = p_basicColor
    l_changed = 0
    jt_0 = (jm_getBasicColorP_0(this) = 0)
    If Not jt_0 Then
        jt_0 = (jm_intValue_0(jm_getBasicColorP_0(this)) <> jm_intValue_0(l_basicColor))
    EndIf
    If jt_0 Then
        l_changed = 1
    EndIf
    ImageBaseRotationAnimation__m_setBasicColorP_1__hO(this, l_basicColor)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_changed <> 0) Then
        jm_updateImage_0(this)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function AllBinaryHTMLImageRotationAnimation__m_setAlpha_1__pI%(this%, p_alpha%)
    Local l_alpha%, l_changed%
    l_alpha = p_alpha
    l_changed = 0
    If (AllBinaryHTMLImageRotationAnimation__uget_alphaP(this) <> l_alpha) Then
        l_changed = 1
    EndIf
    ImageBaseRotationAnimation__m_setAlpha_1__hI(this, l_alpha)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_changed <> 0) Then
        AllBinaryHTMLImageRotationAnimation__uset_alphaProcessor(this, AlphaProcessor__s_getInstance_0())
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_updateImage_0(this)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function AllBinaryHTMLImageRotationAnimation__m_nextRotation_0%(this%)
    ImageBaseRotationAnimation__m_nextRotation_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_updateImage_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AllBinaryHTMLImageRotationAnimation__m_previousRotation_0%(this%)
    ImageBaseRotationAnimation__m_previousRotation_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_updateImage_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AllBinaryHTMLImageRotationAnimation__m_updateImage_0%(this%)
    Local l_canvasSurface%
    l_canvasSurface = jr_aget(AllBinaryHTMLImageRotationAnimation__uget_canvasSurfaceArray(this), AllBinaryHTMLImageRotationAnimation__uget_bufferedImageIndex(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_save_0(l_canvasSurface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_rotateImageCanvasSurfaceClear_4__hOOOI(AllBinaryHTMLImageRotationAnimation__uget_imageRotationUtil(this), AllBinaryHTMLImageRotationAnimation__uget_originalImage(this), jr_aget(AllBinaryHTMLImageRotationAnimation__uget_twoImages(this), AllBinaryHTMLImageRotationAnimation__uget_bufferedImageIndex(this)), l_canvasSurface, (jm_getAngle_0(AllBinaryHTMLImageRotationAnimation__uget_angleInfo(this)) + 90))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setAlpha_4__hOOOU(AllBinaryHTMLImageRotationAnimation__uget_alphaProcessor(this), AllBinaryHTMLImageRotationAnimation__uget_imageModifierUtil(this), AllBinaryHTMLImageRotationAnimation__uget_originalImage(this), jr_aget(AllBinaryHTMLImageRotationAnimation__uget_twoImages(this), AllBinaryHTMLImageRotationAnimation__uget_bufferedImageIndex(this)), AllBinaryHTMLImageRotationAnimation__uget_alphaP(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_drawImage_3__hOOO(AllBinaryHTMLImageRotationAnimation__uget_imageRotationUtil(this), AllBinaryHTMLImageRotationAnimation__uget_originalImage(this), AllBinaryHTMLImageRotationAnimation__uget_imageToShow(this), l_canvasSurface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_restore_0(l_canvasSurface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_swap_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AllBinaryHTMLImageRotationAnimation__m_setFrame_1__pI%(this%, p_index%)
    Local l_index%
    l_index = p_index
    ImageBaseRotationAnimation__m_setFrame_1__hI(this, l_index)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_updateImage_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AllBinaryHTMLImageRotationAnimation__m_swap_0%(this%)
    AllBinaryHTMLImageRotationAnimation__uset_imageToShow(this, jr_aget(AllBinaryHTMLImageRotationAnimation__uget_twoImages(this), AllBinaryHTMLImageRotationAnimation__uget_bufferedImageIndex(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (AllBinaryHTMLImageRotationAnimation__uget_bufferedImageIndex(this) = 0) Then
        AllBinaryHTMLImageRotationAnimation__uset_bufferedImageIndex(this, 1)
    Else
        AllBinaryHTMLImageRotationAnimation__uset_bufferedImageIndex(this, 0)
    EndIf
    Return 0
    Return 0
End Function
Function AllBinaryHTMLImageRotationAnimation__m_paintXY_3__pOII%(this%, p_graphics%, p_x%, p_y%)
    Local l_graphics%, l_x%, l_y%
    l_graphics = p_graphics
    l_x = p_x
    l_y = p_y
    jm_drawImage_4__hOIIU(l_graphics, AllBinaryHTMLImageRotationAnimation__uget_imageToShow(this), l_x, l_y, AllBinaryHTMLImageRotationAnimation__uget_anchor(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

