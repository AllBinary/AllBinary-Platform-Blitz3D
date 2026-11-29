; jpackage org.allbinary.media.image
; jclass ImageRotationUtil extends Object
; jfield ImageRotationUtil anchor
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
    ImageRotationUtil__uset_anchor(this, Anchor__sget_TOP_LEFT())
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
Function ImageRotationUtil__m_createRotatedImage_2__pOI%(this%, p_originalImage%, p_rotationInDegrees%)
    Local l_originalImage%, l_rotationInDegrees%
    l_originalImage = p_originalImage
    l_rotationInDegrees = p_rotationInDegrees
    Return l_originalImage
    Return 0
    Return 0
End Function

