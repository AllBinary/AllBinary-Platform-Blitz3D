; jpackage org.allbinary.business.init
; jclass LicenseInitInfoUtil extends Object
; jfield LicenseInitInfoUtil INITFILENAME ABOUT PRIVACY_POLICY OFFICIAL_ALLBINARY_SERVICES_SERVER
Global LicenseInitInfoUtil__sinit% = 0
Global LicenseInitInfoUtil__sv_instance% = 0
Function LicenseInitInfoUtil__sget_instance%()
    LicenseInitInfoUtil__clinit()
    Return LicenseInitInfoUtil__sv_instance
    Return 0
End Function
Function LicenseInitInfoUtil__sset_instance%(v%)
    LicenseInitInfoUtil__clinit()
    LicenseInitInfoUtil__sv_instance = v
    Return v
    Return 0
End Function
Function LicenseInitInfoUtil__clinit%()
    If (LicenseInitInfoUtil__sinit <> 0) Then
        Return 0
    EndIf
    LicenseInitInfoUtil__sinit = 1
    Object__clinit()
    LicenseInitInfoUtil__sv_instance = LicenseInitInfoUtil__new_0()
    Return 0
    Return 0
End Function
Function LicenseInitInfoUtil__initFields%(this%)
    LicenseInitInfoUtil__uset_INITFILENAME(this, jr_str(jls_243c1fd5a0a688e9))
    If (jexc <> 0) Then
        Return 0
    EndIf
    LicenseInitInfoUtil__uset_ABOUT(this, jr_str(jls_46b3931b9959c927))
    If (jexc <> 0) Then
        Return 0
    EndIf
    LicenseInitInfoUtil__uset_PRIVACY_POLICY(this, jr_str(jls_532ff634fe288b15))
    If (jexc <> 0) Then
        Return 0
    EndIf
    LicenseInitInfoUtil__uset_OFFICIAL_ALLBINARY_SERVICES_SERVER(this, jr_str(jls_965114ff59607279))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function LicenseInitInfoUtil__s_getInstance_0%()
    LicenseInitInfoUtil__clinit()
    Return LicenseInitInfoUtil__sget_instance()
    Return 0
    Return 0
End Function
Function LicenseInitInfoUtil__m_setFilePath_1__pS%(this%, p_filePath%)
    Local l_filePath%
    l_filePath = p_filePath
    Return 0
    Return 0
End Function
Function LicenseInitInfoUtil__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    LicenseInitInfoUtil__initFields(this)
    Return 0
    Return 0
End Function
Function LicenseInitInfoUtil__new_0%()
    Local this%
    LicenseInitInfoUtil__clinit()
    this = jnew(jcid_LicenseInitInfoUtil, jsize_LicenseInitInfoUtil)
    LicenseInitInfoUtil__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function LicenseInitInfoUtil__m_write_1__pO%(this%, p_initData%)
    Local l_initData%
    l_initData = p_initData
    Return 0
    Return 0
End Function
Function LicenseInitInfoUtil__m_read_0%(this%)
    Return jm_readAgain_1__hI(this, 0)
    Return 0
    Return 0
End Function
Function LicenseInitInfoUtil__m_readAgain_1__pI%(this%, p_initializeCounter%)
    Local l_initializeCounter%, l_licenseInitInfo%
    l_initializeCounter = p_initializeCounter
    l_licenseInitInfo = LicenseInitInfo__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_clearServers_0(l_licenseInitInfo)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_addServer_1__hS(l_licenseInitInfo, LicenseInitInfoUtil__uget_OFFICIAL_ALLBINARY_SERVICES_SERVER(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_licenseInitInfo
    Return 0
    Return 0
End Function
; jstr jls_243c1fd5a0a688e9 "licenseinitdata.dat"
; jstr jls_46b3931b9959c927 "about"
; jstr jls_532ff634fe288b15 "privacy_policy"
; jstr jls_965114ff59607279 "https://services.allbinary.com/LicServ/serverssl.php"

