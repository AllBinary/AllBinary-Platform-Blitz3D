; jpackage org.allbinary.osgi.service
; jclass InputAutomationServiceConsumer extends Object
; jfield InputAutomationServiceConsumer logUtil commonStrings osgiServiceUtil registryName bundleContext osgiServiceVisitorInterface
Global InputAutomationServiceConsumer__sinit% = 0
Function InputAutomationServiceConsumer__clinit%()
    If (InputAutomationServiceConsumer__sinit <> 0) Then
        Return 0
    EndIf
    InputAutomationServiceConsumer__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function InputAutomationServiceConsumer__initFields%(this%)
    InputAutomationServiceConsumer__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    InputAutomationServiceConsumer__uset_commonStrings(this, CommonStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    InputAutomationServiceConsumer__uset_osgiServiceUtil(this, OSGIServiceUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function InputAutomationServiceConsumer__init_3%(this%, p_registryName%, p_bundleContext%, p_osgiServiceVisitorInterface%)
    Local l_registryName%, l_bundleContext%, l_osgiServiceVisitorInterface%
    l_registryName = p_registryName
    l_bundleContext = p_bundleContext
    l_osgiServiceVisitorInterface = p_osgiServiceVisitorInterface
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    InputAutomationServiceConsumer__initFields(this)
    jm_setRegistryName_1__hS(this, l_registryName)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setBundleContext_1__hO(this, l_bundleContext)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setOsgiServiceVisitorInterface_1__hO(this, l_osgiServiceVisitorInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function InputAutomationServiceConsumer__new_3%(p_registryName%, p_bundleContext%, p_osgiServiceVisitorInterface%)
    Local this%
    InputAutomationServiceConsumer__clinit()
    this = jnew(jcid_InputAutomationServiceConsumer, jsize_InputAutomationServiceConsumer)
    InputAutomationServiceConsumer__init_3(this, p_registryName, p_bundleContext, p_osgiServiceVisitorInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function InputAutomationServiceConsumer__m_process_0%(this%)
    Local l_vector%, l_size%, l_osgiServiceInterface%, l_index%, jfirst_N68744%
    jm_putF_3__hSOS(InputAutomationServiceConsumer__uget_logUtil(this), jgetf_START(InputAutomationServiceConsumer__uget_commonStrings(this)), this, jgetf_PROCESS(InputAutomationServiceConsumer__uget_commonStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_vector = jm_getServicesObjectVector_2__hOA(InputAutomationServiceConsumer__uget_osgiServiceUtil(this), jm_getBundleContext_0(this), jm_getServiceReferences_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_putF_3__hSOS(InputAutomationServiceConsumer__uget_logUtil(this), jr_concat(jr_concat(jr_str(jls_112e626b00eb4335), jr_strOfLong(jm_size_0(l_vector))), jr_str(jls_008c066f0dfa384d)), this, jgetf_PROCESS(InputAutomationServiceConsumer__uget_commonStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_size = jm_size_0(l_vector)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_osgiServiceInterface = 0
    l_index = 0
    jfirst_N68744 = 1
    Repeat
        If (Not jfirst_N68744) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N68744 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        l_osgiServiceInterface = jm_get_1__hI(l_vector, l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_visit_1__hO(InputAutomationServiceConsumer__u_getOsgiServiceVisitorInterface_0(this), l_osgiServiceInterface) = 0) Then
            jthrow(Exception__new_1(jr_concat(jr_str(jls_2192f23a60cfb3d4), jr_strOf(l_osgiServiceInterface))))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function InputAutomationServiceConsumer__m_getServiceReferences_0%(this%)
    Return jm_getServiceReferences_2__hON(jm_getBundleContext_0(this), jm_getRegistryName_0(this), 0)
    Return 0
    Return 0
End Function
Function InputAutomationServiceConsumer__m_getBundleContext_0%(this%)
    Return InputAutomationServiceConsumer__uget_bundleContext(this)
    Return 0
    Return 0
End Function
Function InputAutomationServiceConsumer__m_setBundleContext_1__pO%(this%, p_aBundleContext%)
    Local l_aBundleContext%
    l_aBundleContext = p_aBundleContext
    InputAutomationServiceConsumer__uset_bundleContext(this, l_aBundleContext)
    Return 0
    Return 0
End Function
Function InputAutomationServiceConsumer__m_getRegistryName_0%(this%)
    Return InputAutomationServiceConsumer__uget_registryName(this)
    Return 0
    Return 0
End Function
Function InputAutomationServiceConsumer__m_setRegistryName_1__pS%(this%, p_registryName%)
    Local l_registryName%
    l_registryName = p_registryName
    InputAutomationServiceConsumer__uset_registryName(this, l_registryName)
    Return 0
    Return 0
End Function
Function InputAutomationServiceConsumer__m_getOsgiServiceVisitorInterface_0%(this%)
    Return InputAutomationServiceConsumer__uget_osgiServiceVisitorInterface(this)
    Return 0
    Return 0
End Function
Function InputAutomationServiceConsumer__m_setOsgiServiceVisitorInterface_1__pO%(this%, p_osgiServiceVisitorInterface%)
    Local l_osgiServiceVisitorInterface%
    l_osgiServiceVisitorInterface = p_osgiServiceVisitorInterface
    InputAutomationServiceConsumer__uset_osgiServiceVisitorInterface(this, l_osgiServiceVisitorInterface)
    Return 0
    Return 0
End Function
; jstr jls_008c066f0dfa384d " Services"
; jstr jls_112e626b00eb4335 "Processing "
; jstr jls_2192f23a60cfb3d4 "Unable to process service: "

