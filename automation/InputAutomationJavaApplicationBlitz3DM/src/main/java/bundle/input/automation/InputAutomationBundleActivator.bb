; jpackage bundle.input.automation
; jclass InputAutomationBundleActivator extends Object implements BundleActivator InputAutomationBundleActivatorListenerInterface
; jfield InputAutomationBundleActivator logUtil commonStrings
Global InputAutomationBundleActivator__sinit% = 0
Global InputAutomationBundleActivator__sv_moduleManagementThread% = 0
Function InputAutomationBundleActivator__sget_moduleManagementThread%()
    InputAutomationBundleActivator__clinit()
    Return InputAutomationBundleActivator__sv_moduleManagementThread
    Return 0
End Function
Function InputAutomationBundleActivator__sset_moduleManagementThread%(v%)
    InputAutomationBundleActivator__clinit()
    InputAutomationBundleActivator__sv_moduleManagementThread = v
    Return v
    Return 0
End Function
Global InputAutomationBundleActivator__sv_bundleContext% = 0
Function InputAutomationBundleActivator__sget_bundleContext%()
    InputAutomationBundleActivator__clinit()
    Return InputAutomationBundleActivator__sv_bundleContext
    Return 0
End Function
Function InputAutomationBundleActivator__sset_bundleContext%(v%)
    InputAutomationBundleActivator__clinit()
    InputAutomationBundleActivator__sv_bundleContext = v
    Return v
    Return 0
End Function
Function InputAutomationBundleActivator__clinit%()
    If (InputAutomationBundleActivator__sinit <> 0) Then
        Return 0
    EndIf
    InputAutomationBundleActivator__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function InputAutomationBundleActivator__initFields%(this%)
    InputAutomationBundleActivator__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    InputAutomationBundleActivator__uset_commonStrings(this, CommonStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function InputAutomationBundleActivator__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return InputAutomationBundleActivator__initFields(this)
    Return 0
End Function
Function InputAutomationBundleActivator__new_0%()
    Local this%
    InputAutomationBundleActivator__clinit()
    this = jnew(jcid_InputAutomationBundleActivator, jsize_InputAutomationBundleActivator)
    InputAutomationBundleActivator__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function InputAutomationBundleActivator__s_getBundleContext_0%()
    InputAutomationBundleActivator__clinit()
    Return InputAutomationBundleActivator__sget_bundleContext()
    Return 0
    Return 0
End Function
Function InputAutomationBundleActivator__m_start_1__pO%(this%, p_bundleContext%)
    Local l_bundleContext%, jt_0%, l_e%
    l_bundleContext = p_bundleContext
    Repeat
        jm_putF_3__hSOS(InputAutomationBundleActivator__uget_logUtil(this), jgetf_START(InputAutomationBundleActivator__uget_commonStrings(this)), this, jgetf_START(InputAutomationBundleActivator__uget_commonStrings(this)))
        If (jexc <> 0) Then
            Exit
        EndIf
        InputAutomationBundleActivator__uset_bundleContext(this, l_bundleContext)
        InputAutomationBundleActivator__sset_moduleManagementThread(Thread__new_1(InputAutomationNewBundleRunnable__new_1(this)))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_start_0(InputAutomationBundleActivator__sget_moduleManagementThread())
        If (jexc <> 0) Then
            Exit
        EndIf
        InputAutomationJFrame__s_create_1__hO(this)
        If (jexc <> 0) Then
            Exit
        EndIf
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        jm_put_4__hSOSU(InputAutomationBundleActivator__uget_logUtil(this), jgetf_EXCEPTION(InputAutomationBundleActivator__uget_commonStrings(this)), this, jgetf_START(InputAutomationBundleActivator__uget_commonStrings(this)), l_e)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jthrow(l_e)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function InputAutomationBundleActivator__m_registerAsService_0%(this%)
    OSGIActivatorUtil__s_registerAsService_3__hOUS(jm_getBundleContext_0(this), InputAutomationServiceFactory__s_getInstance_0(), jm_getName_0(jr_str(jls_348b933984e4e815)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    OSGIActivatorUtil__s_registerAsService_3__hOUS(jm_getBundleContext_0(this), InputAutomationServiceFactory__s_getInstance_0(), jm_getName_0(jr_str(jls_e9b614160dfb9e19)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function InputAutomationBundleActivator__m_useServices_0%(this%)
    jm_process_0(InputAutomationRobotServiceConsumer__new_1(jm_getBundleContext_0(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_process_0(InputAutomationModuleServiceConsumer__new_1(jm_getBundleContext_0(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function InputAutomationBundleActivator__m_stop_1__pO%(this%, p_context%)
    Local l_context%
    l_context = p_context
    jm_putF_3__hSOS(InputAutomationBundleActivator__uget_logUtil(this), jgetf_START(InputAutomationBundleActivator__uget_commonStrings(this)), this, jr_str(jls_ef399b2d446bb37b))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (InputAutomationJFrame__s_getInstance_0() <> 0) Then
        InputAutomationJFrame__s_destroy_0()
        If (jexc <> 0) Then
            Return 0
        EndIf
    Else
        jm_putF_3__hSOS(InputAutomationBundleActivator__uget_logUtil(this), jr_str(jls_d872274833cb68c5), this, jr_str(jls_ef399b2d446bb37b))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_348b933984e4e815 "InputAutomationConfigurationModuleChangeListener"
; jstr jls_d872274833cb68c5 "Nothing to stop"
; jstr jls_e9b614160dfb9e19 "InputAutomationRobotChangeListener"
; jstr jls_ef399b2d446bb37b "stop"

