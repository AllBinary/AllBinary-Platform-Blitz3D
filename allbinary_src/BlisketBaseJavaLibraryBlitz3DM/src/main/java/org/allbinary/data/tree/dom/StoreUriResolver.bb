; jpackage org.allbinary.data.tree.dom
; jclass StoreUriResolver extends Object implements URIResolver
; jfield StoreUriResolver logUtil uriResolverStrings basicURIResolver parentTransformInfoInterface
Global StoreUriResolver__sinit% = 0
Function StoreUriResolver__clinit%()
    If (StoreUriResolver__sinit <> 0) Then
        Return 0
    EndIf
    StoreUriResolver__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function StoreUriResolver__initFields%(this%)
    StoreUriResolver__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    StoreUriResolver__uset_uriResolverStrings(this, URIResolverStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function StoreUriResolver__init_2%(this%, p_parentTransformInfoInterface%, p_basicURIResolver%)
    Local l_parentTransformInfoInterface%, l_basicURIResolver%
    l_parentTransformInfoInterface = p_parentTransformInfoInterface
    l_basicURIResolver = p_basicURIResolver
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    StoreUriResolver__initFields(this)
    StoreUriResolver__uset_parentTransformInfoInterface(this, l_parentTransformInfoInterface)
    StoreUriResolver__uset_basicURIResolver(this, l_basicURIResolver)
    Return 0
    Return 0
End Function
Function StoreUriResolver__new_2%(p_parentTransformInfoInterface%, p_basicURIResolver%)
    Local this%
    StoreUriResolver__clinit()
    this = jnew(jcid_StoreUriResolver, jsize_StoreUriResolver)
    StoreUriResolver__init_2(this, p_parentTransformInfoInterface, p_basicURIResolver)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function StoreUriResolver__m_resolve_2__pSS%(this%, p_href%, p_base%)
    Local l_href%, l_base%, l_stringBuffer%, l_transformInfoHttpStoreInterface%, l_fileAbPath%
    Local jt_0%, l_e%, jt_1%
    l_href = p_href
    l_base = p_base
    Repeat
        l_stringBuffer = StringMaker__new_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        l_transformInfoHttpStoreInterface = StoreUriResolver__uget_parentTransformInfoInterface(this)
        jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(l_stringBuffer, URLGLOBALS__s_getMainPath_0()), jgetf_XSLPATH(FREEBLISKET_PATH_GLOBALS__s_getInstance_0())), jm_getStoreName_0(l_transformInfoHttpStoreInterface)), jgetf_SEPARATOR(AbPathData__s_getInstance_0())), l_href)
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
            jm_append_1__hS(l_stringBuffer, jgetf_ATTEMPT(StoreUriResolver__uget_uriResolverStrings(this)))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_append_1__hS(l_stringBuffer, l_href)
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_append_1__hS(l_stringBuffer, jgetf_BASE(StoreUriResolver__uget_uriResolverStrings(this)))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_append_1__hS(l_stringBuffer, l_base)
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_append_1__hS(l_stringBuffer, jgetf_NEW_PATH(StoreUriResolver__uget_uriResolverStrings(this)))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_append_1__hS(l_stringBuffer, jm_toString_0(l_fileAbPath))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_append_1__hS(l_stringBuffer, jgetf_NOTE(StoreUriResolver__uget_uriResolverStrings(this)))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_append_1__hS(l_stringBuffer, jgetf_XSLPATH(FREEBLISKET_PATH_GLOBALS__s_getInstance_0()))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_append_1__hS(l_stringBuffer, jgetf_URL_GLOBAL(StoreUriResolver__uget_uriResolverStrings(this)))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_append_1__hS(l_stringBuffer, jgetf_REQUIRED_EXTENSION(StoreUriResolver__uget_uriResolverStrings(this)))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_append_1__hS(l_stringBuffer, jm_getExtension_0(StoreUriResolver__uget_basicURIResolver(this)))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_putF_3__hSOS(StoreUriResolver__uget_logUtil(this), jm_toString_0(l_stringBuffer), this, jgetf_RESOLVE(StoreUriResolver__uget_uriResolverStrings(this)))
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
Function StoreUriResolver__m_toString_0%(this%)
    Local jt_0%, l_e%
    Repeat
        Return jr_concat(jr_concat(URLGLOBALS__s_getMainPath_0(), jgetf_XSLPATH(FREEBLISKET_PATH_GLOBALS__s_getInstance_0())), jr_str(jls_eca9a3f387d1c6cf))
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        Return jr_str(jls_f6b634fba1986f28)
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_eca9a3f387d1c6cf "{Store Name if Any}/{import url}"
; jstr jls_f6b634fba1986f28 "StoreUriResolver - Does not work without webapp path should be changed"

