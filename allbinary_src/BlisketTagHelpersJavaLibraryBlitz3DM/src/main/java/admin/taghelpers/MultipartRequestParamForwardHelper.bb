; jpackage admin.taghelpers
; jclass MultipartRequestParamForwardHelper extends Object
; jfield MultipartRequestParamForwardHelper logUtil pageContext requestMapInterface page command paramVector
Global MultipartRequestParamForwardHelper__sinit% = 0
Function MultipartRequestParamForwardHelper__clinit%()
    If (MultipartRequestParamForwardHelper__sinit <> 0) Then
        Return 0
    EndIf
    MultipartRequestParamForwardHelper__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function MultipartRequestParamForwardHelper__initFields%(this%)
    MultipartRequestParamForwardHelper__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function MultipartRequestParamForwardHelper__init_5%(this%, p_parentHelperTag%, p_page%, p_command%, p_paramVector%, p_pageContext%)
    Local l_parentHelperTag%, l_page%, l_command%, l_paramVector%, l_pageContext%
    l_parentHelperTag = p_parentHelperTag
    l_page = p_page
    l_command = p_command
    l_paramVector = p_paramVector
    l_pageContext = p_pageContext
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    MultipartRequestParamForwardHelper__initFields(this)
    MultipartRequestParamForwardHelper__uset_pageContext(this, l_pageContext)
    MultipartRequestParamForwardHelper__uset_page(this, l_page)
    MultipartRequestParamForwardHelper__uset_command(this, l_command)
    MultipartRequestParamForwardHelper__uset_paramVector(this, l_paramVector)
    MultipartRequestParamForwardHelper__uset_requestMapInterface(this, jm_getRequestMapInterface_1__hO(InventoryItemViewParentTagHelper__s_getInstance_0(), l_parentHelperTag))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function MultipartRequestParamForwardHelper__new_5%(p_parentHelperTag%, p_page%, p_command%, p_paramVector%, p_pageContext%)
    Local this%
    MultipartRequestParamForwardHelper__clinit()
    this = jnew(jcid_MultipartRequestParamForwardHelper, jsize_MultipartRequestParamForwardHelper)
    MultipartRequestParamForwardHelper__init_5(this, p_parentHelperTag, p_page, p_command, p_paramVector, p_pageContext)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function MultipartRequestParamForwardHelper__m_forward_0%(this%)
    Local l_params%, l_stringBuffer%, jt_0%, l_e%, l_commonStrings%
    Repeat
        If (jm_shouldForward_0(this) <> 0) Then
            l_params = jm_getParams_0(this)
            If (jexc <> 0) Then
                Exit
            EndIf
            l_stringBuffer = StringMaker__new_0()
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_append_1__hS(l_stringBuffer, MultipartRequestParamForwardHelper__uget_page(this))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_append_1__hS(l_stringBuffer, l_params)
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_forward_1__hS(MultipartRequestParamForwardHelper__uget_pageContext(this), jm_toString_0(l_stringBuffer))
            If (jexc <> 0) Then
                Exit
            EndIf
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
        l_commonStrings = CommonStrings__s_getInstance_0()
        If (jexc <> 0) Then
            Return 0
        EndIf
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLTAGSERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_put_4__hSOSU(MultipartRequestParamForwardHelper__uget_logUtil(this), jgetf_EXCEPTION(l_commonStrings), this, jr_str(jls_1e2e341822d37083), l_e)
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
Function MultipartRequestParamForwardHelper__m_getParams_0%(this%)
    Local l_commonSeps%, l_AMP%, l_QUESTION%, l_EQUALS%, l_hashMap%, l_stringBuffer%, l_size%
    Local l_index%, jfirst_N71143%, l_key%, l_value%
    l_commonSeps = CommonSeps__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_AMP = jgetf_AMPERSAND(l_commonSeps)
    l_QUESTION = jgetf_QUESTION(l_commonSeps)
    l_EQUALS = jgetf_EQUALS(l_commonSeps)
    l_hashMap = jm_getRequestHashMap_0(MultipartRequestParamForwardHelper__uget_requestMapInterface(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_stringBuffer = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_size = jm_size_0(MultipartRequestParamForwardHelper__uget_paramVector(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = 0
    jfirst_N71143 = 1
    Repeat
        If (Not jfirst_N71143) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N71143 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        l_key = jm_get_1__hI(MultipartRequestParamForwardHelper__uget_paramVector(this), l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_value = jm_get_1__hS(l_hashMap, l_key)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (l_index <> 0) Then
            jm_append_1__hS(l_stringBuffer, l_AMP)
            If (jexc <> 0) Then
                Exit
            EndIf
        Else
            jm_append_1__hS(l_stringBuffer, l_QUESTION)
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        jm_append_1__hS(l_stringBuffer, l_key)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_append_1__hS(l_stringBuffer, l_EQUALS)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_append_1__hS(l_stringBuffer, l_value)
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return jm_toString_0(l_stringBuffer)
    Return 0
    Return 0
End Function
Function MultipartRequestParamForwardHelper__m_shouldForward_0%(this%)
    Local l_hashMap%, l_requestCommand%, jt_0%, jt_1%
    l_hashMap = jm_getRequestHashMap_0(MultipartRequestParamForwardHelper__uget_requestMapInterface(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_requestCommand = jm_get_1__hS(l_hashMap, GLOBALS2__sget_ADMINCOMMAND())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jt_1 = (jm_isEmpty_1__hS(StringValidationUtil__s_getInstance_0(), MultipartRequestParamForwardHelper__uget_command(this)) <> 0)
    If Not jt_1 Then
        jt_0 = (jm_isEmpty_1__hS(StringValidationUtil__s_getInstance_0(), l_requestCommand) = 0)
        If jt_0 Then
            jt_0 = (jm_compareTo_1__hS(MultipartRequestParamForwardHelper__uget_command(this), l_requestCommand) = 0)
        EndIf
        jt_1 = (jt_0)
    EndIf
    If jt_1 Then
        Return 1
    EndIf
    Return 0
    Return 0
    Return 0
End Function
; jstr jls_1e2e341822d37083 "forward()"

