; jpackage org.allbinary.game.midlet
; jclass SpecialDemoGameMidlet extends DemoGameMidlet
Global SpecialDemoGameMidlet__sinit% = 0
Function SpecialDemoGameMidlet__clinit%()
    If (SpecialDemoGameMidlet__sinit <> 0) Then
        Return 0
    EndIf
    SpecialDemoGameMidlet__sinit = 1
    DemoGameMidlet__clinit()
    Return 0
    Return 0
End Function
Function SpecialDemoGameMidlet__initFields%(this%)
    Return 0
    Return 0
End Function
Function SpecialDemoGameMidlet__init_4%(this%, p_clientInformationFactory%, p_licenseLoadingType%, p_demoSetupFactory%, p_licenseCheckRunnableFactory%)
    Local l_clientInformationFactory%, l_licenseLoadingType%, l_demoSetupFactory%, l_licenseCheckRunnableFactory%
    l_clientInformationFactory = p_clientInformationFactory
    l_licenseLoadingType = p_licenseLoadingType
    l_demoSetupFactory = p_demoSetupFactory
    l_licenseCheckRunnableFactory = p_licenseCheckRunnableFactory
    DemoGameMidlet__init_1(this, l_clientInformationFactory)
    If (jexc <> 0) Then
        Return 0
    EndIf
    SpecialDemoGameMidlet__initFields(this)
    Return 0
    Return 0
End Function
Function SpecialDemoGameMidlet__new_4%(p_clientInformationFactory%, p_licenseLoadingType%, p_demoSetupFactory%, p_licenseCheckRunnableFactory%)
    Local this%
    SpecialDemoGameMidlet__clinit()
    this = jnew(jcid_SpecialDemoGameMidlet, jsize_SpecialDemoGameMidlet)
    SpecialDemoGameMidlet__init_4(this, p_clientInformationFactory, p_licenseLoadingType, p_demoSetupFactory, p_licenseCheckRunnableFactory)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function SpecialDemoGameMidlet__m_initView_0%(this%)
    Return 0
    Return 0
End Function
Function SpecialDemoGameMidlet__m_preInit_0%(this%)
    jm_init_0(LicenseServerInitFileUtil__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

