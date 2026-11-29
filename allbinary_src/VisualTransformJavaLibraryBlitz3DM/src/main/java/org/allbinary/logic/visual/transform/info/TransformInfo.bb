; jpackage org.allbinary.logic.visual.transform.info
; jclass TransformInfo extends Object implements TransformInfoInterface
; jfield TransformInfo logUtil commonStrings abeClientInformation isChild name storeName objectFileName anyType objectConfigFileName objectConfigInterface template templateFileName dataFileName data
Global TransformInfo__sinit% = 0
Function TransformInfo__clinit%()
    If (TransformInfo__sinit <> 0) Then
        Return 0
    EndIf
    TransformInfo__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function TransformInfo__initFields%(this%)
    TransformInfo__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    TransformInfo__uset_commonStrings(this, CommonStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    TransformInfo__uset_abeClientInformation(this, ServiceClientInformationInterfaceFactory__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    TransformInfo__uset_isChild(this, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    TransformInfo__uset_data(this, jgetf_EMPTY_STRING(StringUtil__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function TransformInfo__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    TransformInfo__initFields(this)
    Return 0
    Return 0
End Function
Function TransformInfo__new_0%()
    Local this%
    TransformInfo__clinit()
    this = jnew(jcid_TransformInfo, jsize_TransformInfo)
    TransformInfo__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function TransformInfo__init_1%(this%, p_name%)
    Local l_name%
    l_name = p_name
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    TransformInfo__initFields(this)
    jm_setName_1__hS(this, l_name)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function TransformInfo__new_1%(p_name%)
    Local this%
    TransformInfo__clinit()
    this = jnew(jcid_TransformInfo, jsize_TransformInfo)
    TransformInfo__init_1(this, p_name)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function TransformInfo__init_5%(this%, p_name%, p_objectFileName%, p_objectConfigFileName%, p_templateFileName%, p_dataFileName%)
    Local l_name%, l_objectFileName%, l_objectConfigFileName%, l_templateFileName%, l_dataFileName%
    l_name = p_name
    l_objectFileName = p_objectFileName
    l_objectConfigFileName = p_objectConfigFileName
    l_templateFileName = p_templateFileName
    l_dataFileName = p_dataFileName
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    TransformInfo__initFields(this)
    jm_setName_1__hS(this, l_name)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setObjectFile_1__hS(this, l_objectFileName)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setObjectConfigFile_1__hS(this, l_objectConfigFileName)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setTemplateFile_1__hS(this, l_templateFileName)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setDataFile_1__hS(this, l_dataFileName)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function TransformInfo__new_5%(p_name%, p_objectFileName%, p_objectConfigFileName%, p_templateFileName%, p_dataFileName%)
    Local this%
    TransformInfo__clinit()
    this = jnew(jcid_TransformInfo, jsize_TransformInfo)
    TransformInfo__init_5(this, p_name, p_objectFileName, p_objectConfigFileName, p_templateFileName, p_dataFileName)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function TransformInfo__m_override_1__pO%(this%, p_hashMap%)
    Local l_hashMap%, l_transformInfoData%, l_stringValidationUtil%, l_aName%, l_stringBuffer%
    Local l_aStoreName%, l_aObjectFileName%, l_fileAbPath%, l_aObject%, l_fileDataString%, l_objectConfigFileName%
    Local l_type%, l_aTemplateFileName%, l_aTemplate%, l_aDataFileName%, l_aData%
    l_hashMap = p_hashMap
    l_transformInfoData = TransformInfoData__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_stringValidationUtil = StringValidationUtil__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_aName = jm_get_1__hS(l_hashMap, jgetf_NAME(l_transformInfoData))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_isEmpty_1__hS(l_stringValidationUtil, l_aName) = 0) Then
        TransformInfo__uset_name(this, l_aName)
    EndIf
    If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_VIEW(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
        l_stringBuffer = StringMaker__new_0()
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_append_1__hS(l_stringBuffer, jr_str(jls_8cb6262e21a8883f))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_append_1__hS(l_stringBuffer, jm_getName_0(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_append_1__hS(l_stringBuffer, jr_str(jls_dfcad9e36cfc6bbb))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_append_1__hS(l_stringBuffer, jm_toString_0(l_hashMap))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_putF_3__hSOS(TransformInfo__uget_logUtil(this), jm_toString_0(l_stringBuffer), this, jr_str(jls_dab1d27ea51b2a16))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    l_aStoreName = jm_get_1__hS(l_hashMap, jgetf_NAME(StoreFrontData__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_isEmpty_1__hS(l_stringValidationUtil, l_aStoreName) = 0) Then
        TransformInfo__uset_storeName(this, l_aStoreName)
    EndIf
    l_aObjectFileName = jm_get_1__hS(l_hashMap, jgetf_OBJECTFILENAME(l_transformInfoData))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_isEmpty_1__hS(l_stringValidationUtil, l_aObjectFileName) = 0) Then
        TransformInfo__uset_objectFileName(this, l_aObjectFileName)
    EndIf
    l_stringBuffer = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, URLGLOBALS__s_getMainPath_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_XSLPATH(FREEBLISKET_PATH_GLOBALS__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, TransformInfo__uget_storeName(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_SEPARATOR(AbPathData__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_fileAbPath = AbPath__new_2(jm_toString_0(l_stringBuffer), jgetf_EMPTY_STRING(StringUtil__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_aObject = jm_get_1__hS(l_hashMap, jgetf_OBJECT(l_transformInfoData))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_isEmpty_1__hS(l_stringValidationUtil, l_aObject) = 0) Then
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_VIEW(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_putF_3__hSOS(TransformInfo__uget_logUtil(this), jr_concat(jr_str(jls_25e22eae857141b8), jm_getName_0(this)), this, jr_str(jls_dab1d27ea51b2a16))
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        l_fileDataString = jm_get_1__hO(CryptFileReader__new_2(jgetf_UNCRYPTED_EXTENSION(TransformInfoObjectData__s_getInstance_0()), jgetf_ENCRYPTED_EXTENSION(TransformInfoObjectData__s_getInstance_0())), AbPath__new_2(jm_toString_0(l_fileAbPath), l_aObject))
        If (jexc <> 0) Then
            Return 0
        EndIf
        If (l_fileDataString <> 0) Then
            TransformInfo__uset_anyType(this, l_fileDataString)
        EndIf
    EndIf
    If (jm_isEmpty_1__hO(l_stringValidationUtil, jm_get_1__hS(l_hashMap, jgetf_OBJECTCONFIG(l_transformInfoData))) = 0) Then
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_VIEW(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_putF_3__hSOS(TransformInfo__uget_logUtil(this), jr_concat(jr_str(jls_92e96bab4b00596d), jm_getName_0(this)), this, jr_str(jls_dab1d27ea51b2a16))
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        jm_setObjectConfig_1__hO(this, jm_get_1__hS(l_hashMap, jgetf_OBJECTCONFIG(l_transformInfoData)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    l_objectConfigFileName = jm_get_1__hS(l_hashMap, jgetf_OBJECTCONFIGFILENAME(l_transformInfoData))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_isEmpty_1__hS(l_stringValidationUtil, l_objectConfigFileName) = 0) Then
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_VIEW(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_putF_3__hSOS(TransformInfo__uget_logUtil(this), jr_concat(jr_str(jls_c5fc3be8bd9f3b62), jm_getName_0(this)), this, jr_str(jls_dab1d27ea51b2a16))
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        jm_setObjectConfigFile_1__hS(this, l_objectConfigFileName)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    l_type = jm_get_1__hS(l_hashMap, jgetf_NAME(OutputTypeData__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_isEmpty_1__hS(l_stringValidationUtil, l_type) = 0) Then
        If (jm_getObjectConfigInterface_0(this) = 0) Then
            jm_setObjectConfigInterface_1__hO(this, TransformInfoObjectConfig__new_1(this))
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        jm_setOutputTypeName_1__hS(jm_getObjectConfigInterface_0(this), l_type)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    l_aTemplateFileName = jm_get_1__hS(l_hashMap, jgetf_TEMPLATEFILENAME(l_transformInfoData))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_isEmpty_1__hS(l_stringValidationUtil, l_aTemplateFileName) = 0) Then
        TransformInfo__uset_templateFileName(this, l_aTemplateFileName)
    EndIf
    l_aTemplate = jm_get_1__hS(l_hashMap, jgetf_TEMPLATE(l_transformInfoData))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_isEmpty_1__hS(l_stringValidationUtil, l_aTemplate) = 0) Then
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_VIEW(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_putF_3__hSOS(TransformInfo__uget_logUtil(this), jr_concat(jr_str(jls_7ab673bb4feb2017), jm_getName_0(this)), this, jr_str(jls_dab1d27ea51b2a16))
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        l_fileDataString = jm_get_1__hO(CryptFileReader__new_2(jgetf_UNCRYPTED_EXTENSION(TransformInfoTemplateData__s_getInstance_0()), jgetf_ENCRYPTED_EXTENSION(TransformInfoTemplateData__s_getInstance_0())), AbPath__new_2(jm_toString_0(l_fileAbPath), l_aTemplate))
        If (jexc <> 0) Then
            Return 0
        EndIf
        If (jm_isEmpty_1__hS(l_stringValidationUtil, l_fileDataString) = 0) Then
            TransformInfo__uset_template(this, l_fileDataString)
        EndIf
    EndIf
    l_aDataFileName = jm_get_1__hS(l_hashMap, jgetf_DATAFILENAME(l_transformInfoData))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_isEmpty_1__hS(l_stringValidationUtil, l_aDataFileName) = 0) Then
        TransformInfo__uset_dataFileName(this, l_aDataFileName)
    EndIf
    l_aData = jm_get_1__hS(l_hashMap, jgetf_DATA(l_transformInfoData))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_isEmpty_1__hS(l_stringValidationUtil, l_aData) = 0) Then
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_VIEW(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_putF_3__hSOS(TransformInfo__uget_logUtil(this), jr_concat(jr_str(jls_4e3fe5e167859e36), jm_getName_0(this)), this, jr_str(jls_dab1d27ea51b2a16))
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        l_fileDataString = jm_get_1__hO(CryptFileReader__new_2(jgetf_UNCRYPTED_EXTENSION(TransformInfoDataData__s_getInstance_0()), jgetf_ENCRYPTED_EXTENSION(TransformInfoDataData__s_getInstance_0())), AbPath__new_2(jm_toString_0(l_fileAbPath), l_aData))
        If (jexc <> 0) Then
            Return 0
        EndIf
        If (jm_isEmpty_1__hS(l_stringValidationUtil, l_fileDataString) = 0) Then
            TransformInfo__uset_data(this, l_fileDataString)
        EndIf
    EndIf
    If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_VIEW(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
        l_stringBuffer = StringMaker__new_0()
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_append_1__hS(l_stringBuffer, jr_str(jls_ade219425cdcce27))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_append_1__hS(l_stringBuffer, l_aName)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_append_1__hS(l_stringBuffer, jr_str(jls_a9c44d3f9fb92f60))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_append_1__hS(l_stringBuffer, l_aObject)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_append_1__hS(l_stringBuffer, jr_str(jls_7803c6a95f7c675d))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_append_1__hS(l_stringBuffer, jm_toString_0(jm_getObjectConfigFilePath_0(this)))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_append_1__hS(l_stringBuffer, jr_str(jls_69ab3e3b10ba61a5))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_append_1__hS(l_stringBuffer, l_aTemplate)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_append_1__hS(l_stringBuffer, jr_str(jls_4a5cef83f04fb954))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_append_1__hS(l_stringBuffer, l_aData)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_append_1__hS(l_stringBuffer, jr_str(jls_fdfeaabec3af5bfc))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_append_1__hS(l_stringBuffer, l_aStoreName)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_append_1__hS(l_stringBuffer, jr_str(jls_f4dcfe7f6674cd3c))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_append_1(l_stringBuffer, jr_strOf(jm_getObjectFile_0(this)))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_append_1__hS(l_stringBuffer, jr_str(jls_22451e96619cbc9f))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_putF_3__hSOS(TransformInfo__uget_logUtil(this), jm_toString_0(l_stringBuffer), this, jr_str(jls_9b4e0fe1ee5c1bbb))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_TAGHELPERFACTORY(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
        jm_putF_3__hOOS(TransformInfo__uget_logUtil(this), jm_log_0(this), this, jr_str(jls_e3b3f56615d1e5f2))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function TransformInfo__m_log_0%(this%)
    Local l_stringBuffer%
    l_stringBuffer = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_ade219425cdcce27))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, TransformInfo__uget_name(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_b4d4aaea913c4c79))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, TransformInfo__uget_objectFileName(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_de7df153e2a6e3f8))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1(l_stringBuffer, jr_strOf(jm_getObjectConfigFile_0(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_bdd58a06b6464397))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, TransformInfo__uget_templateFileName(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_30d21807fde78d03))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, TransformInfo__uget_dataFileName(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_fdfeaabec3af5bfc))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, TransformInfo__uget_storeName(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_NEW_LINE(CommonSeps__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1(l_stringBuffer, jr_strOf(jm_getObjectFile_0(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_22451e96619cbc9f))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_9b4e0fe1ee5c1bbb))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return jm_toString_0(l_stringBuffer)
    Return 0
    Return 0
End Function
Function TransformInfo__m_setName_1__pS%(this%, p_value%)
    Local l_value%
    l_value = p_value
    TransformInfo__uset_name(this, l_value)
    Return 0
    Return 0
End Function
Function TransformInfo__m_setStoreName_1__pS%(this%, p_value%)
    Local l_value%
    l_value = p_value
    TransformInfo__uset_storeName(this, l_value)
    Return 0
    Return 0
End Function
Function TransformInfo__m_getStoreName_0%(this%)
    Return TransformInfo__uget_storeName(this)
    Return 0
    Return 0
End Function
Function TransformInfo__m_setObject_1__pO%(this%, p_anyType%)
    Local l_anyType%
    l_anyType = p_anyType
    TransformInfo__uset_anyType(this, l_anyType)
    Return 0
    Return 0
End Function
Function TransformInfo__m_setObjectFile_1__pS%(this%, p_value%)
    Local l_value%
    l_value = p_value
    TransformInfo__uset_objectFileName(this, l_value)
    Return 0
    Return 0
End Function
Function TransformInfo__m_setTemplate_1__pS%(this%, p_value%)
    Local l_value%
    l_value = p_value
    TransformInfo__uset_template(this, l_value)
    Return 0
    Return 0
End Function
Function TransformInfo__m_setTemplateFile_1__pS%(this%, p_value%)
    Local l_value%
    l_value = p_value
    TransformInfo__uset_templateFileName(this, l_value)
    Return 0
    Return 0
End Function
Function TransformInfo__m_setObjectConfigFileName_1__pS%(this%, p_value%)
    Local l_value%
    l_value = p_value
    TransformInfo__uset_objectConfigFileName(this, l_value)
    Return 0
    Return 0
End Function
Function TransformInfo__m_setObjectConfigFile_1__pS%(this%, p_value%)
    Local l_value%
    l_value = p_value
    TransformInfo__uset_objectConfigFileName(this, l_value)
    jm_setObjectConfigInterface_1__hU(this, jm_getInstance_3__hOOO(TransformInfoObjectConfigAndManipulatorFactory__s_getInstance_0(), TransformInfo__uget_abeClientInformation(this), this, jm_getObjectConfigFilePath_0(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function TransformInfo__m_setObjectConfig_1__pS%(this%, p_value%)
    Local l_value%, l_document%
    l_value = p_value
    l_document = DomDocumentHelper__s_create_1__hS(l_value)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setObjectConfigInterface_1__hU(this, jm_getInstance_3__hOOO(TransformInfoObjectConfigAndManipulatorFactory__s_getInstance_0(), TransformInfo__uget_abeClientInformation(this), this, l_document))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function TransformInfo__m_setDataFile_1__pS%(this%, p_value%)
    Local l_value%
    l_value = p_value
    TransformInfo__uset_dataFileName(this, l_value)
    Return 0
    Return 0
End Function
Function TransformInfo__m_setData_1__pS%(this%, p_value%)
    Local l_value%
    l_value = p_value
    TransformInfo__uset_data(this, l_value)
    Return 0
    Return 0
End Function
Function TransformInfo__m_getName_0%(this%)
    Return TransformInfo__uget_name(this)
    Return 0
    Return 0
End Function
Function TransformInfo__m_getObject_0%(this%)
    Return TransformInfo__uget_anyType(this)
    Return 0
    Return 0
End Function
Function TransformInfo__m_getObjectFile_0%(this%)
    Return TransformInfo__uget_objectFileName(this)
    Return 0
    Return 0
End Function
Function TransformInfo__m_getTemplate_0%(this%)
    Return TransformInfo__uget_template(this)
    Return 0
    Return 0
End Function
Function TransformInfo__m_getTemplateFile_0%(this%)
    Return TransformInfo__uget_templateFileName(this)
    Return 0
    Return 0
End Function
Function TransformInfo__m_getTemplateFilePath_0%(this%)
    Return AbFilePath__new_1(jm_getTemplateFile_0(this))
    Return 0
    Return 0
End Function
Function TransformInfo__m_getObjectConfigFilePath_0%(this%)
    Return AbFilePath__new_1(jm_getObjectConfigFile_0(this))
    Return 0
    Return 0
End Function
Function TransformInfo__m_getDataFilePath_0%(this%)
    Return AbFilePath__new_1(jm_getDataFile_0(this))
    Return 0
    Return 0
End Function
Function TransformInfo__m_getObjectConfigFile_0%(this%)
    Return TransformInfo__uget_objectConfigFileName(this)
    Return 0
    Return 0
End Function
Function TransformInfo__m_getData_0%(this%)
    Local l_stringValidationUtil%, l_dataFileString%, l_fileData%, jt_0%, l_e%, l_stringBuffer%
    Local jt_1%
    l_stringValidationUtil = StringValidationUtil__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_dataFileString = jm_getDataFile_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_isEmpty_1__hS(l_stringValidationUtil, l_dataFileString) = 0) Then
        Repeat
            l_fileData = jm_get_1__hO(CryptFileReader__new_2(jgetf_UNCRYPTED_EXTENSION(TransformInfoDataData__s_getInstance_0()), jgetf_ENCRYPTED_EXTENSION(TransformInfoDataData__s_getInstance_0())), jm_getDataFilePath_0(this))
            If (jexc <> 0) Then
                Exit
            EndIf
            If (jm_isEmpty_1__hS(l_stringValidationUtil, TransformInfo__uget_data(this)) = 0) Then
                If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_VIEW(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
                    jm_putF_3__hSOS(TransformInfo__uget_logUtil(this), jr_concat(jr_str(jls_664a6ddb95f9bb72), jr_strOf(jm_getDataFilePath_0(this))), this, jr_str(jls_d1f9cbce4edc427c))
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                EndIf
            EndIf
            TransformInfo__uset_data(this, l_fileData)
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
                jm_put_4__hSOSU(TransformInfo__uget_logUtil(this), jr_concat(jr_str(jls_1db5ba9bcda215d1), jr_strOf(jm_getDataFile_0(this))), this, jr_str(jls_d1f9cbce4edc427c), l_e)
                If (jexc <> 0) Then
                    Return 0
                EndIf
            EndIf
        EndIf
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Repeat
        If (jm_isEmpty_1__hS(l_stringValidationUtil, TransformInfo__uget_data(this)) = 0) Then
            If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_VIEWERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
                jm_putF_3__hSOS(TransformInfo__uget_logUtil(this), jr_concat(jr_str(jls_2c0371b7c4dfa672), XmlDocumentHelper__s_toString_1__hU(DomDocumentHelper__s_create_1__hS(TransformInfo__uget_data(this)))), this, jr_str(jls_d1f9cbce4edc427c))
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
        Else
            If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_VIEWERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
                l_stringBuffer = StringMaker__new_0()
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_append_1__hS(l_stringBuffer, jr_str(jls_ade219425cdcce27))
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_append_1__hS(l_stringBuffer, TransformInfo__uget_name(this))
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_append_1__hS(l_stringBuffer, jr_str(jls_eeec994624e3f7fd))
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_append_1__hS(l_stringBuffer, l_dataFileString)
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_append_1__hS(l_stringBuffer, jr_str(jls_7eb59e40db5a0c99))
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_append_1__hS(l_stringBuffer, jm_toFileSystemString_0(jm_getDataFilePath_0(this)))
                If (jexc <> 0) Then
                    Exit
                EndIf
                If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_VIEWERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
                    jm_putF_3__hSOS(TransformInfo__uget_logUtil(this), jm_toString_0(l_stringBuffer), this, jr_str(jls_d1f9cbce4edc427c))
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                EndIf
            EndIf
        EndIf
        Exit
    Forever
    jt_1 = (jexc <> 0)
    If jt_1 Then
        jt_1 = (jr_catch(jcid_Exception))
    EndIf
    If jt_1 Then
        l_e = jexc
        jexc = 0
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_VIEWERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_put_4__hSOSU(TransformInfo__uget_logUtil(this), jr_concat(jr_str(jls_a2d77b678eb678d5), TransformInfo__uget_data(this)), this, jr_str(jls_d1f9cbce4edc427c), l_e)
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return TransformInfo__uget_data(this)
    Return 0
    Return 0
End Function
Function TransformInfo__m_getDataDocument_0%(this%)
    Local l_localData%, l_stringValidationUtil%, l_document%
    l_localData = jm_getData_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_stringValidationUtil = StringValidationUtil__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_isEmpty_1__hS(l_stringValidationUtil, l_localData) <> 0) Then
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_VIEWERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_putF_3__hSOS(TransformInfo__uget_logUtil(this), jr_str(jls_f7783a7c8d96f249), this, jr_str(jls_8cdc8be6215159b2))
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        Return DomDocumentHelper__s_create_0()
    Else
        l_document = DomDocumentHelper__s_create_1__hS(l_localData)
        If (jexc <> 0) Then
            Return 0
        EndIf
        Return l_document
    EndIf
    Return 0
    Return 0
End Function
Function TransformInfo__m_getDataFile_0%(this%)
    Return TransformInfo__uget_dataFileName(this)
    Return 0
    Return 0
End Function
Function TransformInfo__m_toHashMap_0%(this%)
    Local l_transformInfoData%, l_hashMap%, l_calendar%, l_time%
    l_transformInfoData = TransformInfoData__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_hashMap = jm_createHashMap_0(StdUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_hashMap, jgetf_NAME(l_transformInfoData), TransformInfo__uget_name(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_hashMap, jgetf_NAME(StoreFrontData__s_getInstance_0()), TransformInfo__uget_storeName(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_hashMap, jgetf_OBJECTFILENAME(l_transformInfoData), TransformInfo__uget_objectFileName(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSO(l_hashMap, jgetf_OBJECT(l_transformInfoData), TransformInfo__uget_anyType(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSO(l_hashMap, jgetf_OBJECTCONFIGFILENAME(l_transformInfoData), jm_getObjectConfigFile_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_hashMap, jgetf_OBJECTCONFIG(l_transformInfoData), Encoder__s_encode_1__hU(jm_getBytes_0(jm_toString_0(jm_getObjectConfigInterface_0(this)))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_hashMap, jgetf_TEMPLATEFILENAME(l_transformInfoData), TransformInfo__uget_templateFileName(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_hashMap, jgetf_TEMPLATE(l_transformInfoData), TransformInfo__uget_template(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_hashMap, jgetf_DATAFILENAME(l_transformInfoData), TransformInfo__uget_dataFileName(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_hashMap, jgetf_DATA(l_transformInfoData), Encoder__s_encode_1__hU(jm_getBytes_0(TransformInfo__uget_data(this))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_calendar = Calendar__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_time = jr_newString1(jm_toString_0(Long__new_1(jm_getTimeInMillis_0(l_calendar))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_hashMap, jgetf_LASTMODIFIED(EntryData__s_getInstance_0()), l_time)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_hashMap
    Return 0
    Return 0
End Function
Function TransformInfo__m_toVector_0%(this%)
    Local l_vector%, l_calendar%, l_time%
    l_vector = BasicArrayListD__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hS(l_vector, TransformInfo__uget_name(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hS(l_vector, TransformInfo__uget_storeName(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hS(l_vector, TransformInfo__uget_objectFileName(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hO(l_vector, TransformInfo__uget_anyType(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hO(l_vector, jm_getObjectConfigFile_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hS(l_vector, Encoder__s_encode_1__hU(jm_getBytes_0(jm_toString_0(jm_getObjectConfigInterface_0(this)))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hS(l_vector, TransformInfo__uget_templateFileName(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hS(l_vector, TransformInfo__uget_template(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hS(l_vector, TransformInfo__uget_dataFileName(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hS(l_vector, Encoder__s_encode_1__hU(jm_getBytes_0(TransformInfo__uget_data(this))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_calendar = Calendar__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_time = jr_newString1(jm_toString_0(Long__new_1(jm_getTimeInMillis_0(l_calendar))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hS(l_vector, l_time)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hS(l_vector, l_time)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_vector
    Return 0
    Return 0
End Function
Function TransformInfo__m_getKey_0%(this%)
    Return jm_getName_0(this)
    Return 0
    Return 0
End Function
Function TransformInfo__m_setChild_0%(this%)
    TransformInfo__uset_isChild(this, 1)
    Return 0
    Return 0
End Function
Function TransformInfo__m_isChild_0%(this%)
    Return TransformInfo__uget_isChild(this)
    Return 0
    Return 0
End Function
Function TransformInfo__m_getObjectConfigInterface_0%(this%)
    Return TransformInfo__uget_objectConfigInterface(this)
    Return 0
    Return 0
End Function
Function TransformInfo__m_setObjectConfigInterface_1__pO%(this%, p_objectConfigInterface%)
    Local l_objectConfigInterface%
    l_objectConfigInterface = p_objectConfigInterface
    TransformInfo__uset_objectConfigInterface(this, l_objectConfigInterface)
    Return 0
    Return 0
End Function
; jstr jls_1db5ba9bcda215d1 "Could Not Load Data from: "
; jstr jls_22451e96619cbc9f "->TransformInfo"
; jstr jls_25e22eae857141b8 "TransformInfo override view Object for: "
; jstr jls_2c0371b7c4dfa672 "Data: "
; jstr jls_30d21807fde78d03 "~000AData File: "
; jstr jls_4a5cef83f04fb954 "~000ATemp Data File: "
; jstr jls_4e3fe5e167859e36 "TransformInfo override Data for: "
; jstr jls_664a6ddb95f9bb72 "Data File overriding existing data: "
; jstr jls_69ab3e3b10ba61a5 "~000ATemp Template File: "
; jstr jls_7803c6a95f7c675d "~000ATemp Object Config File: "
; jstr jls_7ab673bb4feb2017 "TransformInfo override Template for: "
; jstr jls_7eb59e40db5a0c99 "~000APath: "
; jstr jls_8cb6262e21a8883f "TransformInfo properties overridden for: "
; jstr jls_8cdc8be6215159b2 "getDataDocument()"
; jstr jls_92e96bab4b00596d "TransformInfo override ObjectConfig for: "
; jstr jls_9b4e0fe1ee5c1bbb "TransformInfoInterface(HashMap)"
; jstr jls_a2d77b678eb678d5 "Could Not Preview Data: "
; jstr jls_a9c44d3f9fb92f60 "~000ATemp Object File: "
; jstr jls_ade219425cdcce27 "Name: "
; jstr jls_b4d4aaea913c4c79 "~000AObject File: "
; jstr jls_bdd58a06b6464397 "~000ATemplate File: "
; jstr jls_c5fc3be8bd9f3b62 "TransformInfo override ObjectConfig File for: "
; jstr jls_d1f9cbce4edc427c "getData()"
; jstr jls_dab1d27ea51b2a16 "override(HashMap hashMap)"
; jstr jls_de7df153e2a6e3f8 "~000AObject Config File Path: "
; jstr jls_dfcad9e36cfc6bbb "~000A properties: "
; jstr jls_e3b3f56615d1e5f2 "override"
; jstr jls_eeec994624e3f7fd "~000AEmpty Data For: "
; jstr jls_f4dcfe7f6674cd3c "~000AObjectFile: "
; jstr jls_f7783a7c8d96f249 "No Data So Creating New Document"
; jstr jls_fdfeaabec3af5bfc "~000AStore Name: "

