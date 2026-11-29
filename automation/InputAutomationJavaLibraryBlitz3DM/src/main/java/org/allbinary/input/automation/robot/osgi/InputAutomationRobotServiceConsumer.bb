; jpackage org.allbinary.input.automation.robot.osgi
; jclass InputAutomationRobotServiceConsumer extends InputAutomationServiceConsumer
Global InputAutomationRobotServiceConsumer__sinit% = 0
Function InputAutomationRobotServiceConsumer__clinit%()
    If (InputAutomationRobotServiceConsumer__sinit <> 0) Then
        Return 0
    EndIf
    InputAutomationRobotServiceConsumer__sinit = 1
    InputAutomationServiceConsumer__clinit()
    Return 0
    Return 0
End Function
Function InputAutomationRobotServiceConsumer__initFields%(this%)
    Return 0
    Return 0
End Function
Function InputAutomationRobotServiceConsumer__init_1%(this%, p_bundleContext%)
    Local l_bundleContext%
    l_bundleContext = p_bundleContext
    InputAutomationServiceConsumer__init_3(this, jm_getName_0(jr_str(jls_9c820c5dbeeba962)), l_bundleContext, InputAutomationRobotOSGIServiceVisitor__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    InputAutomationRobotServiceConsumer__initFields(this)
    Return 0
    Return 0
End Function
Function InputAutomationRobotServiceConsumer__new_1%(p_bundleContext%)
    Local this%
    InputAutomationRobotServiceConsumer__clinit()
    this = jnew(jcid_InputAutomationRobotServiceConsumer, jsize_InputAutomationRobotServiceConsumer)
    InputAutomationRobotServiceConsumer__init_1(this, p_bundleContext)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
; jstr jls_9c820c5dbeeba962 "InputAutomationRobotServiceInterface"

