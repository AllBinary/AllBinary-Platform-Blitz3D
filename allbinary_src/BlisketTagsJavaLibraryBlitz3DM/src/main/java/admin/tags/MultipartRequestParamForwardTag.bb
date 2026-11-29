; jpackage admin.tags
; jclass MultipartRequestParamForwardTag extends CustomTagSupport
; jfield MultipartRequestParamForwardTag page command paramVector
Global MultipartRequestParamForwardTag__sinit% = 0
Function MultipartRequestParamForwardTag__clinit%()
    If (MultipartRequestParamForwardTag__sinit <> 0) Then
        Return 0
    EndIf
    MultipartRequestParamForwardTag__sinit = 1
    CustomTagSupport__clinit()
    Return 0
    Return 0
End Function
Function MultipartRequestParamForwardTag__initFields%(this%)
    Return 0
    Return 0
End Function
Function MultipartRequestParamForwardTag__init_0%(this%)
    CustomTagSupport__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return MultipartRequestParamForwardTag__initFields(this)
    Return 0
End Function
Function MultipartRequestParamForwardTag__new_0%()
    Local this%
    MultipartRequestParamForwardTag__clinit()
    this = jnew(jcid_MultipartRequestParamForwardTag, jsize_MultipartRequestParamForwardTag)
    MultipartRequestParamForwardTag__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function MultipartRequestParamForwardTag__m_setPage_1__pS%(this%, p_page%)
    Local l_page%
    l_page = p_page
    MultipartRequestParamForwardTag__uset_page(this, l_page)
    Return 0
    Return 0
End Function
Function MultipartRequestParamForwardTag__m_setCommand_1__pS%(this%, p_command%)
    Local l_command%
    l_command = p_command
    MultipartRequestParamForwardTag__uset_command(this, l_command)
    Return 0
    Return 0
End Function
Function MultipartRequestParamForwardTag__m_setParamVector_1__pO%(this%, p_paramVector%)
    Local l_paramVector%
    l_paramVector = p_paramVector
    MultipartRequestParamForwardTag__uset_paramVector(this, l_paramVector)
    Return 0
    Return 0
End Function
Function MultipartRequestParamForwardTag__m_doStartTag_0%(this%)
    Local l_parentTag%, l_hashMap%, l_multipartRequestParamForwardHelper%, jt_0%, l_e%, jt_1%
    Repeat
        l_parentTag = jm_getParent_0(this)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_isValid_2__hOO(ParentInventoryTagHelper__s_getInstance_0(), this, l_parentTag)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_hashMap = jm_createHashMap_0(StdUtil__s_getInstance_0())
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_put_2__hSO(l_hashMap, AbTagData__sget_PARENT(), l_parentTag)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_multipartRequestParamForwardHelper = MultipartRequestParamForwardHelper__new_5(l_parentTag, MultipartRequestParamForwardTag__uget_page(this), MultipartRequestParamForwardTag__uget_command(this), MultipartRequestParamForwardTag__uget_paramVector(this), MultipartRequestParamForwardTag__uget_pageContext(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_forward_0(l_multipartRequestParamForwardHelper)
        If (jexc <> 0) Then
            Exit
        EndIf
        Return Tag__sget_SKIP_BODY()
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_LicensingException))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        AbResponseHandler__s_sendJspTagLicensingRedirect_2__hUU(MultipartRequestParamForwardTag__uget_pageContext(this), l_e)
        If (jexc <> 0) Then
            Return 0
        EndIf
        Return Tag__sget_SKIP_BODY()
    Else
        jt_1 = (jexc <> 0)
        If jt_1 Then
            jt_1 = (jr_catch(jcid_Exception))
        EndIf
        If jt_1 Then
            l_e = jexc
            jexc = 0
            AbResponseHandler__s_sendJspTagRedirect_2__hUU(MultipartRequestParamForwardTag__uget_pageContext(this), l_e)
            If (jexc <> 0) Then
                Return 0
            EndIf
            Return Tag__sget_SKIP_BODY()
        EndIf
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

