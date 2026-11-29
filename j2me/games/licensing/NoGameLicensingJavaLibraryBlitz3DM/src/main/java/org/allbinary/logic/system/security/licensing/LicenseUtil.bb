; jpackage org.allbinary.logic.system.security.licensing
; jclass LicenseUtil extends Object
Global LicenseUtil__sinit% = 0
Global LicenseUtil__sv_instance% = 0
Function LicenseUtil__sget_instance%()
    LicenseUtil__clinit()
    Return LicenseUtil__sv_instance
    Return 0
End Function
Function LicenseUtil__sset_instance%(v%)
    LicenseUtil__clinit()
    LicenseUtil__sv_instance = v
    Return v
    Return 0
End Function
Function LicenseUtil__clinit%()
    If (LicenseUtil__sinit <> 0) Then
        Return 0
    EndIf
    LicenseUtil__sinit = 1
    Object__clinit()
    LicenseUtil__sv_instance = LicenseUtil__new_0()
    Return 0
    Return 0
End Function
Function LicenseUtil__initFields%(this%)
    Return 0
    Return 0
End Function
Function LicenseUtil__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return LicenseUtil__initFields(this)
    Return 0
End Function
Function LicenseUtil__new_0%()
    Local this%
    LicenseUtil__clinit()
    this = jnew(jcid_LicenseUtil, jsize_LicenseUtil)
    LicenseUtil__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function LicenseUtil__s_getInstance_0%()
    LicenseUtil__clinit()
    Return LicenseUtil__sget_instance()
    Return 0
    Return 0
End Function
Function LicenseUtil__m_init_0%(this%)
    Return 0
    Return 0
End Function
Function LicenseUtil__m_isRunning_0%(this%)
    Return 0
    Return 0
    Return 0
End Function
Function LicenseUtil__m_setRunning_1__pZ%(this%, p_running%)
    Local l_running%
    l_running = p_running
    Return 0
    Return 0
End Function
Function LicenseUtil__m_shouldWait_1__pO%(this%, p_commandListener%)
    Local l_commandListener%
    l_commandListener = p_commandListener
    Return jm_isRunning_0(this)
    Return 0
    Return 0
End Function

