; jpackage org.allbinary.time
; jclass LicenseStupidTimerFactory extends Object
Global LicenseStupidTimerFactory__sinit% = 0
Global LicenseStupidTimerFactory__sv_instance% = 0
Function LicenseStupidTimerFactory__sget_instance%()
    LicenseStupidTimerFactory__clinit()
    Return LicenseStupidTimerFactory__sv_instance
    Return 0
End Function
Function LicenseStupidTimerFactory__sset_instance%(v%)
    LicenseStupidTimerFactory__clinit()
    LicenseStupidTimerFactory__sv_instance = v
    Return v
    Return 0
End Function
Function LicenseStupidTimerFactory__clinit%()
    If (LicenseStupidTimerFactory__sinit <> 0) Then
        Return 0
    EndIf
    LicenseStupidTimerFactory__sinit = 1
    Object__clinit()
    LicenseStupidTimerFactory__sv_instance = StupidTimer__new_0()
    Return 0
    Return 0
End Function
Function LicenseStupidTimerFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function LicenseStupidTimerFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return LicenseStupidTimerFactory__initFields(this)
    Return 0
End Function
Function LicenseStupidTimerFactory__new_0%()
    Local this%
    LicenseStupidTimerFactory__clinit()
    this = jnew(jcid_LicenseStupidTimerFactory, jsize_LicenseStupidTimerFactory)
    LicenseStupidTimerFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function LicenseStupidTimerFactory__s_getInstance_0%()
    LicenseStupidTimerFactory__clinit()
    Return LicenseStupidTimerFactory__sget_instance()
    Return 0
    Return 0
End Function

