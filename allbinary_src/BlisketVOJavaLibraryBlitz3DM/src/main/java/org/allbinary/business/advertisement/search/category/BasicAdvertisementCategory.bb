; jpackage org.allbinary.business.advertisement.search.category
; jclass BasicAdvertisementCategory extends Object implements AdvertisementCategoryInterface
; jfield BasicAdvertisementCategory categoryId
Global BasicAdvertisementCategory__sinit% = 0
Function BasicAdvertisementCategory__clinit%()
    If (BasicAdvertisementCategory__sinit <> 0) Then
        Return 0
    EndIf
    BasicAdvertisementCategory__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function BasicAdvertisementCategory__initFields%(this%)
    Return 0
    Return 0
End Function
Function BasicAdvertisementCategory__init_1%(this%, p_categoryId%)
    Local l_categoryId%
    l_categoryId = p_categoryId
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicAdvertisementCategory__initFields(this)
    BasicAdvertisementCategory__uset_categoryId(this, l_categoryId)
    Return 0
    Return 0
End Function
Function BasicAdvertisementCategory__new_1%(p_categoryId%)
    Local this%
    BasicAdvertisementCategory__clinit()
    this = jnew(jcid_BasicAdvertisementCategory, jsize_BasicAdvertisementCategory)
    BasicAdvertisementCategory__init_1(this, p_categoryId)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function BasicAdvertisementCategory__m_toString_0%(this%)
    Return BasicAdvertisementCategory__uget_categoryId(this)
    Return 0
    Return 0
End Function

