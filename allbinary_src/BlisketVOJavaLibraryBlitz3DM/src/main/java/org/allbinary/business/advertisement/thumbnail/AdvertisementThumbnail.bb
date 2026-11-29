; jpackage org.allbinary.business.advertisement.thumbnail
; jclass AdvertisementThumbnail extends Object implements AdvertisementThumbnailInterface
; jfield AdvertisementThumbnail imageFileName imageUrl constraint
Global AdvertisementThumbnail__sinit% = 0
Function AdvertisementThumbnail__clinit%()
    If (AdvertisementThumbnail__sinit <> 0) Then
        Return 0
    EndIf
    AdvertisementThumbnail__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function AdvertisementThumbnail__initFields%(this%)
    Return 0
    Return 0
End Function
Function AdvertisementThumbnail__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    AdvertisementThumbnail__initFields(this)
    Return 0
    Return 0
End Function
Function AdvertisementThumbnail__new_0%()
    Local this%
    AdvertisementThumbnail__clinit()
    this = jnew(jcid_AdvertisementThumbnail, jsize_AdvertisementThumbnail)
    AdvertisementThumbnail__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function AdvertisementThumbnail__m_getFileName_0%(this%)
    Return AdvertisementThumbnail__uget_imageFileName(this)
    Return 0
    Return 0
End Function
Function AdvertisementThumbnail__m_getUrl_0%(this%)
    Return AdvertisementThumbnail__uget_imageUrl(this)
    Return 0
    Return 0
End Function
Function AdvertisementThumbnail__m_getTwoDimensionalConstraint_0%(this%)
    Return AdvertisementThumbnail__uget_constraint(this)
    Return 0
    Return 0
End Function

