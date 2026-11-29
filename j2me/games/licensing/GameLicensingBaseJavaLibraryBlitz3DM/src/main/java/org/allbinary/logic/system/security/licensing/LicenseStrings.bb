; jpackage org.allbinary.logic.system.security.licensing
; jclass LicenseStrings extends Object
; jfield LicenseStrings LOCKED
Global LicenseStrings__sinit% = 0
Global LicenseStrings__sv_instance% = 0
Function LicenseStrings__sget_instance%()
    LicenseStrings__clinit()
    Return LicenseStrings__sv_instance
    Return 0
End Function
Function LicenseStrings__sset_instance%(v%)
    LicenseStrings__clinit()
    LicenseStrings__sv_instance = v
    Return v
    Return 0
End Function
Function LicenseStrings__clinit%()
    If (LicenseStrings__sinit <> 0) Then
        Return 0
    EndIf
    LicenseStrings__sinit = 1
    Object__clinit()
    LicenseStrings__sv_instance = LicenseStrings__new_0()
    Return 0
    Return 0
End Function
Function LicenseStrings__initFields%(this%)
    LicenseStrings__uset_LOCKED(this, jr_str(jls_d808bd2ef08938de))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function LicenseStrings__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return LicenseStrings__initFields(this)
    Return 0
End Function
Function LicenseStrings__new_0%()
    Local this%
    LicenseStrings__clinit()
    this = jnew(jcid_LicenseStrings, jsize_LicenseStrings)
    LicenseStrings__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function LicenseStrings__s_getInstance_0%()
    LicenseStrings__clinit()
    Return LicenseStrings__sget_instance()
    Return 0
    Return 0
End Function
; jstr jls_d808bd2ef08938de "Demo Locked Feature"

