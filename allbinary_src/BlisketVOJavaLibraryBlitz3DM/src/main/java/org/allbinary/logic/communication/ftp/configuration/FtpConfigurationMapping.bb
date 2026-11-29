; jpackage org.allbinary.logic.communication.ftp.configuration
; jclass FtpConfigurationMapping extends Object implements TableMappingInterface
; jfield FtpConfigurationMapping ftpConfigurationInterface
Global FtpConfigurationMapping__sinit% = 0
Function FtpConfigurationMapping__clinit%()
    If (FtpConfigurationMapping__sinit <> 0) Then
        Return 0
    EndIf
    FtpConfigurationMapping__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function FtpConfigurationMapping__initFields%(this%)
    Return 0
    Return 0
End Function
Function FtpConfigurationMapping__init_1%(this%, p_ftpConfigurationInterface%)
    Local l_ftpConfigurationInterface%
    l_ftpConfigurationInterface = p_ftpConfigurationInterface
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    FtpConfigurationMapping__initFields(this)
    FtpConfigurationMapping__uset_ftpConfigurationInterface(this, l_ftpConfigurationInterface)
    Return 0
    Return 0
End Function
Function FtpConfigurationMapping__new_1%(p_ftpConfigurationInterface%)
    Local this%
    FtpConfigurationMapping__clinit()
    this = jnew(jcid_FtpConfigurationMapping, jsize_FtpConfigurationMapping)
    FtpConfigurationMapping__init_1(this, p_ftpConfigurationInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function FtpConfigurationMapping__m_toHashMap_0%(this%)
    Local l_hashMap%
    l_hashMap = jm_createHashMap_0(StdUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_hashMap, FtpConfigurationData__sget_SERVER(), jm_getServer_0(FtpConfigurationMapping__uget_ftpConfigurationInterface(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_hashMap, FtpConfigurationData__sget_USERNAME(), jm_getUserName_0(FtpConfigurationMapping__uget_ftpConfigurationInterface(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_hashMap, FtpConfigurationData__sget_PASSWORD(), jm_getPassword_0(FtpConfigurationMapping__uget_ftpConfigurationInterface(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_hashMap, FtpConfigurationData__sget_PATH(), jm_getPath_0(FtpConfigurationMapping__uget_ftpConfigurationInterface(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_hashMap
    Return 0
    Return 0
End Function
Function FtpConfigurationMapping__m_getKey_0%(this%)
    Return FtpConfigurationData__sget_NAME()
    Return 0
    Return 0
End Function
Function FtpConfigurationMapping__m_toVector_0%(this%)
    Local l_vector%
    l_vector = BasicArrayListD__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hS(l_vector, jm_getServer_0(FtpConfigurationMapping__uget_ftpConfigurationInterface(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hS(l_vector, jm_getUserName_0(FtpConfigurationMapping__uget_ftpConfigurationInterface(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hS(l_vector, jm_getPassword_0(FtpConfigurationMapping__uget_ftpConfigurationInterface(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hS(l_vector, jm_getPath_0(FtpConfigurationMapping__uget_ftpConfigurationInterface(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_vector
    Return 0
    Return 0
End Function

