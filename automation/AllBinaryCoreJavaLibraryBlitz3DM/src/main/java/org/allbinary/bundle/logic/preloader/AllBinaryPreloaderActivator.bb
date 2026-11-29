; jpackage org.allbinary.bundle.logic.preloader
; jclass AllBinaryPreloaderActivator extends Object implements BundleActivator
; jfield AllBinaryPreloaderActivator logUtil commonStrings
Global AllBinaryPreloaderActivator__sinit% = 0
Global AllBinaryPreloaderActivator__sv_context% = 0
Function AllBinaryPreloaderActivator__sget_context%()
    AllBinaryPreloaderActivator__clinit()
    Return AllBinaryPreloaderActivator__sv_context
    Return 0
End Function
Function AllBinaryPreloaderActivator__sset_context%(v%)
    AllBinaryPreloaderActivator__clinit()
    AllBinaryPreloaderActivator__sv_context = v
    Return v
    Return 0
End Function
Global AllBinaryPreloaderActivator__sv_CRYPT_REGISTRY_NAME% = 0
Function AllBinaryPreloaderActivator__sget_CRYPT_REGISTRY_NAME%()
    AllBinaryPreloaderActivator__clinit()
    Return AllBinaryPreloaderActivator__sv_CRYPT_REGISTRY_NAME
    Return 0
End Function
Function AllBinaryPreloaderActivator__sset_CRYPT_REGISTRY_NAME%(v%)
    AllBinaryPreloaderActivator__clinit()
    AllBinaryPreloaderActivator__sv_CRYPT_REGISTRY_NAME = v
    Return v
    Return 0
End Function
Function AllBinaryPreloaderActivator__clinit%()
    If (AllBinaryPreloaderActivator__sinit <> 0) Then
        Return 0
    EndIf
    AllBinaryPreloaderActivator__sinit = 1
    Object__clinit()
    AllBinaryPreloaderActivator__sv_CRYPT_REGISTRY_NAME = jr_str(jls_310f15278f13cd10)
    Return 0
    Return 0
End Function
Function AllBinaryPreloaderActivator__initFields%(this%)
    AllBinaryPreloaderActivator__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    AllBinaryPreloaderActivator__uset_commonStrings(this, CommonStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AllBinaryPreloaderActivator__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    AllBinaryPreloaderActivator__initFields(this)
    Return 0
    Return 0
End Function
Function AllBinaryPreloaderActivator__new_0%()
    Local this%
    AllBinaryPreloaderActivator__clinit()
    this = jnew(jcid_AllBinaryPreloaderActivator, jsize_AllBinaryPreloaderActivator)
    AllBinaryPreloaderActivator__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function AllBinaryPreloaderActivator__s_getBundleContext_0%()
    AllBinaryPreloaderActivator__clinit()
    Return AllBinaryPreloaderActivator__sget_context()
    Return 0
    Return 0
End Function
Function AllBinaryPreloaderActivator__m_start_1__pO%(this%, p_context%)
    Local l_context%, jt_0%, l_e%
    l_context = p_context
    Repeat
        jm_putF_3__hSOS(AllBinaryPreloaderActivator__uget_logUtil(this), jgetf_START(AllBinaryPreloaderActivator__uget_commonStrings(this)), this, jr_str(jls_ea2b2676c28c0db2))
        If (jexc <> 0) Then
            Exit
        EndIf
        AllBinaryPreloaderActivator__sset_context(l_context)
        jm_registerAsService_0(this)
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
        jm_put_4__hSOSU(AllBinaryPreloaderActivator__uget_logUtil(this), jgetf_EXCEPTION(AllBinaryPreloaderActivator__uget_commonStrings(this)), this, jr_str(jls_ea2b2676c28c0db2), l_e)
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
Function AllBinaryPreloaderActivator__m_registerAsService_0%(this%)
    Local l_properties%, l_serviceRegistration%, l_serviceReference%
    l_properties = jm_createHashtable_0(StdUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_serviceRegistration = jm_registerService_3__hSOO(AllBinaryPreloaderActivator__sget_context(), AllBinaryPreloaderActivator__uget_CRYPT_REGISTRY_NAME(this), CryptServiceFactory__new_0(), l_properties)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_serviceReference = jm_getReference_0(l_serviceRegistration)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_serviceReference = jm_getServiceReference_1__hS(AllBinaryPreloaderActivator__sget_context(), AllBinaryPreloaderActivator__uget_CRYPT_REGISTRY_NAME(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_serviceReference = 0) Then
        jthrow(Exception__new_1(jr_str(jls_a2ef189bd0e71a56)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function AllBinaryPreloaderActivator__m_stop_1__pO%(this%, p_context%)
    Local l_context%
    l_context = p_context
    jm_putF_3__hSOS(AllBinaryPreloaderActivator__uget_logUtil(this), jgetf_START(AllBinaryPreloaderActivator__uget_commonStrings(this)), this, jr_str(jls_ef399b2d446bb37b))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_310f15278f13cd10 "bundle.abcs.logic.system.loader.CryptService"
; jstr jls_a2ef189bd0e71a56 "No Such Service Reference"
; jstr jls_ea2b2676c28c0db2 "start"
; jstr jls_ef399b2d446bb37b "stop"

