; jpackage org.allbinary.game.midlet
; jclass LicenseLoadingType extends Object
Global LicenseLoadingType__sinit% = 0
Function LicenseLoadingType__clinit%()
    If (LicenseLoadingType__sinit <> 0) Then
        Return 0
    EndIf
    LicenseLoadingType__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function LicenseLoadingType__initFields%(this%)
    Return 0
    Return 0
End Function
Function LicenseLoadingType__init_1%(this%, p_name%)
    Local l_name%
    l_name = p_name
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    LicenseLoadingType__initFields(this)
    Return 0
    Return 0
End Function
Function LicenseLoadingType__new_1%(p_name%)
    Local this%
    LicenseLoadingType__clinit()
    this = jnew(jcid_LicenseLoadingType, jsize_LicenseLoadingType)
    LicenseLoadingType__init_1(this, p_name)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function

