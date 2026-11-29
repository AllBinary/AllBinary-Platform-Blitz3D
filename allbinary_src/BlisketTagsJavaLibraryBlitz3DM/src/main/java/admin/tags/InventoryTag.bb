; jpackage admin.tags
; jclass InventoryTag extends TableTag
; jfield InventoryTag storeName
Global InventoryTag__sinit% = 0
Function InventoryTag__clinit%()
    If (InventoryTag__sinit <> 0) Then
        Return 0
    EndIf
    InventoryTag__sinit = 1
    TableTag__clinit()
    Return 0
    Return 0
End Function
Function InventoryTag__initFields%(this%)
    Return 0
    Return 0
End Function
Function InventoryTag__init_0%(this%)
    TableTag__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    InventoryTag__initFields(this)
    jm_setTagHelperFactory_1__hO(this, InventoryHelperFactory__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setTagRequestHelperFactory_1__hO(this, InventoryRequestHelperFactory__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function InventoryTag__new_0%()
    Local this%
    InventoryTag__clinit()
    this = jnew(jcid_InventoryTag, jsize_InventoryTag)
    InventoryTag__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function InventoryTag__m_setStoreName_1__pS%(this%, p_value%)
    Local l_value%
    l_value = p_value
    InventoryTag__uset_storeName(this, l_value)
    Return 0
    Return 0
End Function
Function InventoryTag__m_doStartTag_0%(this%)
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
                    jt_1 = (jm_compareTo_1__hS(jm_getCommand_0(this), jgetf_CREATE(InventoryTag__uget_commonStrings(this))) <> 0)
                EndIf
                jt_2 = jt_1
                If jt_2 Then
                    jt_2 = (jm_compareTo_1__hS(jm_getCommand_0(this), jgetf_DROP(InventoryTag__uget_commonStrings(this))) <> 0)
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
                    jm_put_2__hSS(jm_getPropertiesHashMap_0(this), jgetf_NAME(StoreFrontData__s_getInstance_0()), InventoryTag__uget_storeName(this))
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                EndIf
                Return TableTag__m_doStartTag_0(this)
            EndIf
        EndIf
        Return InventoryTag__uget_SKIP_BODY(this)
        Exit
    Forever
    jt_3 = (jexc <> 0)
    If jt_3 Then
        jt_3 = (jr_catch(jcid_Exception))
    EndIf
    If jt_3 Then
        l_e = jexc
        jexc = 0
        AbResponseHandler__s_sendJspTagRedirect_2__hUU(InventoryTag__uget_pageContext(this), l_e)
        If (jexc <> 0) Then
            Return 0
        EndIf
        Return InventoryTag__uget_SKIP_BODY(this)
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

