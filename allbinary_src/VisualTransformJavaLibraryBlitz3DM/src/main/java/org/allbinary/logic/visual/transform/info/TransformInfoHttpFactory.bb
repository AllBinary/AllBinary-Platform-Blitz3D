; jpackage org.allbinary.logic.visual.transform.info
; jclass TransformInfoHttpFactory extends Object
Global TransformInfoHttpFactory__sinit% = 0
Function TransformInfoHttpFactory__clinit%()
    If (TransformInfoHttpFactory__sinit <> 0) Then
        Return 0
    EndIf
    TransformInfoHttpFactory__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function TransformInfoHttpFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function TransformInfoHttpFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    TransformInfoHttpFactory__initFields(this)
    Return 0
    Return 0
End Function
Function TransformInfoHttpFactory__new_0%()
    Local this%
    TransformInfoHttpFactory__clinit()
    this = jnew(jcid_TransformInfoHttpFactory, jsize_TransformInfoHttpFactory)
    TransformInfoHttpFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function TransformInfoHttpFactory__s_getInstance_2__pOO%(p_propertiesHashMap%, p_pageContext%)
    Local l_propertiesHashMap%, l_pageContext%, l_logUtil%, l_weblisketSession%, l_storeFrontInterface%
    Local jt_0%, l_e%, l_commonStrings%
    TransformInfoHttpFactory__clinit()
    l_propertiesHashMap = p_propertiesHashMap
    l_pageContext = p_pageContext
    l_logUtil = LogUtil__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    Repeat
        l_weblisketSession = WeblisketSession__new_2(l_propertiesHashMap, l_pageContext)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_isEmpty_1__hS(StringValidationUtil__s_getInstance_0(), jm_getStoreName_0(l_weblisketSession)) = 0) Then
            l_storeFrontInterface = StoreFrontFactory__s_getInstance_1__hS(jm_getStoreName_0(l_weblisketSession))
            If (jexc <> 0) Then
                Exit
            EndIf
            If (l_storeFrontInterface <> 0) Then
                Return TransformInfoHttpStore__new_3(l_storeFrontInterface, l_propertiesHashMap, l_pageContext)
            Else
                jthrow(Exception__new_1(jr_concat(jr_str(jls_bac4981fa45c739c), jm_getStoreName_0(l_weblisketSession))))
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
        Else
            Return TransformInfoHttpContext__new_2(l_propertiesHashMap, l_pageContext)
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
            l_commonStrings = CommonStrings__s_getInstance_0()
            If (jexc <> 0) Then
                Return 0
            EndIf
            jm_put_4__hSSSU(l_logUtil, jgetf_EXCEPTION(l_commonStrings), jr_str(jls_5621840a74716038), jgetf_GET_INSTANCE(l_commonStrings), l_e)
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
; jstr jls_5621840a74716038 "TransformInfoFactory"
; jstr jls_bac4981fa45c739c "No StoreFront with: "

