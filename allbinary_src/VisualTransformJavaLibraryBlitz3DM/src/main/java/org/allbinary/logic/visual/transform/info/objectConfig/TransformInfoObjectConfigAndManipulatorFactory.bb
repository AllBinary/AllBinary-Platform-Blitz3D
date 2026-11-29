; jpackage org.allbinary.logic.visual.transform.info.objectConfig
; jclass TransformInfoObjectConfigAndManipulatorFactory extends TransformInfoObjectConfigAndManipulatorFactoryBase
; jfield TransformInfoObjectConfigAndManipulatorFactory logUtil
Global TransformInfoObjectConfigAndManipulatorFactory__sinit% = 0
Global TransformInfoObjectConfigAndManipulatorFactory__sv_instance% = 0
Function TransformInfoObjectConfigAndManipulatorFactory__sget_instance%()
    TransformInfoObjectConfigAndManipulatorFactory__clinit()
    Return TransformInfoObjectConfigAndManipulatorFactory__sv_instance
    Return 0
End Function
Function TransformInfoObjectConfigAndManipulatorFactory__sset_instance%(v%)
    TransformInfoObjectConfigAndManipulatorFactory__clinit()
    TransformInfoObjectConfigAndManipulatorFactory__sv_instance = v
    Return v
    Return 0
End Function
Function TransformInfoObjectConfigAndManipulatorFactory__clinit%()
    If (TransformInfoObjectConfigAndManipulatorFactory__sinit <> 0) Then
        Return 0
    EndIf
    TransformInfoObjectConfigAndManipulatorFactory__sinit = 1
    TransformInfoObjectConfigAndManipulatorFactoryBase__clinit()
    TransformInfoObjectConfigAndManipulatorFactory__sv_instance = TransformInfoObjectConfigAndManipulatorFactory__new_0()
    Return 0
    Return 0
End Function
Function TransformInfoObjectConfigAndManipulatorFactory__initFields%(this%)
    TransformInfoObjectConfigAndManipulatorFactory__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function TransformInfoObjectConfigAndManipulatorFactory__s_getInstance_0%()
    TransformInfoObjectConfigAndManipulatorFactory__clinit()
    Return TransformInfoObjectConfigAndManipulatorFactory__sget_instance()
    Return 0
    Return 0
End Function
Function TransformInfoObjectConfigAndManipulatorFactory__init_0%(this%)
    TransformInfoObjectConfigAndManipulatorFactoryBase__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    TransformInfoObjectConfigAndManipulatorFactory__initFields(this)
    Return 0
    Return 0
End Function
Function TransformInfoObjectConfigAndManipulatorFactory__new_0%()
    Local this%
    TransformInfoObjectConfigAndManipulatorFactory__clinit()
    this = jnew(jcid_TransformInfoObjectConfigAndManipulatorFactory, jsize_TransformInfoObjectConfigAndManipulatorFactory)
    TransformInfoObjectConfigAndManipulatorFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function TransformInfoObjectConfigAndManipulatorFactory__m_getInstance_3__pOOO%(this%, p_abeClientInformation%, p_transformInfoInterface%, p_objectConfigFileAbPath%)
    Local l_abeClientInformation%, l_transformInfoInterface%, l_objectConfigFileAbPath%, l_data%
    Local jt_0%, l_e%
    l_abeClientInformation = p_abeClientInformation
    l_transformInfoInterface = p_transformInfoInterface
    l_objectConfigFileAbPath = p_objectConfigFileAbPath
    Repeat
        l_data = jm_get_1__hO(CryptFileReader__new_2(jgetf_UNCRYPTED_EXTENSION(TransformInfoObjectConfigData__s_getInstance_0()), jgetf_ENCRYPTED_EXTENSION(TransformInfoObjectConfigData__s_getInstance_0())), l_objectConfigFileAbPath)
        If (jexc <> 0) Then
            Exit
        EndIf
        Return jm_getInstance_3__hOOU(this, l_abeClientInformation, l_transformInfoInterface, DomDocumentHelper__s_create_1__hS(l_data))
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
            jm_put_4__hSOSU(TransformInfoObjectConfigAndManipulatorFactory__uget_logUtil(this), jr_str(jls_86357e44d1ea932b), TransformInfoObjectConfigAndManipulatorFactory__s_getInstance_0(), jgetf_GET_INSTANCE(TransformInfoObjectConfigAndManipulatorFactory__uget_commonStrings(this)), l_e)
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        jthrow(l_e)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function TransformInfoObjectConfigAndManipulatorFactory__m_getInstance_2__pOO%(this%, p_abeClientInformation%, p_transformInfoInterface%)
    Local l_abeClientInformation%, l_transformInfoInterface%, l_stringValidationUtil%, jt_0%
    Local jt_1%, l_e%, l_error%
    l_abeClientInformation = p_abeClientInformation
    l_transformInfoInterface = p_transformInfoInterface
    Repeat
        l_stringValidationUtil = StringValidationUtil__s_getInstance_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        jt_0 = (l_transformInfoInterface <> 0)
        If jt_0 Then
            jt_0 = (jm_isEmpty_1__hS(l_stringValidationUtil, jm_getStoreName_0(l_transformInfoInterface)) = 0)
        EndIf
        If jt_0 Then
            Return GenericStoreTransformInfoObjectConfig__new_2(l_abeClientInformation, l_transformInfoInterface)
        Else
            Return TransformInfoObjectConfig__new_1(l_transformInfoInterface)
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
        l_error = jr_str(jls_c515dbf005e41a57)
        If (l_transformInfoInterface <> 0) Then
            l_error = jr_concat(l_error, jm_getName_0(l_transformInfoInterface))
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_TAGHELPERFACTORYERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_put_4__hSOSU(TransformInfoObjectConfigAndManipulatorFactory__uget_logUtil(this), jgetf_EXCEPTION(TransformInfoObjectConfigAndManipulatorFactory__uget_commonStrings(this)), TransformInfoObjectConfigAndManipulatorFactory__s_getInstance_0(), jgetf_GET_INSTANCE(TransformInfoObjectConfigAndManipulatorFactory__uget_commonStrings(this)), l_e)
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        jthrow(l_e)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function TransformInfoObjectConfigAndManipulatorFactory__m_getInstance_3__pOOO%(this%, p_abeClientInformation%, p_transformInfoInterface%, p_document%)
    Local l_abeClientInformation%, l_transformInfoInterface%, l_document%, l_stringValidationUtil%
    Local jt_0%, jt_1%, l_e%, l_error%
    l_abeClientInformation = p_abeClientInformation
    l_transformInfoInterface = p_transformInfoInterface
    l_document = p_document
    Repeat
        l_stringValidationUtil = StringValidationUtil__s_getInstance_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        jt_0 = (l_transformInfoInterface <> 0)
        If jt_0 Then
            jt_0 = (jm_isEmpty_1__hS(l_stringValidationUtil, jm_getStoreName_0(l_transformInfoInterface)) = 0)
        EndIf
        If jt_0 Then
            Return GenericStoreTransformInfoObjectConfig__new_3(l_abeClientInformation, l_transformInfoInterface, l_document)
        Else
            Return TransformInfoObjectConfig__new_2(l_transformInfoInterface, l_document)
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
        l_error = jr_str(jls_c515dbf005e41a57)
        If (l_transformInfoInterface <> 0) Then
            l_error = jr_concat(l_error, jm_getName_0(l_transformInfoInterface))
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_TAGHELPERFACTORYERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_put_4__hSOSU(TransformInfoObjectConfigAndManipulatorFactory__uget_logUtil(this), jgetf_EXCEPTION(TransformInfoObjectConfigAndManipulatorFactory__uget_commonStrings(this)), TransformInfoObjectConfigAndManipulatorFactory__s_getInstance_0(), jr_str(jls_686be6fc49c20d0d), l_e)
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        jthrow(l_e)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_686be6fc49c20d0d "getInstance(document)"
; jstr jls_86357e44d1ea932b "Could Not Load Object Config"
; jstr jls_c515dbf005e41a57 "Failed To Get Instance: "

