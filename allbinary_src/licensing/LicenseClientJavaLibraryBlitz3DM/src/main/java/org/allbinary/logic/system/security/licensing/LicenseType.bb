; jpackage org.allbinary.logic.system.security.licensing
; jclass LicenseType extends Object
; jfield LicenseType name
Global LicenseType__sinit% = 0
Function LicenseType__clinit%()
    If (LicenseType__sinit <> 0) Then
        Return 0
    EndIf
    LicenseType__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function LicenseType__initFields%(this%)
    Return 0
    Return 0
End Function
Function LicenseType__init_1%(this%, p_name%)
    Local l_name%
    l_name = p_name
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    LicenseType__initFields(this)
    jm_setName_1__hS(this, l_name)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function LicenseType__new_1%(p_name%)
    Local this%
    LicenseType__clinit()
    this = jnew(jcid_LicenseType, jsize_LicenseType)
    LicenseType__init_1(this, p_name)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function LicenseType__m_setName_1__pS%(this%, p_name%)
    Local l_name%
    l_name = p_name
    LicenseType__uset_name(this, l_name)
    Return 0
    Return 0
End Function
Function LicenseType__m_getName_0%(this%)
    Return LicenseType__uget_name(this)
    Return 0
    Return 0
End Function

