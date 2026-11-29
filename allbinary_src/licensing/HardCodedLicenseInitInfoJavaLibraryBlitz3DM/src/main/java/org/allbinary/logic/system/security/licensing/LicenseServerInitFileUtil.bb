; jpackage org.allbinary.logic.system.security.licensing
; jclass LicenseServerInitFileUtil extends Object
Global LicenseServerInitFileUtil__sinit% = 0
Function LicenseServerInitFileUtil__clinit%()
    If (LicenseServerInitFileUtil__sinit <> 0) Then
        Return 0
    EndIf
    LicenseServerInitFileUtil__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function LicenseServerInitFileUtil__initFields%(this%)
    Return 0
    Return 0
End Function
Function LicenseServerInitFileUtil__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return LicenseServerInitFileUtil__initFields(this)
    Return 0
End Function
Function LicenseServerInitFileUtil__new_0%()
    Local this%
    LicenseServerInitFileUtil__clinit()
    this = jnew(jcid_LicenseServerInitFileUtil, jsize_LicenseServerInitFileUtil)
    LicenseServerInitFileUtil__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function LicenseServerInitFileUtil__m_init_0%(this%)
    Return 0
    Return 0
End Function
Function LicenseServerInitFileUtil__m_write_0%(this%)
    Return 0
    Return 0
End Function

