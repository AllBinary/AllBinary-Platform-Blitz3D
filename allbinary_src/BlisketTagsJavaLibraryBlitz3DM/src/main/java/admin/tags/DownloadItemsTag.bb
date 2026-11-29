; jpackage admin.tags
; jclass DownloadItemsTag extends TableTag
Global DownloadItemsTag__sinit% = 0
Function DownloadItemsTag__clinit%()
    If (DownloadItemsTag__sinit <> 0) Then
        Return 0
    EndIf
    DownloadItemsTag__sinit = 1
    TableTag__clinit()
    Return 0
    Return 0
End Function
Function DownloadItemsTag__initFields%(this%)
    Return 0
    Return 0
End Function
Function DownloadItemsTag__init_0%(this%)
    TableTag__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    DownloadItemsTag__initFields(this)
    jm_setTagHelperFactory_1__hO(this, DownloadItemsHelperFactory__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setTagRequestHelperFactory_1__hO(this, DownloadItemsRequestHelperFactory__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function DownloadItemsTag__new_0%()
    Local this%
    DownloadItemsTag__clinit()
    this = jnew(jcid_DownloadItemsTag, jsize_DownloadItemsTag)
    DownloadItemsTag__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function DownloadItemsTag__m_doStartTag_0%(this%)
    Local jt_0%, jt_1%, jt_2%, l_parentTag%, jt_3%, l_e%
    Repeat
        If (jm_isEnabled_0(this) <> 0) Then
            If (jm_getCommand_0(this) <> 0) Then
                jt_0 = (jm_compareTo_1__hS(jm_getCommand_0(this), GLOBALS2__sget_BACKUP()) <> 0)
                If jt_0 Then
                    jt_0 = (jm_compareTo_1__hS(jm_getCommand_0(this), GLOBALS2__sget_RESTORE()) <> 0)
                EndIf
                jt_1 = jt_0
                If jt_1 Then
                    jt_1 = (jm_compareTo_1__hS(jm_getCommand_0(this), jgetf_CREATE(DownloadItemsTag__uget_commonStrings(this))) <> 0)
                EndIf
                jt_2 = jt_1
                If jt_2 Then
                    jt_2 = (jm_compareTo_1__hS(jm_getCommand_0(this), jgetf_DROP(DownloadItemsTag__uget_commonStrings(this))) <> 0)
                EndIf
                If jt_2 Then
                    l_parentTag = jm_getParent_0(this)
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                    jm_isValid_2__hOO(ParentInventoryTagHelper__s_getInstance_0(), this, l_parentTag)
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                    jm_put_2__hSO(jm_getPropertiesHashMap_0(this), AbTagData__sget_PARENT(), l_parentTag)
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                EndIf
                Return TableTag__m_doStartTag_0(this)
            EndIf
        EndIf
        Return DownloadItemsTag__uget_SKIP_BODY(this)
        Exit
    Forever
    jt_3 = (jexc <> 0)
    If jt_3 Then
        jt_3 = (jr_catch(jcid_Exception))
    EndIf
    If jt_3 Then
        l_e = jexc
        jexc = 0
        AbResponseHandler__s_sendJspTagRedirect_2__hUU(DownloadItemsTag__uget_pageContext(this), l_e)
        If (jexc <> 0) Then
            Return 0
        EndIf
        Return DownloadItemsTag__uget_SKIP_BODY(this)
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

