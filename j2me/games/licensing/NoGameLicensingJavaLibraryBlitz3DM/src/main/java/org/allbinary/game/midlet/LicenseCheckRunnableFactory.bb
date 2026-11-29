; jpackage org.allbinary.game.midlet
; jclass LicenseCheckRunnableFactory extends Object
Global LicenseCheckRunnableFactory__sinit% = 0
Function LicenseCheckRunnableFactory__clinit%()
    If (LicenseCheckRunnableFactory__sinit <> 0) Then
        Return 0
    EndIf
    LicenseCheckRunnableFactory__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function LicenseCheckRunnableFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function LicenseCheckRunnableFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return LicenseCheckRunnableFactory__initFields(this)
    Return 0
End Function
Function LicenseCheckRunnableFactory__new_0%()
    Local this%
    LicenseCheckRunnableFactory__clinit()
    this = jnew(jcid_LicenseCheckRunnableFactory, jsize_LicenseCheckRunnableFactory)
    LicenseCheckRunnableFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function LicenseCheckRunnableFactory__m_getInstance_1__pO%(this%, p_specialDemoGameMidlet%)
    Local l_specialDemoGameMidlet%
    l_specialDemoGameMidlet = p_specialDemoGameMidlet
    Return NullABRunnable__s_getInstance_0()
    Return 0
    Return 0
End Function

