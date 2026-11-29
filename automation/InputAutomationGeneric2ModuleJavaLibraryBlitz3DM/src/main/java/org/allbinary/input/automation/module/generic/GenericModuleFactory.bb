; jpackage org.allbinary.input.automation.module.generic
; jclass GenericModuleFactory extends AbstractInputAutomationFactory
Global GenericModuleFactory__sinit% = 0
Global GenericModuleFactory__sv_NAME% = 0
Function GenericModuleFactory__sget_NAME%()
    GenericModuleFactory__clinit()
    Return GenericModuleFactory__sv_NAME
    Return 0
End Function
Function GenericModuleFactory__sset_NAME%(v%)
    GenericModuleFactory__clinit()
    GenericModuleFactory__sv_NAME = v
    Return v
    Return 0
End Function
Function GenericModuleFactory__clinit%()
    If (GenericModuleFactory__sinit <> 0) Then
        Return 0
    EndIf
    GenericModuleFactory__sinit = 1
    AbstractInputAutomationFactory__clinit()
    GenericModuleFactory__sv_NAME = jr_concat(jr_str(jls_8045a0a6c688b063), InputAutomationModuleData__sget_MODULE_NAME_END())
    Return 0
    Return 0
End Function
Function GenericModuleFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function GenericModuleFactory__init_0%(this%)
    AbstractInputAutomationFactory__init_2(this, GenericModuleFactory__uget_NAME(this), GenericModuleConfigurationJPanel__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    GenericModuleFactory__initFields(this)
    Return 0
    Return 0
End Function
Function GenericModuleFactory__new_0%()
    Local this%
    GenericModuleFactory__clinit()
    this = jnew(jcid_GenericModuleFactory, jsize_GenericModuleFactory)
    GenericModuleFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function GenericModuleFactory__m_getInstance_0%(this%)
    Local l_genericProfile%, l_inputAutomationActionInterface%
    l_genericProfile = jm_getSelectedGenericProfile_0((jm_getConfigurationJPanel_0(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_inputAutomationActionInterface = GenericInputAutomationAction__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return GenericInputAutomationWorker__new_4(l_inputAutomationActionInterface, l_genericProfile, NoMotionRectangleConstraints__new_0(), NoImageComparatorConstraints__new_0())
    Return 0
    Return 0
End Function
; jstr jls_8045a0a6c688b063 "Generic"

