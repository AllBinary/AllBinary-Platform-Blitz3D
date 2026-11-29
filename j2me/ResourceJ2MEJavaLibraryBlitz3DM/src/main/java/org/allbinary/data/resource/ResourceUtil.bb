; jpackage org.allbinary.data.resource
; jclass ResourceUtil extends Object
; jfield ResourceUtil logUtil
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
Function ResourceUtil__m_getResourceAsStream_1__pS%(this%, p_resource%)
    Local l_resource%, l_inputStream%, l_stringMaker%, l_index%, l_resourcePath%, l_RES%, l_COLON%
    Local l_RESOURCE_STRING%
    l_resource = p_resource
    l_inputStream = jm_getResourceAsStream_1__hS(jr_classNameOf(l_resource), l_resource)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_inputStream = 0) Then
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
                l_stringMaker = StringMaker__new_0()
                If (jexc <> 0) Then
                    Return 0
                EndIf
                l_index = String__m_lastIndexOfChar_1(l_resource, 47)
                If (jexc <> 0) Then
                    Return 0
                EndIf
                l_resourcePath = jm_substring_1__hI(l_resource, (l_index + 1))
                If (jexc <> 0) Then
                    Return 0
                EndIf
                l_inputStream = jm_getResourceAsStream_1__hS(jr_classNameOf(l_resource), l_resourcePath)
                If (jexc <> 0) Then
                    Return 0
                EndIf
                If (l_inputStream = 0) Then
                    l_resourcePath = jm_substring_1__hI(l_resource, l_index)
                    If (jexc <> 0) Then
                        Return 0
                    EndIf
                    l_inputStream = jm_getResourceAsStream_1__hS(jr_classNameOf(l_resource), l_resourcePath)
                    If (jexc <> 0) Then
                        Return 0
                    EndIf
                    If (l_inputStream = 0) Then
                        l_RES = jr_str(jls_9b207167e5381c47)
                        l_resourcePath = jm_toString_0(jm_append_1__hS(jm_append_1__hS(l_stringMaker, l_RES), jm_substring_1__hI(l_resource, l_index)))
                        If (jexc <> 0) Then
                            Return 0
                        EndIf
                        l_inputStream = jm_getResourceAsStream_1__hS(jr_classNameOf(l_resource), l_resourcePath)
                        If (jexc <> 0) Then
                            Return 0
                        EndIf
                        If (l_inputStream = 0) Then
                            jm_delete_2__hII(l_stringMaker, 0, jm_length_0(l_stringMaker))
                            If (jexc <> 0) Then
                                Return 0
                            EndIf
                            l_resourcePath = jm_toString_0(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(l_stringMaker, jr_str(jls_6666cd76f9695646)), l_RES), jm_substring_1__hI(l_resource, l_index)))
                            If (jexc <> 0) Then
                                Return 0
                            EndIf
                            l_inputStream = jm_getResourceAsStream_1__hS(jr_classNameOf(l_resource), l_resourcePath)
                            If (jexc <> 0) Then
                                Return 0
                            EndIf
                            l_COLON = jgetf_COLON(CommonSeps__s_getInstance_0())
                            If (jexc <> 0) Then
                                Return 0
                            EndIf
                            If (l_inputStream = 0) Then
                                jm_delete_2__hII(l_stringMaker, 0, jm_length_0(l_stringMaker))
                                If (jexc <> 0) Then
                                    Return 0
                                EndIf
                                l_resourcePath = jm_toString_0(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(l_stringMaker, l_RES), l_COLON), jm_substring_1__hI(l_resource, l_index)))
                                If (jexc <> 0) Then
                                    Return 0
                                EndIf
                                l_inputStream = jm_getResourceAsStream_1__hS(jr_classNameOf(l_resource), l_resourcePath)
                                If (jexc <> 0) Then
                                    Return 0
                                EndIf
                                If (l_inputStream = 0) Then
                                    jm_delete_2__hII(l_stringMaker, 0, jm_length_0(l_stringMaker))
                                    If (jexc <> 0) Then
                                        Return 0
                                    EndIf
                                    l_resourcePath = jm_toString_0(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(l_stringMaker, l_RES), l_COLON), jm_substring_1__hI(l_resource, (l_index + 1))))
                                    If (jexc <> 0) Then
                                        Return 0
                                    EndIf
                                    l_inputStream = jm_getResourceAsStream_1__hS(jr_classNameOf(l_resource), l_resourcePath)
                                    If (jexc <> 0) Then
                                        Return 0
                                    EndIf
                                    If (l_inputStream = 0) Then
                                        l_RESOURCE_STRING = jr_str(jls_96ab4e163f4ee03a)
                                        jm_delete_2__hII(l_stringMaker, 0, jm_length_0(l_stringMaker))
                                        If (jexc <> 0) Then
                                            Return 0
                                        EndIf
                                        l_resourcePath = jm_toString_0(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(l_stringMaker, l_RESOURCE_STRING), l_COLON), jm_substring_1__hI(l_resource, l_index)))
                                        If (jexc <> 0) Then
                                            Return 0
                                        EndIf
                                        l_inputStream = jm_getResourceAsStream_1__hS(jr_classNameOf(l_resource), l_resourcePath)
                                        If (jexc <> 0) Then
                                            Return 0
                                        EndIf
                                        If (l_inputStream = 0) Then
                                            jm_delete_2__hII(l_stringMaker, 0, jm_length_0(l_stringMaker))
                                            If (jexc <> 0) Then
                                                Return 0
                                            EndIf
                                            l_resourcePath = jm_toString_0(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(l_stringMaker, l_RESOURCE_STRING), l_COLON), jm_substring_1__hI(l_resource, (l_index + 1))))
                                            If (jexc <> 0) Then
                                                Return 0
                                            EndIf
                                            l_inputStream = jm_getResourceAsStream_1__hS(jr_classNameOf(l_resource), l_resourcePath)
                                            If (jexc <> 0) Then
                                                Return 0
                                            EndIf
                                            If (l_inputStream = 0) Then
                                                jm_delete_2__hII(l_stringMaker, 0, jm_length_0(l_stringMaker))
                                                If (jexc <> 0) Then
                                                    Return 0
                                                EndIf
                                                jthrow(Exception__new_1(jm_toString_0(jm_append_1__hS(jm_append_1__hS(l_stringMaker, jr_str(jls_a4f491c61d6eeeba)), l_resource))))
                                                If (jexc <> 0) Then
                                                    Return 0
                                                EndIf
                                            EndIf
                                        EndIf
                                    EndIf
                                EndIf
                            EndIf
                        EndIf
                    EndIf
                EndIf
            EndIf
        EndIf
    EndIf
    Return l_inputStream
    Return 0
    Return 0
End Function
Function ResourceUtil__m_getResourceAsStreamAtStart_2__pSI%(this%, p_resource%, p_startIndex%)
    Local l_resource%, l_startIndex%, l_stringMaker%, l_index%, l_resourcePath%, l_inputStream%
    l_resource = p_resource
    l_startIndex = p_startIndex
    l_stringMaker = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = jm_indexOf_1__hS(l_resource, jgetf_COLON(CommonSeps__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_resourcePath = jm_substring_1__hI(l_resource, (l_index + l_startIndex))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_inputStream = jm_getResourceAsStream_1__hS(jr_classNameOf(l_resource), l_resourcePath)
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
Function ResourceUtil__m_addResource_2__pSO%(this%, p_resource%, p_value%)
    Local l_resource%, l_value%
    l_resource = p_resource
    l_value = p_value
    Return 0
    Return 0
End Function
; jstr jls_6666cd76f9695646 "/"
; jstr jls_96ab4e163f4ee03a "resource"
; jstr jls_9b207167e5381c47 "res"
; jstr jls_a4f491c61d6eeeba "Unable to obtain: "
; jstr jls_f598a948d2a92704 "setLoadingPaths"

