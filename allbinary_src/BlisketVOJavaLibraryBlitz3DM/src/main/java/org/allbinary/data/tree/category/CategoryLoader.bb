; jpackage org.allbinary.data.tree.category
; jclass CategoryLoader extends CategoryModifierTree implements CategoryLoaderInterface
; jfield CategoryLoader logUtil
Global CategoryLoader__sinit% = 0
Function CategoryLoader__clinit%()
    If (CategoryLoader__sinit <> 0) Then
        Return 0
    EndIf
    CategoryLoader__sinit = 1
    CategoryModifierTree__clinit()
    Return 0
    Return 0
End Function
Function CategoryLoader__initFields%(this%)
    CategoryLoader__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CategoryLoader__init_1%(this%, p_categoryFactoryInterface%)
    Local l_categoryFactoryInterface%
    l_categoryFactoryInterface = p_categoryFactoryInterface
    CategoryModifierTree__init_1(this, l_categoryFactoryInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    CategoryLoader__initFields(this)
    If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_CATEGORY(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
        jm_putF_3__hSOS(CategoryLoader__uget_logUtil(this), jgetf_START(CategoryLoader__uget_commonStrings(this)), this, jr_str(jls_c60f077046505eb9))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function CategoryLoader__new_1%(p_categoryFactoryInterface%)
    Local this%
    CategoryLoader__clinit()
    this = jnew(jcid_CategoryLoader, jsize_CategoryLoader)
    CategoryLoader__init_1(this, p_categoryFactoryInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function CategoryLoader__m_getDoc_1__pO%(this%, p_categoryInterface%)
    Local l_categoryInterface%, l_rootAbFile%, l_fileAbPath%, l_cryptFileReader%, l_document%
    Local jt_0%, l_e%, jt_1%, l_e2%
    l_categoryInterface = p_categoryInterface
    Repeat
        If (jm_getPath_1__hU(jm_getProperties_0(l_categoryInterface), jm_getHierarchy_0(l_categoryInterface)) <> 0) Then
            If (jm_getLevel_0(jm_getHierarchy_0(l_categoryInterface)) = 1) Then
                l_rootAbFile = AbFile__s_createAbFileFromAbPath_1__hU(jm_getRootFilePath_0(l_categoryInterface))
                If (jexc <> 0) Then
                    Exit
                EndIf
                If (jm_isDirectory_0(l_rootAbFile) = 0) Then
                    jm_mkdirs_0(l_rootAbFile)
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                    If (jm_isDirectory_0(l_rootAbFile) = 0) Then
                        jthrow(Exception__new_1(jr_str(jls_c987395b9fbe7719)))
                        If (jexc <> 0) Then
                            Exit
                        EndIf
                    EndIf
                    jm_save_1__hO(this, l_categoryInterface)
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                EndIf
            EndIf
            l_fileAbPath = jm_getFilePath_0(l_categoryInterface)
            If (jexc <> 0) Then
                Exit
            EndIf
            l_cryptFileReader = CryptFileReader__new_2(jgetf_UNCRYPTED_EXTENSION(CategoryData__s_getInstance_0()), jgetf_ENCRYPTED_EXTENSION(CategoryData__s_getInstance_0()))
            If (jexc <> 0) Then
                Exit
            EndIf
            l_document = DomDocumentHelper__s_create_1__hU(jm_get_1__hO(l_cryptFileReader, l_fileAbPath))
            If (jexc <> 0) Then
                Exit
            EndIf
            Return l_document
        Else
            jthrow(Exception__new_1(jr_str(jls_e1212aac3fccbc0d)))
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
            Repeat
                jm_log_0(l_categoryInterface)
                If (jexc <> 0) Then
                    Exit
                EndIf
                Exit
            Forever
            jt_1 = (jexc <> 0)
            If jt_1 Then
                jt_1 = (jr_catch(jcid_Exception))
            EndIf
            If jt_1 Then
                l_e2 = jexc
                jexc = 0
                jm_put_4__hSOSU(CategoryLoader__uget_logUtil(this), jr_str(jls_590667bf7ae6c094), this, jr_str(jls_656adc2428ca83f7), l_e)
                If (jexc <> 0) Then
                    Return 0
                EndIf
            EndIf
            If (jexc <> 0) Then
                Return 0
            EndIf
            jm_put_4__hSOSU(CategoryLoader__uget_logUtil(this), jgetf_FAILURE(CategoryLoader__uget_commonStrings(this)), this, jr_str(jls_656adc2428ca83f7), l_e)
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
Function CategoryLoader__m_get_1__pO%(this%, p_categoryInterface%)
    Local l_categoryInterface%, l_document%, l_categoryNode%, jt_0%, l_e%
    l_categoryInterface = p_categoryInterface
    Repeat
        l_document = jm_getDoc_1__hO(this, l_categoryInterface)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_categoryNode = DomSearchHelper__s_getNode_2__hSU(jgetf_NAME(CategoryData__s_getInstance_0()), jm_getChildNodes_0(l_document))
        If (jexc <> 0) Then
            Exit
        EndIf
        Return jm_addProperties_2__hOU(this, l_categoryInterface, jm_getChildNodes_0(l_categoryNode))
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
            jm_put_4__hSOSU(CategoryLoader__uget_logUtil(this), jgetf_FAILURE(CategoryLoader__uget_commonStrings(this)), this, jgetf_GET(CategoryLoader__uget_commonStrings(this)), l_e)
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
Function CategoryLoader__m_get_1__pO%(this%, p_document%)
    Local l_document%, l_categoryNode%, l_loadedCategoryInterface%, jt_0%, l_e%
    l_document = p_document
    Repeat
        l_categoryNode = DomSearchHelper__s_getNode_2__hSU(jgetf_NAME(CategoryData__s_getInstance_0()), jm_getChildNodes_0(l_document))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_loadedCategoryInterface = jm_getRootInstanceFromNode_1__hO(CategoryLoader__uget_categoryFactoryInterface(this), l_categoryNode)
        If (jexc <> 0) Then
            Exit
        EndIf
        Return jm_addProperties_2__hOU(this, l_loadedCategoryInterface, jm_getChildNodes_0(l_categoryNode))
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
            jm_put_4__hSOSU(CategoryLoader__uget_logUtil(this), jgetf_FAILURE(CategoryLoader__uget_commonStrings(this)), this, jgetf_GET(CategoryLoader__uget_commonStrings(this)), l_e)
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
Function CategoryLoader__m_getAll_1__pO%(this%, p_categoryInterface%)
    Local l_categoryInterface%, l_document%, jt_0%, l_e%
    l_categoryInterface = p_categoryInterface
    Repeat
        l_document = jm_getDoc_1__hO(this, l_categoryInterface)
        If (jexc <> 0) Then
            Exit
        EndIf
        Return jm_getAll_1__hO(this, l_document)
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
            jm_put_4__hSOSU(CategoryLoader__uget_logUtil(this), jgetf_FAILURE(CategoryLoader__uget_commonStrings(this)), this, jgetf_GET(CategoryLoader__uget_commonStrings(this)), l_e)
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
Function CategoryLoader__m_getAll_1__pO%(this%, p_document%)
    Local l_document%, l_categoryNode%, l_loadedCategoryInterface%, jt_0%, l_e%
    l_document = p_document
    Repeat
        l_categoryNode = DomSearchHelper__s_getNode_2__hSU(jgetf_NAME(CategoryData__s_getInstance_0()), jm_getChildNodes_0(l_document))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_loadedCategoryInterface = jm_getRootInstanceFromNode_1__hO(CategoryLoader__uget_categoryFactoryInterface(this), l_categoryNode)
        If (jexc <> 0) Then
            Exit
        EndIf
        Return jm_addProperties_2__hOU(this, l_loadedCategoryInterface, jm_getChildNodes_0(l_categoryNode))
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
            jm_put_4__hSOSU(CategoryLoader__uget_logUtil(this), jgetf_FAILURE(CategoryLoader__uget_commonStrings(this)), this, jgetf_GET(CategoryLoader__uget_commonStrings(this)), l_e)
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
Function CategoryLoader__m_getAll_2__pOO%(this%, p_parentCategoryInterface%, p_categoryNodeList%)
    Local l_parentCategoryInterface%, l_categoryNodeList%, l_index%, jfirst_N74337%, l_categoryNode%
    Local jt_0%, l_categoryInterface%, jt_1%, l_e%
    l_parentCategoryInterface = p_parentCategoryInterface
    l_categoryNodeList = p_categoryNodeList
    Repeat
        If (l_categoryNodeList <> 0) Then
            l_index = 0
            jfirst_N74337 = 1
            Repeat
                If (Not jfirst_N74337) Then
                    l_index = (l_index + 1)
                EndIf
                jfirst_N74337 = 0
                If (Not (l_index < jm_getLength_0(l_categoryNodeList))) Then
                    Exit
                EndIf
                l_categoryNode = jm_item_1__hI(l_categoryNodeList, l_index)
                If (jexc <> 0) Then
                    Exit
                EndIf
                jt_0 = (l_categoryNode <> 0)
                If jt_0 Then
                    jt_0 = (jm_compareTo_1__hS(jm_getNodeName_0(l_categoryNode), jgetf_NAME(CategoryData__s_getInstance_0())) = 0)
                EndIf
                If jt_0 Then
                    l_categoryInterface = jm_getInstance_3__hUOO(CategoryLoader__uget_categoryFactoryInterface(this), jm_getRoot_0(jm_getHierarchy_0(l_parentCategoryInterface)), l_parentCategoryInterface, l_categoryNode)
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                    jm_addChild_1__hO(l_parentCategoryInterface, l_categoryInterface)
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                EndIf
            Forever
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        Return l_parentCategoryInterface
        Exit
    Forever
    jt_1 = (jexc <> 0)
    If jt_1 Then
        jt_1 = (jr_catch(jcid_Exception))
    EndIf
    If jt_1 Then
        l_e = jexc
        jexc = 0
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLLOGGING(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_put_4__hSOSU(CategoryLoader__uget_logUtil(this), jgetf_FAILURE(CategoryLoader__uget_commonStrings(this)), this, jgetf_GET(CategoryLoader__uget_commonStrings(this)), l_e)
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
Function CategoryLoader__m_addProperties_2__pOO%(this%, p_loadedCategoryInterface%, p_categoryNodeList%)
    Local l_loadedCategoryInterface%, l_categoryNodeList%, l_index%, jfirst_N74993%, l_categoryNode%
    Local jt_0%, l_categoryPropertiesInterface%, jt_1%, l_e%
    l_loadedCategoryInterface = p_loadedCategoryInterface
    l_categoryNodeList = p_categoryNodeList
    Repeat
        If (l_categoryNodeList <> 0) Then
            l_index = 0
            jfirst_N74993 = 1
            Repeat
                If (Not jfirst_N74993) Then
                    l_index = (l_index + 1)
                EndIf
                jfirst_N74993 = 0
                If (Not (l_index < jm_getLength_0(l_categoryNodeList))) Then
                    Exit
                EndIf
                l_categoryNode = jm_item_1__hI(l_categoryNodeList, l_index)
                If (jexc <> 0) Then
                    Exit
                EndIf
                jt_0 = (l_categoryNode <> 0)
                If jt_0 Then
                    jt_0 = (jm_compareTo_1__hS(jm_getNodeName_0(l_categoryNode), jgetf_NAME(CategoryData__s_getInstance_0())) = 0)
                EndIf
                If jt_0 Then
                    l_categoryPropertiesInterface = CategoryProperties__new_1(l_categoryNode)
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                    jm_addChildProperty_1__hO(l_loadedCategoryInterface, l_categoryPropertiesInterface)
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                EndIf
            Forever
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        Return l_loadedCategoryInterface
        Exit
    Forever
    jt_1 = (jexc <> 0)
    If jt_1 Then
        jt_1 = (jr_catch(jcid_Exception))
    EndIf
    If jt_1 Then
        l_e = jexc
        jexc = 0
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLLOGGING(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_put_4__hSOSU(CategoryLoader__uget_logUtil(this), jgetf_FAILURE(CategoryLoader__uget_commonStrings(this)), this, jgetf_GET(CategoryLoader__uget_commonStrings(this)), l_e)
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
; jstr jls_590667bf7ae6c094 "Could Not Log Category"
; jstr jls_656adc2428ca83f7 "getDoc"
; jstr jls_c60f077046505eb9 "CategoryLoader(CategoryFactoryInterface categoryFactoryInterface)"
; jstr jls_c987395b9fbe7719 "Could Not Create Directory"
; jstr jls_e1212aac3fccbc0d "Null Category"

