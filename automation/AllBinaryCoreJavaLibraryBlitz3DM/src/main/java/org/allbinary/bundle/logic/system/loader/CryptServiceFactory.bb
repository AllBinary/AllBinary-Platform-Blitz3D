; jpackage org.allbinary.bundle.logic.system.loader
; jclass CryptServiceFactory extends Object implements ServiceFactory
; jfield CryptServiceFactory logUtil commonStrings cryptService
Global CryptServiceFactory__sinit% = 0
Function CryptServiceFactory__clinit%()
    If (CryptServiceFactory__sinit <> 0) Then
        Return 0
    EndIf
    CryptServiceFactory__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function CryptServiceFactory__initFields%(this%)
    CryptServiceFactory__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    CryptServiceFactory__uset_commonStrings(this, CommonStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    CryptServiceFactory__uset_cryptService(this, CryptService__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CryptServiceFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    CryptServiceFactory__initFields(this)
    Return 0
    Return 0
End Function
Function CryptServiceFactory__new_0%()
    Local this%
    CryptServiceFactory__clinit()
    this = jnew(jcid_CryptServiceFactory, jsize_CryptServiceFactory)
    CryptServiceFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function CryptServiceFactory__m_getService_2__pOO%(this%, p_bundle%, p_registration%)
    Local l_bundle%, l_registration%
    l_bundle = p_bundle
    l_registration = p_registration
    jm_putF_3__hSOS(CryptServiceFactory__uget_logUtil(this), jgetf_START(CryptServiceFactory__uget_commonStrings(this)), this, jr_str(jls_10ed00386f844b94))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return CryptServiceFactory__uget_cryptService(this)
    Return 0
    Return 0
End Function
Function CryptServiceFactory__m_ungetService_3__pOOO%(this%, p_bundle%, p_registration%, p_service%)
    Local l_bundle%, l_registration%, l_service%
    l_bundle = p_bundle
    l_registration = p_registration
    l_service = p_service
    Return 0
    Return 0
End Function
; jstr jls_10ed00386f844b94 "getService"

