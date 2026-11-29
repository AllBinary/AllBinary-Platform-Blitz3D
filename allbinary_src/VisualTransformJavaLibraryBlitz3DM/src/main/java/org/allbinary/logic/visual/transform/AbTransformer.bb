; jpackage org.allbinary.logic.visual.transform
; jclass AbTransformer extends Object implements BasicTransformerInterface
; jfield AbTransformer logUtil commonStrings transformInfoInterface inputStream uriResolver
Global AbTransformer__sinit% = 0
Function AbTransformer__clinit%()
    If (AbTransformer__sinit <> 0) Then
        Return 0
    EndIf
    AbTransformer__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function AbTransformer__initFields%(this%)
    AbTransformer__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    AbTransformer__uset_commonStrings(this, CommonStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AbTransformer__init_1%(this%, p_transformInfoInterface%)
    Local l_transformInfoInterface%
    l_transformInfoInterface = p_transformInfoInterface
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    AbTransformer__initFields(this)
    AbTransformer__uset_transformInfoInterface(this, l_transformInfoInterface)
    Return 0
    Return 0
End Function
Function AbTransformer__new_1%(p_transformInfoInterface%)
    Local this%
    AbTransformer__clinit()
    this = jnew(jcid_AbTransformer, jsize_AbTransformer)
    AbTransformer__init_1(this, p_transformInfoInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function AbTransformer__m_getTransformInfoInterface_0%(this%)
    Return AbTransformer__uget_transformInfoInterface(this)
    Return 0
    Return 0
End Function
Function AbTransformer__m_setInputStream_1__pO%(this%, p_inputStream%)
    Local l_inputStream%
    l_inputStream = p_inputStream
    AbTransformer__uset_inputStream(this, l_inputStream)
    Return 0
    Return 0
End Function
Function AbTransformer__m_setURIResolver_1__pO%(this%, p_uriResolver%)
    Local l_uriResolver%
    l_uriResolver = p_uriResolver
    AbTransformer__uset_uriResolver(this, l_uriResolver)
    Return 0
    Return 0
End Function
Function AbTransformer__m_getInputStream_0%(this%)
    Return AbTransformer__uget_inputStream(this)
    Return 0
    Return 0
End Function
Function AbTransformer__m_getURIResolver_0%(this%)
    Return AbTransformer__uget_uriResolver(this)
    Return 0
    Return 0
End Function
Function AbTransformer__m_getStreamSource_0%(this%)
    Return StreamSource__new_1(jm_getInputStream_0(this))
    Return 0
    Return 0
End Function
Function AbTransformer__m_translate_1__pS%(this%, p_xmlDocumentStr%)
    Local l_xmlDocumentStr%, l_result%, l_transformInfoObjectConfigGeneratorInterface%, jt_0%
    Local l_e%
    l_xmlDocumentStr = p_xmlDocumentStr
    Repeat
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_XMLLOGGING(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_putF_3__hSOS(AbTransformer__uget_logUtil(this), jr_concat(jr_str(jls_2baf5ebeb6925c17), l_xmlDocumentStr), this, jr_str(jls_439cc19c533630ec))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        If (jm_getURIResolver_0(this) = 0) Then
            jthrow(Exception__new_1(jr_str(jls_306ae7cfa3f06cdc)))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        l_result = jm_translate_3__hOOO(XslHelper__s_getInstance_0(), jm_getURIResolver_0(this), StreamSource__new_1(jm_getInputStream_0(this)), StreamSource__new_1(StringBufferInputStream__new_1(l_xmlDocumentStr)))
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_XSLLOGGING(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_putF_3__hSOS(AbTransformer__uget_logUtil(this), jr_concat(jr_str(jls_9151c4f68b55299f), l_result), this, jr_str(jls_439cc19c533630ec))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        l_transformInfoObjectConfigGeneratorInterface = jm_getInstance_1__hO(TransformInfoObjectConfigGeneratorFactory__s_getInstance_0(), jm_getTransformInfoInterface_0(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        Return jm_process_1__hS(l_transformInfoObjectConfigGeneratorInterface, l_result)
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_VIEWERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_put_4__hSOSU(AbTransformer__uget_logUtil(this), jm_log_0(AbTransformer__uget_transformInfoInterface(this)), this, jr_str(jls_5ae9827a6017148c), l_e)
            If (jexc <> 0) Then
                Return 0
            EndIf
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
; jstr jls_2baf5ebeb6925c17 "xml: ~000A"
; jstr jls_306ae7cfa3f06cdc "No URIResolver"
; jstr jls_439cc19c533630ec "translate(String xmlDocumentStr)"
; jstr jls_5ae9827a6017148c "translate(document)"
; jstr jls_9151c4f68b55299f "translated xml: "

