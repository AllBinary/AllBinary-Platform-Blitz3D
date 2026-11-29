; jpackage org.allbinary.data.tables.transform.info
; jclass TransformInfoEntityFactory extends Object
Global TransformInfoEntityFactory__sinit% = 0
Function TransformInfoEntityFactory__clinit%()
    If (TransformInfoEntityFactory__sinit <> 0) Then
        Return 0
    EndIf
    TransformInfoEntityFactory__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function TransformInfoEntityFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function TransformInfoEntityFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    TransformInfoEntityFactory__initFields(this)
    Return 0
    Return 0
End Function
Function TransformInfoEntityFactory__new_0%()
    Local this%
    TransformInfoEntityFactory__clinit()
    this = jnew(jcid_TransformInfoEntityFactory, jsize_TransformInfoEntityFactory)
    TransformInfoEntityFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function TransformInfoEntityFactory__s_getInstance_3__pOOO%(p_transformInfoObjectConfigGeneratorFactoryInterface%, p_transformInfoObjectConfigAndManipulatorFactoryInterface%, p_transformInfoFactoryInterface%)
    Local l_transformInfoObjectConfigGeneratorFactoryInterface%, l_transformInfoObjectConfigAndManipulatorFactoryInterface%
    Local l_transformInfoFactoryInterface%, l_logUtil%, jt_0%, l_e%, l_commonStrings%
    TransformInfoEntityFactory__clinit()
    l_transformInfoObjectConfigGeneratorFactoryInterface = p_transformInfoObjectConfigGeneratorFactoryInterface
    l_transformInfoObjectConfigAndManipulatorFactoryInterface = p_transformInfoObjectConfigAndManipulatorFactoryInterface
    l_transformInfoFactoryInterface = p_transformInfoFactoryInterface
    l_logUtil = LogUtil__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    Repeat
        Return TransformInfoEntity__new_3(l_transformInfoObjectConfigGeneratorFactoryInterface, l_transformInfoObjectConfigAndManipulatorFactoryInterface, l_transformInfoFactoryInterface)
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
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_ENTITYFACTORYERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_put_4__hSSSU(l_logUtil, jgetf_EXCEPTION(l_commonStrings), jr_str(jls_d7a23c5b231e999f), jgetf_GET_INSTANCE(l_commonStrings), l_e)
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
; jstr jls_d7a23c5b231e999f "TransformInfoEntityFactory"

