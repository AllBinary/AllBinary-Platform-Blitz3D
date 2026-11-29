; jpackage org.allbinary.input.automation.module.osgi
; jclass InputAutomationModuleServiceConsumer extends InputAutomationServiceConsumer
Global InputAutomationModuleServiceConsumer__sinit% = 0
Function InputAutomationModuleServiceConsumer__clinit%()
    If (InputAutomationModuleServiceConsumer__sinit <> 0) Then
        Return 0
    EndIf
    InputAutomationModuleServiceConsumer__sinit = 1
    InputAutomationServiceConsumer__clinit()
    Return 0
    Return 0
End Function
Function InputAutomationModuleServiceConsumer__initFields%(this%)
    Return 0
    Return 0
End Function
Function InputAutomationModuleServiceConsumer__init_1%(this%, p_bundleContext%)
    Local l_bundleContext%
    l_bundleContext = p_bundleContext
    InputAutomationServiceConsumer__init_3(this, jm_getName_0(jr_str(jls_ce2fd91876d397ad)), l_bundleContext, InputAutomationModuleOSGIServiceVisitor__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    InputAutomationModuleServiceConsumer__initFields(this)
    Return 0
    Return 0
End Function
Function InputAutomationModuleServiceConsumer__new_1%(p_bundleContext%)
    Local this%
    InputAutomationModuleServiceConsumer__clinit()
    this = jnew(jcid_InputAutomationModuleServiceConsumer, jsize_InputAutomationModuleServiceConsumer)
    InputAutomationModuleServiceConsumer__init_1(this, p_bundleContext)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
; jstr jls_ce2fd91876d397ad "InputAutomationModuleServiceInterface"

