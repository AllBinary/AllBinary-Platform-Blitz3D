; jpackage org.allbinary.media.image
; jclass ImageRotationUtil extends Object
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
Function ImageRotationUtil__m_createRotatedImage_2__pOI%(this%, p_originalImage%, p_rotationInDegrees%)
    Local l_originalImage%, l_rotationInDegrees%, l_image%, l_originalPlayNImage%, l_originalHTMLImage%
    Local l_htmlImage%, l_canvasImage%, l_canvasSurface%
    l_originalImage = p_originalImage
    l_rotationInDegrees = p_rotationInDegrees
    l_image = jm_getInstance_2__hII(ImageCreationUtil__s_getInstance_0(), jm_getWidth_0(l_originalImage), jm_getHeight_0(l_originalImage))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_isMutable_0(l_image) <> 0) Then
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
        l_htmlImage = l_image
        l_canvasImage = jm_getImage_0(l_htmlImage)
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_canvasSurface = jm_getCanvasSurface_1__hO(l_htmlImage, l_canvasImage)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_translate_2__hUU(l_canvasSurface, jidiv(jm_width_0(l_originalPlayNImage), 2), jidiv(jm_height_0(l_originalPlayNImage), 2))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_rotate_1__hD(l_canvasSurface, Math__s_toRadians_1(jl2d(l_rotationInDegrees)))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_drawImage_3__hOUU(l_canvasSurface, l_originalPlayNImage, jidiv((0 - jm_width_0(l_originalPlayNImage)), 2), jidiv((0 - jm_height_0(l_originalPlayNImage)), 2))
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

