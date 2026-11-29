; jpackage org.allbinary.data.tree.dom
; jclass ContextUriResolver extends Object implements URIResolver
; jfield ContextUriResolver logUtil uriResolverStrings basicURIResolver
Global ContextUriResolver__sinit% = 0
Function ContextUriResolver__clinit%()
    If (ContextUriResolver__sinit <> 0) Then
        Return 0
    EndIf
    ContextUriResolver__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function ContextUriResolver__initFields%(this%)
    ContextUriResolver__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ContextUriResolver__uset_uriResolverStrings(this, URIResolverStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ContextUriResolver__init_1%(this%, p_basicURIResolver%)
    Local l_basicURIResolver%
    l_basicURIResolver = p_basicURIResolver
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ContextUriResolver__initFields(this)
    ContextUriResolver__uset_basicURIResolver(this, l_basicURIResolver)
    Return 0
    Return 0
End Function
Function ContextUriResolver__new_1%(p_basicURIResolver%)
    Local this%
    ContextUriResolver__clinit()
    this = jnew(jcid_ContextUriResolver, jsize_ContextUriResolver)
    ContextUriResolver__init_1(this, p_basicURIResolver)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ContextUriResolver__m_resolve_2__pSS%(this%, p_href%, p_base%)
    Local l_href%, l_base%, l_stringBuffer%, l_fileAbPath%, jt_0%, l_e%, jt_1%
    l_href = p_href
    l_base = p_base
    Repeat
        l_stringBuffer = StringMaker__new_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_append_1__hS(l_stringBuffer, URLGLOBALS__s_getMainPath_0())
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_append_1__hS(l_stringBuffer, jgetf_XSLPATH(FREEBLISKET_PATH_GLOBALS__s_getInstance_0()))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_append_1__hS(l_stringBuffer, jgetf_INSTALLPATH(FREEBLISKET_PATH_GLOBALS__s_getInstance_0()))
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
            jm_append_1__hS(l_stringBuffer, jgetf_ATTEMPT(ContextUriResolver__uget_uriResolverStrings(this)))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_append_1__hS(l_stringBuffer, l_href)
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_append_1__hS(l_stringBuffer, jgetf_BASE(ContextUriResolver__uget_uriResolverStrings(this)))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_append_1__hS(l_stringBuffer, l_base)
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_append_1__hS(l_stringBuffer, jgetf_NEW_PATH(ContextUriResolver__uget_uriResolverStrings(this)))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_append_1__hS(l_stringBuffer, jm_toString_0(l_fileAbPath))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_append_1__hS(l_stringBuffer, jgetf_NOTE(ContextUriResolver__uget_uriResolverStrings(this)))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_append_1__hS(l_stringBuffer, jgetf_XSLPATH(FREEBLISKET_PATH_GLOBALS__s_getInstance_0()))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_append_1__hS(l_stringBuffer, jgetf_URL_GLOBAL(ContextUriResolver__uget_uriResolverStrings(this)))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_append_1__hS(l_stringBuffer, jgetf_REQUIRED_EXTENSION(ContextUriResolver__uget_uriResolverStrings(this)))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_append_1__hS(l_stringBuffer, jm_getExtension_0(ContextUriResolver__uget_basicURIResolver(this)))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_putF_3__hSOS(ContextUriResolver__uget_logUtil(this), jm_toString_0(l_stringBuffer), this, jgetf_RESOLVE(ContextUriResolver__uget_uriResolverStrings(this)))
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
Function ContextUriResolver__m_toString_0%(this%)
    Local jt_0%, l_e%
    Repeat
        Return jr_concat(jr_concat(URLGLOBALS__s_getMainPath_0(), jgetf_INSTALLPATH(FREEBLISKET_PATH_GLOBALS__s_getInstance_0())), jgetf_IMPORT_URL(ContextUriResolver__uget_uriResolverStrings(this)))
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        Return jr_str(jls_94296c3f681e8765)
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_94296c3f681e8765 "ContextUriResolver - Does not work without webapp path should be changed"

