; jpackage taghelpers
; jclass ViewHelper extends Object implements TransformInterface
; jfield ViewHelper logUtil commonStrings abeClientInformation componentInterface NO_TYPE
Global ViewHelper__sinit% = 0
Function ViewHelper__clinit%()
    If (ViewHelper__sinit <> 0) Then
        Return 0
    EndIf
    ViewHelper__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function ViewHelper__initFields%(this%)
    ViewHelper__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ViewHelper__uset_commonStrings(this, CommonStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ViewHelper__uset_abeClientInformation(this, ServiceClientInformationInterfaceFactory__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ViewHelper__uset_NO_TYPE(this, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ViewHelper__init_2%(this%, p_hashMap%, p_pageContext%)
    Local l_hashMap%, l_pageContext%
    l_hashMap = p_hashMap
    l_pageContext = p_pageContext
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ViewHelper__initFields(this)
    ViewHelper__uset_componentInterface(this, jm_getInstance_3__hOOO(TransformFactory__s_getInstance_0(), ViewHelper__uget_abeClientInformation(this), l_hashMap, l_pageContext))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ViewHelper__new_2%(p_hashMap%, p_pageContext%)
    Local this%
    ViewHelper__clinit()
    this = jnew(jcid_ViewHelper, jsize_ViewHelper)
    ViewHelper__init_2(this, p_hashMap, p_pageContext)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ViewHelper__m_getTypeId_0%(this%)
    Return ViewHelper__uget_NO_TYPE(this)
    Return 0
    Return 0
End Function
Function ViewHelper__m_view_0%(this%)
    Local jt_0%, l_e%, l_error%
    Repeat
        Return jm_view_0(ViewHelper__uget_componentInterface(this))
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        l_error = jr_str(jls_a3c6cbcb1f60cf15)
        If (ViewHelper__uget_componentInterface(this) <> 0) Then
            l_error = jr_concat(l_error, jr_classNameOf(ViewHelper__uget_componentInterface(this)))
            If (jexc <> 0) Then
                Return 0
            EndIf
        Else
            l_error = jr_concat(l_error, jr_str(jls_88183b946cc5f0e8))
        EndIf
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLTAGSERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_put_4__hSOSU(ViewHelper__uget_logUtil(this), jgetf_EXCEPTION(ViewHelper__uget_commonStrings(this)), this, jr_str(jls_e7d89f033c027be4), l_e)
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
Function ViewHelper__m_toXmlDoc_0%(this%)
    Local jt_0%, l_e%, l_error%
    Repeat
        jthrow(Exception__new_1(jr_concat(jr_str(jls_961b276c64dc242b), jr_strOf(jm_getDoc_0(jm_getTransformDocumentInterface_0(ViewHelper__uget_componentInterface(this)))))))
        If (jexc <> 0) Then
            Exit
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
        l_error = jr_str(jls_a3c6cbcb1f60cf15)
        If (ViewHelper__uget_componentInterface(this) <> 0) Then
            l_error = jr_concat(l_error, jr_classNameOf(ViewHelper__uget_componentInterface(this)))
            If (jexc <> 0) Then
                Return 0
            EndIf
        Else
            l_error = jr_concat(l_error, jr_str(jls_88183b946cc5f0e8))
        EndIf
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLTAGSERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_put_4__hSOSU(ViewHelper__uget_logUtil(this), jgetf_EXCEPTION(ViewHelper__uget_commonStrings(this)), this, jr_str(jls_e7d89f033c027be4), l_e)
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
Function ViewHelper__m_getViewObject_0%(this%)
    Return ViewHelper__uget_componentInterface(this)
    Return 0
    Return 0
End Function
Function ViewHelper__m_getTransformInfoInterface_0%(this%)
    Return jm_getTransformInfoInterface_0(ViewHelper__uget_componentInterface(this))
    Return 0
    Return 0
End Function
Function ViewHelper__m_getTransformDocumentInterface_0%(this%)
    Return 0
    Return 0
    Return 0
End Function
Function ViewHelper__m_setTransformDocumentInterface_1__pO%(this%, p_viewDocumentInterface%)
    Local l_viewDocumentInterface%
    l_viewDocumentInterface = p_viewDocumentInterface
    Return 0
    Return 0
    Return 0
End Function
; jstr jls_88183b946cc5f0e8 "Unknown"
; jstr jls_961b276c64dc242b "Hmm: "
; jstr jls_a3c6cbcb1f60cf15 "Failed to View: "
; jstr jls_e7d89f033c027be4 "view()"

