; jpackage org.allbinary.business.advertisement.image
; jclass AdvertisementImage extends Object implements AdvertisementImageInterface
; jfield AdvertisementImage imageFileName imageUrl constraint
Global AdvertisementImage__sinit% = 0
Function AdvertisementImage__clinit%()
    If (AdvertisementImage__sinit <> 0) Then
        Return 0
    EndIf
    AdvertisementImage__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function AdvertisementImage__initFields%(this%)
    Return 0
    Return 0
End Function
Function AdvertisementImage__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    AdvertisementImage__initFields(this)
    Return 0
    Return 0
End Function
Function AdvertisementImage__new_0%()
    Local this%
    AdvertisementImage__clinit()
    this = jnew(jcid_AdvertisementImage, jsize_AdvertisementImage)
    AdvertisementImage__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function AdvertisementImage__m_getFileName_0%(this%)
    Return AdvertisementImage__uget_imageFileName(this)
    Return 0
    Return 0
End Function
Function AdvertisementImage__m_getUrl_0%(this%)
    Return AdvertisementImage__uget_imageUrl(this)
    Return 0
    Return 0
End Function
Function AdvertisementImage__m_getTwoDimensionalConstraint_0%(this%)
    Return AdvertisementImage__uget_constraint(this)
    Return 0
    Return 0
End Function

