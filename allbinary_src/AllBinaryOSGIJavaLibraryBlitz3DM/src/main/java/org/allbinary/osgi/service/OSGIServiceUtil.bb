; jpackage org.allbinary.osgi.service
; jclass OSGIServiceUtil extends Object
; jfield OSGIServiceUtil logUtil
Global OSGIServiceUtil__sinit% = 0
Global OSGIServiceUtil__sv_instance% = 0
Function OSGIServiceUtil__sget_instance%()
    OSGIServiceUtil__clinit()
    Return OSGIServiceUtil__sv_instance
    Return 0
End Function
Function OSGIServiceUtil__sset_instance%(v%)
    OSGIServiceUtil__clinit()
    OSGIServiceUtil__sv_instance = v
    Return v
    Return 0
End Function
Function OSGIServiceUtil__clinit%()
    If (OSGIServiceUtil__sinit <> 0) Then
        Return 0
    EndIf
    OSGIServiceUtil__sinit = 1
    Object__clinit()
    OSGIServiceUtil__sv_instance = OSGIServiceUtil__new_0()
    Return 0
    Return 0
End Function
Function OSGIServiceUtil__initFields%(this%)
    OSGIServiceUtil__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function OSGIServiceUtil__s_getInstance_0%()
    OSGIServiceUtil__clinit()
    Return OSGIServiceUtil__sget_instance()
    Return 0
    Return 0
End Function
Function OSGIServiceUtil__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    OSGIServiceUtil__initFields(this)
    Return 0
    Return 0
End Function
Function OSGIServiceUtil__new_0%()
    Local this%
    OSGIServiceUtil__clinit()
    this = jnew(jcid_OSGIServiceUtil, jsize_OSGIServiceUtil)
    OSGIServiceUtil__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function OSGIServiceUtil__m_getServicesObjectVector_2__pOA%(this%, p_bundleContext%, p_serviceReferences%)
    Local l_bundleContext%, l_serviceReferences%, l_vector%, l_size%, l_index%, jfirst_N68816%
    Local l_serviceReference%, l_osgiServiceInterface%
    l_bundleContext = p_bundleContext
    l_serviceReferences = p_serviceReferences
    l_vector = BasicArrayListD__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_serviceReferences <> 0) Then
        l_size = jr_alen(l_serviceReferences)
        jm_putF_3__hSOS(OSGIServiceUtil__uget_logUtil(this), jr_concat(jr_str(jls_1a23a488e68c456f), jr_strOfLong(l_size)), this, jr_str(jls_03e269bd49ff2c83))
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_index = 0
        jfirst_N68816 = 1
        Repeat
            If (Not jfirst_N68816) Then
                l_index = (l_index + 1)
            EndIf
            jfirst_N68816 = 0
            If (Not (l_index < l_size)) Then
                Exit
            EndIf
            l_serviceReference = jr_aget(l_serviceReferences, l_index)
            If (jexc <> 0) Then
                Exit
            EndIf
            If (l_serviceReference <> 0) Then
                l_osgiServiceInterface = jm_getService_1__hO(l_bundleContext, l_serviceReference)
                If (jexc <> 0) Then
                    Exit
                EndIf
                If (l_osgiServiceInterface = 0) Then
                    jthrow(Exception__new_1(jr_str(jls_cf460707932bc344)))
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                EndIf
                jm_add_1__hO(l_vector, l_osgiServiceInterface)
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
        Forever
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return l_vector
    Return 0
    Return 0
End Function
; jstr jls_03e269bd49ff2c83 "getServicesObjectVector"
; jstr jls_1a23a488e68c456f "Service References: "
; jstr jls_cf460707932bc344 "No Service For Reference"

