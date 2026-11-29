; jpackage org.allbinary.data.tree.dom
; jclass CustomUriResolver extends Object implements URIResolver
; jfield CustomUriResolver logUtil uriResolverStrings path basicURIResolver
Global CustomUriResolver__sinit% = 0
Function CustomUriResolver__clinit%()
    If (CustomUriResolver__sinit <> 0) Then
        Return 0
    EndIf
    CustomUriResolver__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function CustomUriResolver__initFields%(this%)
    CustomUriResolver__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    CustomUriResolver__uset_uriResolverStrings(this, URIResolverStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CustomUriResolver__init_2%(this%, p_path%, p_basicURIResolver%)
    Local l_path%, l_basicURIResolver%
    l_path = p_path
    l_basicURIResolver = p_basicURIResolver
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    CustomUriResolver__initFields(this)
    CustomUriResolver__uset_path(this, l_path)
    CustomUriResolver__uset_basicURIResolver(this, l_basicURIResolver)
    Return 0
    Return 0
End Function
Function CustomUriResolver__new_2%(p_path%, p_basicURIResolver%)
    Local this%
    CustomUriResolver__clinit()
    this = jnew(jcid_CustomUriResolver, jsize_CustomUriResolver)
    CustomUriResolver__init_2(this, p_path, p_basicURIResolver)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function CustomUriResolver__m_resolve_2__pSS%(this%, p_href%, p_base%)
    Local l_href%, l_base%, l_stringBuffer%, l_fileAbPath%, jt_0%, l_e%, jt_1%
    l_href = p_href
    l_base = p_base
    Repeat
        l_stringBuffer = StringMaker__new_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_append_1__hS(l_stringBuffer, CustomUriResolver__uget_path(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_append_1__hS(l_stringBuffer, jgetf_SEPARATOR(AbPathData__s_getInstance_0()))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_append_1__hS(l_stringBuffer, l_href)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_fileAbPath = AbFilePath__new_1(jm_toString_0(l_stringBuffer))
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_XMLLOGGING(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_delete_2__hII(l_stringBuffer, 0, jm_length_0(l_stringBuffer))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_append_1__hS(l_stringBuffer, jgetf_ATTEMPT(CustomUriResolver__uget_uriResolverStrings(this)))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_append_1__hS(l_stringBuffer, l_href)
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_append_1__hS(l_stringBuffer, jgetf_BASE(CustomUriResolver__uget_uriResolverStrings(this)))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_append_1__hS(l_stringBuffer, l_base)
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_append_1__hS(l_stringBuffer, jgetf_NEW_PATH(CustomUriResolver__uget_uriResolverStrings(this)))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_append_1__hS(l_stringBuffer, jm_toString_0(l_fileAbPath))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_append_1__hS(l_stringBuffer, jgetf_NOTE(CustomUriResolver__uget_uriResolverStrings(this)))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_append_1__hS(l_stringBuffer, jgetf_XSLPATH(FREEBLISKET_PATH_GLOBALS__s_getInstance_0()))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_append_1__hS(l_stringBuffer, jgetf_URL_GLOBAL(CustomUriResolver__uget_uriResolverStrings(this)))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_append_1__hS(l_stringBuffer, jgetf_REQUIRED_EXTENSION(CustomUriResolver__uget_uriResolverStrings(this)))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_append_1__hS(l_stringBuffer, jm_getExtension_0(CustomUriResolver__uget_basicURIResolver(this)))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        Return StreamSource__new_1(jm_getInputStream_1__hO(CryptFileReader__new_2(jgetf_UNCRYPTED_EXTENSION(TransformInfoTemplateData__s_getInstance_0()), jgetf_ENCRYPTED_EXTENSION(TransformInfoTemplateData__s_getInstance_0())), l_fileAbPath))
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_TransformerException))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        jthrow(l_e)
        If (jexc <> 0) Then
            Return 0
        EndIf
    Else
        jt_1 = (jexc <> 0)
        If jt_1 Then
            jt_1 = (jr_catch(jcid_Exception))
        EndIf
        If jt_1 Then
            l_e = jexc
            jexc = 0
            jthrow(TransformerException__new_1(l_e))
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CustomUriResolver__m_toString_0%(this%)
    Return CustomUriResolver__uget_path(this)
    Return 0
    Return 0
End Function

