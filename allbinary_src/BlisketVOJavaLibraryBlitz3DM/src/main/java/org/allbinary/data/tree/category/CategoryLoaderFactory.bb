; jpackage org.allbinary.data.tree.category
; jclass CategoryLoaderFactory extends Object
Global CategoryLoaderFactory__sinit% = 0
Function CategoryLoaderFactory__clinit%()
    If (CategoryLoaderFactory__sinit <> 0) Then
        Return 0
    EndIf
    CategoryLoaderFactory__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function CategoryLoaderFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function CategoryLoaderFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    CategoryLoaderFactory__initFields(this)
    Return 0
    Return 0
End Function
Function CategoryLoaderFactory__new_0%()
    Local this%
    CategoryLoaderFactory__clinit()
    this = jnew(jcid_CategoryLoaderFactory, jsize_CategoryLoaderFactory)
    CategoryLoaderFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function CategoryLoaderFactory__s_getInstance_1__pO%(p_categoryFactoryInterface%)
    Local l_categoryFactoryInterface%, l_logUtil%, jt_0%, l_e%, l_commonStrings%
    CategoryLoaderFactory__clinit()
    l_categoryFactoryInterface = p_categoryFactoryInterface
    l_logUtil = LogUtil__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    Repeat
        Return CategoryLoader__new_1(l_categoryFactoryInterface)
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
            jm_put_4__hSSSU(l_logUtil, jgetf_EXCEPTION(l_commonStrings), jr_str(jls_b673707ce02c7496), jgetf_GET_INSTANCE(l_commonStrings), l_e)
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
; jstr jls_b673707ce02c7496 "CategoryNodeFactory"

