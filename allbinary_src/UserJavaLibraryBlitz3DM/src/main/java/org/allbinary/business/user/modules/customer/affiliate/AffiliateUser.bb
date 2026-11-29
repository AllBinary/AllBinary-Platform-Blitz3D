; jpackage org.allbinary.business.user.modules.customer.affiliate
; jclass AffiliateUser extends User
; jfield AffiliateUser affiliateSales
Global AffiliateUser__sinit% = 0
Function AffiliateUser__clinit%()
    If (AffiliateUser__sinit <> 0) Then
        Return 0
    EndIf
    AffiliateUser__sinit = 1
    User__clinit()
    Return 0
    Return 0
End Function
Function AffiliateUser__initFields%(this%)
    Return 0
    Return 0
End Function
Function AffiliateUser__init_0%(this%)
    User__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    AffiliateUser__initFields(this)
    AffiliateUser__uset_affiliateSales(this, AffiliateSales__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AffiliateUser__new_0%()
    Local this%
    AffiliateUser__clinit()
    this = jnew(jcid_AffiliateUser, jsize_AffiliateUser)
    AffiliateUser__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function AffiliateUser__init_1%(this%, p_userHashMap%)
    Local l_userHashMap%
    l_userHashMap = p_userHashMap
    User__init_1(this, l_userHashMap)
    If (jexc <> 0) Then
        Return 0
    EndIf
    AffiliateUser__initFields(this)
    AffiliateUser__uset_affiliateSales(this, AffiliateSales__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AffiliateUser__new_1%(p_userHashMap%)
    Local this%
    AffiliateUser__clinit()
    this = jnew(jcid_AffiliateUser, jsize_AffiliateUser)
    AffiliateUser__init_1(this, p_userHashMap)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function AffiliateUser__m_validateSession_1__pO%(this%, p_weblisketSession%)
    Local l_weblisketSession%
    l_weblisketSession = p_weblisketSession
    User__m_validateSession_1__hO(this, l_weblisketSession)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_updateSession_1__hO(this, l_weblisketSession)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AffiliateUser__m_updateSession_1__pO%(this%, p_weblisketSession%)
    Local l_weblisketSession%
    l_weblisketSession = p_weblisketSession
    jm_setStoreName_1__hU(l_weblisketSession, jm_getPermissions_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AffiliateUser__m_isSessionValid_0%(this%)
    Return jm_isValid_0(AffiliateUser__uget_affiliateSales(this))
    Return 0
    Return 0
End Function

