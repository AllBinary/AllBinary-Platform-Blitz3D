; jpackage org.allbinary.data.resource
; jclass ResourceUtil extends Object
; jfield ResourceUtil logUtil
Global ResourceUtil__sinit% = 0
Global ResourceUtil__sv_classLoader% = 0
Function ResourceUtil__sget_classLoader%()
    ResourceUtil__clinit()
    Return ResourceUtil__sv_classLoader
    Return 0
End Function
Function ResourceUtil__sset_classLoader%(v%)
    ResourceUtil__clinit()
    ResourceUtil__sv_classLoader = v
    Return v
    Return 0
End Function
Global ResourceUtil__sv_instance% = 0
Function ResourceUtil__sget_instance%()
    ResourceUtil__clinit()
    Return ResourceUtil__sv_instance
    Return 0
End Function
Function ResourceUtil__sset_instance%(v%)
    ResourceUtil__clinit()
    ResourceUtil__sv_instance = v
    Return v
    Return 0
End Function
Function ResourceUtil__clinit%()
    If (ResourceUtil__sinit <> 0) Then
        Return 0
    EndIf
    ResourceUtil__sinit = 1
    Object__clinit()
    ResourceUtil__sv_classLoader = jgetf_NULL_OBJECT(NullUtil__s_getInstance_0())
    ResourceUtil__sv_instance = ResourceUtil__new_0()
    Return 0
    Return 0
End Function
Function ResourceUtil__initFields%(this%)
    ResourceUtil__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ResourceUtil__s_getInstance_0%()
    ResourceUtil__clinit()
    Return ResourceUtil__sget_instance()
    Return 0
    Return 0
End Function
Function ResourceUtil__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ResourceUtil__initFields(this)
    Return 0
    Return 0
End Function
Function ResourceUtil__new_0%()
    Local this%
    ResourceUtil__clinit()
    this = jnew(jcid_ResourceUtil, jsize_ResourceUtil)
    ResourceUtil__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ResourceUtil__m_setLoadingPaths_2__pSS%(this%, p_path%, p_ext%)
    Local l_path%, l_ext%
    l_path = p_path
    l_ext = p_ext
    jm_putF_3__hSOS(ResourceUtil__uget_logUtil(this), jgetf_NOT_IMPLEMENTED(CommonStrings__s_getInstance_0()), this, jr_str(jls_f598a948d2a92704))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ResourceUtil__m_setClassLoader_1__pO__xClassLoader%(this%, p_classLoader%)
    Local l_classLoader%
    l_classLoader = p_classLoader
    jm_putF_3__hSOS(ResourceUtil__uget_logUtil(this), jm_toString_0(jm_append_1__hS(jm_append_1__hS(StringMaker__new_0(), jr_str(jls_986e2fa346344272)), jm_getName_0(jr_classOfObject(l_classLoader)))), this, jr_str(jls_10e41d24cb9bf59d))
    If (jexc <> 0) Then
        Return 0
    EndIf
    ResourceUtil__sset_classLoader(l_classLoader)
    Return 0
    Return 0
End Function
Function ResourceUtil__m_getResourceAsStream_1__pS%(this%, p_resource%)
    Local l_resource%, l_inputStream%
    l_resource = p_resource
    l_inputStream = jm_getResourceAsStreamAtStart_2__hSI(this, l_resource, 2)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_inputStream = 0) Then
        l_inputStream = jm_getResourceAsStreamAtStart_2__hSI(this, l_resource, 1)
        If (jexc <> 0) Then
            Return 0
        EndIf
        If (l_inputStream = 0) Then
            jthrow(Exception__new_1(jm_toString_0(jm_append_1__hS(jm_append_1__hS(StringMaker__new_0(), jr_str(jls_a4f491c61d6eeeba)), l_resource))))
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
    EndIf
    Return l_inputStream
    Return 0
    Return 0
End Function
Function ResourceUtil__m_getResourceAsStreamAtStart_2__pSI%(this%, p_resource%, p_startIndex%)
    Local l_resource%, l_startIndex%, l_commonSeps%, l_index%, l_resourcePath%, l_inputStream%
    Local l_classLoader%
    l_resource = p_resource
    l_startIndex = p_startIndex
    l_commonSeps = CommonSeps__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = jm_indexOf_1__hS(l_resource, jgetf_COLON(l_commonSeps))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_resourcePath = jm_substring_1__hI(l_resource, (l_index + l_startIndex))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_inputStream = jm_getResourceAsStream_1__hS(jr_classOfObject(l_resource), l_resourcePath)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_inputStream <> 0) Then
        Return l_inputStream
    EndIf
    l_classLoader = ResourceUtil__sget_classLoader()
    l_inputStream = jm_getResourceAsStream_1__hS(l_classLoader, l_resourcePath)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_inputStream <> 0) Then
        Return l_inputStream
    EndIf
    l_inputStream = jm_getResourceAsStream_1__hS(jm_getContextClassLoader_0(Thread__s_currentThread_0()), l_resourcePath)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_inputStream <> 0) Then
        Return l_inputStream
    EndIf
    Return l_inputStream
    Return 0
    Return 0
End Function
Function ResourceUtil__m_addResource_2__pSO__xString_Integer%(this%, p_resource%, p_value%)
    Local l_resource%, l_value%
    l_resource = p_resource
    l_value = p_value
    Return 0
    Return 0
End Function
; jstr jls_10e41d24cb9bf59d "setClassLoader"
; jstr jls_986e2fa346344272 "Resource Loader: "
; jstr jls_a4f491c61d6eeeba "Unable to obtain: "
; jstr jls_f598a948d2a92704 "setLoadingPaths"

