; jpackage org.allbinary.data.tree.category
; jclass CategoryPrivateTree extends Object
; jfield CategoryPrivateTree logUtil categoryFactoryInterface
Global CategoryPrivateTree__sinit% = 0
Function CategoryPrivateTree__clinit%()
    If (CategoryPrivateTree__sinit <> 0) Then
        Return 0
    EndIf
    CategoryPrivateTree__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function CategoryPrivateTree__initFields%(this%)
    CategoryPrivateTree__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CategoryPrivateTree__init_1%(this%, p_categoryFactoryInterface%)
    Local l_categoryFactoryInterface%, l_commonStrings%
    l_categoryFactoryInterface = p_categoryFactoryInterface
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    CategoryPrivateTree__initFields(this)
    If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_CATEGORY(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
        l_commonStrings = CommonStrings__s_getInstance_0()
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_putF_3__hSOS(CategoryPrivateTree__uget_logUtil(this), jgetf_START(l_commonStrings), this, jr_str(jls_87b6f477a59d6968))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    CategoryPrivateTree__uset_categoryFactoryInterface(this, l_categoryFactoryInterface)
    Return 0
    Return 0
End Function
Function CategoryPrivateTree__new_1%(p_categoryFactoryInterface%)
    Local this%
    CategoryPrivateTree__clinit()
    this = jnew(jcid_CategoryPrivateTree, jsize_CategoryPrivateTree)
    CategoryPrivateTree__init_1(this, p_categoryFactoryInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function CategoryPrivateTree__m_save_1__pO%(this%, p_categoryInterface%)
    Local l_categoryInterface%, l_document%, l_cryptFileWriter%
    l_categoryInterface = p_categoryInterface
    If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLLOGGING(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
        jm_putF_3__hSOS(CategoryPrivateTree__uget_logUtil(this), jr_concat(jr_str(jls_fbfff7181b1df512), jr_strOf(jm_getFilePath_0(l_categoryInterface))), this, jr_str(jls_c0139b110d52ce6e))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    l_document = jm_toXmlDoc_0(CategoryComponent__new_1(l_categoryInterface))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_cryptFileWriter = CryptFileWriter__new_2(jgetf_UNCRYPTED_EXTENSION(CategoryData__s_getInstance_0()), jgetf_ENCRYPTED_EXTENSION(CategoryData__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_write_2__hUO(l_cryptFileWriter, jm_getFilePath_0(l_categoryInterface), l_document)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLLOGGING(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
        jm_putF_3__hSOS(CategoryPrivateTree__uget_logUtil(this), jr_str(jls_7f021a1415b86f2d), this, jr_str(jls_c0139b110d52ce6e))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function CategoryPrivateTree__m_delete_1__pO%(this%, p_categoryInterface%)
    Local l_categoryInterface%, l_categoryFile%
    l_categoryInterface = p_categoryInterface
    If (jm_isLeaf_0(l_categoryInterface) <> 0) Then
        l_categoryFile = AbFile__s_createAbFileFromAbPath_1__hU(jm_getFilePath_0(l_categoryInterface))
        If (jexc <> 0) Then
            Return 0
        EndIf
        If (jm_delete_0(l_categoryFile) <> 0) Then
            If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLLOGGING(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
                jm_putF_3__hSOS(CategoryPrivateTree__uget_logUtil(this), jr_concat(jr_str(jls_a01651f745d49c51), jr_strOf(jm_getFilePath_0(l_categoryInterface))), this, jr_str(jls_fdae10f59e9bbb53))
                If (jexc <> 0) Then
                    Return 0
                EndIf
            EndIf
        EndIf
    Else
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLLOGGING(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_putF_3__hSOS(CategoryPrivateTree__uget_logUtil(this), jr_str(jls_d2638c8f7fbbd88b), this, jr_str(jls_fdae10f59e9bbb53))
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_7f021a1415b86f2d "end"
; jstr jls_87b6f477a59d6968 "CategoryPrivateTree(CategoryFactoryInterface categoryFactoryInterface)"
; jstr jls_a01651f745d49c51 "Removed: "
; jstr jls_c0139b110d52ce6e "save()"
; jstr jls_d2638c8f7fbbd88b "Not a leaf unable to remove"
; jstr jls_fbfff7181b1df512 "Saving Category File: "
; jstr jls_fdae10f59e9bbb53 "delete(CategoryInterface)"

