; jpackage org.allbinary.data.tree.category
; jclass CategoryModifierTree extends CategoryPrivateTree implements CategoryModifierTreeInterface
; jfield CategoryModifierTree logUtil commonStrings directory
Global CategoryModifierTree__sinit% = 0
Function CategoryModifierTree__clinit%()
    If (CategoryModifierTree__sinit <> 0) Then
        Return 0
    EndIf
    CategoryModifierTree__sinit = 1
    CategoryPrivateTree__clinit()
    Return 0
    Return 0
End Function
Function CategoryModifierTree__initFields%(this%)
    CategoryModifierTree__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    CategoryModifierTree__uset_commonStrings(this, CommonStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    CategoryModifierTree__uset_directory(this, Directory__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CategoryModifierTree__init_1%(this%, p_categoryFactoryInterface%)
    Local l_categoryFactoryInterface%
    l_categoryFactoryInterface = p_categoryFactoryInterface
    CategoryPrivateTree__init_1(this, l_categoryFactoryInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    CategoryModifierTree__initFields(this)
    If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_CATEGORY(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
        jm_putF_3__hSOS(CategoryModifierTree__uget_logUtil(this), jgetf_START(CategoryModifierTree__uget_commonStrings(this)), this, jr_str(jls_3c75e5d50de09216))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function CategoryModifierTree__new_1%(p_categoryFactoryInterface%)
    Local this%
    CategoryModifierTree__clinit()
    this = jnew(jcid_CategoryModifierTree, jsize_CategoryModifierTree)
    CategoryModifierTree__init_1(this, p_categoryFactoryInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function CategoryModifierTree__m_insert_2__pOO%(this%, p_parentCategoryInterface%, p_newChildCategoryInterface%)
    Local l_parentCategoryInterface%, l_newChildCategoryInterface%, l_directoryToBeCreatedAbPath%
    Local jt_0%, l_e%
    l_parentCategoryInterface = p_parentCategoryInterface
    l_newChildCategoryInterface = p_newChildCategoryInterface
    Repeat
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_CATEGORY(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_putF_3__hSOS(CategoryModifierTree__uget_logUtil(this), jr_str(jls_76a1398bb65bc43a), this, jr_str(jls_ea737e664d79da12))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        If (jm_booleanValue_0(jm_isValid_0(l_parentCategoryInterface)) <> 0) Then
            jm_addChild_1__hO(l_parentCategoryInterface, l_newChildCategoryInterface)
            If (jexc <> 0) Then
                Exit
            EndIf
            l_directoryToBeCreatedAbPath = AbPath__new_2(jr_concat(jm_toString_0(jm_getRootFilePath_0(l_newChildCategoryInterface)), jm_toString_0(jm_getPath_0(l_newChildCategoryInterface))), jgetf_EMPTY_STRING(StringUtil__s_getInstance_0()))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_create_1__hO(CategoryModifierTree__uget_directory(this), l_directoryToBeCreatedAbPath)
            If (jexc <> 0) Then
                Exit
            EndIf
            If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_CATEGORY(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
                jm_putF_3__hSOS(CategoryModifierTree__uget_logUtil(this), jr_str(jls_4e11db406c6c9f23), this, jr_str(jls_ea737e664d79da12))
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
            jm_save_1__hO(this, l_parentCategoryInterface)
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_save_1__hO(this, l_newChildCategoryInterface)
            If (jexc <> 0) Then
                Exit
            EndIf
        Else
            jthrow(Exception__new_1(jr_str(jls_25a7dd4f303d5d51)))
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
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLLOGGING(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_put_4__hSOSU(CategoryModifierTree__uget_logUtil(this), jgetf_FAILURE(CategoryModifierTree__uget_commonStrings(this)), this, jr_str(jls_e0df5f3dfd2650ae), l_e)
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
Function CategoryModifierTree__m_delete_2__pOO%(this%, p_parentCategoryInterface%, p_existingChildCategoryInterface%)
    Local l_parentCategoryInterface%, l_existingChildCategoryInterface%, l_directoryToBeDeletedAbPath%
    Local jt_0%, l_e%
    l_parentCategoryInterface = p_parentCategoryInterface
    l_existingChildCategoryInterface = p_existingChildCategoryInterface
    Repeat
        If (jm_booleanValue_0(jm_isValid_0(l_parentCategoryInterface)) <> 0) Then
            jm_addChild_1__hO(l_parentCategoryInterface, l_existingChildCategoryInterface)
            If (jexc <> 0) Then
                Exit
            EndIf
            l_directoryToBeDeletedAbPath = AbPath__new_2(jr_concat(jm_toString_0(jm_getRootFilePath_0(l_existingChildCategoryInterface)), jm_toString_0(jm_getPath_0(l_existingChildCategoryInterface))), jgetf_EMPTY_STRING(StringUtil__s_getInstance_0()))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_delete_1__hO(this, l_existingChildCategoryInterface)
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_removeChild_1__hO(l_parentCategoryInterface, l_existingChildCategoryInterface)
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_save_1__hO(this, l_parentCategoryInterface)
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_remove_1__hO(CategoryModifierTree__uget_directory(this), l_directoryToBeDeletedAbPath)
            If (jexc <> 0) Then
                Exit
            EndIf
        Else
            jthrow(Exception__new_1(jr_str(jls_25a7dd4f303d5d51)))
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
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLLOGGING(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_put_4__hSOSU(CategoryModifierTree__uget_logUtil(this), jgetf_FAILURE(CategoryModifierTree__uget_commonStrings(this)), this, jgetf_delete(CategoryModifierTree__uget_commonStrings(this)), l_e)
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
; jstr jls_25a7dd4f303d5d51 "Will Not Add Null Category"
; jstr jls_3c75e5d50de09216 "CategoryModifierTree(CategoryFactoryInterface categoryFactoryInterface)"
; jstr jls_4e11db406c6c9f23 "Saving"
; jstr jls_76a1398bb65bc43a "Inserting"
; jstr jls_e0df5f3dfd2650ae "insert"
; jstr jls_ea737e664d79da12 "insert()"

