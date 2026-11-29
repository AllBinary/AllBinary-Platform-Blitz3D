; jpackage org.allbinary.data.resource
; jclass ResourceUtil extends Object
; jfield ResourceUtil logUtil context resources hashMap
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
    ResourceUtil__uset_context(this, jgetf_NULL_OBJECT(NullUtil__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    ResourceUtil__uset_resources(this, jgetf_NULL_OBJECT(NullUtil__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    ResourceUtil__uset_hashMap(this, jm_createHashtable_0(StdUtil__s_getInstance_0()))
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
Function ResourceUtil__m_getContext_0%(this%)
    Return ResourceUtil__uget_context(this)
    Return 0
    Return 0
End Function
Function ResourceUtil__m_setContextFromActivity_1__pO%(this%, p_activity%)
    Local l_activity%
    l_activity = p_activity
    ResourceUtil__uset_context(this, l_activity)
    Return 0
    Return 0
End Function
Function ResourceUtil__m_setContext_1__pO%(this%, p_aContext%)
    Local l_aContext%
    l_aContext = p_aContext
    ResourceUtil__uset_context(this, l_aContext)
    Return 0
    Return 0
End Function
Function ResourceUtil__m_getResourceId_1__pS%(this%, p_resource%)
    Local l_resource%, l_value%
    l_resource = p_resource
    l_value = jm_get_1__hS(ResourceUtil__uget_hashMap(this), l_resource)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (DebugFactory__s_getInstance_0() <> NoDebug__s_getInstance_0()) Then
        PreLogUtil__s_put_3__hSOS(jm_toString_0(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(StringMaker__new_0(), l_resource), jgetf_COLON(CommonSeps__s_getInstance_0())), jm_toString_0(l_value))), this, jr_str(jls_79cab2efa9df4c5b))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return l_value
    Return 0
    Return 0
End Function
Function ResourceUtil__m_addResource_2__pSO%(this%, p_resource%, p_value%)
    Local l_resource%, l_value%
    l_resource = p_resource
    l_value = p_value
    If (DebugFactory__s_getInstance_0() <> NoDebug__s_getInstance_0()) Then
        PreLogUtil__s_put_3__hSOS(jm_toString_0(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(StringMaker__new_0(), l_resource), jgetf_COLON(CommonSeps__s_getInstance_0())), jm_toString_0(l_value))), this, jr_str(jls_8b80d90ff56e2af4))
        If (jexc <> 0) Then
            Return 0
        EndIf
        If (jm_containsDuplicate_2__hSO(this, l_resource, l_value) <> 0) Then
            ForcedLogUtil__s_log_2__hSO(jm_toString_0(jm_append_1__hS(jm_append_1__hS(StringMaker__new_0(), jr_str(jls_2247c86cc9e16bae)), l_resource)), this)
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
    EndIf
    jm_put_2__hSO(ResourceUtil__uget_hashMap(this), l_resource, l_value)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ResourceUtil__m_containsDuplicate_2__pSO%(this%, p_resource%, p_value%)
    Local l_resource%, l_value%, l_objectArray%, l_index%, jfirst_N72382%, l_integer%
    l_resource = p_resource
    l_value = p_value
    l_objectArray = jm_getKeysAsArray_1__hO(HashtableUtil__s_getInstance_0(), ResourceUtil__uget_hashMap(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = jr_alen(l_objectArray)
    jfirst_N72382 = 1
    Repeat
        jfirst_N72382 = 0
        l_index = l_index - 1
        If (Not (l_index >= 0)) Then
            Exit
        EndIf
        l_integer = jm_get_1__hO(ResourceUtil__uget_hashMap(this), jr_aget(l_objectArray, l_index))
        If (jexc <> 0) Then
            Exit
        EndIf
        If (l_resource <> jr_aget(l_objectArray, l_index)) Then
            If (l_value <> l_integer) Then
                If (jm_intValue_0(l_value) = jm_intValue_0(l_integer)) Then
                    Return 1
                EndIf
            EndIf
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
    Return 0
End Function
Function ResourceUtil__m_setResources_1__pO%(this%, p_resources%)
    Local l_resources%
    l_resources = p_resources
    jm_putF_3__hSOS(ResourceUtil__uget_logUtil(this), jm_toString_0(jm_append_1__hS(jm_append_1__hS(StringMaker__new_0(), jr_str(jls_986e2fa346344272)), jr_classNameOf(l_resources))), this, jr_str(jls_d585e31cc2722a3c))
    If (jexc <> 0) Then
        Return 0
    EndIf
    ResourceUtil__uset_resources(this, l_resources)
    Return 0
    Return 0
End Function
Function ResourceUtil__m_getResourceAsStream_1__pS%(this%, p_resource%)
    Local l_resource%, l_integer%, l_id%, l_resources%, l_inputStream%
    l_resource = p_resource
    l_integer = jm_get_1__hS(ResourceUtil__uget_hashMap(this), l_resource)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_id = jm_intValue_0(l_integer)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_resources = (ResourceUtil__uget_resources(this))
    l_inputStream = jm_openRawResource_1__hI(l_resources, l_id)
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
; jstr jls_2247c86cc9e16bae "Found Duplicate Resource: "
; jstr jls_79cab2efa9df4c5b "getResourceId"
; jstr jls_8b80d90ff56e2af4 "addResource"
; jstr jls_986e2fa346344272 "Resource Loader: "
; jstr jls_d585e31cc2722a3c "setResources"
; jstr jls_f598a948d2a92704 "setLoadingPaths"

