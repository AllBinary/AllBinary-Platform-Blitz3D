; jpackage org.allbinary.media.image
; jclass ImageToRotationImageArrayUtil extends Object
Global ImageToRotationImageArrayUtil__sinit% = 0
Global ImageToRotationImageArrayUtil__sv_instance% = 0
Function ImageToRotationImageArrayUtil__sget_instance%()
    ImageToRotationImageArrayUtil__clinit()
    Return ImageToRotationImageArrayUtil__sv_instance
    Return 0
End Function
Function ImageToRotationImageArrayUtil__sset_instance%(v%)
    ImageToRotationImageArrayUtil__clinit()
    ImageToRotationImageArrayUtil__sv_instance = v
    Return v
    Return 0
End Function
Function ImageToRotationImageArrayUtil__clinit%()
    If (ImageToRotationImageArrayUtil__sinit <> 0) Then
        Return 0
    EndIf
    ImageToRotationImageArrayUtil__sinit = 1
    Object__clinit()
    ImageToRotationImageArrayUtil__sv_instance = ImageToRotationImageArrayUtil__new_0()
    Return 0
    Return 0
End Function
Function ImageToRotationImageArrayUtil__initFields%(this%)
    Return 0
    Return 0
End Function
Function ImageToRotationImageArrayUtil__s_getInstance_0%()
    ImageToRotationImageArrayUtil__clinit()
    Return ImageToRotationImageArrayUtil__sget_instance()
    Return 0
    Return 0
End Function
Function ImageToRotationImageArrayUtil__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageToRotationImageArrayUtil__initFields(this)
    Return 0
    Return 0
End Function
Function ImageToRotationImageArrayUtil__new_0%()
    Local this%
    ImageToRotationImageArrayUtil__clinit()
    this = jnew(jcid_ImageToRotationImageArrayUtil, jsize_ImageToRotationImageArrayUtil)
    ImageToRotationImageArrayUtil__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ImageToRotationImageArrayUtil__m_generate_3__pOII%(this%, p_image%, p_angleIncrement%, p_totalAngle%)
    Local l_image%, l_angleIncrement%, l_totalAngle%, l_imageRotationUtil%, l_totalFrames%, l_imageArray%
    Local l_index%, jfirst_N70842%
    l_image = p_image
    l_angleIncrement = p_angleIncrement
    l_totalAngle = p_totalAngle
    l_imageRotationUtil = ImageRotationUtil__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_totalFrames = jidiv(l_totalAngle, l_angleIncrement)
    l_imageArray = jr_newArray(l_totalFrames)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jr_aset(l_imageArray, 0, l_image)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = 1
    jfirst_N70842 = 1
    Repeat
        If (Not jfirst_N70842) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N70842 = 0
        If (Not (l_index < l_totalFrames)) Then
            Exit
        EndIf
        jr_aset(l_imageArray, l_index, jm_createRotatedImage_2__hOI__xImage_int(l_imageRotationUtil, l_image, (l_index * l_angleIncrement)))
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_imageArray
    Return 0
    Return 0
End Function

