; jpackage org.allbinary.osgi
; jclass OSGIActivatorUtil extends Object
Global OSGIActivatorUtil__sinit% = 0
Function OSGIActivatorUtil__clinit%()
    If (OSGIActivatorUtil__sinit <> 0) Then
        Return 0
    EndIf
    OSGIActivatorUtil__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function OSGIActivatorUtil__initFields%(this%)
    Return 0
    Return 0
End Function
Function OSGIActivatorUtil__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    OSGIActivatorUtil__initFields(this)
    Return 0
    Return 0
End Function
Function OSGIActivatorUtil__new_0%()
    Local this%
    OSGIActivatorUtil__clinit()
    this = jnew(jcid_OSGIActivatorUtil, jsize_OSGIActivatorUtil)
    OSGIActivatorUtil__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function OSGIActivatorUtil__s_registerAsService_3__pOOS%(p_bundleContext%, p_anyType%, p_serviceName%)
    Local l_bundleContext%, l_anyType%, l_serviceName%
    OSGIActivatorUtil__clinit()
    l_bundleContext = p_bundleContext
    l_anyType = p_anyType
    l_serviceName = p_serviceName
    OSGIActivatorUtil__s_registerAsService_4__hOOSU(l_bundleContext, l_anyType, l_serviceName, jm_createHashtable_0(StdUtil__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function OSGIActivatorUtil__s_registerAsService_4__pOOSO%(p_bundleContext%, p_anyType%, p_serviceName%, p_properties%)
    Local l_bundleContext%, l_anyType%, l_serviceName%, l_properties%, l_serviceRegistration%
    Local l_serviceReference%
    OSGIActivatorUtil__clinit()
    l_bundleContext = p_bundleContext
    l_anyType = p_anyType
    l_serviceName = p_serviceName
    l_properties = p_properties
    l_serviceRegistration = jm_registerService_3__hSOO(l_bundleContext, l_serviceName, l_anyType, l_properties)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_serviceReference = jm_getReference_0(l_serviceRegistration)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_serviceReference = jm_getServiceReference_1__hS(l_bundleContext, l_serviceName)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_serviceReference = jgetf_NULL_SERVICE_REFERENCE(NullServiceReferenceFactory__s_getInstance_0())) Then
        jthrow(Exception__new_1(jr_str(jls_a2ef189bd0e71a56)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_a2ef189bd0e71a56 "No Such Service Reference"

