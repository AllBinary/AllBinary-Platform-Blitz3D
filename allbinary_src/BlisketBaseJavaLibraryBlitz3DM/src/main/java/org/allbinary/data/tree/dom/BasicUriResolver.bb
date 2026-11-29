; jpackage org.allbinary.data.tree.dom
; jclass BasicUriResolver extends Object implements URIResolver
; jfield BasicUriResolver logUtil uriResolverStrings extension
Global BasicUriResolver__sinit% = 0
Function BasicUriResolver__clinit%()
    If (BasicUriResolver__sinit <> 0) Then
        Return 0
    EndIf
    BasicUriResolver__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function BasicUriResolver__initFields%(this%)
    BasicUriResolver__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicUriResolver__uset_uriResolverStrings(this, URIResolverStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BasicUriResolver__init_1%(this%, p_extension%)
    Local l_extension%
    l_extension = p_extension
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicUriResolver__initFields(this)
    BasicUriResolver__uset_extension(this, l_extension)
    Return 0
    Return 0
End Function
Function BasicUriResolver__new_1%(p_extension%)
    Local this%
    BasicUriResolver__clinit()
    this = jnew(jcid_BasicUriResolver, jsize_BasicUriResolver)
    BasicUriResolver__init_1(this, p_extension)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function BasicUriResolver__m_getExtension_0%(this%)
    Return BasicUriResolver__uget_extension(this)
    Return 0
    Return 0
End Function
Function BasicUriResolver__m_resolve_2__pSS%(this%, p_href%, p_base%)
    Local l_href%, l_base%, l_stringBuffer%, l_abPath%, jt_0%, l_e%, jt_1%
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
        jm_append_1__hS(l_stringBuffer, l_href)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_abPath = AbFilePath__new_1(jm_toString_0(l_stringBuffer))
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_XMLLOGGING(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_delete_2__hII(l_stringBuffer, 0, jm_length_0(l_stringBuffer))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_append_1__hS(l_stringBuffer, jgetf_ATTEMPT(BasicUriResolver__uget_uriResolverStrings(this)))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_append_1__hS(l_stringBuffer, l_href)
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_append_1__hS(l_stringBuffer, jgetf_BASE(BasicUriResolver__uget_uriResolverStrings(this)))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_append_1__hS(l_stringBuffer, l_base)
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_append_1__hS(l_stringBuffer, jgetf_NEW_PATH(BasicUriResolver__uget_uriResolverStrings(this)))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_append_1__hS(l_stringBuffer, jm_toString_0(l_abPath))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_append_1__hS(l_stringBuffer, jgetf_NOTE(BasicUriResolver__uget_uriResolverStrings(this)))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_append_1__hS(l_stringBuffer, jgetf_XSLPATH(FREEBLISKET_PATH_GLOBALS__s_getInstance_0()))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_append_1__hS(l_stringBuffer, jgetf_URL_GLOBAL(BasicUriResolver__uget_uriResolverStrings(this)))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_append_1__hS(l_stringBuffer, jgetf_REQUIRED_EXTENSION(BasicUriResolver__uget_uriResolverStrings(this)))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_append_1__hS(l_stringBuffer, BasicUriResolver__uget_extension(this))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_putF_3__hSOS(BasicUriResolver__uget_logUtil(this), jm_toString_0(l_stringBuffer), this, jgetf_RESOLVE(BasicUriResolver__uget_uriResolverStrings(this)))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        Return StreamSource__new_1(jm_getInputStream_1__hO(CryptFileReader__new_2(jgetf_UNCRYPTED_EXTENSION(TransformInfoTemplateData__s_getInstance_0()), jgetf_ENCRYPTED_EXTENSION(TransformInfoTemplateData__s_getInstance_0())), l_abPath))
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
Function BasicUriResolver__m_toString_0%(this%)
    Local l_stringBuffer%, jt_0%, l_e%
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
        jm_append_1__hS(l_stringBuffer, jgetf_IMPORT_URL(BasicUriResolver__uget_uriResolverStrings(this)))
        If (jexc <> 0) Then
            Exit
        EndIf
        Return jm_toString_0(l_stringBuffer)
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        Return jr_str(jls_089aed18d3063e37)
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_089aed18d3063e37 "BasicUriResolver - Does not work without webapp path should be changed"

