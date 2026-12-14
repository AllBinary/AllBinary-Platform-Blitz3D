; jpackage org.allbinary.media.image
; jclass ImageRotationUtil extends Object
; jfield ImageRotationUtil imageSwtRotationUtil features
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
    ImageRotationUtil__uset_imageSwtRotationUtil(this, ImageSwtRotationUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageRotationUtil__uset_features(this, Features__s_getInstance_0())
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
    Local l_originalImage%, l_image%, l_totalAngle%, l_originalImage2%, l_openGLESImage%, l_originalSwtImage%
    Local l_gc%, l_copySwtImage%, l_swtImage%
    l_originalImage = p_originalImage
    l_image = p_image
    l_totalAngle = p_totalAngle
    l_originalImage2 = l_originalImage
    If (jm_isFeature_1__hU(ImageRotationUtil__uget_features(this), jgetf_OPENGL(OpenGLFeatureFactory__s_getInstance_0())) <> 0) Then
        If (jm_getType_0(l_image) >= OpenGLESImage__sget_TYPE()) Then
            l_openGLESImage = SwtOpenGLESImageBridge__s_getOpenGLESImage_1__hO__xImage(l_image)
            If (jexc <> 0) Then
                Return 0
            EndIf
            jsetf_angle(jgetf_openGLESImageProperties(l_openGLESImage), l_totalAngle)
            Return 0
        Else
            PreLogUtil__s_put_3__hSOS(jr_concat(jr_concat(jr_concat(jr_str(jls_d79cd1b8eb741402), jr_strOf(l_image)), jr_str(jls_bcf331c2bd244ce7)), jr_strOfLong(jm_getType_0(l_image))), this, jr_str(jls_66edec620f5e3246))
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
    EndIf
    l_originalSwtImage = (jm_getImage_0(l_originalImage2))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_gc = 0
    l_copySwtImage = 0
    If (jm_isMutable_0(l_image) <> 0) Then
        l_swtImage = l_image
        l_copySwtImage = jm_getImage_0(l_swtImage)
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_gc = jm_getGc_0(l_swtImage)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_rotateImage_4__hOOOI__xSwtGraphicsImage_SwtGraphicsImage_GC_int(ImageRotationUtil__uget_imageSwtRotationUtil(this), l_originalSwtImage, l_copySwtImage, l_gc, l_totalAngle)
        If (jexc <> 0) Then
            Return 0
        EndIf
    Else
        PreLogUtil__s_put_3__hSOS(jr_concat(jr_str(jls_ddcfda2332d8a898), jm_toString_0(l_image)), this, jr_str(jls_66edec620f5e3246))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function ImageRotationUtil__m_createRotatedImage_2__pOI%(this%, p_originalImage%, p_rotationInDegrees%)
    Local l_originalImage%, l_rotationInDegrees%
    l_originalImage = p_originalImage
    l_rotationInDegrees = p_rotationInDegrees
    Return l_originalImage
    Return 0
    Return 0
End Function
; jstr jls_66edec620f5e3246 "rotateImage"
; jstr jls_bcf331c2bd244ce7 " type: "
; jstr jls_d79cd1b8eb741402 "OpenGL but image is: "
; jstr jls_ddcfda2332d8a898 "No rotation for: "

