; jpackage org.allbinary
; jclass AllBinaryAndroidGameInitializationUtil extends Object
Global AllBinaryAndroidGameInitializationUtil__sinit% = 0
Function AllBinaryAndroidGameInitializationUtil__clinit%()
    If (AllBinaryAndroidGameInitializationUtil__sinit <> 0) Then
        Return 0
    EndIf
    AllBinaryAndroidGameInitializationUtil__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function AllBinaryAndroidGameInitializationUtil__initFields%(this%)
    Return 0
    Return 0
End Function
Function AllBinaryAndroidGameInitializationUtil__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return AllBinaryAndroidGameInitializationUtil__initFields(this)
    Return 0
End Function
Function AllBinaryAndroidGameInitializationUtil__new_0%()
    Local this%
    AllBinaryAndroidGameInitializationUtil__clinit()
    this = jnew(jcid_AllBinaryAndroidGameInitializationUtil, jsize_AllBinaryAndroidGameInitializationUtil)
    AllBinaryAndroidGameInitializationUtil__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function AllBinaryAndroidGameInitializationUtil__s_init_0%()
    Local l_resourceUtil%, l_androidResources%, l_licenseInitInfoUtil%
    AllBinaryAndroidGameInitializationUtil__clinit()
    l_resourceUtil = ResourceUtil__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_androidResources = AndroidResources__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_licenseInitInfoUtil = LicenseInitInfoUtil__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_addResource_2__hSU(l_resourceUtil, jgetf_INITFILENAME(l_licenseInitInfoUtil), Integer__s_valueOf_1__hI(jgetf_licenseinitdata(jgetf_raw(l_androidResources))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_addResource_2__hSU(l_resourceUtil, jgetf_FILE_NAME(PartnerIdentifierFileUtil__s_getInstance_0()), Integer__s_valueOf_1__hI(jgetf_partner(jgetf_raw(l_androidResources))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_addResource_2__hSU(l_resourceUtil, jgetf_ABOUT(l_licenseInitInfoUtil), Integer__s_valueOf_1__hI(jgetf_about(jgetf_raw(l_androidResources))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

