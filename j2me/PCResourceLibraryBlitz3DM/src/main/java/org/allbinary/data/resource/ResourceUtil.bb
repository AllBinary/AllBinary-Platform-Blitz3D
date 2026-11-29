; jpackage org.allbinary.data.resource
; jclass ResourceUtil extends Object
; jfield ResourceUtil logUtil path ext
Global ResourceUtil__sinit% = 0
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
    ResourceUtil__sv_instance = ResourceUtil__new_0()
    Return 0
    Return 0
End Function
Function ResourceUtil__initFields%(this%)
    ResourceUtil__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ResourceUtil__uset_path(this, jgetf_EMPTY_STRING(StringUtil__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    ResourceUtil__uset_ext(this, jgetf_EMPTY_STRING(StringUtil__s_getInstance_0()))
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
    ResourceUtil__uset_path(this, l_path)
    ResourceUtil__uset_ext(this, l_ext)
    Return 0
    Return 0
End Function
Function ResourceUtil__m_setClassLoader_1__pO%(this%, p_classLoader%)
    Local l_classLoader%
    l_classLoader = p_classLoader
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
    Local l_resource%, l_startIndex%, l_inputStream%, l_byteArray%
    l_resource = p_resource
    l_startIndex = p_startIndex
    l_inputStream = FileInputStream__new_1(jm_toString_0(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(StringMaker__new_0(), ResourceUtil__uget_path(this)), l_resource), ResourceUtil__uget_ext(this))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_inputStream <> 0) Then
        l_byteArray = jr_newArray(jm_available_0(l_inputStream))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_getByteArray_3__hOOA(StreamUtil__s_getInstance_0(), l_inputStream, ByteArrayOutputStream__new_0(), l_byteArray)
        If (jexc <> 0) Then
            Return 0
        EndIf
        Return ByteArrayInputStream__new_1(l_byteArray)
    EndIf
    Return l_inputStream
    Return 0
    Return 0
End Function
Function ResourceUtil__m_addResource_2__pSO%(this%, p_resource%, p_value%)
    Local l_resource%, l_value%
    l_resource = p_resource
    l_value = p_value
    Return 0
    Return 0
End Function
; jstr jls_a4f491c61d6eeeba "Unable to obtain: "

