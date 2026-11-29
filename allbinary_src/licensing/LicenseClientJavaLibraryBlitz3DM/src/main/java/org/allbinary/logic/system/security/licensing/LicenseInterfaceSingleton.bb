; jpackage org.allbinary.logic.system.security.licensing
; jclass LicenseInterfaceSingleton extends Object
Global LicenseInterfaceSingleton__sinit% = 0
Global LicenseInterfaceSingleton__sv_licenseInterface% = 0
Function LicenseInterfaceSingleton__sget_licenseInterface%()
    LicenseInterfaceSingleton__clinit()
    Return LicenseInterfaceSingleton__sv_licenseInterface
    Return 0
End Function
Function LicenseInterfaceSingleton__sset_licenseInterface%(v%)
    LicenseInterfaceSingleton__clinit()
    LicenseInterfaceSingleton__sv_licenseInterface = v
    Return v
    Return 0
End Function
Function LicenseInterfaceSingleton__clinit%()
    If (LicenseInterfaceSingleton__sinit <> 0) Then
        Return 0
    EndIf
    LicenseInterfaceSingleton__sinit = 1
    Object__clinit()
    LicenseInterfaceSingleton__sv_licenseInterface = AbeNoLicense__s_getInstance_0()
    Return 0
    Return 0
End Function
Function LicenseInterfaceSingleton__initFields%(this%)
    Return 0
    Return 0
End Function
Function LicenseInterfaceSingleton__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return LicenseInterfaceSingleton__initFields(this)
    Return 0
End Function
Function LicenseInterfaceSingleton__new_0%()
    Local this%
    LicenseInterfaceSingleton__clinit()
    this = jnew(jcid_LicenseInterfaceSingleton, jsize_LicenseInterfaceSingleton)
    LicenseInterfaceSingleton__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function LicenseInterfaceSingleton__s_getInstance_0%()
    LicenseInterfaceSingleton__clinit()
    Return LicenseInterfaceSingleton__sget_licenseInterface()
    Return 0
    Return 0
End Function
Function LicenseInterfaceSingleton__s_init_1__pO%(p_licenseInterface%)
    Local l_licenseInterface%
    LicenseInterfaceSingleton__clinit()
    l_licenseInterface = p_licenseInterface
    If (l_licenseInterface <> 0) Then
        LicenseInterfaceSingleton__sset_licenseInterface(l_licenseInterface)
    EndIf
    Return 0
    Return 0
End Function

