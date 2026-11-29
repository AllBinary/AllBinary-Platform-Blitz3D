; jpackage org.allbinary.android
; jclass AndroidServicesUtil extends Object
; jfield AndroidServicesUtil logUtil resourceUtil SERVICE_LIMIT_MAX IS_SERVICE_RUNNING SERVICE_NOT_FOUND_RUNNING
Global AndroidServicesUtil__sinit% = 0
Global AndroidServicesUtil__sv_instance% = 0
Function AndroidServicesUtil__sget_instance%()
    AndroidServicesUtil__clinit()
    Return AndroidServicesUtil__sv_instance
    Return 0
End Function
Function AndroidServicesUtil__sset_instance%(v%)
    AndroidServicesUtil__clinit()
    AndroidServicesUtil__sv_instance = v
    Return v
    Return 0
End Function
Function AndroidServicesUtil__clinit%()
    If (AndroidServicesUtil__sinit <> 0) Then
        Return 0
    EndIf
    AndroidServicesUtil__sinit = 1
    Object__clinit()
    AndroidServicesUtil__sv_instance = AndroidServicesUtil__new_0()
    Return 0
    Return 0
End Function
Function AndroidServicesUtil__initFields%(this%)
    AndroidServicesUtil__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    AndroidServicesUtil__uset_resourceUtil(this, ResourceUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    AndroidServicesUtil__uset_SERVICE_LIMIT_MAX(this, 1000)
    If (jexc <> 0) Then
        Return 0
    EndIf
    AndroidServicesUtil__uset_IS_SERVICE_RUNNING(this, jr_str(jls_733ee652b8b38d67))
    If (jexc <> 0) Then
        Return 0
    EndIf
    AndroidServicesUtil__uset_SERVICE_NOT_FOUND_RUNNING(this, jr_str(jls_eeefface5f5361d6))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AndroidServicesUtil__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return AndroidServicesUtil__initFields(this)
    Return 0
End Function
Function AndroidServicesUtil__new_0%()
    Local this%
    AndroidServicesUtil__clinit()
    this = jnew(jcid_AndroidServicesUtil, jsize_AndroidServicesUtil)
    AndroidServicesUtil__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function AndroidServicesUtil__s_getInstance_0%()
    AndroidServicesUtil__clinit()
    Return AndroidServicesUtil__sget_instance()
    Return 0
    Return 0
End Function
Function AndroidServicesUtil__m_isServiceRunning_1__pS%(this%, p_name%)
    Local l_name%, l_activityManager%, l_runningServicesList%, l_runningServiceInfo%, l_serviceComponent%
    Local l_serviceName%, l_size%, l_index%, jfirst_N77343%
    l_name = p_name
    l_activityManager = jm_getSystemService_1__hU(jm_getContext_0(AndroidServicesUtil__uget_resourceUtil(this)), Context__sget_ACTIVITY_SERVICE())
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_runningServicesList = jm_getRunningServices_1__hI(l_activityManager, AndroidServicesUtil__uget_SERVICE_LIMIT_MAX(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_runningServiceInfo = 0
    l_serviceComponent = 0
    l_serviceName = 0
    l_size = jm_size_0(l_runningServicesList)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = 0
    jfirst_N77343 = 1
    Repeat
        If (Not jfirst_N77343) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N77343 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        l_runningServiceInfo = jm_get_1__hI(l_runningServicesList, l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_serviceComponent = jgetf_service(l_runningServiceInfo)
        l_serviceName = jm_toString_0(l_serviceComponent)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_indexOf_1__hS(l_serviceName, l_name) >= 0) Then
            Return 1
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_putF_3__hSOS(AndroidServicesUtil__uget_logUtil(this), jr_concat(AndroidServicesUtil__uget_SERVICE_NOT_FOUND_RUNNING(this), l_name), this, AndroidServicesUtil__uget_IS_SERVICE_RUNNING(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
    Return 0
End Function
; jstr jls_733ee652b8b38d67 "isServiceRunning"
; jstr jls_eeefface5f5361d6 "Service not found Running: "

