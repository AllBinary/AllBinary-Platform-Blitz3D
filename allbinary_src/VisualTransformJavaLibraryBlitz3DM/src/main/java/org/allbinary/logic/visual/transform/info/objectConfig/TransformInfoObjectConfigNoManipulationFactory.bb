; jpackage org.allbinary.logic.visual.transform.info.objectConfig
; jclass TransformInfoObjectConfigNoManipulationFactory extends Object
; jfield TransformInfoObjectConfigNoManipulationFactory logUtil
Global TransformInfoObjectConfigNoManipulationFactory__sinit% = 0
Global TransformInfoObjectConfigNoManipulationFactory__sv_instance% = 0
Function TransformInfoObjectConfigNoManipulationFactory__sget_instance%()
    TransformInfoObjectConfigNoManipulationFactory__clinit()
    Return TransformInfoObjectConfigNoManipulationFactory__sv_instance
    Return 0
End Function
Function TransformInfoObjectConfigNoManipulationFactory__sset_instance%(v%)
    TransformInfoObjectConfigNoManipulationFactory__clinit()
    TransformInfoObjectConfigNoManipulationFactory__sv_instance = v
    Return v
    Return 0
End Function
Function TransformInfoObjectConfigNoManipulationFactory__clinit%()
    If (TransformInfoObjectConfigNoManipulationFactory__sinit <> 0) Then
        Return 0
    EndIf
    TransformInfoObjectConfigNoManipulationFactory__sinit = 1
    Object__clinit()
    TransformInfoObjectConfigNoManipulationFactory__sv_instance = TransformInfoObjectConfigNoManipulationFactory__new_0()
    Return 0
    Return 0
End Function
Function TransformInfoObjectConfigNoManipulationFactory__initFields%(this%)
    TransformInfoObjectConfigNoManipulationFactory__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function TransformInfoObjectConfigNoManipulationFactory__s_getInstance_0%()
    TransformInfoObjectConfigNoManipulationFactory__clinit()
    Return TransformInfoObjectConfigNoManipulationFactory__sget_instance()
    Return 0
    Return 0
End Function
Function TransformInfoObjectConfigNoManipulationFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    TransformInfoObjectConfigNoManipulationFactory__initFields(this)
    Return 0
    Return 0
End Function
Function TransformInfoObjectConfigNoManipulationFactory__new_0%()
    Local this%
    TransformInfoObjectConfigNoManipulationFactory__clinit()
    this = jnew(jcid_TransformInfoObjectConfigNoManipulationFactory, jsize_TransformInfoObjectConfigNoManipulationFactory)
    TransformInfoObjectConfigNoManipulationFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function TransformInfoObjectConfigNoManipulationFactory__m_getInstance_2__pOO%(this%, p_transformInfoInterface%, p_objectConfigFileAbPath%)
    Local l_transformInfoInterface%, l_objectConfigFileAbPath%, l_transformInfoObjectConfigData%
    Local l_data%, jt_0%, l_e%, l_commonStrings%
    l_transformInfoInterface = p_transformInfoInterface
    l_objectConfigFileAbPath = p_objectConfigFileAbPath
    Repeat
        l_transformInfoObjectConfigData = TransformInfoObjectConfigData__s_getInstance_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        l_data = jm_get_1__hO(CryptFileReader__new_2(jgetf_UNCRYPTED_EXTENSION(l_transformInfoObjectConfigData), jgetf_ENCRYPTED_EXTENSION(jm_getInstance_0(l_transformInfoObjectConfigData))), l_objectConfigFileAbPath)
        If (jexc <> 0) Then
            Exit
        EndIf
        Return TransformInfoObjectConfig__new_2(l_transformInfoInterface, DomDocumentHelper__s_create_1__hS(l_data))
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        l_commonStrings = CommonStrings__s_getInstance_0()
        If (jexc <> 0) Then
            Return 0
        EndIf
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_VIEWERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_put_4__hSOSU(TransformInfoObjectConfigNoManipulationFactory__uget_logUtil(this), jr_str(jls_86357e44d1ea932b), this, jgetf_GET_INSTANCE(l_commonStrings), l_e)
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
; jstr jls_86357e44d1ea932b "Could Not Load Object Config"

