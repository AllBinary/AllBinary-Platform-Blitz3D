; jpackage org.allbinary.logic.visual.transform
; jclass BasicTransformer extends AbTransformer
; jfield BasicTransformer logUtil streamUtil abeClientInformation
Global BasicTransformer__sinit% = 0
Function BasicTransformer__clinit%()
    If (BasicTransformer__sinit <> 0) Then
        Return 0
    EndIf
    BasicTransformer__sinit = 1
    AbTransformer__clinit()
    Return 0
    Return 0
End Function
Function BasicTransformer__initFields%(this%)
    BasicTransformer__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicTransformer__uset_streamUtil(this, StreamUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BasicTransformer__init_2%(this%, p_abeClientInformation%, p_transformInfoInterface%)
    Local l_abeClientInformation%, l_transformInfoInterface%
    l_abeClientInformation = p_abeClientInformation
    l_transformInfoInterface = p_transformInfoInterface
    AbTransformer__init_1(this, l_transformInfoInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicTransformer__initFields(this)
    BasicTransformer__uset_abeClientInformation(this, l_abeClientInformation)
    jm_setTemplateAsInputStream_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BasicTransformer__new_2%(p_abeClientInformation%, p_transformInfoInterface%)
    Local this%
    BasicTransformer__clinit()
    this = jnew(jcid_BasicTransformer, jsize_BasicTransformer)
    BasicTransformer__init_2(this, p_abeClientInformation, p_transformInfoInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function BasicTransformer__m_setEncryptedTemplateFileAsInputStream_1__pO%(this%, p_file%)
    Local l_file%, l_outputStream%, l_inputStream%, l_abCrypt%, l_decrypted%, jt_0%, l_e%, l_stringBuffer%
    Local jsave_N73428%
    l_file = p_file
    l_outputStream = 0
    l_inputStream = 0
    Repeat
        l_outputStream = ByteArrayOutputStream__new_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        l_inputStream = AbFileInputStream__s_createFromAbFile_1__hO(l_file)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_outputStream = jm_get_3__hOOA(BasicTransformer__uget_streamUtil(this), l_inputStream, l_outputStream, jr_newArray(16384))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_abCrypt = AbCrypt__new_2(KeySpecFactory__sget_DESEDE(), jm_getKey_2__hOS(AbKeys__s_getInstance_0(), BasicTransformer__uget_abeClientInformation(this), jm_getAbsolutePath_0(l_file)))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_decrypted = jm_decrypt_1__hU(l_abCrypt, jm_toByteArray_0(l_outputStream))
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_TAGHELPERFACTORY(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_putF_3__hSOS(BasicTransformer__uget_logUtil(this), jr_concat(jr_str(jls_6e22dc3bb8834d4e), jr_strOf(jr_newString1(l_decrypted))), this, jr_str(jls_677b68858cf0358f))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        jm_setInputStream_1__hO(this, ByteArrayInputStream__new_1(l_decrypted))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_setURIResolver_1__hO(this, BasicUriResolver__new_1(jgetf_ENCRYPTED_EXTENSION(TransformInfoTemplateData__s_getInstance_0())))
        If (jexc <> 0) Then
            Exit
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
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_TAGHELPERFACTORYERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            l_stringBuffer = StringMaker__new_0()
            If (jexc <> 0) Then
                Return 0
            EndIf
            jm_append_1__hS(l_stringBuffer, jr_str(jls_74157ff48ec94539))
            If (jexc <> 0) Then
                Return 0
            EndIf
            jm_append_1__hS(l_stringBuffer, jm_getPath_0(l_file))
            If (jexc <> 0) Then
                Return 0
            EndIf
            jm_append_1__hS(l_stringBuffer, jr_str(jls_ef58830ff3b2b808))
            If (jexc <> 0) Then
                Return 0
            EndIf
            jm_append_1__hS(l_stringBuffer, jm_getName_0(l_file))
            If (jexc <> 0) Then
                Return 0
            EndIf
            jm_put_4__hSOSU(BasicTransformer__uget_logUtil(this), jm_toString_0(l_stringBuffer), this, jr_str(jls_aa46c2f3a787acd4), l_e)
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        jthrow(l_e)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    jsave_N73428 = jexc
    jexc = 0
    jm_close_1__hO(BasicTransformer__uget_streamUtil(this), l_outputStream)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_close_1__hO(BasicTransformer__uget_streamUtil(this), l_inputStream)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jexc = 0) Then
        jexc = jsave_N73428
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BasicTransformer__m_setEncryptedTemplateAsInputStream_0%(this%)
    Local l_outputStream%, l_inputStream%, l_abCrypt%, l_decrypted%, jt_0%, l_e%, jsave_N74571%
    l_outputStream = 0
    l_inputStream = 0
    Repeat
        l_outputStream = ByteArrayOutputStream__new_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        l_inputStream = ByteArrayInputStream__new_1(jm_getBytes_0(jm_getTemplate_0(jm_getTransformInfoInterface_0(this))))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_outputStream = jm_get_3__hOOA(BasicTransformer__uget_streamUtil(this), l_inputStream, l_outputStream, jr_newArray(16384))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_abCrypt = AbCrypt__new_2(KeySpecFactory__sget_DESEDE(), jm_getKey_2__hOS(AbKeys__s_getInstance_0(), BasicTransformer__uget_abeClientInformation(this), jm_getName_0(jm_getTransformInfoInterface_0(this))))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_decrypted = jm_decrypt_1__hU(l_abCrypt, jm_toByteArray_0(l_outputStream))
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_TAGHELPERFACTORY(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_putF_3__hSOS(BasicTransformer__uget_logUtil(this), jr_concat(jr_str(jls_6e22dc3bb8834d4e), jm_toString_0(l_decrypted)), this, jr_str(jls_981220f179fce694))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        jm_setInputStream_1__hO(this, ByteArrayInputStream__new_1(l_decrypted))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_setURIResolver_1__hO(this, BasicUriResolver__new_1(jgetf_ENCRYPTED_EXTENSION(TransformInfoTemplateData__s_getInstance_0())))
        If (jexc <> 0) Then
            Exit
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
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_TAGHELPERFACTORYERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_put_4__hSOSU(BasicTransformer__uget_logUtil(this), jr_concat(jr_str(jls_f1667d1f639b02da), jr_strOf(jm_getTemplateFilePath_0(jm_getTransformInfoInterface_0(this)))), this, jr_str(jls_aa46c2f3a787acd4), l_e)
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        jthrow(l_e)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    jsave_N74571 = jexc
    jexc = 0
    jm_close_1__hO(BasicTransformer__uget_streamUtil(this), l_outputStream)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_close_1__hO(BasicTransformer__uget_streamUtil(this), l_inputStream)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jexc = 0) Then
        jexc = jsave_N74571
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BasicTransformer__m_setTemplateAsInputStream_0%(this%)
    Local l_inputStream%, l_outputStream%, l_transformInfoTemplateData%, l_pathUtil%, l_extension%
    Local l_filePath%, l_stringBuffer%, l_encFile%, l_file%, jt_0%, l_e%, jsave_N75535%
    l_inputStream = 0
    l_outputStream = 0
    Repeat
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_TAGHELPERFACTORY(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_putF_3__hSOS(BasicTransformer__uget_logUtil(this), jm_log_0(jm_getTransformInfoInterface_0(this)), this, jr_str(jls_c0923a8610bce816))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        l_transformInfoTemplateData = TransformInfoTemplateData__s_getInstance_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        l_pathUtil = PathUtil__s_getInstance_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_getTemplateFilePath_0(jm_getTransformInfoInterface_0(this)) <> 0) Then
            l_extension = jm_getExtensionWithAbPath_1__hU(l_pathUtil, jm_getTemplateFilePath_0(jm_getTransformInfoInterface_0(this)))
            If (jexc <> 0) Then
                Exit
            EndIf
            l_filePath = jm_getWithoutExtensionWithAbPath_1__hU(l_pathUtil, jm_getTemplateFilePath_0(jm_getTransformInfoInterface_0(this)))
            If (jexc <> 0) Then
                Exit
            EndIf
            If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_TAGHELPERFACTORY(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
                jm_putF_3__hSOS(BasicTransformer__uget_logUtil(this), jm_log_0(jm_getTransformInfoInterface_0(this)), this, jr_str(jls_c0923a8610bce816))
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
            If (jm_compareTo_1__hS(l_extension, jgetf_UNCRYPTED_EXTENSION(l_transformInfoTemplateData)) = 0) Then
                l_stringBuffer = StringMaker__new_0()
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_append_1__hS(l_stringBuffer, l_filePath)
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_append_1__hS(l_stringBuffer, jgetf_EXTENSION_SEP(AbPathData__s_getInstance_0()))
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_append_1__hS(l_stringBuffer, jgetf_ENCRYPTED_EXTENSION(l_transformInfoTemplateData))
                If (jexc <> 0) Then
                    Exit
                EndIf
                l_encFile = AbFile__s_createAbFile_1__hS(jm_toString_0(l_stringBuffer))
                If (jexc <> 0) Then
                    Exit
                EndIf
                If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_TAGHELPERFACTORY(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
                    jm_putF_3__hSOS(BasicTransformer__uget_logUtil(this), jm_log_0(jm_getTransformInfoInterface_0(this)), this, jr_str(jls_c0923a8610bce816))
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                EndIf
                If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_TAGHELPERFACTORY(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
                    l_stringBuffer = StringMaker__new_0()
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                    jm_append_1__hS(l_stringBuffer, jr_str(jls_c7f3d6cc50d9ce93))
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                    jm_appendboolean_1__hZ(l_stringBuffer, jm_isFile_0(l_encFile))
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                    jm_append_1__hS(l_stringBuffer, jr_str(jls_ef0f7808006fa543))
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                    jm_append_1__hS(l_stringBuffer, jm_getPath_0(l_encFile))
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                    jm_putF_3__hSOS(BasicTransformer__uget_logUtil(this), jm_toString_0(l_stringBuffer), this, jr_str(jls_c0923a8610bce816))
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                EndIf
                If (jm_isFile_0(l_encFile) <> 0) Then
                    jm_setEncryptedTemplateFileAsInputStream_1__hO(this, l_encFile)
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                    Return 0
                Else
                    l_file = AbFile__s_createAbFileFromAbPath_1__hU(jm_getTemplateFilePath_0(jm_getTransformInfoInterface_0(this)))
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                    If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_TAGHELPERFACTORY(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
                        jm_putF_3__hSOS(BasicTransformer__uget_logUtil(this), jm_log_0(jm_getTransformInfoInterface_0(this)), this, jr_str(jls_c0923a8610bce816))
                        If (jexc <> 0) Then
                            Exit
                        EndIf
                    EndIf
                    If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_TAGHELPERFACTORY(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
                        jm_putF_3__hSOS(BasicTransformer__uget_logUtil(this), jr_concat(jr_str(jls_441934fd6af64fc7), jr_strOfBool(jm_isFile_0(l_file))), this, jr_str(jls_c0923a8610bce816))
                        If (jexc <> 0) Then
                            Exit
                        EndIf
                    EndIf
                    If (jm_isFile_0(l_file) <> 0) Then
                        l_inputStream = AbFileInputStream__s_createFromAbFile_1__hO(l_file)
                        If (jexc <> 0) Then
                            Exit
                        EndIf
                        l_outputStream = ByteArrayOutputStream__new_0()
                        If (jexc <> 0) Then
                            Exit
                        EndIf
                        l_outputStream = jm_get_3__hOOA(BasicTransformer__uget_streamUtil(this), l_inputStream, l_outputStream, jr_newArray(16384))
                        If (jexc <> 0) Then
                            Exit
                        EndIf
                        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_TAGHELPERFACTORY(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
                            jm_putF_3__hSOS(BasicTransformer__uget_logUtil(this), jr_concat(jr_str(jls_f901220202345635), jm_toString_0(l_outputStream)), this, jr_str(jls_3ddfd2355977e94d))
                            If (jexc <> 0) Then
                                Exit
                            EndIf
                        EndIf
                        jm_setInputStream_1__hO(this, ByteArrayInputStream__new_1(jm_toByteArray_0(l_outputStream)))
                        If (jexc <> 0) Then
                            Exit
                        EndIf
                        jm_setURIResolver_1__hO(this, BasicUriResolver__new_1(jgetf_UNCRYPTED_EXTENSION(l_transformInfoTemplateData)))
                        If (jexc <> 0) Then
                            Exit
                        EndIf
                        Return 0
                    EndIf
                EndIf
            ElseIf (jm_compareTo_1__hS(l_extension, jgetf_ENCRYPTED_EXTENSION(l_transformInfoTemplateData)) = 0) Then
                l_stringBuffer = StringMaker__new_0()
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_append_1__hS(l_stringBuffer, l_filePath)
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_append_1__hS(l_stringBuffer, jgetf_EXTENSION_SEP(AbPathData__s_getInstance_0()))
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_append_1__hS(l_stringBuffer, jgetf_ENCRYPTED_EXTENSION(l_transformInfoTemplateData))
                If (jexc <> 0) Then
                    Exit
                EndIf
                l_file = AbFile__s_createAbFile_1__hS(jm_toString_0(l_stringBuffer))
                If (jexc <> 0) Then
                    Exit
                EndIf
                If (jm_isFile_0(l_file) <> 0) Then
                    jm_setEncryptedTemplateFileAsInputStream_1__hO(this, l_file)
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                EndIf
            Else
                jthrow(Exception__new_1(jr_concat(jr_str(jls_b9a20a39f702d0a5), jr_strOf(jm_getTemplateFilePath_0(jm_getTransformInfoInterface_0(this))))))
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
        Else
            jm_setEncryptedTemplateAsInputStream_0(this)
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
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_TAGHELPERFACTORYERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_put_4__hSOSU(BasicTransformer__uget_logUtil(this), jr_str(jls_1fb15ecd62d40931), this, jr_str(jls_c0923a8610bce816), l_e)
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        jthrow(l_e)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    jsave_N75535 = jexc
    jexc = 0
    jm_close_1__hO(BasicTransformer__uget_streamUtil(this), l_outputStream)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_close_1__hO(BasicTransformer__uget_streamUtil(this), l_inputStream)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jexc = 0) Then
        jexc = jsave_N75535
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    jthrow(Exception__new_1(jr_str(jls_18770936814d321b)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_18770936814d321b "Error setTemplateAsInputStream()"
; jstr jls_1fb15ecd62d40931 "Failed to get Template Data"
; jstr jls_3ddfd2355977e94d "getTemplateAsInputStream()"
; jstr jls_441934fd6af64fc7 "Template File isFile="
; jstr jls_677b68858cf0358f "setEncryptedTemplateFileAsInputStream(file)"
; jstr jls_6e22dc3bb8834d4e "Decrypted Template: ~000A"
; jstr jls_74157ff48ec94539 "Failed to get Encrypted File: "
; jstr jls_981220f179fce694 "setEncryptedTemplateAsInputStream()"
; jstr jls_aa46c2f3a787acd4 "setEncryptedTemplateFileAsInputStream()"
; jstr jls_b9a20a39f702d0a5 "View Template File Type Is Not Recognized: "
; jstr jls_c0923a8610bce816 "setTemplateAsInputStream()"
; jstr jls_c7f3d6cc50d9ce93 "Encrypted Template File isFile="
; jstr jls_ef0f7808006fa543 "~000AEncTemplateFilePath: "
; jstr jls_ef58830ff3b2b808 " ~000AName:"
; jstr jls_f1667d1f639b02da "Failed to set with template: "
; jstr jls_f901220202345635 "Template: "

