; jpackage org.allbinary.business.advertisement.product
; jclass AdvertisementProduct extends Object implements AdvertisementProductInterface
; jfield AdvertisementProduct type link number constraint
Global AdvertisementProduct__sinit% = 0
Function AdvertisementProduct__clinit%()
    If (AdvertisementProduct__sinit <> 0) Then
        Return 0
    EndIf
    AdvertisementProduct__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function AdvertisementProduct__initFields%(this%)
    Return 0
    Return 0
End Function
Function AdvertisementProduct__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    AdvertisementProduct__initFields(this)
    Return 0
    Return 0
End Function
Function AdvertisementProduct__new_0%()
    Local this%
    AdvertisementProduct__clinit()
    this = jnew(jcid_AdvertisementProduct, jsize_AdvertisementProduct)
    AdvertisementProduct__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function AdvertisementProduct__m_getType_0%(this%)
    Return AdvertisementProduct__uget_type(this)
    Return 0
    Return 0
End Function
Function AdvertisementProduct__m_getLink_0%(this%)
    Return AdvertisementProduct__uget_link(this)
    Return 0
    Return 0
End Function
Function AdvertisementProduct__m_getNumber_0%(this%)
    Return AdvertisementProduct__uget_number(this)
    Return 0
    Return 0
End Function
Function AdvertisementProduct__m_getTwoDimensionalConstraint_0%(this%)
    Return AdvertisementProduct__uget_constraint(this)
    Return 0
    Return 0
End Function

