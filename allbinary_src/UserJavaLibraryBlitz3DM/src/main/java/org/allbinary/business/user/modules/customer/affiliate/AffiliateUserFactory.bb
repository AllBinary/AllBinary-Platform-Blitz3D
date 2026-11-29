; jpackage org.allbinary.business.user.modules.customer.affiliate
; jclass AffiliateUserFactory extends Object implements UserFactoryInterface
Global AffiliateUserFactory__sinit% = 0
Function AffiliateUserFactory__clinit%()
    If (AffiliateUserFactory__sinit <> 0) Then
        Return 0
    EndIf
    AffiliateUserFactory__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function AffiliateUserFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function AffiliateUserFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    AffiliateUserFactory__initFields(this)
    Return 0
    Return 0
End Function
Function AffiliateUserFactory__new_0%()
    Local this%
    AffiliateUserFactory__clinit()
    this = jnew(jcid_AffiliateUserFactory, jsize_AffiliateUserFactory)
    AffiliateUserFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function AffiliateUserFactory__m_getInstance_0%(this%)
    Return AffiliateUser__new_0()
    Return 0
    Return 0
End Function
Function AffiliateUserFactory__m_getInstance_1__pO%(this%, p_hashMap%)
    Local l_hashMap%
    l_hashMap = p_hashMap
    Return AffiliateUser__new_1(l_hashMap)
    Return 0
    Return 0
End Function

