; jpackage org.allbinary.input.automation.module.osgi
; jclass InputAutomationModuleBundleActivator extends Object implements BundleActivator
; jfield InputAutomationModuleBundleActivator logUtil commonStrings inputAutomationModuleInterface serviceFactory
Global InputAutomationModuleBundleActivator__sinit% = 0
Function InputAutomationModuleBundleActivator__clinit%()
    If (InputAutomationModuleBundleActivator__sinit <> 0) Then
        Return 0
    EndIf
    InputAutomationModuleBundleActivator__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function InputAutomationModuleBundleActivator__initFields%(this%)
    InputAutomationModuleBundleActivator__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    InputAutomationModuleBundleActivator__uset_commonStrings(this, CommonStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function InputAutomationModuleBundleActivator__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    InputAutomationModuleBundleActivator__initFields(this)
    jm_init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function InputAutomationModuleBundleActivator__new_0%()
    Local this%
    InputAutomationModuleBundleActivator__clinit()
    this = jnew(jcid_InputAutomationModuleBundleActivator, jsize_InputAutomationModuleBundleActivator)
    InputAutomationModuleBundleActivator__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function InputAutomationModuleBundleActivator__m_init_0%(this%)
    jthrow(RuntimeException__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function InputAutomationModuleBundleActivator__m_getInputAutomationConfigurationModuleChangeListener_1__pO%(this%, p_context%)
    Local l_context%, l_serviceReference%, l_inputAutomationConfigurationModuleChangeListener%
    l_context = p_context
    l_serviceReference = jm_getServiceReference_1__hS(l_context, jm_getName_0(jr_str(jls_348b933984e4e815)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_serviceReference <> 0) Then
        l_inputAutomationConfigurationModuleChangeListener = jm_getService_1__hO(l_context, l_serviceReference)
        If (jexc <> 0) Then
            Return 0
        EndIf
        If (l_inputAutomationConfigurationModuleChangeListener = 0) Then
            jthrow(Exception__new_1(jr_str(jls_653f21135da8afe9)))
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        Return l_inputAutomationConfigurationModuleChangeListener
    Else
        jm_putF_3__hSOS(InputAutomationModuleBundleActivator__uget_logUtil(this), jr_concat(jr_str(jls_b081672216559776), jm_getName_0(jr_str(jls_348b933984e4e815))), this, jr_str(jls_04c96946da6789d9))
        If (jexc <> 0) Then
            Return 0
        EndIf
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function InputAutomationModuleBundleActivator__m_addModules_1__pO%(this%, p_context%)
    Local l_context%, l_inputAutomationConfigurationModuleChangeListener%, l_index%, jfirst_N68921%
    Local l_inputAutomationConfigurationModuleChangeEvent%, jt_0%, l_e%
    l_context = p_context
    Repeat
        jm_putF_3__hSOS(InputAutomationModuleBundleActivator__uget_logUtil(this), jgetf_START(InputAutomationModuleBundleActivator__uget_commonStrings(this)), this, jr_str(jls_04c96946da6789d9))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_inputAutomationConfigurationModuleChangeListener = jm_getInputAutomationConfigurationModuleChangeListener_1__hO(this, l_context)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (l_inputAutomationConfigurationModuleChangeListener <> 0) Then
            l_index = 0
            jfirst_N68921 = 1
            Repeat
                If (Not jfirst_N68921) Then
                    l_index = (l_index + 1)
                EndIf
                jfirst_N68921 = 0
                If (Not (l_index < jr_alen(jm_getInputAutomationModuleInterface_0(this)))) Then
                    Exit
                EndIf
                l_inputAutomationConfigurationModuleChangeEvent = InputAutomationConfigurationUtil__s_getChangeEvent_1__hU(jr_aget(jm_getInputAutomationModuleInterface_0(this), l_index))
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_onAdd_1__hO(l_inputAutomationConfigurationModuleChangeListener, l_inputAutomationConfigurationModuleChangeEvent)
                If (jexc <> 0) Then
                    Exit
                EndIf
            Forever
            If (jexc <> 0) Then
                Exit
            EndIf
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
        jm_putF_3__hSOS(InputAutomationModuleBundleActivator__uget_logUtil(this), jgetf_EXCEPTION(InputAutomationModuleBundleActivator__uget_commonStrings(this)), this, jr_str(jls_04c96946da6789d9))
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
Function InputAutomationModuleBundleActivator__m_registerAsService_1__pO%(this%, p_bundleContext%)
    Local l_bundleContext%
    l_bundleContext = p_bundleContext
    OSGIActivatorUtil__s_registerAsService_3__hOOS(l_bundleContext, InputAutomationModuleBundleActivator__u_getServiceFactory_0(this), jm_getName_0(jr_str(jls_ce2fd91876d397ad)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function InputAutomationModuleBundleActivator__m_removeModules_1__pO%(this%, p_context%)
    Local l_context%, l_inputAutomationConfigurationModuleChangeListener%, l_index%, jfirst_N69488%
    Local l_inputAutomationConfigurationModuleChangeEvent%, jt_0%, l_e%
    l_context = p_context
    Repeat
        jm_putF_3__hSOS(InputAutomationModuleBundleActivator__uget_logUtil(this), jgetf_START(InputAutomationModuleBundleActivator__uget_commonStrings(this)), this, jr_str(jls_7ffd380d95ac4433))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_inputAutomationConfigurationModuleChangeListener = jm_getInputAutomationConfigurationModuleChangeListener_1__hO(this, l_context)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (l_inputAutomationConfigurationModuleChangeListener <> 0) Then
            l_index = 0
            jfirst_N69488 = 1
            Repeat
                If (Not jfirst_N69488) Then
                    l_index = (l_index + 1)
                EndIf
                jfirst_N69488 = 0
                If (Not (l_index < jr_alen(jm_getInputAutomationModuleInterface_0(this)))) Then
                    Exit
                EndIf
                l_inputAutomationConfigurationModuleChangeEvent = InputAutomationConfigurationUtil__s_getChangeEvent_1__hU(jr_aget(jm_getInputAutomationModuleInterface_0(this), l_index))
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_onRemove_1__hO(l_inputAutomationConfigurationModuleChangeListener, l_inputAutomationConfigurationModuleChangeEvent)
                If (jexc <> 0) Then
                    Exit
                EndIf
            Forever
            If (jexc <> 0) Then
                Exit
            EndIf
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
        jm_putF_3__hSOS(InputAutomationModuleBundleActivator__uget_logUtil(this), jgetf_EXCEPTION(InputAutomationModuleBundleActivator__uget_commonStrings(this)), this, jr_str(jls_7ffd380d95ac4433))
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
Function InputAutomationModuleBundleActivator__m_start_1__pO%(this%, p_context%)
    Local l_context%
    l_context = p_context
    jm_putF_3__hSOS(InputAutomationModuleBundleActivator__uget_logUtil(this), jgetf_START(InputAutomationModuleBundleActivator__uget_commonStrings(this)), this, jgetf_START(InputAutomationModuleBundleActivator__uget_commonStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_addModules_1__hO(this, l_context)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_registerAsService_1__hO(this, l_context)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function InputAutomationModuleBundleActivator__m_stop_1__pO%(this%, p_context%)
    Local l_context%
    l_context = p_context
    jm_putF_3__hSOS(InputAutomationModuleBundleActivator__uget_logUtil(this), jgetf_START(InputAutomationModuleBundleActivator__uget_commonStrings(this)), this, jr_str(jls_ef399b2d446bb37b))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_removeModules_1__hO(this, l_context)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function InputAutomationModuleBundleActivator__m_getInputAutomationModuleInterface_0%(this%)
    Return InputAutomationModuleBundleActivator__uget_inputAutomationModuleInterface(this)
    Return 0
    Return 0
End Function
Function InputAutomationModuleBundleActivator__m_setInputAutomationModuleInterface_1__pA%(this%, p_inputAutomationModuleInterface%)
    Local l_inputAutomationModuleInterface%
    l_inputAutomationModuleInterface = p_inputAutomationModuleInterface
    InputAutomationModuleBundleActivator__uset_inputAutomationModuleInterface(this, l_inputAutomationModuleInterface)
    Return 0
    Return 0
End Function
Function InputAutomationModuleBundleActivator__m_getServiceFactory_0%(this%)
    Return InputAutomationModuleBundleActivator__uget_serviceFactory(this)
    Return 0
    Return 0
End Function
Function InputAutomationModuleBundleActivator__m_setServiceFactory_1__pO%(this%, p_serviceObject%)
    Local l_serviceObject%
    l_serviceObject = p_serviceObject
    InputAutomationModuleBundleActivator__uset_serviceFactory(this, l_serviceObject)
    Return 0
    Return 0
End Function
; jstr jls_04c96946da6789d9 "addModules"
; jstr jls_348b933984e4e815 "InputAutomationConfigurationModuleChangeListener"
; jstr jls_653f21135da8afe9 "No Service For ServiceReference"
; jstr jls_7ffd380d95ac4433 "removeModules"
; jstr jls_b081672216559776 "No ServiceReference: "
; jstr jls_ce2fd91876d397ad "InputAutomationModuleServiceInterface"
; jstr jls_ef399b2d446bb37b "stop"

