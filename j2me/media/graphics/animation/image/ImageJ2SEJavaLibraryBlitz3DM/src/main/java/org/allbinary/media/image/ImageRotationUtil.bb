; jpackage org.allbinary.media.image
; jclass ImageRotationUtil extends Object
; jfield ImageRotationUtil imageJ2SERotationUtil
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
    ImageRotationUtil__uset_imageJ2SERotationUtil(this, ImageJ2SERotationUtil__s_getInstance_0())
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
    Local l_originalImage%, l_image%, l_totalAngle%, l_j2seImage%, l_newBufferedImage%, l_originalAwtImage%
    Local l_originalJ2SEImage%
    l_originalImage = p_originalImage
    l_image = p_image
    l_totalAngle = p_totalAngle
    If (jm_isMutable_0(l_image) <> 0) Then
        l_j2seImage = l_image
        l_newBufferedImage = jm_getImage_0(l_j2seImage)
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_originalAwtImage = 0
        If (jm_isMutable_0(l_originalImage) <> 0) Then
            l_originalJ2SEImage = l_originalImage
            l_originalAwtImage = jm_getImage_0(l_originalJ2SEImage)
            If (jexc <> 0) Then
                Return 0
            EndIf
        Else
            l_originalJ2SEImage = l_originalImage
            l_originalAwtImage = jm_getImage_0(l_originalJ2SEImage)
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        jm_rotateImage_3__hOOI(ImageRotationUtil__uget_imageJ2SERotationUtil(this), l_originalAwtImage, l_newBufferedImage, l_totalAngle)
        If (jexc <> 0) Then
            Return 0
        EndIf
    Else
        PreLogUtil__s_putOE_4__hSOSO(jr_str(jls_5254bde1f0a29e13), this, jr_str(jls_cb8e80220ab3d122), Exception__new_0())
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function ImageRotationUtil__m_createRotatedImage_2__pOI%(this%, p_originalImage%, p_rotationInDegrees%)
    Local l_originalImage%, l_rotationInDegrees%, l_image%, l_originalAwtImage%, l_originalJ2SEImage%
    Local l_j2seImage%, l_newBufferedImage%, l_bufferedImage%
    l_originalImage = p_originalImage
    l_rotationInDegrees = p_rotationInDegrees
    l_image = jm_createImageWH_2__hII(ImageCreationUtil__s_getInstance_0(), jm_getWidth_0(l_originalImage), jm_getHeight_0(l_originalImage))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_isMutable_0(l_image) <> 0) Then
        l_originalAwtImage = 0
        If (jm_isMutable_0(l_originalImage) <> 0) Then
            l_originalJ2SEImage = l_originalImage
            l_originalAwtImage = jm_getImage_0(l_originalJ2SEImage)
            If (jexc <> 0) Then
                Return 0
            EndIf
        Else
            l_originalJ2SEImage = l_originalImage
            l_originalAwtImage = jm_getImage_0(l_originalJ2SEImage)
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        l_j2seImage = l_image
        l_newBufferedImage = jm_getImage_0(l_j2seImage)
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_bufferedImage = jm_createRotatedImage_3__hOOI(ImageRotationUtil__uget_imageJ2SERotationUtil(this), l_originalAwtImage, l_newBufferedImage, l_rotationInDegrees)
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
; jstr jls_cb8e80220ab3d122 "getRotatedImage"

