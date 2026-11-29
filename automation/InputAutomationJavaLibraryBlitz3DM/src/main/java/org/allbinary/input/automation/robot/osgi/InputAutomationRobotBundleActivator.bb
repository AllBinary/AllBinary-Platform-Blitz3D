; jpackage org.allbinary.input.automation.robot.osgi
; jclass InputAutomationRobotBundleActivator extends Object implements BundleActivator
; jfield InputAutomationRobotBundleActivator logUtil commonStrings inputRobotInterface serviceFactory
Global InputAutomationRobotBundleActivator__sinit% = 0
Function InputAutomationRobotBundleActivator__clinit%()
    If (InputAutomationRobotBundleActivator__sinit <> 0) Then
        Return 0
    EndIf
    InputAutomationRobotBundleActivator__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function InputAutomationRobotBundleActivator__initFields%(this%)
    InputAutomationRobotBundleActivator__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    InputAutomationRobotBundleActivator__uset_commonStrings(this, CommonStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function InputAutomationRobotBundleActivator__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    InputAutomationRobotBundleActivator__initFields(this)
    jm_init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function InputAutomationRobotBundleActivator__new_0%()
    Local this%
    InputAutomationRobotBundleActivator__clinit()
    this = jnew(jcid_InputAutomationRobotBundleActivator, jsize_InputAutomationRobotBundleActivator)
    InputAutomationRobotBundleActivator__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function InputAutomationRobotBundleActivator__m_init_0%(this%)
    jthrow(RuntimeException__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function InputAutomationRobotBundleActivator__m_registerAsService_1__pO%(this%, p_bundleContext%)
    Local l_bundleContext%
    l_bundleContext = p_bundleContext
    OSGIActivatorUtil__s_registerAsService_3__hOOS(l_bundleContext, InputAutomationRobotBundleActivator__u_getServiceFactory_0(this), jm_getName_0(jr_str(jls_9c820c5dbeeba962)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function InputAutomationRobotBundleActivator__m_getInputAutomationRobotChangeListener_1__pO%(this%, p_context%)
    Local l_context%, l_serviceReference%, l_inputAutomationRobotChangeListener%
    l_context = p_context
    l_serviceReference = jm_getServiceReference_1__hS(l_context, jm_getName_0(jr_str(jls_e9b614160dfb9e19)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_serviceReference <> 0) Then
        l_inputAutomationRobotChangeListener = jm_getService_1__hO(l_context, l_serviceReference)
        If (jexc <> 0) Then
            Return 0
        EndIf
        If (l_inputAutomationRobotChangeListener = 0) Then
            jthrow(Exception__new_1(jr_str(jls_653f21135da8afe9)))
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        Return l_inputAutomationRobotChangeListener
    Else
        jm_putF_3__hSOS(InputAutomationRobotBundleActivator__uget_logUtil(this), jr_concat(jr_str(jls_b081672216559776), jm_getName_0(jr_str(jls_e9b614160dfb9e19))), this, jr_str(jls_8824dfd0730d178c))
        If (jexc <> 0) Then
            Return 0
        EndIf
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function InputAutomationRobotBundleActivator__m_addRobots_1__pO%(this%, p_context%)
    Local l_context%, l_inputAutomationRobotChangeListener%, l_index%, jfirst_N69417%, l_inputAutomationRobotChangeEvent%
    Local jt_0%, l_e%
    l_context = p_context
    Repeat
        jm_putF_3__hSOS(InputAutomationRobotBundleActivator__uget_logUtil(this), jgetf_START(InputAutomationRobotBundleActivator__uget_commonStrings(this)), this, jr_str(jls_1d14f5c4936cb71a))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_inputAutomationRobotChangeListener = jm_getInputAutomationRobotChangeListener_1__hO(this, l_context)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (l_inputAutomationRobotChangeListener <> 0) Then
            l_index = 0
            jfirst_N69417 = 1
            Repeat
                If (Not jfirst_N69417) Then
                    l_index = (l_index + 1)
                EndIf
                jfirst_N69417 = 0
                If (Not (l_index < jr_alen(jm_getInputRobotInterface_0(this)))) Then
                    Exit
                EndIf
                l_inputAutomationRobotChangeEvent = InputAutomationRobotUtil__s_getChangeEvent_1__hU(jr_aget(jm_getInputRobotInterface_0(this), l_index))
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_onAdd_1__hO(l_inputAutomationRobotChangeListener, l_inputAutomationRobotChangeEvent)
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
        jm_putF_3__hSOS(InputAutomationRobotBundleActivator__uget_logUtil(this), jgetf_EXCEPTION(InputAutomationRobotBundleActivator__uget_commonStrings(this)), this, jr_str(jls_04c96946da6789d9))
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
Function InputAutomationRobotBundleActivator__m_removeRobots_1__pO%(this%, p_context%)
    Local l_context%, l_inputAutomationRobotChangeListener%, l_index%, jfirst_N69869%, l_inputAutomationRobotChangeEvent%
    Local jt_0%, l_e%
    l_context = p_context
    Repeat
        jm_putF_3__hSOS(InputAutomationRobotBundleActivator__uget_logUtil(this), jgetf_START(InputAutomationRobotBundleActivator__uget_commonStrings(this)), this, jr_str(jls_3cd0e6afe0496945))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_inputAutomationRobotChangeListener = jm_getInputAutomationRobotChangeListener_1__hO(this, l_context)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (l_inputAutomationRobotChangeListener <> 0) Then
            l_index = 0
            jfirst_N69869 = 1
            Repeat
                If (Not jfirst_N69869) Then
                    l_index = (l_index + 1)
                EndIf
                jfirst_N69869 = 0
                If (Not (l_index < jr_alen(jm_getInputRobotInterface_0(this)))) Then
                    Exit
                EndIf
                l_inputAutomationRobotChangeEvent = InputAutomationRobotUtil__s_getChangeEvent_1__hU(jr_aget(jm_getInputRobotInterface_0(this), l_index))
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_onRemove_1__hO(l_inputAutomationRobotChangeListener, l_inputAutomationRobotChangeEvent)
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
        jm_putF_3__hSOS(InputAutomationRobotBundleActivator__uget_logUtil(this), jgetf_EXCEPTION(InputAutomationRobotBundleActivator__uget_commonStrings(this)), this, jr_str(jls_3cd0e6afe0496945))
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
Function InputAutomationRobotBundleActivator__m_start_1__pO%(this%, p_context%)
    Local l_context%
    l_context = p_context
    jm_putF_3__hSOS(InputAutomationRobotBundleActivator__uget_logUtil(this), jgetf_START(InputAutomationRobotBundleActivator__uget_commonStrings(this)), this, jgetf_START(InputAutomationRobotBundleActivator__uget_commonStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_addRobots_1__hO(this, l_context)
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
Function InputAutomationRobotBundleActivator__m_stop_1__pO%(this%, p_context%)
    Local l_context%
    l_context = p_context
    jm_putF_3__hSOS(InputAutomationRobotBundleActivator__uget_logUtil(this), jr_str(jls_11a755d598c0c417), this, jgetf_START(InputAutomationRobotBundleActivator__uget_commonStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_removeRobots_1__hO(this, l_context)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function InputAutomationRobotBundleActivator__m_getServiceFactory_0%(this%)
    Return InputAutomationRobotBundleActivator__uget_serviceFactory(this)
    Return 0
    Return 0
End Function
Function InputAutomationRobotBundleActivator__m_setServiceFactory_1__pO%(this%, p_serviceObject%)
    Local l_serviceObject%
    l_serviceObject = p_serviceObject
    InputAutomationRobotBundleActivator__uset_serviceFactory(this, l_serviceObject)
    Return 0
    Return 0
End Function
Function InputAutomationRobotBundleActivator__m_getInputRobotInterface_0%(this%)
    Return InputAutomationRobotBundleActivator__uget_inputRobotInterface(this)
    Return 0
    Return 0
End Function
Function InputAutomationRobotBundleActivator__m_setInputRobotInterface_1__pA%(this%, p_inputRobotInterface%)
    Local l_inputRobotInterface%
    l_inputRobotInterface = p_inputRobotInterface
    InputAutomationRobotBundleActivator__uset_inputRobotInterface(this, l_inputRobotInterface)
    Return 0
    Return 0
End Function
; jstr jls_04c96946da6789d9 "addModules"
; jstr jls_11a755d598c0c417 "Stop"
; jstr jls_1d14f5c4936cb71a "addRobots"
; jstr jls_3cd0e6afe0496945 "removeRobots"
; jstr jls_653f21135da8afe9 "No Service For ServiceReference"
; jstr jls_8824dfd0730d178c "getInputAutomationRobotChangeListener"
; jstr jls_9c820c5dbeeba962 "InputAutomationRobotServiceInterface"
; jstr jls_b081672216559776 "No ServiceReference: "
; jstr jls_e9b614160dfb9e19 "InputAutomationRobotChangeListener"

