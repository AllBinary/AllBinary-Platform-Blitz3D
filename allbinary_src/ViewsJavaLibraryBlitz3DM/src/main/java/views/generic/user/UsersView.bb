; jpackage views.generic.user
; jclass UsersView extends HttpStoreComponentView implements DomNodeInterface
; jfield UsersView logUtil userVector
Global UsersView__sinit% = 0
Function UsersView__clinit%()
    If (UsersView__sinit <> 0) Then
        Return 0
    EndIf
    UsersView__sinit = 1
    HttpStoreComponentView__clinit()
    Return 0
    Return 0
End Function
Function UsersView__initFields%(this%)
    UsersView__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function UsersView__init_1%(this%, p_transformInfoInterface%)
    Local l_transformInfoInterface%
    l_transformInfoInterface = p_transformInfoInterface
    HttpStoreComponentView__init_1(this, l_transformInfoInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    UsersView__initFields(this)
    Return 0
    Return 0
End Function
Function UsersView__new_1%(p_transformInfoInterface%)
    Local this%
    UsersView__clinit()
    this = jnew(jcid_UsersView, jsize_UsersView)
    UsersView__init_1(this, p_transformInfoInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function UsersView__m_toXmlNode_1__pO%(this%, p_document%)
    Local l_document%, l_usersNode%, l_size%, l_index%, jfirst_N73523%, l_userInterface%, l_node%
    Local jt_0%, l_e%
    l_document = p_document
    Repeat
        l_usersNode = jm_createElement_1__hS(l_document, UsersData__sget_NAME())
        If (jexc <> 0) Then
            Exit
        EndIf
        l_size = jm_size_0(UsersView__uget_userVector(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_index = 0
        jfirst_N73523 = 1
        Repeat
            If (Not jfirst_N73523) Then
                l_index = (l_index + 1)
            EndIf
            jfirst_N73523 = 0
            If (Not (l_index < l_size)) Then
                Exit
            EndIf
            l_userInterface = jm_get_1__hI(UsersView__uget_userVector(this), l_index)
            If (jexc <> 0) Then
                Exit
            EndIf
            If (l_userInterface <> 0) Then
                l_node = jm_toXmlNode_1__hO(UserDomNode__new_1(l_userInterface), l_document)
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_appendChild_1__hO(l_usersNode, l_node)
                If (jexc <> 0) Then
                    Exit
                EndIf
            Else
                jm_putF_3__hSOS(UsersView__uget_logUtil(this), jr_str(jls_803c9b71ec30285b), this, jr_str(jls_9bed7bde36131d90))
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
        Forever
        If (jexc <> 0) Then
            Exit
        EndIf
        Return l_usersNode
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_XSLLOGGINGERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_put_4__hSOSU(UsersView__uget_logUtil(this), jgetf_FAILURE(UsersView__uget_commonStrings(this)), this, jr_str(jls_9bed7bde36131d90), l_e)
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        Return 0
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function UsersView__m_addDomNodeInterfaces_0%(this%)
    jm_addDomNodeInterface_1__hO(this, this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function UsersView__m_view_0%(this%)
    Local jt_0%, l_e%
    Repeat
        jm_addDomNodeInterfaces_0(this)
        If (jexc <> 0) Then
            Exit
        EndIf
        Return HttpStoreComponentView__m_view_0(this)
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_TAGHELPERERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_put_4__hSOSU(UsersView__uget_logUtil(this), jgetf_EXCEPTION(UsersView__uget_commonStrings(this)), this, jr_str(jls_e7d89f033c027be4), l_e)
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
; jstr jls_803c9b71ec30285b "UserHelper"
; jstr jls_9bed7bde36131d90 "toXmlNode"
; jstr jls_e7d89f033c027be4 "view()"

