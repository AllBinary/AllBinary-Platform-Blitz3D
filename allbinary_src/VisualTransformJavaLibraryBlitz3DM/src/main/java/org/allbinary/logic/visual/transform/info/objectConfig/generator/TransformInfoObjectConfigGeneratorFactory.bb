; jpackage org.allbinary.logic.visual.transform.info.objectConfig.generator
; jclass TransformInfoObjectConfigGeneratorFactory extends Object implements TransformInfoObjectConfigGeneratorFactoryInterface
; jfield TransformInfoObjectConfigGeneratorFactory logUtil
Global TransformInfoObjectConfigGeneratorFactory__sinit% = 0
Global TransformInfoObjectConfigGeneratorFactory__sv_instance% = 0
Function TransformInfoObjectConfigGeneratorFactory__sget_instance%()
    TransformInfoObjectConfigGeneratorFactory__clinit()
    Return TransformInfoObjectConfigGeneratorFactory__sv_instance
    Return 0
End Function
Function TransformInfoObjectConfigGeneratorFactory__sset_instance%(v%)
    TransformInfoObjectConfigGeneratorFactory__clinit()
    TransformInfoObjectConfigGeneratorFactory__sv_instance = v
    Return v
    Return 0
End Function
Function TransformInfoObjectConfigGeneratorFactory__clinit%()
    If (TransformInfoObjectConfigGeneratorFactory__sinit <> 0) Then
        Return 0
    EndIf
    TransformInfoObjectConfigGeneratorFactory__sinit = 1
    Object__clinit()
    TransformInfoObjectConfigGeneratorFactory__sv_instance = TransformInfoObjectConfigGeneratorFactory__new_0()
    Return 0
    Return 0
End Function
Function TransformInfoObjectConfigGeneratorFactory__initFields%(this%)
    TransformInfoObjectConfigGeneratorFactory__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function TransformInfoObjectConfigGeneratorFactory__s_getInstance_0%()
    TransformInfoObjectConfigGeneratorFactory__clinit()
    Return TransformInfoObjectConfigGeneratorFactory__sget_instance()
    Return 0
    Return 0
End Function
Function TransformInfoObjectConfigGeneratorFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    TransformInfoObjectConfigGeneratorFactory__initFields(this)
    Return 0
    Return 0
End Function
Function TransformInfoObjectConfigGeneratorFactory__new_0%()
    Local this%
    TransformInfoObjectConfigGeneratorFactory__clinit()
    this = jnew(jcid_TransformInfoObjectConfigGeneratorFactory, jsize_TransformInfoObjectConfigGeneratorFactory)
    TransformInfoObjectConfigGeneratorFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function TransformInfoObjectConfigGeneratorFactory__m_getInstance_1__pO%(this%, p_transformInfoInterface%)
    Local l_transformInfoInterface%, l_type%, l_commonStrings%, jt_0%, jt_1%
    l_transformInfoInterface = p_transformInfoInterface
    l_type = jm_getOutputTypeName_0(jm_getObjectConfigInterface_0(l_transformInfoInterface))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_VIEW(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
        l_commonStrings = CommonStrings__s_getInstance_0()
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_putF_3__hSOS(TransformInfoObjectConfigGeneratorFactory__uget_logUtil(this), jr_concat(jr_str(jls_3d1226f7fb3057ce), l_type), this, jgetf_GET_INSTANCE(l_commonStrings))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    jt_0 = (l_type = 0)
    If Not jt_0 Then
        jt_0 = (jm_compareTo_1__hS(l_type, jgetf_RESPONSE(InputOutputTypeData__s_getInstance_0())) = 0)
    EndIf
    jt_1 = jt_0
    If Not jt_1 Then
        jt_1 = (jm_isChild_0(l_transformInfoInterface) <> 0)
    EndIf
    If jt_1 Then
        Return BasicGenerator__new_0()
    ElseIf (jm_compareTo_1__hU(l_type, jgetf_FILE(InputOutputTypeData__s_getInstance_0())) = 0) Then
        Return StoreFileGenerator__new_1(l_transformInfoInterface)
    Else
        jthrow(Exception__new_1(jr_str(jls_a871dd9e5341f69d)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_3d1226f7fb3057ce "Generating Instance for type: "
; jstr jls_a871dd9e5341f69d "No Such TransformInfoObjectConfigGenerator Type"

