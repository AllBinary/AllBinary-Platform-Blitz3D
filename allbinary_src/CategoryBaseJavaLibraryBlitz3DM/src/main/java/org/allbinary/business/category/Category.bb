; jpackage org.allbinary.business.category
; jclass Category extends Object implements CategoryInterface
; jfield Category logUtil commonStrings categoryHierarchyInterface categoryPropertiesInterface childCategoryVector typeVector PROPERTIES CATEGORY
Global Category__sinit% = 0
Global Category__sv_NOT_ROOT% = 0
Function Category__sget_NOT_ROOT%()
    Category__clinit()
    Return Category__sv_NOT_ROOT
    Return 0
End Function
Function Category__sset_NOT_ROOT%(v%)
    Category__clinit()
    Category__sv_NOT_ROOT = v
    Return v
    Return 0
End Function
Function Category__clinit%()
    If (Category__sinit <> 0) Then
        Return 0
    EndIf
    Category__sinit = 1
    Object__clinit()
    Category__sv_NOT_ROOT = jr_str(jls_3467bf06e6853cce)
    Return 0
    Return 0
End Function
Function Category__initFields%(this%)
    Category__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Category__uset_commonStrings(this, CommonStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Category__uset_childCategoryVector(this, BasicArrayListD__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Category__uset_typeVector(this, BasicArrayListD__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Category__uset_PROPERTIES(this, Integer__new_1(1))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Category__uset_CATEGORY(this, Integer__new_1(0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function Category__init_1%(this%, p_categoryPropertiesFactoryInterface%)
    Local l_categoryPropertiesFactoryInterface%
    l_categoryPropertiesFactoryInterface = p_categoryPropertiesFactoryInterface
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Category__initFields(this)
    If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_CATEGORY(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
        jm_putF_3__hSOS(Category__uget_logUtil(this), jgetf_CONSTRUCTOR(Category__uget_commonStrings(this)), this, jr_str(jls_b1eecf059f728c39))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Category__uset_categoryPropertiesInterface(this, jm_getInstance_0(l_categoryPropertiesFactoryInterface))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Category__uset_categoryHierarchyInterface(this, CategoryHierarchy__new_2(this, this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_log_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function Category__new_1%(p_categoryPropertiesFactoryInterface%)
    Local this%
    Category__clinit()
    this = jnew(jcid_Category, jsize_Category)
    Category__init_1(this, p_categoryPropertiesFactoryInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function Category__init_2%(this%, p_categoryPropertiesFactoryInterface%, p_level%)
    Local l_categoryPropertiesFactoryInterface%, l_level%
    l_categoryPropertiesFactoryInterface = p_categoryPropertiesFactoryInterface
    l_level = p_level
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Category__initFields(this)
    Category__uset_categoryPropertiesInterface(this, jm_getInstance_0(l_categoryPropertiesFactoryInterface))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Category__uset_categoryHierarchyInterface(this, CategoryHierarchy__new_3(this, this, l_level))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_log_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function Category__new_2%(p_categoryPropertiesFactoryInterface%, p_level%)
    Local this%
    Category__clinit()
    this = jnew(jcid_Category, jsize_Category)
    Category__init_2(this, p_categoryPropertiesFactoryInterface, p_level)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function Category__init_3%(this%, p_rootCategoryInterface%, p_parentCategoryInterface%, p_categoryPropertiesFactoryInterface%)
    Local l_rootCategoryInterface%, l_parentCategoryInterface%, l_categoryPropertiesFactoryInterface%
    l_rootCategoryInterface = p_rootCategoryInterface
    l_parentCategoryInterface = p_parentCategoryInterface
    l_categoryPropertiesFactoryInterface = p_categoryPropertiesFactoryInterface
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Category__initFields(this)
    Category__uset_categoryPropertiesInterface(this, jm_getInstance_0(l_categoryPropertiesFactoryInterface))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Category__uset_categoryHierarchyInterface(this, CategoryHierarchy__new_2(l_rootCategoryInterface, l_parentCategoryInterface))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_log_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function Category__new_3%(p_rootCategoryInterface%, p_parentCategoryInterface%, p_categoryPropertiesFactoryInterface%)
    Local this%
    Category__clinit()
    this = jnew(jcid_Category, jsize_Category)
    Category__init_3(this, p_rootCategoryInterface, p_parentCategoryInterface, p_categoryPropertiesFactoryInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function Category__m_getKey_0%(this%)
    Return jm_getKey_0(Category__uget_categoryPropertiesInterface(this))
    Return 0
    Return 0
End Function
Function Category__m_getRootFilePath_0%(this%)
    Local l_rootAbPath%, l_categoryInterface%, l_rootCategoryPropertiesInterface%
    l_rootAbPath = AbPath__new_2(Category__uget_NOT_ROOT(this), jgetf_EMPTY_STRING(StringUtil__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_categoryInterface = jm_getRoot_0(Category__uget_categoryHierarchyInterface(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_isRoot_0(jm_getProperties_0(l_categoryInterface)) <> 0) Then
        l_rootCategoryPropertiesInterface = jm_getProperties_0(l_categoryInterface)
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_rootAbPath = jm_getRootFilePath_0(l_rootCategoryPropertiesInterface)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return l_rootAbPath
    Return 0
    Return 0
End Function
Function Category__m_getFilePath_0%(this%)
    Return AbPath__new_2(jr_concat(jm_toString_0(jm_getRootFilePath_0(this)), jm_toString_0(jm_getPath_1__hO(jm_getProperties_0(this), jm_getHierarchy_0(this)))), jm_getFileName_0(jm_getProperties_0(this)))
    Return 0
    Return 0
End Function
Function Category__m_getWebAppPath_0%(this%)
    Local l_categoryInterface%
    l_categoryInterface = jm_getRoot_0(Category__uget_categoryHierarchyInterface(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return jm_getWebAppPath_0(jm_getProperties_0(l_categoryInterface))
    Return 0
    Return 0
End Function
Function Category__m_getPath_0%(this%)
    Return jm_getPath_1__hO(Category__uget_categoryPropertiesInterface(this), Category__uget_categoryHierarchyInterface(this))
    Return 0
    Return 0
End Function
Function Category__m_addChildProperty_1__pO%(this%, p_categoryPropertiesInterface%)
    Local l_categoryPropertiesInterface%
    l_categoryPropertiesInterface = p_categoryPropertiesInterface
    jm_add_1__hO(Category__uget_typeVector(this), Category__uget_PROPERTIES(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return jm_add_1__hO(Category__uget_childCategoryVector(this), l_categoryPropertiesInterface)
    Return 0
    Return 0
End Function
Function Category__m_addChild_1__pO%(this%, p_categoryInterface%)
    Local l_categoryInterface%, l_childCategoryHierarchyInterface%
    l_categoryInterface = p_categoryInterface
    jm_removeDuplicateChild_1__hO(this, l_categoryInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_CATEGORY(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
        jm_putF_3__hSOS(Category__uget_logUtil(this), jr_str(jls_732f3800bc45eddf), this, jr_str(jls_f5831b7c0ce9bf01))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    l_childCategoryHierarchyInterface = jm_getHierarchy_0(l_categoryInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setParent_1__hO(l_childCategoryHierarchyInterface, this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setRoot_1__hU(l_childCategoryHierarchyInterface, jm_getRoot_0(jm_getHierarchy_0(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setHierarchy_1__hO(l_categoryInterface, l_childCategoryHierarchyInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hO(Category__uget_typeVector(this), Category__uget_CATEGORY(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return jm_add_1__hO(Category__uget_childCategoryVector(this), l_categoryInterface)
    Return 0
    Return 0
End Function
Function Category__m_getChildNodes_0%(this%)
    Return Category__uget_childCategoryVector(this)
    Return 0
    Return 0
End Function
Function Category__m_removeChild_1__pO%(this%, p_categoryInterface%)
    Local l_categoryInterface%, l_removalVector%, l_bool_return%, l_size%, l_index%, jfirst_N73825%
    Local l_anyType%, l_currentCategoryInterface%
    l_categoryInterface = p_categoryInterface
    l_removalVector = BasicArrayListD__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_bool_return = 0
    l_size = jm_size_0(Category__uget_childCategoryVector(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = 0
    jfirst_N73825 = 1
    Repeat
        If (Not jfirst_N73825) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N73825 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        If (Category__uget_CATEGORY(this) = jm_get_1__hI(Category__uget_typeVector(this), l_index)) Then
            l_anyType = jm_get_1__hI(Category__uget_childCategoryVector(this), l_index)
            If (jexc <> 0) Then
                Exit
            EndIf
            l_currentCategoryInterface = l_anyType
            If (jm_compareTo_1__hS(jm_getValue_0(jm_getProperties_0(l_currentCategoryInterface)), jm_getValue_0(jm_getProperties_0(l_categoryInterface))) = 0) Then
                jm_add_1__hO(l_removalVector, l_currentCategoryInterface)
                If (jexc <> 0) Then
                    Exit
                EndIf
                l_bool_return = 1
            EndIf
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_removal_1__hO(this, l_removalVector)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_bool_return
    Return 0
    Return 0
End Function
Function Category__m_removal_1__pO%(this%, p_removalVector%)
    Local l_removalVector%, l_removalSize%, l_index%, jfirst_N74329%, l_anyType%, l_objectIndex%
    l_removalVector = p_removalVector
    l_removalSize = jm_size_0(l_removalVector)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = 0
    jfirst_N74329 = 1
    Repeat
        If (Not jfirst_N74329) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N74329 = 0
        If (Not (l_index < l_removalSize)) Then
            Exit
        EndIf
        l_anyType = jm_get_1__hI(l_removalVector, l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_objectIndex = jm_indexOf_1__hO(Category__uget_childCategoryVector(this), l_anyType)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_removeAt_1(Category__uget_typeVector(this), l_objectIndex)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_removeAt_1(Category__uget_childCategoryVector(this), l_objectIndex)
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function Category__m_removeDuplicateChild_1__pO%(this%, p_categoryInterface%)
    Local l_categoryInterface%, l_removalVector%, l_bool_return%, l_size%, l_index%, jfirst_N74749%
    Local l_anyType%, l_categoryPropertiesInterface%, l_existingCategoryInterface%
    l_categoryInterface = p_categoryInterface
    l_removalVector = BasicArrayListD__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_bool_return = 0
    l_size = jm_size_0(Category__uget_childCategoryVector(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = 0
    jfirst_N74749 = 1
    Repeat
        If (Not jfirst_N74749) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N74749 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        l_anyType = jm_get_1__hI(Category__uget_childCategoryVector(this), l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (Category__uget_PROPERTIES(this) = jm_get_1__hI(Category__uget_typeVector(this), l_index)) Then
            l_categoryPropertiesInterface = l_anyType
            If (jm_compareTo_1__hS(jm_getValue_0(jm_getProperties_0(l_categoryInterface)), jm_getValue_0(l_categoryPropertiesInterface)) = 0) Then
                jm_add_1__hO(l_removalVector, l_categoryPropertiesInterface)
                If (jexc <> 0) Then
                    Exit
                EndIf
                l_bool_return = 1
                Exit
            EndIf
        ElseIf (Category__uget_CATEGORY(this) = jm_get_1__hI(Category__uget_typeVector(this), l_index)) Then
            l_existingCategoryInterface = l_anyType
            l_categoryPropertiesInterface = jm_getProperties_0(l_existingCategoryInterface)
            If (jexc <> 0) Then
                Exit
            EndIf
            If (jm_compareTo_1__hS(jm_getValue_0(jm_getProperties_0(l_categoryInterface)), jm_getValue_0(l_categoryPropertiesInterface)) = 0) Then
                jm_add_1__hO(l_removalVector, l_existingCategoryInterface)
                If (jexc <> 0) Then
                    Exit
                EndIf
                l_bool_return = 1
                Exit
            EndIf
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_removal_1__hO(this, l_removalVector)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_bool_return
    Return 0
    Return 0
End Function
Function Category__m_isLeaf_0%(this%)
    If (Category__uget_childCategoryVector(this) = 0) Then
        jthrow(Exception__new_1(jr_str(jls_77bcc37c90f5d631)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    If (jm_size_0(Category__uget_childCategoryVector(this)) = 0) Then
        Return 1
    Else
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function Category__m_getProperties_0%(this%)
    Return Category__uget_categoryPropertiesInterface(this)
    Return 0
    Return 0
End Function
Function Category__m_setProperties_1__pO%(this%, p_categoryPropertiesInterface%)
    Local l_categoryPropertiesInterface%
    l_categoryPropertiesInterface = p_categoryPropertiesInterface
    Category__uset_categoryPropertiesInterface(this, l_categoryPropertiesInterface)
    Return 0
    Return 0
End Function
Function Category__m_getHierarchy_0%(this%)
    Return Category__uget_categoryHierarchyInterface(this)
    Return 0
    Return 0
End Function
Function Category__m_setHierarchy_1__pO%(this%, p_categoryHierarchyInterface%)
    Local l_categoryHierarchyInterface%
    l_categoryHierarchyInterface = p_categoryHierarchyInterface
    Category__uset_categoryHierarchyInterface(this, l_categoryHierarchyInterface)
    Return 0
    Return 0
End Function
Function Category__m_isValid_0%(this%)
    Local l_size%, l_index%, jfirst_N75971%, l_anyType%, l_categoryPropertiesInterface%, l_categoryInterface%
    If (jm_booleanValue_0(jm_isValid_0(Category__uget_categoryPropertiesInterface(this))) = 0) Then
        Return 0
    EndIf
    l_size = jm_size_0(Category__uget_childCategoryVector(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = 0
    jfirst_N75971 = 1
    Repeat
        If (Not jfirst_N75971) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N75971 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        l_anyType = jm_get_1__hI(Category__uget_childCategoryVector(this), l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (Category__uget_PROPERTIES(this) = jm_get_1__hI(Category__uget_typeVector(this), l_index)) Then
            l_categoryPropertiesInterface = l_anyType
            If (jm_booleanValue_0(jm_isValid_0(l_categoryPropertiesInterface)) = 0) Then
                Return 0
            EndIf
        ElseIf (Category__uget_CATEGORY(this) = jm_get_1__hI(Category__uget_typeVector(this), l_index)) Then
            l_categoryInterface = l_anyType
            If (jm_booleanValue_0(jm_isValid_0(l_categoryInterface)) = 0) Then
                Return 0
            EndIf
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 1
    Return 0
    Return 0
End Function
Function Category__m_toValidationInfoDoc_0%(this%)
    Return 0
    Return 0
    Return 0
End Function
Function Category__m_toValidationInfoNode_1__pO%(this%, p_document%)
    Local l_document%
    l_document = p_document
    Return 0
    Return 0
    Return 0
End Function
Function Category__m_validationInfo_0%(this%)
    Return 0
    Return 0
    Return 0
End Function
Function Category__m_toHashMap_0%(this%)
    Local l_categoryHashMap%
    l_categoryHashMap = jm_toHashMap_0(Category__uget_categoryPropertiesInterface(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_categoryHashMap
    Return 0
    Return 0
End Function
Function Category__m_toVector_0%(this%)
    Local l_categoryVector%
    l_categoryVector = jm_toVector_0(Category__uget_categoryPropertiesInterface(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hO(l_categoryVector, Category__uget_childCategoryVector(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_categoryVector
    Return 0
    Return 0
End Function
Function Category__m_log_0%(this%)
    Local l_stringBuffer%
    If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_CATEGORY(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
        l_stringBuffer = StringMaker__new_0()
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_append_1__hS(l_stringBuffer, jr_str(jls_3fea9a60e15ffc61))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_append_1__hS(l_stringBuffer, jm_getValue_0(Category__uget_categoryPropertiesInterface(this)))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_append_1__hS(l_stringBuffer, jr_str(jls_309c47aedc9ec305))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_append_1__hS(l_stringBuffer, jm_toString_0(jm_getPath_0(this)))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_append_1__hS(l_stringBuffer, jr_str(jls_a958c0908e81f22f))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_append_1__hS(l_stringBuffer, jm_toString_0(jm_getFilePath_0(this)))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_putF_3__hSOS(Category__uget_logUtil(this), jm_toString_0(l_stringBuffer), this, jr_str(jls_459bf68e4b8292a4))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_309c47aedc9ec305 "~000APath = "
; jstr jls_3467bf06e6853cce "This is not the root so it has no file path."
; jstr jls_3fea9a60e15ffc61 "Category Name: "
; jstr jls_459bf68e4b8292a4 "log()"
; jstr jls_732f3800bc45eddf "adding"
; jstr jls_77bcc37c90f5d631 "Category Error"
; jstr jls_a958c0908e81f22f "~000AFile Path: "
; jstr jls_b1eecf059f728c39 "Category(CategoryPropertiesFactoryInterface)"
; jstr jls_f5831b7c0ce9bf01 "addChild"

