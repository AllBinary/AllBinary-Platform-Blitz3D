; jpackage org.allbinary.input.automation.module.game.test
; jclass TestModuleFactory extends AbstractInputAutomationFactory
; jfield TestModuleFactory blankModuleConfigurationJPanel
Global TestModuleFactory__sinit% = 0
Global TestModuleFactory__sv_NAME% = 0
Function TestModuleFactory__sget_NAME%()
    TestModuleFactory__clinit()
    Return TestModuleFactory__sv_NAME
    Return 0
End Function
Function TestModuleFactory__sset_NAME%(v%)
    TestModuleFactory__clinit()
    TestModuleFactory__sv_NAME = v
    Return v
    Return 0
End Function
Function TestModuleFactory__clinit%()
    If (TestModuleFactory__sinit <> 0) Then
        Return 0
    EndIf
    TestModuleFactory__sinit = 1
    AbstractInputAutomationFactory__clinit()
    TestModuleFactory__sv_NAME = jr_concat(jr_str(jls_3e070d2e006b95a0), InputAutomationModuleData__sget_MODULE_NAME_END())
    Return 0
    Return 0
End Function
Function TestModuleFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function TestModuleFactory__init_0%(this%)
    AbstractInputAutomationFactory__init_2(this, TestModuleFactory__uget_NAME(this), BlankModuleConfigurationJPanel__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    TestModuleFactory__initFields(this)
    Return 0
    Return 0
End Function
Function TestModuleFactory__new_0%()
    Local this%
    TestModuleFactory__clinit()
    this = jnew(jcid_TestModuleFactory, jsize_TestModuleFactory)
    TestModuleFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function TestModuleFactory__m_getName_0%(this%)
    Return TestModuleFactory__sget_NAME()
    Return 0
    Return 0
End Function
Function TestModuleFactory__m_getConfigurationJPanel_0%(this%)
    Return TestModuleFactory__uget_blankModuleConfigurationJPanel(this)
    Return 0
    Return 0
End Function
Function TestModuleFactory__m_getInstance_0%(this%)
    Return 0
    Return 0
    Return 0
End Function
; jstr jls_3e070d2e006b95a0 "Test New Game"

