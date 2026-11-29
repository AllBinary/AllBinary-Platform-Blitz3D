; jpackage org.allbinary.media.image
; jclass ImageJ2SERotationUtil extends Object
; jfield ImageJ2SERotationUtil imageUtil imageJ2SEUtil TWO_PIE
Global ImageJ2SERotationUtil__sinit% = 0
Global ImageJ2SERotationUtil__sv_instance% = 0
Function ImageJ2SERotationUtil__sget_instance%()
    ImageJ2SERotationUtil__clinit()
    Return ImageJ2SERotationUtil__sv_instance
    Return 0
End Function
Function ImageJ2SERotationUtil__sset_instance%(v%)
    ImageJ2SERotationUtil__clinit()
    ImageJ2SERotationUtil__sv_instance = v
    Return v
    Return 0
End Function
Function ImageJ2SERotationUtil__clinit%()
    If (ImageJ2SERotationUtil__sinit <> 0) Then
        Return 0
    EndIf
    ImageJ2SERotationUtil__sinit = 1
    Object__clinit()
    ImageJ2SERotationUtil__sv_instance = ImageJ2SERotationUtil__new_0()
    Return 0
    Return 0
End Function
Function ImageJ2SERotationUtil__initFields%(this%)
    ImageJ2SERotationUtil__uset_imageUtil(this, ImageUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageJ2SERotationUtil__uset_imageJ2SEUtil(this, ImageJ2SEUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageJ2SERotationUtil__uset_TWO_PIE(this, jd((jf(1073741824) * jf(Math__sget_PI()))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ImageJ2SERotationUtil__s_getInstance_0%()
    ImageJ2SERotationUtil__clinit()
    Return ImageJ2SERotationUtil__sget_instance()
    Return 0
    Return 0
End Function
Function ImageJ2SERotationUtil__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageJ2SERotationUtil__initFields(this)
    Return 0
    Return 0
End Function
Function ImageJ2SERotationUtil__new_0%()
    Local this%
    ImageJ2SERotationUtil__clinit()
    this = jnew(jcid_ImageJ2SERotationUtil, jsize_ImageJ2SERotationUtil)
    ImageJ2SERotationUtil__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ImageJ2SERotationUtil__m_getRotatedImage_2__pOI%(this%, p_bufferedImage%, p_totalAngle%)
    Local l_bufferedImage%, l_totalAngle%
    l_bufferedImage = p_bufferedImage
    l_totalAngle = p_totalAngle
    Return jm_getRotatedImageRadians_2__hOD(this, l_bufferedImage, jd((jf(jd((jf(ImageJ2SERotationUtil__uget_TWO_PIE(this)) * jf(jl2d(l_totalAngle))))) / jf(1135869952))))
    Return 0
    Return 0
End Function
Function ImageJ2SERotationUtil__m_getRotatedImageRadians_2__pOD%(this%, p_bufferedImage%, p_radians%)
    Local l_bufferedImage%, l_radians%, l_newBufferedImage%
    l_bufferedImage = p_bufferedImage
    l_radians = p_radians
    l_newBufferedImage = jm_create_2__hUU(ImageJ2SERotationUtil__uget_imageUtil(this), jm_getWidth_1__hN(l_bufferedImage, 0), jm_getHeight_1__hN(l_bufferedImage, 0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return jm_drawRotatedImageRadians_4__hOOUD(this, l_bufferedImage, l_newBufferedImage, jm_createGraphics_0(l_newBufferedImage), l_radians)
    Return 0
    Return 0
End Function
Function ImageJ2SERotationUtil__m_drawRotatedImageRadians_4__pOOOD%(this%, p_bufferedImage%, p_newBufferedImage%, p_g%, p_radians%)
    Local l_bufferedImage%, l_newBufferedImage%, l_g%, l_radians%
    l_bufferedImage = p_bufferedImage
    l_newBufferedImage = p_newBufferedImage
    l_g = p_g
    l_radians = p_radians
    jm_rotate_3__hDUU(l_g, l_radians, jidiv(jm_getWidth_1__hN(l_newBufferedImage, 0), 2), jidiv(jm_getHeight_1__hN(l_newBufferedImage, 0), 2))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_drawImage_6__hOIIUUN(l_g, l_bufferedImage, 0, 0, jm_getWidth_1__hN(l_bufferedImage, 0), jm_getHeight_1__hN(l_bufferedImage, 0), 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_dispose_0(l_g)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_newBufferedImage
    Return 0
    Return 0
End Function
Function ImageJ2SERotationUtil__m_rotateImage_3__pOOI%(this%, p_bufferedImage%, p_newBufferedImage%, p_totalAngle%)
    Local l_bufferedImage%, l_newBufferedImage%, l_totalAngle%, l_g%
    l_bufferedImage = p_bufferedImage
    l_newBufferedImage = p_newBufferedImage
    l_totalAngle = p_totalAngle
    l_g = jm_createGraphics_0(l_newBufferedImage)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setBackground_1__hU(l_g, jgetf_TRANSPARENT_COLOR(ImageJ2SERotationUtil__uget_imageJ2SEUtil(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_clearRect_4__hIIII(l_g, 0, 0, jm_getWidth_0(l_newBufferedImage), jm_getHeight_0(l_newBufferedImage))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return jm_drawRotatedImageRadians_4__hOOOD(this, l_bufferedImage, l_newBufferedImage, l_g, jd((jf(jd((jf(ImageJ2SERotationUtil__uget_TWO_PIE(this)) * jf(jl2d(l_totalAngle))))) / jf(1135869952))))
    Return 0
    Return 0
End Function
Function ImageJ2SERotationUtil__m_createRotatedImage_3__pOOI%(this%, p_bufferedImage%, p_newBufferedImage%, p_totalAngle%)
    Local l_bufferedImage%, l_newBufferedImage%, l_totalAngle%, l_g%
    l_bufferedImage = p_bufferedImage
    l_newBufferedImage = p_newBufferedImage
    l_totalAngle = p_totalAngle
    l_g = jm_createGraphics_0(l_newBufferedImage)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return jm_drawRotatedImageRadians_4__hOOOD(this, l_bufferedImage, l_newBufferedImage, l_g, jd((jf(jd((jf(ImageJ2SERotationUtil__uget_TWO_PIE(this)) * jf(jl2d(l_totalAngle))))) / jf(1135869952))))
    Return 0
    Return 0
End Function
Function ImageJ2SERotationUtil__m_getRotatedImages_3__pOII%(this%, p_bufferedImage%, p_numberOfFrames%, p_totalAngle%)
    Local l_bufferedImage%, l_numberOfFrames%, l_totalAngle%, l_bufferedImageArray%, l_arc%
    Local l_size%, l_index%, jfirst_N72905%, l_radians%
    l_bufferedImage = p_bufferedImage
    l_numberOfFrames = p_numberOfFrames
    l_totalAngle = p_totalAngle
    l_bufferedImageArray = jr_newArray(l_numberOfFrames)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_arc = jd((jf(jd((jf((ImageJ2SERotationUtil__uget_TWO_PIE(this))) * jf(jl2d(l_totalAngle))))) / jf(1135869952)))
    l_size = jr_alen(l_bufferedImageArray)
    l_index = 0
    jfirst_N72905 = 1
    Repeat
        If (Not jfirst_N72905) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N72905 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        l_radians = jd((jf((jd((jf(l_arc) / jf(jl2d(l_size)))))) * jf(jl2d(l_index))))
        jr_aset(l_bufferedImageArray, l_index, jm_getRotatedImageRadians_2__hOD(this, l_bufferedImage, l_radians))
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_bufferedImageArray
    Return 0
    Return 0
End Function
Function ImageJ2SERotationUtil__m_createSpriteImage_1__pA%(this%, p_bufferedImageArray%)
    Local l_bufferedImageArray%, l_columns%, l_rows%, l_size%, l_firstBufferedImage%, l_bufferedImage%
    Local l_g%, l_columnIndex%, l_rowIndex%, l_nextBufferedImage%, l_index%, jfirst_N73792%
    Local jt_0%
    l_bufferedImageArray = p_bufferedImageArray
    l_columns = 9
    l_rows = 0
    l_size = jr_alen(l_bufferedImageArray)
    If (l_size < l_columns) Then
        l_columns = l_size
    EndIf
    l_rows = (jidiv(l_size, l_columns))
    If (jirem(l_size, l_columns) <> 0) Then
        l_rows = (l_rows + 1)
    EndIf
    l_firstBufferedImage = jr_aget(l_bufferedImageArray, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_bufferedImage = jm_create_2__hUU(ImageJ2SERotationUtil__uget_imageUtil(this), (jm_getWidth_1__hN(l_firstBufferedImage, 0) * l_columns), (jm_getHeight_1__hN(l_firstBufferedImage, 0) * l_rows))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_g = jm_createGraphics_0(l_bufferedImage)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_columnIndex = 0
    l_rowIndex = 0
    l_nextBufferedImage = 0
    l_index = 0
    jfirst_N73792 = 1
    Repeat
        If (Not jfirst_N73792) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N73792 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        jt_0 = (jidiv(l_index, 9) <> 0)
        If jt_0 Then
            jt_0 = (jirem(l_index, 9) = 0)
        EndIf
        If jt_0 Then
            l_rowIndex = (l_rowIndex + 1)
            l_columnIndex = 0
        EndIf
        l_nextBufferedImage = jr_aget(l_bufferedImageArray, l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_drawImage_6__hOUUUUN(l_g, l_nextBufferedImage, (jm_getWidth_1__hN(l_nextBufferedImage, 0) * l_columnIndex), (jm_getHeight_1__hN(l_nextBufferedImage, 0) * l_rowIndex), jm_getWidth_1__hN(l_nextBufferedImage, 0), jm_getHeight_1__hN(l_nextBufferedImage, 0), 0)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_columnIndex = (l_columnIndex + 1)
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_dispose_0(l_g)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_bufferedImage
    Return 0
    Return 0
End Function

