; jpackage org.allbinary.logic.visual.theme
; jclass ThemeValidation extends Object implements ThemeInterface ValidationInterface DomNodeInterface CompositeTransformInfoInterface
; jfield ThemeValidation logUtil commonStrings transformInfoInterface styleValidationInterface themeName themePreviewImageName webAppAbPath categoryAbPath fileAbPath
Global ThemeValidation__sinit% = 0
Function ThemeValidation__clinit%()
    If (ThemeValidation__sinit <> 0) Then
        Return 0
    EndIf
    ThemeValidation__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function ThemeValidation__initFields%(this%)
    ThemeValidation__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ThemeValidation__uset_commonStrings(this, CommonStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ThemeValidation__init_3%(this%, p_transformInfoInterface%, p_cssStyleValidation%, p_categoryThemePath%)
    Local l_transformInfoInterface%, l_cssStyleValidation%, l_categoryThemePath%, l_pathData%
    Local l_pathUtil%
    l_transformInfoInterface = p_transformInfoInterface
    l_cssStyleValidation = p_cssStyleValidation
    l_categoryThemePath = p_categoryThemePath
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ThemeValidation__initFields(this)
    ThemeValidation__uset_transformInfoInterface(this, l_transformInfoInterface)
    l_pathData = AbPathData__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_pathUtil = PathUtil__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    ThemeValidation__uset_categoryAbPath(this, jm_removeNameFromPath_1__hS(l_pathUtil, l_categoryThemePath))
    If (jexc <> 0) Then
        Return 0
    EndIf
    ThemeValidation__uset_themeName(this, jm_getNameFromPath_1__hS(l_pathData, l_categoryThemePath))
    If (jexc <> 0) Then
        Return 0
    EndIf
    ThemeValidation__uset_styleValidationInterface(this, l_cssStyleValidation)
    jm_init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ThemeValidation__new_3%(p_transformInfoInterface%, p_cssStyleValidation%, p_categoryThemePath%)
    Local this%
    ThemeValidation__clinit()
    this = jnew(jcid_ThemeValidation, jsize_ThemeValidation)
    ThemeValidation__init_3(this, p_transformInfoInterface, p_cssStyleValidation, p_categoryThemePath)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ThemeValidation__init_2%(this%, p_transformInfoInterface%, p_hashMap%)
    Local l_transformInfoInterface%, l_hashMap%, l_categoryThemeAbPath%, l_pathData%, l_pathUtil%
    Local l_stringBuffer%
    l_transformInfoInterface = p_transformInfoInterface
    l_hashMap = p_hashMap
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ThemeValidation__initFields(this)
    ThemeValidation__uset_transformInfoInterface(this, l_transformInfoInterface)
    l_categoryThemeAbPath = AbPath__new_2(jm_get_1__hS(l_hashMap, jgetf_PATH(ThemeData__s_getInstance_0())), jgetf_EMPTY_STRING(StringUtil__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_pathData = AbPathData__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_pathUtil = PathUtil__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    ThemeValidation__uset_categoryAbPath(this, jm_removeNameFromPath_1__hS(l_pathUtil, jm_toString_0(l_categoryThemeAbPath)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    ThemeValidation__uset_themeName(this, jm_getNameFromPath_1__hS(l_pathData, jm_toString_0(l_categoryThemeAbPath)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_VIEW(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
        l_stringBuffer = StringMaker__new_0()
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_append_1__hS(l_stringBuffer, jr_str(jls_1f0d8dcf6cd018ed))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_append_1__hS(l_stringBuffer, jm_toString_0(l_categoryThemeAbPath))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_append_1__hS(l_stringBuffer, jr_str(jls_38b913f74273b258))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_append_1__hS(l_stringBuffer, jm_toString_0(ThemeValidation__uget_categoryAbPath(this)))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_append_1__hS(l_stringBuffer, jr_str(jls_a67bd0c684bd005f))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_append_1__hS(l_stringBuffer, ThemeValidation__uget_themeName(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_putF_3__hSOS(ThemeValidation__uget_logUtil(this), jr_str(jls_c63c455e2edb0715), this, jm_toString_0(l_stringBuffer))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    jm_init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ThemeValidation__new_2%(p_transformInfoInterface%, p_hashMap%)
    Local this%
    ThemeValidation__clinit()
    this = jnew(jcid_ThemeValidation, jsize_ThemeValidation)
    ThemeValidation__init_2(this, p_transformInfoInterface, p_hashMap)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ThemeValidation__init_b_2%(this%, p_storeThemeCategoryInterface%, p_node%)
    Local l_storeThemeCategoryInterface%, l_node%, l_themeNameNode%, l_valueNode%, l_previewImageNameNode%
    Local l_previewImageNameValueNode%
    l_storeThemeCategoryInterface = p_storeThemeCategoryInterface
    l_node = p_node
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ThemeValidation__initFields(this)
    ThemeValidation__uset_transformInfoInterface(this, jm_getTransformInfoInterface_0(l_storeThemeCategoryInterface))
    If (jexc <> 0) Then
        Return 0
    EndIf
    ThemeValidation__uset_categoryAbPath(this, jm_getPath_0(l_storeThemeCategoryInterface))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_themeNameNode = DomSearchHelper__s_getNode_2__hSU(jgetf_NAME(ThemeData__s_getInstance_0()), jm_getChildNodes_0(l_node))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_valueNode = DomSearchHelper__s_getNode_2__hSU(DomData__sget_VALUE(), jm_getChildNodes_0(l_themeNameNode))
    If (jexc <> 0) Then
        Return 0
    EndIf
    ThemeValidation__uset_themeName(this, DomNodeHelper__s_getTextNodeValue_1__hO(l_valueNode))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_previewImageNameNode = DomSearchHelper__s_getNode_2__hSU(jgetf_PREVIEW_IMAGE_NAME(ThemeData__s_getInstance_0()), jm_getChildNodes_0(l_node))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_previewImageNameValueNode = DomSearchHelper__s_getNode_2__hSU(DomData__sget_VALUE(), jm_getChildNodes_0(l_previewImageNameNode))
    If (jexc <> 0) Then
        Return 0
    EndIf
    ThemeValidation__uset_themePreviewImageName(this, DomNodeHelper__s_getTextNodeValue_1__hO(l_previewImageNameValueNode))
    If (jexc <> 0) Then
        Return 0
    EndIf
    ThemeValidation__uset_webAppAbPath(this, jm_getWebAppPath_0(l_storeThemeCategoryInterface))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_init_1__hO(this, l_storeThemeCategoryInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ThemeValidation__new_b_2%(p_storeThemeCategoryInterface%, p_node%)
    Local this%
    ThemeValidation__clinit()
    this = jnew(jcid_ThemeValidation, jsize_ThemeValidation)
    ThemeValidation__init_b_2(this, p_storeThemeCategoryInterface, p_node)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ThemeValidation__m_init_0%(this%)
    Local l_categoryFactoryInterface%, l_categoryLoaderInterface%, l_rootStoreThemeCategoryInterface%
    l_categoryFactoryInterface = StoreThemeCategoryFactory__new_1(jm_getTransformInfoInterface_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_categoryLoaderInterface = CategoryLoaderFactory__s_getInstance_1__hO(l_categoryFactoryInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_rootStoreThemeCategoryInterface = jm_getRootInstance_0(l_categoryFactoryInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_init_1__hO(this, l_rootStoreThemeCategoryInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ThemeValidation__m_init_1__pO%(this%, p_storeThemeCategoryInterface%)
    Local l_storeThemeCategoryInterface%
    l_storeThemeCategoryInterface = p_storeThemeCategoryInterface
    ThemeValidation__uset_fileAbPath(this, AbPath__new_2(jr_concat(jm_toString_0(jm_getRootFilePath_0(l_storeThemeCategoryInterface)), jm_toString_0(ThemeValidation__uget_categoryAbPath(this))), jgetf_EMPTY_STRING(StringUtil__s_getInstance_0())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    ThemeValidation__uset_webAppAbPath(this, jm_getWebAppPath_0(l_storeThemeCategoryInterface))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ThemeValidation__m_getTransformInfoInterface_0%(this%)
    Return ThemeValidation__uget_transformInfoInterface(this)
    Return 0
    Return 0
End Function
Function ThemeValidation__m_getName_0%(this%)
    Return ThemeValidation__uget_themeName(this)
    Return 0
    Return 0
End Function
Function ThemeValidation__m_getPreviewImageName_0%(this%)
    Return ThemeValidation__uget_themePreviewImageName(this)
    Return 0
    Return 0
End Function
Function ThemeValidation__m_getPreviewImagePath_0%(this%)
    Return jr_concat(jm_toString_0(ThemeValidation__uget_webAppAbPath(this)), jm_toString_0(ThemeValidation__uget_categoryAbPath(this)))
    Return 0
    Return 0
End Function
Function ThemeValidation__m_getPath_0%(this%)
    Return jm_toString_0(ThemeValidation__uget_categoryAbPath(this))
    Return 0
    Return 0
End Function
Function ThemeValidation__m_getCssStyleValidation_0%(this%)
    Local l_cssStyleFileAbPath%, l_cryptFileReader%, l_document%
    If (ThemeValidation__uget_styleValidationInterface(this) = 0) Then
        l_cssStyleFileAbPath = AbPath__new_2(jm_toString_0(ThemeValidation__uget_fileAbPath(this)), jr_concat(jr_concat(ThemeValidation__uget_themeName(this), jgetf_EXTENSION_SEP(AbPathData__s_getInstance_0())), jgetf_UNCRYPTED_EXTENSION(CategoryData__s_getInstance_0())))
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_cryptFileReader = CryptFileReader__new_2(jgetf_UNCRYPTED_EXTENSION(CategoryData__s_getInstance_0()), jgetf_ENCRYPTED_EXTENSION(CategoryData__s_getInstance_0()))
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_document = DomDocumentHelper__s_create_1__hU(jm_get_1__hO(l_cryptFileReader, l_cssStyleFileAbPath))
        If (jexc <> 0) Then
            Return 0
        EndIf
        ThemeValidation__uset_styleValidationInterface(this, CssStyleValidation__new_1(l_document))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return ThemeValidation__uget_styleValidationInterface(this)
    Return 0
    Return 0
End Function
Function ThemeValidation__m_isValid_0%(this%)
    Local l_isValid%, jt_0%, l_e%
    Repeat
        l_isValid = 1
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_VIEW(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_putF_3__hSOS(ThemeValidation__uget_logUtil(this), jgetf_START(ThemeValidation__uget_commonStrings(this)), this, jgetf_IS_VALID(ThemeValidation__uget_commonStrings(this)))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        If (jm_isValidRequired_3__hSII(StringValidationUtil__s_getInstance_0(), jm_toString_0(ThemeValidation__uget_categoryAbPath(this)), AbSqlData__sget_MINSTRING(), AbSqlData__sget_MAXSTRING()) = 0) Then
            l_isValid = 0
        EndIf
        If (jm_isValidRequired_3__hSII(StringValidationUtil__s_getInstance_0(), ThemeValidation__uget_themeName(this), AbSqlData__sget_MINSTRING(), AbSqlData__sget_MAXSTRING()) = 0) Then
            l_isValid = 0
        EndIf
        If (jm_booleanValue_0(jm_isValid_0(jm_getCssStyleValidation_0(this))) = 0) Then
            l_isValid = 0
        EndIf
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_VIEW(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_putF_3__hSOS(ThemeValidation__uget_logUtil(this), jr_concat(jr_str(jls_aa3129515d500b83), jr_strOf(l_isValid)), this, jgetf_IS_VALID(ThemeValidation__uget_commonStrings(this)))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        Return l_isValid
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLTAGSERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_put_4__hSOSU(ThemeValidation__uget_logUtil(this), jr_str(jls_cf4fe4ac1f89af91), this, jgetf_IS_VALID(ThemeValidation__uget_commonStrings(this)), l_e)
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
Function ThemeValidation__m_validationInfo_0%(this%)
    Local l_stringBuffer%, jt_0%, l_e%
    Repeat
        l_stringBuffer = StringMaker__new_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_append_1__hS(l_stringBuffer, jr_str(jls_5e4a8c4ce7ac5b60))
        If (jexc <> 0) Then
            Exit
        EndIf
        Return jm_toString_0(l_stringBuffer)
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_VIEWERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_put_4__hSOSU(ThemeValidation__uget_logUtil(this), jr_str(jls_9ecf65e27f9ebd5e), this, jr_str(jls_214e90bdefb51a26), l_e)
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        Return jr_str(jls_ecb5124b1671ae89)
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ThemeValidation__m_toValidationInfoDoc_0%(this%)
    Return 0
    Return 0
    Return 0
End Function
Function ThemeValidation__m_toValidationInfoNode_1__pO%(this%, p_document%)
    Local l_document%
    l_document = p_document
    Return 0
    Return 0
    Return 0
End Function
Function ThemeValidation__m_getKey_0%(this%)
    Return jm_getName_0(this)
    Return 0
    Return 0
End Function
Function ThemeValidation__m_toVector_0%(this%)
    Local l_vector%
    l_vector = BasicArrayListD__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hS(l_vector, jm_getName_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hO(l_vector, jm_getPath_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hO(l_vector, jm_getPreviewImageName_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hO(l_vector, jm_getPreviewImagePath_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_vector
    Return 0
    Return 0
End Function
Function ThemeValidation__m_toHashMap_0%(this%)
    Local l_themeData%, l_hashMap%
    l_themeData = ThemeData__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_hashMap = jm_createHashMap_0(StdUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_hashMap, jgetf_NAME(l_themeData), jm_getName_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSO(l_hashMap, jgetf_PATH(l_themeData), jm_getPath_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSO(l_hashMap, jgetf_PREVIEW_IMAGE_NAME(l_themeData), jm_getPreviewImageName_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSO(l_hashMap, jgetf_PREVIEW_IMAGE_PATH(l_themeData), jm_getPreviewImagePath_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_hashMap
    Return 0
    Return 0
End Function
Function ThemeValidation__m_toXmlNode_1__pO%(this%, p_document%)
    Local l_document%, l_node%, l_domNodeInterface%
    l_document = p_document
    l_node = ModDomHelper__s_createNameValueNodes_3__hOSO(l_document, jgetf_NAME(ThemeData__s_getInstance_0()), jm_toHashMap_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_domNodeInterface = jm_getCssStyleValidation_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendChild_1__hU(l_node, jm_toXmlNode_1__hO(l_domNodeInterface, l_document))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_node
    Return 0
    Return 0
End Function
; jstr jls_1f0d8dcf6cd018ed "CategoryThemePath: "
; jstr jls_214e90bdefb51a26 "validationInfo()"
; jstr jls_38b913f74273b258 " & CategoryPath: "
; jstr jls_5e4a8c4ce7ac5b60 "Theme Validation Error"
; jstr jls_9ecf65e27f9ebd5e "Failed to generate validation error info"
; jstr jls_a67bd0c684bd005f " & ThemeName: "
; jstr jls_aa3129515d500b83 "End: "
; jstr jls_c63c455e2edb0715 "Http Request Constructor"
; jstr jls_cf4fe4ac1f89af91 "Failed to validate form"
; jstr jls_ecb5124b1671ae89 "Error Validating Form"

