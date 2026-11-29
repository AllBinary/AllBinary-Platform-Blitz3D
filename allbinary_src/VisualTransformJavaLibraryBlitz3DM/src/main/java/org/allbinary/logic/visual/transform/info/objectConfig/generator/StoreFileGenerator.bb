; jpackage org.allbinary.logic.visual.transform.info.objectConfig.generator
; jclass StoreFileGenerator extends TransformInfoObjectConfigGenerator
; jfield StoreFileGenerator logUtil commonStrings output fileAbPath file
Global StoreFileGenerator__sinit% = 0
Function StoreFileGenerator__clinit%()
    If (StoreFileGenerator__sinit <> 0) Then
        Return 0
    EndIf
    StoreFileGenerator__sinit = 1
    TransformInfoObjectConfigGenerator__clinit()
    Return 0
    Return 0
End Function
Function StoreFileGenerator__initFields%(this%)
    StoreFileGenerator__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    StoreFileGenerator__uset_commonStrings(this, CommonStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function StoreFileGenerator__init_1%(this%, p_transformInfoInterface%)
    Local l_transformInfoInterface%, l_httpTransformInfoInterface%, l_weblisketSession%, l_stringBuffer%
    Local l_abPath%, l_fileName%, l_stringValidationUtil%, l_transformInfoHttpStoreInterface%
    Local l_outputMappingHashMap%, l_replace%, l_tempOutput%
    l_transformInfoInterface = p_transformInfoInterface
    TransformInfoObjectConfigGenerator__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    StoreFileGenerator__initFields(this)
    l_httpTransformInfoInterface = l_transformInfoInterface
    l_weblisketSession = WeblisketSession__new_2(jm_getPropertiesHashMap_0(l_httpTransformInfoInterface), jm_getPageContext_0(l_httpTransformInfoInterface))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_stringBuffer = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, URLGLOBALS__s_getWebappPath_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jm_getStoreName_0(l_weblisketSession))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_SEPARATOR(AbPathData__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_abPath = AbPath__new_2(jm_toString_0(l_stringBuffer), jgetf_EMPTY_STRING(StringUtil__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_fileName = jm_get_1__hU(jm_getPropertiesHashMap_0(l_httpTransformInfoInterface), jgetf_FILE(InputOutputTypeData__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_stringValidationUtil = StringValidationUtil__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_isEmpty_1__hS(l_stringValidationUtil, l_fileName) <> 0) Then
        l_transformInfoHttpStoreInterface = l_transformInfoInterface
        l_fileName = jm_substring_1__hI(jm_getName_0(l_transformInfoInterface), (jm_length_0(jm_getStoreName_0(l_transformInfoHttpStoreInterface)) + 1))
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_outputMappingHashMap = jm_createHashMap_0(StdUtil__s_getInstance_0())
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_put_2__hSS(l_outputMappingHashMap, jgetf_PREVIEW(TransformInfosData__s_getInstance_0()), jr_str(jls_31fde7b05ac8952d))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_put_2__hSS(l_outputMappingHashMap, jgetf_SMALL_PREVIEW(TransformInfosData__s_getInstance_0()), jr_str(jls_731faf873e73d123))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_put_2__hSS(l_outputMappingHashMap, jgetf_SPACE(CommonSeps__s_getInstance_0()), jgetf_EMPTY_STRING(StringUtil__s_getInstance_0()))
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_replace = Replace__new_1(l_outputMappingHashMap)
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_fileName = jm_all_1__hS(l_replace, l_fileName)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    If (jm_isEmpty_1__hS(l_stringValidationUtil, l_fileName) <> 0) Then
        jthrow(Exception__new_1(jr_str(jls_e0caa6ef9eae47f9)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    l_tempOutput = jm_get_1__hS(jm_getPropertiesHashMap_0(l_httpTransformInfoInterface), jgetf_NAME(InputOutputTypeData__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_isEmpty_1__hS(l_stringValidationUtil, l_tempOutput) <> 0) Then
        l_tempOutput = jgetf_DEFAULT(InputOutputTypeData__s_getInstance_0())
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    StoreFileGenerator__uset_output(this, l_tempOutput)
    If (jm_isEmpty_1__hS(l_stringValidationUtil, StoreFileGenerator__uget_output(this)) <> 0) Then
        jthrow(Exception__new_1(jr_str(jls_9ca31d8f05268fa6)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    l_stringBuffer = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, l_fileName)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_EXTENSION_SEP(AbPathData__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, StoreFileGenerator__uget_output(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_abPath = AbPath__new_2(jm_toString_0(l_abPath), jm_toString_0(l_stringBuffer))
    If (jexc <> 0) Then
        Return 0
    EndIf
    StoreFileGenerator__uset_fileAbPath(this, l_abPath)
    StoreFileGenerator__uset_file(this, AbFile__s_createAbFileFromAbPath_1__hO(StoreFileGenerator__uget_fileAbPath(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_VIEW(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
        jm_putF_3__hSOS(StoreFileGenerator__uget_logUtil(this), jr_concat(jr_str(jls_0fe046c9854bf1cf), jm_toString_0(StoreFileGenerator__uget_fileAbPath(this))), this, jgetf_CONSTRUCTOR(StoreFileGenerator__uget_commonStrings(this)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function StoreFileGenerator__new_1%(p_transformInfoInterface%)
    Local this%
    StoreFileGenerator__clinit()
    this = jnew(jcid_StoreFileGenerator, jsize_StoreFileGenerator)
    StoreFileGenerator__init_1(this, p_transformInfoInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function StoreFileGenerator__m_process_1__pS%(this%, p_input%)
    Local l_input%, l_inputStream%
    l_input = p_input
    If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_VIEW(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
        jm_putF_3__hSOS(StoreFileGenerator__uget_logUtil(this), jr_str(jls_643562a9ae7099c8), this, jgetf_PROCESS(StoreFileGenerator__uget_commonStrings(this)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    If (jm_exists_0(StoreFileGenerator__uget_file(this)) = 0) Then
        jm_createNewFile_0(StoreFileGenerator__uget_file(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    If (jm_exists_0(StoreFileGenerator__uget_file(this)) <> 0) Then
        l_inputStream = ByteArrayInputStream__new_1(jm_getBytes_0(l_input))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_write_2__hOO(FileUtil__s_getInstance_0(), l_inputStream, StoreFileGenerator__uget_file(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
    Else
        jthrow(Exception__new_1(jr_concat(jr_str(jls_c1e5517c200ba759), jm_toString_0(StoreFileGenerator__uget_fileAbPath(this)))))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_VIEW(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
        jm_putF_3__hSOS(StoreFileGenerator__uget_logUtil(this), jr_str(jls_e6f641ae8ac72385), this, jgetf_PROCESS(StoreFileGenerator__uget_commonStrings(this)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return jgetf_EMPTY_STRING(StringUtil__s_getInstance_0())
    Return 0
    Return 0
End Function
; jstr jls_0fe046c9854bf1cf "File: "
; jstr jls_31fde7b05ac8952d "Preview"
; jstr jls_643562a9ae7099c8 "Processing"
; jstr jls_731faf873e73d123 "SmallPreview"
; jstr jls_9ca31d8f05268fa6 "TransformInfoObjectConfigGenerator Output=extension Not Specified"
; jstr jls_c1e5517c200ba759 "Could Not Create: "
; jstr jls_e0caa6ef9eae47f9 "TransformInfoObjectConfigGenerator FileName Not Specified"
; jstr jls_e6f641ae8ac72385 "Processed"

