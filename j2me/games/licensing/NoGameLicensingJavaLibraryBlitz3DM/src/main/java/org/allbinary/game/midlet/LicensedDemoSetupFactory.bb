; jpackage org.allbinary.game.midlet
; jclass LicensedDemoSetupFactory extends Object
Global LicensedDemoSetupFactory__sinit% = 0
Function LicensedDemoSetupFactory__clinit%()
    If (LicensedDemoSetupFactory__sinit <> 0) Then
        Return 0
    EndIf
    LicensedDemoSetupFactory__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function LicensedDemoSetupFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function LicensedDemoSetupFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return LicensedDemoSetupFactory__initFields(this)
    Return 0
End Function
Function LicensedDemoSetupFactory__new_0%()
    Local this%
    LicensedDemoSetupFactory__clinit()
    this = jnew(jcid_LicensedDemoSetupFactory, jsize_LicensedDemoSetupFactory)
    LicensedDemoSetupFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function LicensedDemoSetupFactory__m_getInstance_0%(this%)
    Return DemoSetup__new_0()
    Return 0
    Return 0
End Function

